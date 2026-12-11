## 2.3 Comparer v0 et v1

| Critère | v0 (TD1) | v1 (TD2) |
|----------|----------|----------|
| Nombre de user stories | 13 | 13 |
| Règles R1 à R8 couvertes (sur 8) | 8/8 mais certaines couvertes partiellement (R4, R5, R7) | 8/8 avec couverture explicite de toutes les règles |
| Hypothèses inventées par l'IA | Plusieurs hypothèses implicites non validées (gestion des membres, visibilité, fuseaux horaires, droits d'accès) | Hypothèses revues, validées puis intégrées explicitement aux user stories |
| Critères d'acceptation testables | Certains critères incomplets ou ambigus, notamment sur UTC, l'unicité du pronostic par match et les droits d'accès | Critères plus précis, orientés test et directement vérifiables |
| Ce qui explique la différence | Première génération automatique des user stories à partir des fonctionnalités et règles métier | Relecture humaine, clarification des règles métier, validation des hypothèses et ajout de scénarios couvrant les cas limites (UTC, membres/non-membres, départ d'une ligue, unicité du pronostic) |

### Analyse

La version v0 constitue une première traduction des fonctionnalités et des règles métier en user stories. Elle couvre l'ensemble du périmètre fonctionnel mais laisse certaines règles partiellement spécifiées.

La version v1 résulte d'une relecture et d'un enrichissement des exigences. Les scénarios ont été complétés pour couvrir explicitement les contraintes métier importantes, notamment la comparaison des dates en UTC (R4), l'unicité d'un pronostic par joueur et par match (R5), les restrictions d'accès aux classements (R6) et la visibilité des pronostics réservée aux membres de la ligue (R7).

Cette amélioration montre que la génération initiale par IA fournit une base de travail pertinente, mais qu'une validation métier reste nécessaire afin d'obtenir des spécifications complètes, cohérentes et réellement testables.


## 2.4 Traçabilité

| Règle | Description | User Stories couvrantes |
|---------|-------------|-------------------------|
| R1 | Un score exact rapporte 3 points | US11 – Calculer les points d'un pronostic |
| R2 | La bonne issue sans score exact rapporte 1 point | US11 – Calculer les points d'un pronostic |
| R3 | Une mauvaise issue rapporte 0 point | US11 – Calculer les points d'un pronostic |
| R4 | Un pronostic n'est accepté que strictement avant le coup d'envoi, avec comparaison en UTC | US07 – Saisir un pronostic, US08 – Modifier un pronostic |
| R5 | Un joueur ne possède qu'un seul pronostic par match et peut le modifier avant le coup d'envoi | US07 – Saisir un pronostic, US08 – Modifier un pronostic |
| R6 | Seuls les membres d'une ligue peuvent consulter son classement | US05 – Quitter une ligue, US12 – Consulter le classement de la ligue |
| R7 | Les pronostics des autres membres ne sont visibles qu'après le coup d'envoi et uniquement aux membres de la ligue | US09 – Consulter les pronostics des autres membres |
| R8 | En cas d'égalité de points, le joueur ayant le plus de scores exacts est classé devant | US12 – Consulter le classement de la ligue |