# ADR 001 – Choix de la stack technique

## Statut

Accepté

## Contexte

AlmostRich est une application web full-stack de simulation bancaire.

Le projet doit permettre de développer progressivement :

- une interface web ;
- une API back-end ;
- des règles métier ;
- une base de données relationnelle ;
- des traitements automatiques ;
- des modules complémentaires comme les cartes, les produits financiers et les prêts.

La stack doit rester adaptée à un projet réalisé progressivement par un développeur junior, tout en permettant de construire une application structurée, maintenable et évolutive.

Elle doit également reposer sur des technologies courantes, documentées et adaptées au développement d’une application web moderne.

## Options envisagées

### Option 1 – Java, Spring Boot, React et TypeScript

Cette option repose sur :

- Java pour le développement du back-end ;
- Spring Boot pour l’API REST et les services métier ;
- React pour l’interface utilisateur ;
- TypeScript pour renforcer le typage du code front-end ;
- PostgreSQL pour la base de données ;
- Spring Scheduler pour les traitements automatiques.

### Option 2 – C#/.NET et Angular

Cette option aurait permis de réutiliser davantage les connaissances déjà acquises en C# et dans l’environnement .NET.

Angular aurait fourni un cadre front-end plus complet, mais également plus structurant et plus complexe à prendre en main pour ce projet.

### Option 3 – Java et application rendue côté serveur

Cette option aurait consisté à développer l’interface directement dans l’application Spring Boot, par exemple avec un moteur de modèles HTML.

Elle aurait simplifié le nombre de composants à déployer, mais aurait moins bien séparé le front-end et le back-end.

## Décision

La stack technique retenue est la suivante :

- **back-end : Java et Spring Boot** ;
- **front-end : React et TypeScript** ;
- **base de données : PostgreSQL** ;
- **automatisations internes : Spring Scheduler** ;
- **échanges entre le front-end et le back-end : API REST et JSON** ;
- **gestion du code source : Git et GitHub** ;
- **documentation : Markdown**.

Spring Boot est retenu pour créer une application back-end autonome reposant sur l’écosystème Spring. Il permettra notamment de développer l’API REST, les services métier, la sécurité, l’accès aux données et les traitements automatiques. La documentation officielle présente Spring Boot comme un moyen de créer des applications Spring autonomes pouvant être exécutées directement.

React est retenu pour construire l’interface à partir de composants réutilisables. TypeScript sera utilisé afin de bénéficier d’un typage plus strict et d’améliorer la lisibilité du code front-end.

PostgreSQL est retenu comme base de données relationnelle. Les raisons détaillées de ce choix seront présentées dans l’ADR 002.

Spring Scheduler est retenu pour les automatisations directement liées au métier, afin que celles-ci restent intégrées au back-end et réutilisent les mêmes services que les opérations manuelles.

L’utilisation de n8n pourra être envisagée ultérieurement pour certaines notifications ou intégrations périphériques, mais n8n ne constituera pas le moteur principal des traitements métier.

## Justification

Cette stack a été choisie pour les raisons suivantes :

- elle permet une séparation claire entre l’interface, le back-end et les données ;
- Java et Spring Boot sont adaptés au développement d’une API structurée ;
- React et TypeScript permettent de créer une interface moderne et organisée en composants ;
- les technologies retenues disposent d’une documentation importante ;
- la stack permet de développer les différentes parties du projet progressivement ;
- les automatisations peuvent rester intégrées aux services métier ;
- l’architecture pourra évoluer sans nécessiter une réécriture complète de l’application.

Ce choix permet également de développer de nouvelles compétences en Java, Spring Boot, React et TypeScript, sans utiliser une architecture inutilement complexe.

## Conséquences positives

- séparation claire entre le front-end et le back-end ;
- API réutilisable par différents clients ;
- typage du code côté back-end et côté front-end ;
- écosystèmes largement documentés ;
- possibilité d’ajouter progressivement de nouveaux modules ;
- automatisations intégrées à l’application ;
- utilisation d’une base de données relationnelle adaptée au modèle de données ;
- structure compatible avec un déploiement en plusieurs composants.

## Conséquences négatives

- plusieurs technologies doivent être apprises et configurées ;
- le front-end et le back-end doivent être développés et lancés séparément ;
- les échanges entre React et Spring Boot demandent la création et la maintenance d’une API ;
- la gestion de l’authentification entre deux applications séparées demande une attention particulière ;
- le déploiement sera plus complexe qu’une application unique rendue entièrement côté serveur.

## Conséquences sur le projet

Le dépôt sera organisé sous la forme d’un monorepo comprenant notamment :

- `backend` pour l’application Java et Spring Boot ;
- `frontend` pour l’application React et TypeScript ;
- `database` pour les éléments liés à PostgreSQL ;
- `batch` pour les traitements complémentaires éventuels ;
- `docs` pour la documentation et les diagrammes.

Les noms utilisés dans le code seront rédigés en anglais.

La documentation et les messages de commit seront rédigés en français.

Les versions précises des technologies et dépendances seront définies lors de l’initialisation des applications et pourront évoluer au cours du projet.