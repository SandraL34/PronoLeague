# PronoLeague

## Présentation

PronoLeague est une application web de pronostics sportifs développée dans le cadre du module **Coder avec l'IA générative**.

L'application permet aux utilisateurs de rejoindre des ligues privées, de réaliser des pronostics sur des rencontres sportives et de comparer leurs performances grâce à un système de classement basé sur les résultats réels des matchs.

Le projet a été conçu pour être réalisé en quelques heures tout en appliquant de bonnes pratiques de développement : architecture client-serveur, tests automatisés, qualité de code et utilisation d'outils d'IA générative.

---

## Fonctionnalités

- Inscription et connexion des utilisateurs
- Création d'une ligue privée
- Génération d'un code d'invitation unique
- Rejoindre une ligue avec un code
- Consultation des matchs à venir
- Création et modification de pronostics avant le coup d'envoi
- Saisie des résultats d'un match par un administrateur
- Calcul automatique des points
- Consultation du classement de la ligue

---

## Stack technique

### Back-end

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Maven

### Front-end

- Angular
- TypeScript

### Base de données

- MariaDB

### Tests

- JUnit 5
- Mockito

### Qualité du code

- ESLint
- Prettier

---

## Installation

### Cloner le projet

```bash
git clone <url-du-depot>
cd PronoLeague