# 01 – Présentation du projet

## 1. Nom du projet

Le projet porte le nom **AlmostRich**.

Ce nom reflète le caractère fictif et pédagogique de l’application : les utilisateurs peuvent manipuler des comptes, des soldes et des transactions simulés, sans argent réel ni connexion à un établissement bancaire.

Le titre complet du projet est :

**AlmostRich – Application bancaire full-stack de simulation**

## 2. Présentation générale

**AlmostRich** est une application web de simulation bancaire permettant de reproduire plusieurs fonctionnalités courantes d’un environnement bancaire en ligne.

L’application a pour objectif de permettre à des utilisateurs de gérer des comptes fictifs, de consulter leurs soldes, de visualiser l’historique de leurs mouvements, d’effectuer des virements internes simulés, d’enregistrer des bénéficiaires et d’interagir avec différents services bancaires fictifs.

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
* la gestion de bénéficiaires ;
* la simulation de cartes bancaires ;
* la simulation de produits financiers ;
* la validation de règles métier ;
* la sécurisation des accès ;
* la gestion des rôles ;
* la limitation de l’accès aux données sensibles ;
* la confidentialité des informations personnelles ;
* la cohérence des données en base ;
* la traçabilité des opérations ;
* la génération contrôlée de mouvements automatiques ;
* la maintenance d’un environnement de démonstration.

Le projet **AlmostRich** permet donc de mettre en pratique des compétences techniques et analytiques dans un contexte métier plus réaliste qu’une simple application de gestion classique.

## 4. Finalité du projet

La finalité du projet est de concevoir et développer une application web complète, structurée et documentée, capable de simuler différentes opérations liées à un environnement bancaire fictif.

Le projet poursuit plusieurs objectifs :

* développer une application full-stack complète ;
* apprendre et mettre en pratique Java avec Spring Boot ;
* utiliser React et TypeScript pour la partie front-end ;
* concevoir une base de données relationnelle avec PostgreSQL ;
* appliquer des règles métier cohérentes ;
* gérer correctement les transactions en base de données ;
* permettre la simulation de virements internes ;
* permettre la gestion de bénéficiaires sauvegardés ;
* simuler certains produits bancaires de manière simplifiée ;
* générer des mouvements automatiques contrôlés ;
* limiter l’accès aux données sensibles selon le rôle de l’utilisateur ;
* intégrer une réflexion sur la confidentialité et la protection des données ;
* documenter l’analyse fonctionnelle et technique du projet.

## 5. Type d’application

AlmostRich est une application web full-stack composée de plusieurs parties :

* une API back-end développée avec Java et Spring Boot ;
* une interface web front-end développée avec React et TypeScript ;
* une base de données PostgreSQL ;
* une documentation d’analyse rédigée progressivement ;
* un module de simulation d’activité basé sur des tâches planifiées ;
* éventuellement, à terme, un module batch complémentaire ;
* éventuellement, à terme, une intégration avec un outil d’automatisation externe pour certaines notifications.

L’application sera organisée sous forme de monorepo afin de regrouper dans un même dépôt le back-end, le front-end, la documentation, les scripts de base de données et les éventuels modules complémentaires.

## 6. Public cible

L’application s’adresse principalement à plusieurs types d’utilisateurs fictifs.

### Visiteur

Le visiteur peut accéder à la page d’accueil de l’application et éventuellement créer un compte utilisateur.

### Utilisateur connecté

L’utilisateur connecté peut accéder à son espace personnel. Il peut consulter ses comptes fictifs, visualiser ses soldes, consulter l’historique de ses mouvements, enregistrer des bénéficiaires, effectuer des virements internes simulés et interagir avec certains produits fictifs.

### Administrateur technique

L’administrateur technique peut accéder à des fonctionnalités de gestion de l’application. Il peut gérer certains paramètres, comptes ou statuts nécessaires au bon fonctionnement du système.

Cependant, l’administrateur technique ne doit pas disposer automatiquement d’un accès complet aux données sensibles des utilisateurs. Les informations personnelles, les soldes et les transactions nominatives doivent être masqués, limités ou pseudonymisés lorsque leur consultation détaillée n’est pas nécessaire.

### Rôle de supervision

Un rôle de supervision peut être prévu pour consulter certaines informations plus détaillées dans un contexte justifié, par exemple pour vérifier une opération, analyser une anomalie ou contrôler un mouvement généré automatiquement.

