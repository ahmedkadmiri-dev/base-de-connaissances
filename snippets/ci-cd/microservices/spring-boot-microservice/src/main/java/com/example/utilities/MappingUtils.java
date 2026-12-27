package com.example.utilities;

import org.mapstruct.Named;
import java.util.Locale;

public final class MappingUtils {

    private MappingUtils() {
    }

    @Named("toBoolean")
    public static Boolean toBoolean(String value) {

        if (value == null) {
            return null;
        }

        return switch (value.trim().toUpperCase(Locale.ROOT)) {
            case "O", "Y", "TRUE", "1" -> true;
            case "N", "FALSE", "0" -> false;
            default -> null;
        };
    }

    @Named("normalizeEmail")
    public static String normalizeEmail(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }

        return email.trim().toLowerCase(Locale.ROOT);
    }

    @Named("toStatut")
    public static String toStatut(String stageName) {
        if (stageName == null) {
            return null;
        }

        return switch (stageName.trim().toUpperCase(Locale.ROOT)) {
            case "DINS" -> "EN_COURS";
            case "PABA" -> "ABANDONNE";
            case "NPRO" -> "NOUVEAU";
            default -> "INCONNU";
        };
    }

    @Named("prefixId")
    public static String prefixId(String id) {
        if (id == null || id.isBlank()) {
            return null;
        }

        return "OPP_" + id.trim();
    }

    @Named("toON")
    public static String toON(Boolean value) {
        return value == null ? null : value ? "O" : "N";
    }
}