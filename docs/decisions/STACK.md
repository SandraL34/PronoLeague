# PronoLeague – Recommended Tech Stack Analysis

## Context

Dans le cadre d'un module Coder avec l'IA générative, je dois développer un projet appelé PronoLeague, une application de pronostics sportifs dont voici les fonctionnalités attendues :
- S'inscrire et se connecter.
- Créer une ligue : elle reçoit un code d'invitation unique.
- Rejoindre une ligue avec ce code.
- Voir la liste des matchs à venir.
- Saisir et modifier son pronostic (score domicile, score extérieur) jusqu'au coup d'envoi.
- Un administrateur saisit le résultat final d'un match.
- Les points sont calculés automatiquement.
- Consulter le classement de sa ligue.

Le projet sera développé sur quelques heures. Il faudra une base de données pour traiter un nombre modéré de données, et des tests automatisés pour vérifier le bon fonctionnement de l'application.
Je maîtrise principalement Java et Spring pour le backend en Angular pour le front-end.

---

# Décision

Back-end : Java + Spring Boot
Front-end : Angular
BDD : PostgreSQL
Tests : JUnit 5 + Mockito
Linter : ESLint
Format code : Prettier

---

# Raisons et alternatives écartées
J'ai cherché à comparer les critères suivants avec l'aide de l'IA : 
- la facilité de prise en main
- la maintenabilité
- les ressources disponibles en termes de documentation
- est-ce que la stack est beaucoup utilisée et a prouvé sa valeur
- adéquation avec mon contexte
- possibilité de faire générer facilement du code par l'IA Copilot

Cette stack était un bon compromis entre tous ces critères et ma connaissance des outils.
J'ai écarté React pour choisir Angular pour le front-end, car je connais mieux Angular et que les bénéfices à l'utiliser étaient très limités.
