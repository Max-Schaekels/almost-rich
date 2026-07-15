# ADR 002 – Choix de la base de données

## Statut

Accepté

## Contexte

AlmostRich doit conserver des données fortement liées entre elles, notamment :

- les utilisateurs et leurs rôles ;
- les comptes ;
- les bénéficiaires ;
- les virements ;
- les mouvements ;
- les cartes ;
- les produits financiers ;
- les souscriptions ;
- les demandes et décisions de prêt ;
- les journaux d’audit.

Ces données possèdent de nombreuses relations et contraintes.

L’exécution d’une opération peut également nécessiter plusieurs modifications liées. Par exemple, l’exécution d’un virement doit mettre à jour les données concernées et créer les mouvements correspondants sans laisser la base dans un état incomplet.

La base de données doit donc permettre :

- d’organiser les données sous forme relationnelle ;
- de définir des clés primaires et étrangères ;
- d’appliquer des contraintes d’unicité ;
- d’utiliser des transactions ;
- de garantir la cohérence des données ;
- de fonctionner avec le back-end Spring Boot ;
- de supporter un éventuel déploiement public.

## Options envisagées

### Option 1 – PostgreSQL

PostgreSQL est un système de gestion de base de données relationnelle open source.

Il prend notamment en charge :

- les transactions ;
- les clés primaires ;
- les clés étrangères ;
- les contraintes d’unicité ;
- les contraintes de vérification ;
- les requêtes SQL complexes ;
- différents types de données adaptés aux besoins d’une application web.

Les clés étrangères permettent de maintenir l’intégrité référentielle entre les tables. PostgreSQL permet également de regrouper plusieurs modifications dans une transaction afin qu’elles soient validées ou annulées ensemble. :contentReference[oaicite:0]{index=0}

### Option 2 – MySQL

MySQL constitue également une solution relationnelle adaptée aux applications web.

Son moteur InnoDB prend en charge les transactions et les contraintes de clés étrangères. Il aurait donc pu répondre à une grande partie des besoins du projet. :contentReference[oaicite:1]{index=1}

Cette option n’a toutefois pas été retenue, car PostgreSQL correspond davantage aux choix déjà réalisés pour le projet et permet de travailler avec une base relationnelle complète sans apporter de difficulté particulière supplémentaire.

### Option 3 – SQLite

SQLite aurait été simple à installer et pratique pour une petite application locale.

Il fonctionne principalement comme une base intégrée dans l’application et ne nécessite pas de serveur de base de données séparé. Cette simplicité peut être adaptée à des applications locales ou embarquées. :contentReference[oaicite:2]{index=2}

Cette option est moins adaptée à AlmostRich, car le projet prévoit :

- une application web client-serveur ;
- plusieurs utilisateurs ;
- un back-end déployé ;
- des traitements automatiques ;
- un accès à la base à travers le réseau.

La documentation de SQLite recommande généralement l’utilisation d’une base client-serveur lorsque les données sont séparées de l’application par un réseau. :contentReference[oaicite:3]{index=3}

### Option 4 – Base de données NoSQL

Une base orientée documents aurait permis de stocker des structures de données plus flexibles.

Cependant, le modèle d’AlmostRich contient de nombreuses relations clairement identifiées :

- utilisateur vers comptes ;
- comptes vers mouvements ;
- virements vers comptes source et destination ;
- comptes vers cartes ;
- produits vers souscriptions ;
- demandes de prêt vers décisions.

Une base relationnelle paraît donc plus naturelle et plus simple à utiliser pour garantir la cohérence de ces données.

## Décision

La base de données retenue pour AlmostRich est **PostgreSQL**.

PostgreSQL sera utilisé comme système principal de stockage des données applicatives.

Le back-end Spring Boot sera le seul composant autorisé à accéder directement à la base de données.

L’accès aux données sera réalisé depuis Java au moyen de Spring Data JPA et d’un pilote PostgreSQL.

Le modèle relationnel sera basé sur le diagramme entité-relation défini dans le document :

`docs/analyse/07-modele-donnees.md`

## Justification

