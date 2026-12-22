\# Quality Gates



\## Définition



Un \*\*Quality Gate\*\* est un ensemble de conditions permettant de décider si un logiciel ou une modification respecte les exigences minimales de qualité avant de poursuivre le processus de livraison.



\## 1. Conditions principales



\- \*\*Reliability\*\* : niveau de fiabilité du code.

\- \*\*Security\*\* : absence de vulnérabilités bloquantes.

\- \*\*Maintainability\*\* : respect des exigences de maintenabilité.

\- \*\*Coverage\*\* : couverture minimale des tests.

\- \*\*Duplications\*\* : taux maximal de duplication du code.

\- \*\*Technical Debt\*\* : dette technique acceptable.



\## 2. Quality Gate dans SonarQube



\- Évaluation des conditions définies dans le profil Quality Gate.

\- Contrôle des nouveaux codes (\*New Code\*).

\- État final : \*\*Passed\*\* ou \*\*Failed\*\*.

\- Blocage éventuel de la Pull Request ou du pipeline CI/CD en cas d'échec.



\## 3. Intégration CI/CD



\- Déclenchement de l'analyse après le build et les tests.

\- Publication des résultats dans l'outil d'analyse.

\- Vérification du statut du Quality Gate.

\- Autorisation ou blocage des étapes suivantes du pipeline.



\## 4. Objectif



Garantir un niveau minimal de qualité avant la fusion du code ou le déploiement.