Les accès à ce type d’information doivent rester limités et faire l’objet d’une journalisation afin de conserver une trace des consultations sensibles.

### Comptes système

Des comptes système fictifs peuvent être prévus afin de générer certains mouvements automatiques.

Ces comptes ne correspondent pas à des utilisateurs humains. Ils servent uniquement à simuler l’activité de l’application.

Exemples :

* compte de versement du solde initial ;
* compte de revenu fictif mensuel ;
* compte de bonus aléatoire ;
* comptes de démonstration pour générer certains mouvements.

## 7. Fonctionnalités principales prévues

Les fonctionnalités principales envisagées sont les suivantes :

* inscription et connexion d’un utilisateur ;
* attribution d’un solde fictif initial ;
* gestion de l’authentification ;
* gestion des rôles utilisateur, administrateur technique et supervision ;
* création et consultation de comptes bancaires fictifs ;
* génération d’un identifiant de compte AlmostRich inspiré du format IBAN ;
* consultation du solde d’un compte par son titulaire ;
* consultation de l’historique des mouvements par le titulaire du compte ;
* partage possible de son identifiant de compte AlmostRich ;
* ajout et gestion de bénéficiaires sauvegardés ;
* réalisation de virements internes simulés ;
* vérification du solde disponible avant un virement ;
* gestion de plafonds ou limites de certaines opérations ;
* simulation de cartes de débit et de crédit ;
* simulation de paiements ou retraits par carte ;
* simulation de produits financiers simples ;
* simulation de demandes de prêt ;
* blocage ou désactivation éventuelle d’un compte ;
* consultation limitée des opérations selon le rôle de l’utilisateur connecté ;
* masquage ou pseudonymisation de certaines informations dans les vues d’administration ;
* journalisation de certaines actions sensibles ;
* génération contrôlée de mouvements automatiques ;
* gestion transactionnelle des opérations critiques en base de données.

## 8. Limites du projet

Le projet reste une simulation. Certaines fonctionnalités réelles du secteur bancaire ne seront pas prises en charge.

Le projet ne prévoit pas :

* la gestion d’argent réel ;
* la connexion à une banque réelle ;
* l’utilisation de vrais IBAN bancaires actifs ;
* l’exécution de virements SEPA réels ;
* la gestion de cartes bancaires réelles ;
* le traitement de paiements réels ;
* la conformité complète aux réglementations bancaires ;
* l’intégration avec des services financiers externes ;
* l’utilisation de données personnelles réelles sensibles ;
* la gestion avancée de la fraude ;
* la gestion réelle de crédits, assurances ou investissements.

Les données utilisées dans l’application seront fictives et destinées uniquement aux tests et à la démonstration.

Lorsque des informations personnelles sont nécessaires au fonctionnement de la simulation, elles devront être limitées, fictives ou pseudonymisées. L’application devra également éviter d’exposer inutilement les données sensibles aux rôles qui n’en ont pas besoin.

## 9. Confidentialité et protection des données

Même si AlmostRich est une application fictive, le projet prévoit une réflexion sur la confidentialité et la protection des données.

Les données liées aux utilisateurs, aux comptes et aux mouvements doivent être protégées contre les accès non nécessaires. L’objectif est de respecter le principe de limitation des accès : un utilisateur ou un rôle applicatif ne doit accéder qu’aux informations nécessaires à son usage ou à sa fonction.

Dans cette logique :

* un utilisateur ne peut consulter que ses propres comptes et mouvements ;
* un utilisateur peut partager volontairement son identifiant de compte AlmostRich ;
* un utilisateur peut enregistrer des bénéficiaires personnels ;
* aucun annuaire global des utilisateurs inscrits ne doit être exposé publiquement ;
* un administrateur technique ne doit pas voir par défaut les soldes détaillés ou les transactions nominatives des utilisateurs ;
* certaines informations peuvent être masquées dans les vues d’administration ;
* les données sensibles peuvent être pseudonymisées dans les écrans de supervision ;
* les accès à certaines informations sensibles doivent pouvoir être journalisés ;
* les données de démonstration doivent rester fictives ;
* les informations personnelles stockées doivent être limitées au strict nécessaire.

Cette approche permet de rapprocher le projet de préoccupations présentes dans des applications métier réelles : confidentialité, sécurité, contrôle des accès, traçabilité et minimisation des données.

