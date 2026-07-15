# 08 – Architecture technique

## 1. Objectif du document

Ce document présente l’architecture technique générale de l’application AlmostRich.

Il décrit :

- les principaux composants techniques ;
- leurs responsabilités ;
- les technologies utilisées ;
- les échanges entre les composants ;
- l’organisation générale du code ;
- la gestion de la sécurité, de la configuration et des automatisations.

L’objectif n’est pas de détailler toutes les classes, méthodes ou routes de l’application, mais de fournir une vue d’ensemble suffisamment claire pour guider le développement.

## 2. Vue d’ensemble

AlmostRich repose sur une architecture web composée de trois éléments principaux :

- une application front-end développée avec React et TypeScript ;
- une application back-end développée avec Java et Spring Boot ;
- une base de données PostgreSQL.

L’utilisateur accède à l’application depuis un navigateur web.

Le front-end communique avec le back-end au moyen d’une API REST.

Le back-end est le seul composant autorisé à accéder directement à la base de données.

Les traitements automatiques sont intégrés au back-end et utilisent les mêmes services métier que les opérations déclenchées par les utilisateurs.

Le fonctionnement général peut être résumé ainsi :

`Utilisateur → Navigateur → Front-end React → API Spring Boot → PostgreSQL`

## 3. Architecture générale

L’application suit une architecture client-serveur.

Le front-end constitue le client. Il affiche l’interface et transmet les demandes de l’utilisateur au back-end.

Le back-end constitue le serveur applicatif. Il contrôle les accès, applique les règles métier, traite les demandes et communique avec la base de données.

PostgreSQL assure le stockage durable des données.

Les responsabilités sont séparées afin que :

- le front-end ne contienne pas les règles métier sensibles ;
- le navigateur n’accède jamais directement à la base de données ;
- le back-end reste responsable de la validation finale des opérations ;
- la base de données garantisse la conservation et la cohérence des informations.

Cette séparation facilite également l’évolution indépendante de l’interface, du serveur et de la base de données.

## 4. Diagramme d’architecture

Les fichiers liés au diagramme d’architecture générale sont conservés dans le dossier `docs/diagrams`.

Fichiers utilisés :

- `docs/diagrams/architecture-technique.mdj`
- `docs/diagrams/architecture-technique.png`
- `docs/diagrams/architecture-technique2.png`

Le fichier `.mdj` constitue la version modifiable réalisée avec StarUML.

Le fichier `architecture-technique.png` correspond à l’export direct du diagramme StarUML.

![Diagramme d’architecture technique réalisé avec StarUML](../diagrams/architecture-technique.png)

Le fichier `architecture-technique2.png` est une version générée par intelligence artificielle à partir du diagramme StarUML. Il reprend les mêmes composants et les mêmes échanges, mais propose une présentation visuelle plus claire et plus soignée.

![Version illustrée du diagramme d’architecture technique, générée par IA](../diagrams/architecture-technique2.png)

Les diagrammes représentent notamment :

- l’utilisateur et son navigateur ;
- l’application front-end React ;
- l’application back-end Spring Boot ;
- la base de données PostgreSQL ;
- les automatisations internes ;
- les services métier ;
- le journal d’audit ;
- les notifications optionnelles ;
- les échanges HTTP entre le front-end et le back-end ;
- les échanges entre le back-end et PostgreSQL.

Le fichier StarUML reste la source de référence modifiable. La version générée par intelligence artificielle sert uniquement à améliorer la lisibilité et la présentation visuelle de l’architecture.

## 5. Front-end

Le front-end sera développé avec React et TypeScript.

React permettra de construire l’interface sous forme de composants réutilisables. Une interface React peut être découpée en composants représentant différentes parties de l’écran et leurs différents états. :contentReference[oaicite:1]{index=1}

Le front-end sera responsable de :

- l’affichage des pages ;
- la navigation dans l’application ;
- la gestion des formulaires ;
- les validations simples avant envoi ;
- l’appel des endpoints de l’API ;
- l’affichage des réponses et des erreurs ;
- la gestion de l’état nécessaire à l’interface ;
- l’adaptation de l’affichage aux principales tailles d’écran.

Le front-end ne devra pas être considéré comme une protection suffisante pour les données ou les fonctionnalités sensibles.

Les contrôles importants devront toujours être répétés côté back-end.

Une organisation initiale possible du front-end est la suivante :

- `components` pour les composants réutilisables ;
- `pages` pour les pages principales ;
- `services` pour les appels à l’API ;
- `types` pour les types TypeScript ;
- `hooks` pour les comportements React réutilisables ;
- `utils` pour les fonctions utilitaires ;
- `routes` pour l’organisation de la navigation.

Cette structure pourra être adaptée pendant le développement.

## 6. Back-end

Le back-end sera développé avec Java et Spring Boot.

Il constituera le cœur de l’application et sera responsable de :

- l’exposition de l’API REST ;
- l’authentification ;
- la gestion des autorisations ;
- l’application des règles métier ;
- la validation des données reçues ;
- l’accès à la base de données ;
- la gestion des virements et mouvements ;
- l’exécution des traitements automatiques ;
- la journalisation ;
- la gestion centralisée des erreurs.

