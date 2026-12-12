### Journal

| Objectif | Prompt (résumé) | Outil | Résultat | Verdict | Correction apportée |
|-----------|-----------|-----------|-----------|-----------|-----------|
| Choix de la stack | Rappel du contexte + rappel des fonctionnalités + A database will be required to handle a moderate amount of data, along with automated tests to ensure the application works correctly. I am mainly proficient in Java and Spring for the back-end, and Angular for the front-end. Can you give me your opinion on the most appropriate tech stack for this project (programming language, API framework, database, testing framework, linter.) and then compare it with the one I'm considering first. Criteria to consider: Ease of learning and getting started, Maintainability, Availability of documentation and learning resources, Whether the tech stack is widely used and has proven its reliability, Suitability for my specific context and requirements, Ability to easily generate code using GitHub Copilot. | Copilot | Recommandation de la solution que j'avais proposée mais comparaison avec une autre stack (notamment avec React en front) sur les critères posés, proposée comme alternative | Révisé | Utilisation de MariaDB qui est déjà installé (et pas PostrgreSQL) |
| Spécification v1 faire planifier | Rappel du contexte + fonctionnalités + règles + My objective: Transform the list of features and the rules R1 to R8 into user stories with acceptance criteria. Do not write anything yet. Instead, rephrase the requirements, list the assumptions, and ask any blocking questions.| Copilot | Bonne reformulation des besoins et hypothèses. Identification de certains points à éclaircir (saisie des matchs, définition de l'admin, quand calculer les résultats, choix des matchs d'une ligue, cas où on ne saisit pas de pronostic, limite de membres par ligue, quitter une ligue, créateur d'une ligue est-il membre) et d'autres qui n'ont pas lieu d'être dans le contexte (score négatif, rejoindre plusieurs fois une ligue, règles d'égalité supplémentaires, obligation de rejoindre une ligue pour pronostiquer)| Révisé | Ajout des règles qui me semblaient pertinentes |
| Modèle de données| I have a MariaDB database (via XAMPP). Based on the specification document, can you create the entities, including their attributes, data types, and relationships? Please also specify the following constraints: Uniqueness constraints. Foreign keys. Invalid or prohibited values. | Copilot | Recommandations valides mais petit problème d'interprétation du caractère du match à domicile ou à l'extérieur (prévoyait toujours qu'il y ait les deux) | Révisé | Nouvelles recommandations à partir du fait qu'un match puisse être soit à domicile soit à l'extérieur |
| Cas de tests (few shots) | Rappels + Here are 3 examples of test cases. Please provide me with more, keeping in mind that I will give you the prediction and the actual result, and the number of points earned or, if applicable, the expected result. 2-1 / 2-1 → 3, 3-1 / 2-0 → 1, -2-1 / 1-2 → invalid | Copilot | Plusieurs cas de tests, y compris de temps | Validé ||
| Code règles de points | Rappels + You are a senior Java developer specializing in Spring Boot. Implement a `ScoringService` class containing the following methods: computePoints et canSubmitPrediction, based on this test file, which covers all the business rules and ensures that all tests pass. | Copilot | Le code du service a été créé et tous les tests passent | Validé ||
| Squelette API | Rappels + based on the following files (modele-donnees.md, specification.md, stack.md), as a java developer, give me a project structure (folders and their respective responsibilities) for your tech stack, without writing any code | Copilot | Architecture assez classique proposée avec Controller, Service, Entity, Repo mais dans un dossier backend, pour différencier de la partie frontend d'Angular. | Révisé pour éviter de renommer le backend qui fonctionne | Bien que les risques de renommage soient réduits tant qu'on ne touche pas à src, j'ai préféré ne pas redéplacer l'ensemble des fichiers déjà créés, ce qui aurait demandé de revoir tous les imports de package. |
|||||||

### Eléments récurrents utilisés pour les prompts
#### Rappel du contexte
As part of a module on Coding with Generative AI, I have to develop a project called PronoLeague, a sports prediction application.
The project will be developed within just a few hours.
<br>
<br>

#### Rappel des fonctionnalités

The expected features:
- Sign up and log in.
- Create a league: each league is assigned a unique invitation code.
- Join a league using this invitation code.
- View the list of upcoming matches.
- Submit and edit predictions (home team score, away team score) until the match kicks off.
- An administrator enters the final result of a match.
- Points are calculated automatically.
- View the league leaderboard.
<br>
<br>

#### Rappel des règles
Here are the 8 rules I have to follow:
- R1	An exact score prediction earns 3 points.
- R2	Predicting the correct outcome (home win, draw, or away win) without predicting the exact score earns 1 point.
- R3	An incorrect outcome earns 0 points.
- R4	A prediction is only accepted strictly before kick-off. Dates are compared using absolute timestamps (UTC).
- R5	Each player can submit only one prediction per match. They can modify it until kick-off.
- R6	Only league members can view the league leaderboard.
- R7	Other members' predictions are only visible after kick-off (to prevent copying).
- R8	In the event of a tie in the leaderboard, the player with the most exact score predictions ranks higher.
<br>
<br>

#### Rappel de la stack

Here is my tech stack:
- Back-end: Java + Spring Boot
- Front-end: Angular
- Database: MariaDB
- Testing: JUnit 5 + Mockito
- Linter: ESLint
- Code formatter: Prettier