## 10. Simulation d’activité

AlmostRich prévoit un module de simulation d’activité afin de générer des mouvements fictifs et de rendre l’application plus vivante.

Ce module pourra notamment permettre :

* l’attribution d’un solde fictif initial à chaque nouvel utilisateur ;
* le versement périodique d’un revenu fictif mensuel ;
* la génération occasionnelle de bonus fictifs ;
* la création de petits mouvements automatiques contrôlés ;
* la génération d’un historique de mouvements sans dépendre uniquement des actions manuelles de l’utilisateur.

Ces automatisations devront rester limitées afin d’éviter une croissance excessive de la base de données.

Elles pourront être mises en place à l’aide de tâches planifiées côté back-end. Une intégration avec un outil d’automatisation externe pourra être envisagée ultérieurement pour certaines notifications, sans constituer une dépendance obligatoire au fonctionnement principal de l’application.

## 11. Déploiement éventuel

L’application pourra être conçue de manière à permettre un déploiement ultérieur dans un environnement de démonstration public.

Cette possibilité implique de prévoir dès la conception :

* l’utilisation exclusive de données fictives ;
* la configuration par variables d’environnement ;
* l’absence de secrets dans le dépôt Git ;
* la limitation du nombre d’utilisateurs inscrits ;
* la suspension possible des inscriptions lorsque la limite est atteinte ;
* la limitation du nombre de mouvements générés automatiquement ;
* le nettoyage ou l’anonymisation des comptes inactifs ;
* une séparation entre environnement local, environnement de test et environnement déployé ;
* des messages clairs indiquant que l’application est une simulation.

L’objectif est de pouvoir rendre l’application accessible tout en gardant un contrôle sur les coûts, le volume de données et les risques liés à l’exposition publique.

## 12. Intérêt pédagogique et technique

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
* les tâches planifiées ;
* la gestion d’un environnement de démonstration ;
* la documentation technique ;
* le versionnage avec Git et GitHub.

Le projet permet également d’aborder des notions proches d’un contexte métier réel, notamment la cohérence des opérations financières, la confidentialité des informations, l’automatisation contrôlée et la traçabilité des mouvements.

## 13. Technologies envisagées

Les technologies envisagées pour le développement du projet sont les suivantes :

| Partie                         | Technologie prévue         |
| ------------------------------ | -------------------------- |
| Back-end                       | Java / Spring Boot         |
| Front-end                      | React / TypeScript         |
| Base de données                | PostgreSQL                 |
| Documentation                  | Markdown                   |
| Versionnage                    | Git / GitHub               |
| Tests back-end                 | JUnit                      |
| API                            | REST                       |
| Sécurité                       | Authentification avec JWT  |
| Automatisation interne         | Spring Boot Scheduler      |
| Notifications éventuelles      | n8n ou autre outil externe |
| Module complémentaire éventuel | Traitement batch COBOL     |

Ces choix technologiques pourront être affinés ou adaptés au fur et à mesure de l’avancement du projet.

## 14. Organisation du dépôt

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

## 15. Évolution possible

Le projet pourra évoluer progressivement.

Dans un premier temps, l’objectif sera de développer une version simple permettant de gérer des utilisateurs, des comptes fictifs, des bénéficiaires, des mouvements bancaires et des virements internes.

Dans un second temps, le projet pourra intégrer des fonctionnalités plus avancées comme la gestion de rôles, la sécurisation des endpoints, l’ajout d’un espace d’administration limité, la journalisation des actions sensibles et la génération contrôlée de mouvements automatiques.

Enfin, des modules complémentaires pourront être ajoutés afin de simuler des cartes bancaires, des produits financiers, des demandes de prêt, un traitement de fin de journée ou des notifications externes.

## 16. Conclusion

**AlmostRich** est un projet de simulation bancaire full-stack destiné à mettre en pratique des compétences de développement web, d’analyse, de modélisation et de gestion de données.

Grâce à son contexte métier, le projet permet de dépasser le cadre d’une application simple et d’aborder des problématiques plus proches d’un environnement professionnel : sécurité, règles métier, cohérence des données, transactions, confidentialité, automatisation contrôlée et traçabilité.

Le projet constitue ainsi un support d’apprentissage complet autour de la conception et du développement d’une application web structurée.