Le back-end sera organisé en couches afin de séparer les responsabilités.

### 6.1 Contrôleurs

Les contrôleurs recevront les requêtes HTTP du front-end.

Ils seront chargés de :

- lire les données reçues ;
- effectuer les validations de forme ;
- appeler les services appropriés ;
- retourner une réponse HTTP adaptée.

Ils ne devront pas contenir directement la logique métier principale.

### 6.2 Services

Les services contiendront la logique métier de l’application.

Ils seront notamment responsables de :

- vérifier les conditions d’une opération ;
- appliquer les règles métier ;
- coordonner plusieurs accès aux données ;
- garantir la cohérence des modifications ;
- déclencher la création des mouvements et des traces nécessaires.

Les actions manuelles et automatiques devront réutiliser les mêmes services métier lorsque cela est possible.

### 6.3 Dépôts de données

Les dépôts de données assureront les échanges avec PostgreSQL.

Ils permettront notamment :

- de rechercher des entités ;
- d’enregistrer de nouvelles données ;
- de modifier les données existantes ;
- d’exécuter les recherches nécessaires au fonctionnement de l’application.

La logique métier ne devra pas être placée directement dans les dépôts.

### 6.4 Entités

Les entités représenteront les données persistées dans PostgreSQL.

Elles seront basées sur le modèle de données défini dans le document 07.

### 6.5 DTO

Des objets de transfert de données, ou DTO, seront utilisés pour les échanges entre l’API et le front-end.

Ils permettront :

- de ne pas exposer directement les entités de la base de données ;
- de limiter les données retournées ;
- d’adapter les informations à chaque écran ou opération ;
- de contrôler plus facilement les données reçues.

### 6.6 Gestion des erreurs

Une gestion centralisée des erreurs devra permettre de retourner des réponses cohérentes.

Les messages envoyés au front-end devront rester compréhensibles sans exposer :

- les traces techniques internes ;
- les requêtes SQL ;
- les chemins locaux ;
- les secrets ;
- les détails inutiles de l’architecture.

## 7. Base de données

La base de données sera gérée avec PostgreSQL.

Elle conservera notamment :

- les utilisateurs et leurs rôles ;
- les comptes ;
- les bénéficiaires ;
- les virements ;
- les mouvements ;
- les cartes et opérations par carte ;
- les produits financiers et souscriptions ;
- les demandes et décisions de prêt ;
- les exécutions automatiques ;
- le journal d’audit.

Le modèle relationnel sera basé sur le diagramme entité-relation défini dans le document 07.

Le back-end accédera à PostgreSQL au moyen de la couche de persistance de Spring.

Les relations entre les données seront protégées au moyen de :

- clés primaires ;
- clés étrangères ;
- contraintes d’unicité ;
- contraintes de nullité ;
- transactions pour les opérations nécessitant plusieurs modifications.

Les scripts liés à la base de données seront placés dans le dossier `database`.

Une solution de migration pourra être ajoutée afin de suivre les modifications du schéma au cours du développement.

## 8. API REST

Le front-end et le back-end communiqueront au moyen d’une API REST utilisant HTTP.

Les données échangées seront principalement représentées au format JSON.

L’API sera organisée autour des principaux domaines de l’application, par exemple :

- authentification ;
- utilisateurs ;
- comptes ;
- bénéficiaires ;
- virements ;
- mouvements ;
- cartes ;
- produits financiers ;
- prêts ;
- administration.

Les routes exactes seront définies pendant le développement.

Les réponses HTTP devront utiliser des statuts adaptés, notamment pour distinguer :

- une opération réussie ;
- une donnée introuvable ;
- une saisie invalide ;
- un accès non autorisé ;
- une opération interdite ;
- une erreur interne.

L’API devra limiter les informations retournées aux données réellement nécessaires au front-end.

## 9. Sécurité

Spring Security sera utilisé pour gérer l’authentification, les autorisations et la protection des accès. Spring Security fournit notamment les mécanismes nécessaires pour authentifier les utilisateurs, contrôler les autorisations et protéger les applications Spring contre différentes attaques courantes. :contentReference[oaicite:2]{index=2}

La sécurité sera principalement appliquée côté back-end.

Elle devra notamment assurer :

- la protection des endpoints privés ;
- le contrôle des rôles ;
- la vérification que l’utilisateur peut accéder à la ressource demandée ;
- le stockage protégé des mots de passe ;
- la limitation des informations sensibles retournées ;
- la protection des opérations administratives ;
- la journalisation des actions sensibles.

Le front-end pourra masquer les pages ou actions non autorisées afin d’améliorer l’expérience utilisateur, mais cette restriction ne remplacera jamais le contrôle du back-end.

Le mécanisme exact d’authentification sera choisi pendant la conception détaillée. Il pourra reposer sur une session sécurisée ou sur un système de jetons adapté à l’architecture retenue.

