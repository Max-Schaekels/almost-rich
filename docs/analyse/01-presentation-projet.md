# 01 – Présentation du projet

## 1. Nom du projet

Le projet porte le nom **AlmostRich**.

Ce nom reflète le caractère fictif et pédagogique de l’application : les utilisateurs peuvent manipuler des comptes, des soldes et des transactions simulés, sans argent réel ni connexion à un établissement bancaire.

Le titre complet du projet est :

**AlmostRich – Application bancaire full-stack de simulation**

## 2. Présentation générale

**AlmostRich** est une application web de simulation bancaire permettant de reproduire certaines fonctionnalités courantes d’un environnement bancaire en ligne.

L’application a pour objectif de permettre à des utilisateurs de consulter des comptes fictifs, de visualiser leur solde, de consulter l’historique de leurs mouvements et d’effectuer des virements internes simulés entre comptes.

Le projet ne vise pas à créer une véritable application bancaire utilisable dans un contexte réel. Il s’agit d’une application pédagogique et démonstrative, développée dans le cadre d’un projet personnel.

Aucun argent réel n’est manipulé par l’application.

## 3. Contexte du projet

Le secteur bancaire repose sur des systèmes informatiques complexes, où la fiabilité, la sécurité, la confidentialité, la traçabilité et la cohérence des données jouent un rôle essentiel.

Même dans une application fictive, la simulation d’un fonctionnement bancaire permet de travailler sur des problématiques importantes en développement logiciel :

* la gestion des utilisateurs ;
* la gestion de comptes ;
* la consultation de soldes ;
* l’enregistrement de mouvements financiers ;
* le traitement de virements ;
* la validation de règles métier ;
* la sécurisation des accès ;
* la gestion des rôles ;
* la limitation de l’accès aux données sensibles ;
* la confidentialité des informations personnelles ;
* la cohérence des données en base ;
* la traçabilité des opérations.

Le projet **AlmostRich** permet donc de mettre en pratique des compétences techniques et analytiques dans un contexte métier plus réaliste qu’une simple application de gestion classique.

## 4. Finalité du projet

La finalité du projet est de concevoir et développer une application web complète, structurée et documentée, capable de simuler les principales opérations d’un système bancaire fictif.

Le projet poursuit plusieurs objectifs :

* développer une application full-stack complète ;
* apprendre et mettre en pratique Java avec Spring Boot ;
* utiliser React et TypeScript pour la partie front-end ;
* concevoir une base de données relationnelle avec PostgreSQL ;
* appliquer des règles métier cohérentes ;
* gérer correctement les transactions en base de données ;
* limiter l’accès aux données sensibles selon le rôle de l’utilisateur ;
* intégrer une réflexion sur la confidentialité et la protection des données ;
* documenter l’analyse fonctionnelle et technique du projet.

## 5. Type d’application

AlmostRich est une application web full-stack composée de plusieurs parties :

* une API back-end développée avec Java et Spring Boot ;
* une interface web front-end développée avec React et TypeScript ;
* une base de données PostgreSQL ;
* une documentation d’analyse rédigée progressivement ;
* éventuellement, à terme, un module batch simulant un traitement de fin de journée.

L’application sera organisée sous forme de monorepo afin de regrouper dans un même dépôt le back-end, le front-end, la documentation, les scripts de base de données et les éventuels modules complémentaires.

## 6. Public cible

L’application s’adresse principalement à plusieurs types d’utilisateurs fictifs.

### Visiteur

Le visiteur peut accéder à la page d’accueil de l’application et éventuellement créer un compte utilisateur.

### Utilisateur connecté

L’utilisateur connecté peut accéder à son espace personnel. Il peut consulter ses comptes fictifs, visualiser ses soldes, consulter l’historique de ses mouvements et effectuer des virements internes simulés.

### Administrateur technique

L’administrateur technique peut accéder à des fonctionnalités de gestion de l’application. Il peut gérer certains paramètres, comptes ou statuts nécessaires au bon fonctionnement du système.

Cependant, l’administrateur technique ne doit pas disposer automatiquement d’un accès complet aux données sensibles des utilisateurs. Les informations personnelles, les soldes et les transactions nominatives doivent être masqués, limités ou pseudonymisés lorsque leur consultation détaillée n’est pas nécessaire.

### Rôle de supervision

Un rôle de supervision peut être prévu pour consulter certaines informations plus détaillées dans un contexte justifié, par exemple pour vérifier une opération ou analyser une anomalie.

Les accès à ce type d’information doivent rester limités et faire l’objet d’une journalisation afin de conserver une trace des consultations sensibles.

## 7. Fonctionnalités principales prévues

Les fonctionnalités principales envisagées sont les suivantes :

* inscription et connexion d’un utilisateur ;
* gestion de l’authentification ;
* gestion des rôles utilisateur, administrateur technique et supervision ;
* création et consultation de comptes bancaires fictifs ;
* consultation du solde d’un compte par son titulaire ;
* consultation de l’historique des mouvements par le titulaire du compte ;
* réalisation de virements internes simulés ;
* vérification du solde disponible avant un virement ;
* blocage ou désactivation éventuelle d’un compte ;
* consultation limitée des opérations selon le rôle de l’utilisateur connecté ;
* masquage ou pseudonymisation de certaines informations dans les vues d’administration ;
* journalisation de certaines actions sensibles ;
* gestion transactionnelle des opérations critiques en base de données.

