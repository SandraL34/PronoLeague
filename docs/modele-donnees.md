# Modèle de données – PronoLeague

## Objectif

Le modèle de données doit permettre :

- la gestion des utilisateurs ;
- la création de ligues privées ;
- l'adhésion à plusieurs ligues ;
- la sélection de matchs par ligue ;
- la saisie et la modification des pronostics ;
- la saisie des résultats par un administrateur ;
- le calcul des points ;
- l'affichage du classement.

Le modèle couvre l'ensemble des règles métier R1 à R8.

---

## Diagramme de données

```mermaid
erDiagram

    USER {
        bigint id PK
        string username UK
        string email UK
        string passwordHash
        enum role
        datetime createdAt
    }

    LEAGUE {
        bigint id PK
        string name
        string invitationCode UK
        bigint createdBy FK
        datetime createdAt
    }

    LEAGUE_MEMBER {
        bigint id PK
        bigint user_id FK
        bigint league_id FK
        datetime joinedAt
    }

    MATCH {
        bigint id PK
        string teamName
        string opponentName
        enum venue
        datetime kickoffUtc
        int teamScore
        int opponentScore
    }

    LEAGUE_MATCH {
        bigint id PK
        bigint league_id FK
        bigint match_id FK
    }

    PREDICTION {
        bigint id PK
        bigint user_id FK
        bigint league_id FK
        bigint match_id FK
        int predictedTeamScore
        int predictedOpponentScore
        datetime createdAt
        datetime updatedAt
    }

    USER ||--o{ LEAGUE_MEMBER : joins
    LEAGUE ||--o{ LEAGUE_MEMBER : contains

    USER ||--o{ PREDICTION : makes

    LEAGUE ||--o{ LEAGUE_MATCH : selects
    MATCH ||--o{ LEAGUE_MATCH : contains

    MATCH ||--o{ PREDICTION : concerns
```

---

## Justification des choix

Les points associés à un pronostic ne sont pas stockés en base de données.

Ils sont recalculés dynamiquement à chaque consultation du classement à partir du pronostic et du résultat réel du match.

Ce choix a été retenu car il simplifie le modèle de données, évite les problèmes de synchronisation en cas de modification d'un résultat et reste suffisamment performant pour le volume de données attendu dans le cadre du projet.

---

## Contraintes principales

### Unicité

- username
- email
- invitationCode
- (user_id, league_id)
- (league_id, match_id)
- (user_id, league_id, match_id)

### Valeurs interdites

- score négatif
- code d'invitation dupliqué
- email dupliqué
- pseudo dupliqué

### Clés étrangères

- League.createdBy → User
- LeagueMember.user → User
- LeagueMember.league → League
- Match.createdByAdmin → User
- LeagueMatch.league → League
- LeagueMatch.match → Match
- Prediction.user → User
- Prediction.league → League
- Prediction.match → Match