Les clés, mots de passe et autres secrets techniques ne devront pas être stockés dans le dépôt Git.

## 10. Automatisations

Les automatisations métier principales seront intégrées au back-end au moyen de Spring Boot Scheduler.

Elles pourront notamment gérer :

- l’attribution de revenus périodiques ;
- l’attribution de bonus occasionnels ;
- la génération limitée de mouvements d’activité ;
- certaines décisions automatiques de prêt ;
- le nettoyage de données techniques ;
- l’anonymisation de comptes inactifs ;
- certaines opérations de maintenance.

Chaque automatisation devra :

- pouvoir être activée ou désactivée ;
- utiliser des paramètres configurables ;
- produire une trace de son exécution ;
- éviter les doubles traitements ;
- respecter les règles métier existantes ;
- réutiliser les services métier plutôt que modifier directement les données.

Les automatisations pourront être désactivées dans certains environnements, notamment pendant certains tests.

L’utilisation de n8n restera facultative et limitée à des workflows périphériques, comme l’envoi d’une notification externe.

## 11. Journalisation et surveillance

Le back-end produira des journaux techniques afin de faciliter :

- le suivi du fonctionnement ;
- l’analyse des erreurs ;
- le contrôle des traitements automatiques ;
- le diagnostic d’un problème.

Le journal technique ne devra pas contenir inutilement :

- de mots de passe ;
- de jetons d’authentification ;
- de secrets ;
- de données personnelles complètes ;
- de détails financiers nominatifs non nécessaires.

Le journal d’audit fonctionnel sera conservé séparément dans la base de données pour les actions sensibles définies par les règles métier.

Spring Boot propose également des fonctionnalités destinées à surveiller et administrer une application déployée, notamment pour son état et ses métriques. Elles pourront être étudiées lors de la préparation du déploiement. :contentReference[oaicite:3]{index=3}

## 12. Configuration et environnements

La configuration devra être séparée du code source.

Spring Boot permet d’externaliser la configuration à l’aide de fichiers de propriétés, de fichiers YAML, de variables d’environnement ou d’arguments de lancement. Les profils permettent également d’utiliser des configurations différentes selon l’environnement. :contentReference[oaicite:4]{index=4}

Les environnements envisagés sont :

- développement local ;
- test ;
- démonstration.

Chaque environnement pourra disposer de paramètres différents, notamment pour :

- l’adresse de la base de données ;
- les identifiants de connexion ;
- les automatisations actives ;
- les limites d’utilisateurs ;
- la journalisation ;
- les services externes éventuels.

Les secrets seront fournis par des variables d’environnement ou par une solution adaptée à l’hébergement.

Les fichiers contenant des informations sensibles devront être exclus du dépôt au moyen du `.gitignore`.

## 13. Déploiement

Le mode d’hébergement définitif sera choisi plus tard en fonction :

- du coût ;
- des limites disponibles ;
- de la facilité de maintenance ;
- des possibilités de sauvegarde ;
- de la durée souhaitée de mise en ligne.

L’architecture devra permettre de déployer :

- le front-end React ;
- le back-end Spring Boot ;
- la base PostgreSQL.

Ces composants pourront être hébergés sur une même infrastructure ou sur des services séparés.

L’environnement déployé devra utiliser une configuration différente de l’environnement local.

Le déploiement devra également prévoir :

- la création et la mise à jour du schéma de données ;
- la sauvegarde de PostgreSQL ;
- la consultation des journaux ;
- la vérification de l’état du back-end ;
- le renouvellement éventuel des secrets.

La conteneurisation avec Docker pourra être étudiée pendant la préparation du déploiement, mais elle n’est pas imposée à ce stade.

## 14. Organisation du dépôt

Le projet utilisera une structure monorepo.

Les principaux dossiers seront :

- `backend` pour l’application Spring Boot ;
- `frontend` pour l’application React ;
- `database` pour les éléments propres à PostgreSQL ;
- `batch` pour les traitements batch ou COBOL éventuels ;
- `docs` pour la documentation et les diagrammes.

La structure générale prévue est la suivante :

- `docs/analyse`
- `docs/diagrams`
- `docs/decisions`
- `backend`
- `frontend`
- `batch`
- `database`
- `README.md`
- `.gitignore`

Le code utilisera des noms en anglais.

La documentation et les messages de commit seront rédigés en français.

Les dépendances générées, fichiers temporaires, secrets, journaux locaux et fichiers propres aux outils de développement ne devront pas être ajoutés au dépôt.

## 15. Synthèse

L’architecture d’AlmostRich repose sur une séparation claire entre :

- l’interface React ;
- l’API Spring Boot ;
- la base PostgreSQL ;
- les automatisations intégrées au back-end.

Le front-end est responsable de l’affichage et des interactions avec l’utilisateur.

Le back-end centralise la sécurité, les règles métier, les automatisations et l’accès aux données.

PostgreSQL assure la conservation durable et la cohérence des informations.

Cette architecture reste suffisamment simple pour être développée progressivement, tout en permettant l’ajout futur de nouveaux modules.