## 8. Limites du projet

Le projet reste une simulation. Certaines fonctionnalités réelles du secteur bancaire ne seront pas prises en charge.

Le projet ne prévoit pas :

* la gestion d’argent réel ;
* la connexion à une banque réelle ;
* l’utilisation de vrais IBAN bancaires actifs ;
* l’exécution de virements SEPA réels ;
* la gestion de cartes bancaires ;
* la conformité complète aux réglementations bancaires ;
* l’intégration avec des services financiers externes ;
* l’utilisation de données personnelles réelles sensibles.

Les données utilisées dans l’application seront fictives et destinées uniquement aux tests et à la démonstration.

Lorsque des informations personnelles sont nécessaires au fonctionnement de la simulation, elles devront être limitées, fictives ou pseudonymisées. L’application devra également éviter d’exposer inutilement les données sensibles aux rôles qui n’en ont pas besoin.

## 9. Confidentialité et protection des données

Même si AlmostRich est une application fictive, le projet prévoit une réflexion sur la confidentialité et la protection des données.

Les données liées aux utilisateurs, aux comptes et aux mouvements doivent être protégées contre les accès non nécessaires. L’objectif est de respecter le principe de limitation des accès : un utilisateur ou un rôle applicatif ne doit accéder qu’aux informations nécessaires à son usage ou à sa fonction.

Dans cette logique :

* un utilisateur ne peut consulter que ses propres comptes et mouvements ;
* un administrateur technique ne doit pas voir par défaut les soldes détaillés ou les transactions nominatives des utilisateurs ;
* certaines informations peuvent être masquées dans les vues d’administration ;
* les données sensibles peuvent être pseudonymisées dans les écrans de supervision ;
* les accès à certaines informations sensibles doivent pouvoir être journalisés ;
* les données de démonstration doivent rester fictives ;
* les informations personnelles stockées doivent être limitées au strict nécessaire.

Cette approche permet de rapprocher le projet de préoccupations présentes dans des applications métier réelles : confidentialité, sécurité, contrôle des accès, traçabilité et minimisation des données.

## 10. Intérêt pédagogique et technique

Le projet présente un intérêt pédagogique et technique important, car il permet de travailler sur un ensemble de compétences utiles dans un contexte de développement logiciel.

Il permet notamment de mettre en pratique :

* l’analyse fonctionnelle ;
* la modélisation de données ;
* la conception d’une API REST ;
* la gestion d’une base de données relationnelle ;
* la sécurisation d’une application web ;
* la séparation entre front-end et back-end ;
* la gestion des rôles et des autorisations ;
* la limitation d’accès aux données sensibles ;
* la gestion des erreurs ;
* la validation des données ;
* les transactions en base de données ;
* la documentation technique ;
* le versionnage avec Git et GitHub.

Le projet permet également d’aborder des notions proches d’un contexte métier réel, notamment la cohérence des opérations financières, la confidentialité des informations et la traçabilité des mouvements.

## 11. Technologies envisagées

Les technologies envisagées pour le développement du projet sont les suivantes :

| Partie                         | Technologie prévue        |
| ------------------------------ | ------------------------- |
| Back-end                       | Java / Spring Boot        |
| Front-end                      | React / TypeScript        |
| Base de données                | PostgreSQL                |
| Documentation                  | Markdown                  |
| Versionnage                    | Git / GitHub              |
| Tests back-end                 | JUnit                     |
| API                            | REST                      |
| Sécurité                       | Authentification avec JWT |
| Module complémentaire éventuel | Traitement batch COBOL    |

Ces choix technologiques pourront être affinés ou adaptés au fur et à mesure de l’avancement du projet.

## 12. Organisation du dépôt

Le projet sera organisé dans un dépôt Git unique nommé **almost-rich**.

La structure prévue est la suivante :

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

Cette organisation permet de centraliser l’ensemble du projet dans un seul dépôt tout en séparant clairement les différentes parties.

## 13. Évolution possible

Le projet pourra évoluer progressivement.

Dans un premier temps, l’objectif sera de développer une version simple permettant de gérer des utilisateurs, des comptes fictifs et des mouvements bancaires de base.

Dans un second temps, le projet pourra intégrer des fonctionnalités plus avancées comme les virements internes, la gestion de rôles, la sécurisation des endpoints, l’ajout d’un espace d’administration limité ou encore la journalisation des actions sensibles.

Enfin, un module complémentaire pourra être ajouté afin de simuler un traitement batch de fin de journée. Ce module pourrait, par exemple, exporter les mouvements du jour dans un fichier, les analyser et générer un rapport de contrôle.

## 14. Conclusion

**AlmostRich** est un projet de simulation bancaire full-stack destiné à mettre en pratique des compétences de développement web, d’analyse, de modélisation et de gestion de données.

Grâce à son contexte métier, le projet permet de dépasser le cadre d’une application simple et d’aborder des problématiques plus proches d’un environnement professionnel : sécurité, règles métier, cohérence des données, transactions, confidentialité et traçabilité.

Le projet constitue ainsi un support d’apprentissage complet autour de la conception et du développement d’une application web structurée.
