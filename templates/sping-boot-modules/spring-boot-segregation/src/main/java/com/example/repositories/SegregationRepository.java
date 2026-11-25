package com.example.repositories;

import com.example.properties.SegregationJoinProperties;
import com.example.properties.SegregationProperties;
import com.example.properties.SegregationRuleProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.ResultSetExtractor;

@RequiredArgsConstructor
public class SegregationRepository {

    private final JdbcTemplate jdbcTemplate;
    private final SegregationProperties properties;

    public boolean existsByResourceAndUser(
            String resource,
            Object resourceId,
            String userIdentifier) {

        SegregationRuleProperties rule = properties.getRules().get(resource);

        if (rule == null) {
            throw new IllegalArgumentException(
                    "Aucune règle de ségrégation configurée pour la ressource : " + resource
            );
        }

        validateRule(rule);

        String sql = switch (rule.getType()) {
            case DIRECT -> buildDirectQuery(rule);
            case JOIN -> buildJoinQuery(rule);
        };

        return jdbcTemplate.query(
                sql,
                (PreparedStatementSetter) ps -> {
                    ps.setObject(1, resourceId);
                    ps.setString(2, userIdentifier);
                    ps.setMaxRows(1);
                },
                (ResultSetExtractor<Boolean>) rs -> rs.next()
        );
    }

    private String buildDirectQuery(SegregationRuleProperties rule) {

        return """
                SELECT 1
                FROM %s
                WHERE %s = ?
                  AND %s = ?
                """.formatted(
                rule.getTable(),
                rule.getResourceColumn(),
                rule.getUserColumn()
        );
    }

    private String buildJoinQuery(SegregationRuleProperties rule) {

        SegregationJoinProperties join = rule.getJoin();

        return """
                SELECT 1
                FROM %s r
                INNER JOIN %s u ON u.%s = r.%s
                WHERE r.%s = ?
                  AND u.%s = ?
                """.formatted(
                rule.getTable(),
                join.getTable(),
                join.getUserIdColumn(),
                join.getResourceForeignKey(),
                rule.getResourceColumn(),
                join.getUserColumn()
        );
    }

    private void validateRule(SegregationRuleProperties rule) {

        if (rule.getType() == null) {
            throw new IllegalArgumentException("Le type de ségrégation est obligatoire");
        }

        requireIdentifier(rule.getTable());

        requireIdentifier(rule.getResourceColumn());

        switch (rule.getType()) {
            case DIRECT -> requireIdentifier(rule.getUserColumn());

            case JOIN -> {
                if (rule.getJoin() == null) {
                    throw new IllegalArgumentException(
                            "La configuration JOIN est obligatoire"
                    );
                }

                SegregationJoinProperties join = rule.getJoin();

                requireIdentifier(join.getTable());
                requireIdentifier(join.getResourceForeignKey());
                requireIdentifier(join.getUserIdColumn());
                requireIdentifier(join.getUserColumn());
            }
        }
    }

    private void requireIdentifier(String identifier) {

        if (identifier == null || !identifier.matches("[A-Za-z_][A-Za-z0-9_]*")) {
            throw new IllegalArgumentException(
                    "Identifiant SQL invalide : " + identifier
            );
        }
    }
}