PostgreSQL est retenu pour les raisons suivantes :

- le modèle d’AlmostRich est principalement relationnel ;
- les entités possèdent de nombreuses relations ;
- les clés étrangères permettent de préserver la cohérence des références ;
- les contraintes d’unicité permettent d’empêcher certains doublons ;
- les transactions sont adaptées aux opérations comportant plusieurs modifications ;
- PostgreSQL s’intègre avec Java et Spring Boot ;
- il peut être utilisé aussi bien localement que dans un environnement déployé ;
- il est open source et largement documenté ;
- il permet de faire évoluer le modèle au cours du projet.

Ce choix permet également de réutiliser et d’approfondir les connaissances déjà acquises avec PostgreSQL.

## Utilisation des transactions

Les transactions seront particulièrement importantes pour les opérations sensibles.

Par exemple, l’exécution d’un virement peut nécessiter :

- la validation du virement ;
- la création d’un mouvement de débit ;
- la création d’un mouvement de crédit ;
- la mise à jour du solde des comptes ;
- la création éventuelle d’une trace d’audit.

Ces opérations devront être traitées comme un ensemble cohérent.

En cas d’erreur, aucune modification partielle ne devra être conservée.

La gestion détaillée des transactions sera effectuée dans les services métier du back-end.

## Intégrité des données

Le schéma PostgreSQL devra utiliser les contraintes adaptées, notamment :

- des clés primaires pour identifier les enregistrements ;
- des clés étrangères pour représenter les relations ;
- des contraintes uniques pour empêcher certains doublons ;
- des colonnes obligatoires lorsque la donnée ne peut pas être absente ;
- des contraintes de vérification lorsque cela est pertinent.

Les règles métier plus complexes resteront principalement gérées par le back-end.

La base de données conservera néanmoins les contraintes simples qui peuvent directement renforcer la cohérence des données.

## Gestion du schéma

Le schéma de la base évoluera pendant le développement.

Une solution de migration devra être utilisée afin de :

- créer les tables ;
- modifier progressivement la structure ;
- conserver un historique des changements ;
- reproduire le même schéma dans les différents environnements.

L’outil exact de migration, par exemple Flyway ou Liquibase, sera choisi lors de l’initialisation du back-end.

Les scripts et fichiers liés à la base de données seront conservés dans le dossier :

`database`

## Sauvegarde et déploiement

En environnement local, PostgreSQL pourra être installé directement ou lancé au moyen d’un conteneur.

Pour un éventuel déploiement public, la base devra permettre :

- des sauvegardes régulières ;
- une restauration en cas de problème ;
- une configuration distincte de l’environnement local ;
- une limitation des accès réseau ;
- une surveillance de la taille des données.

Les identifiants de connexion ne devront pas être enregistrés dans le dépôt Git.

Ils seront fournis au moyen de variables d’environnement ou d’un système de gestion des secrets adapté à l’hébergement.

## Conséquences positives

- modèle adapté aux nombreuses relations d’AlmostRich ;
- gestion des transactions ;
- prise en charge des clés étrangères et contraintes ;
- bonne intégration avec Spring Boot ;
- base utilisable localement et en ligne ;
- technologie open source ;
- documentation importante ;
- possibilité de faire évoluer progressivement le schéma.

## Conséquences négatives

- PostgreSQL nécessite un service de base de données séparé ;
- son installation et sa configuration sont plus importantes qu’avec SQLite ;
- les migrations du schéma devront être suivies avec attention ;
- la sauvegarde et la restauration devront être organisées pour l’environnement déployé ;
- les relations et transactions devront être correctement conçues pour éviter les incohérences.

## Conséquences sur le projet

PostgreSQL devient la source principale des données persistantes d’AlmostRich.

Le modèle de données devra être traduit en tables relationnelles.

Le back-end devra gérer :

- les connexions à PostgreSQL ;
- les transactions ;
- les migrations ;
- la validation des données ;
- les relations entre les entités ;
- la protection des informations sensibles.

Le front-end ne communiquera jamais directement avec PostgreSQL.

Toutes les consultations et modifications passeront par l’API Spring Boot.