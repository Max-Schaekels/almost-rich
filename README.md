# AlmostRich

AlmostRich est une application web full-stack de simulation bancaire.

Le projet vise à proposer un environnement bancaire fictif permettant notamment de gérer des utilisateurs, des comptes, des bénéficiaires, des virements, des mouvements, des cartes simulées, des produits financiers et des demandes de prêt.

L’application prévoit également des traitements automatiques, comme l’attribution de revenus périodiques, l’ajout de bonus ou certaines décisions automatisées.

AlmostRich ne manipule aucun argent réel, ne communique avec aucune banque et n’utilise aucun véritable compte bancaire.

## Fonctionnalités principales prévues

- inscription et authentification ;
- gestion des utilisateurs, rôles et statuts ;
- gestion de comptes bancaires simulés ;
- consultation des soldes et mouvements ;
- gestion des bénéficiaires ;
- virements internes ;
- cartes et opérations simulées ;
- catalogue de produits financiers ;
- souscriptions ;
- demandes et décisions de prêt ;
- automatisations métier ;
- administration, supervision et journal d’audit.

## Stack technique

- **Back-end :** Java / Spring Boot
- **Front-end :** React / TypeScript
- **Base de données :** PostgreSQL
- **Automatisations internes :** Spring Scheduler
- **API :** REST / JSON
- **Documentation :** Markdown
- **Modélisation :** StarUML
- **Versionnement :** Git / GitHub

L’utilisation de n8n pourra être envisagée ultérieurement pour certaines notifications ou intégrations périphériques.

## Architecture générale

AlmostRich repose sur une architecture client-serveur composée de trois parties principales :

- une interface web développée avec React et TypeScript ;
- une API développée avec Java et Spring Boot ;
- une base de données relationnelle PostgreSQL.

Le front-end communique avec le back-end au moyen d’une API REST.

Le back-end centralise les règles métier, la sécurité, les automatisations et l’accès aux données.

## Structure du projet

```text
almost-rich/
├── docs/
│   ├── analyse/
│   ├── diagrams/
│   └── decisions/
├── backend/
├── frontend/
├── batch/
├── database/
├── README.md
└── .gitignore
```

## Documentation

La documentation du projet est disponible dans le dossier `docs`.

Elle comprend notamment :

- la présentation du projet ;
- les objectifs et le périmètre ;
- les acteurs et cas d’utilisation ;
- les besoins fonctionnels et non fonctionnels ;
- les règles métier ;
- le modèle de données ;
- l’architecture technique ;
- les principes de confidentialité ;
- les décisions d’architecture.

Les diagrammes modifiables et leurs exports sont disponibles dans `docs/diagrams`.

## État du projet

La phase d’analyse et de conception générale est terminée.

Les prochaines étapes concernent :

- l’initialisation du back-end Spring Boot ;
- l’initialisation du front-end React et TypeScript ;
- la configuration de PostgreSQL ;
- la création des premières migrations ;
- le développement progressif des fonctionnalités.

## Conventions

- le code et les noms techniques sont rédigés en anglais ;
- la documentation et les messages de commit sont rédigés en français ;
- les secrets et fichiers de configuration sensibles ne doivent pas être ajoutés au dépôt Git ;
- le projet est développé progressivement en conservant une séparation claire entre le front-end, le back-end et la base de données.

## Avertissement

AlmostRich est une application de simulation.

Aucun argent réel, moyen de paiement réel, véritable IBAN ou connexion bancaire réelle n’est utilisé.






