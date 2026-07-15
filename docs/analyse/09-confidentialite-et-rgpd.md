# 09 – Confidentialité et protection des données

## 1. Objectif du document

Ce document présente les principaux choix retenus pour protéger les données manipulées par AlmostRich.

Le projet s’inspire des principes de confidentialité et de minimisation des données issus du RGPD, sans revendiquer une conformité juridique complète.

L’objectif est de limiter la collecte, l’affichage et l’utilisation des données aux informations nécessaires au fonctionnement de l’application.

## 2. Données concernées

AlmostRich peut notamment manipuler les catégories de données suivantes :

- données du compte utilisateur ;
- adresse e-mail ;
- données d’authentification ;
- rôles et statuts ;
- comptes AlmostRich ;
- bénéficiaires enregistrés ;
- virements et mouvements ;
- cartes et opérations simulées ;
- souscriptions à des produits financiers ;
- demandes et décisions de prêt ;
- journaux techniques et d’audit.

Aucune donnée bancaire réelle ne doit être demandée ou enregistrée.

Les mots de passe ne doivent jamais être conservés sous une forme lisible.

## 3. Principes de confidentialité

L’application doit respecter les principes suivants :

- collecter uniquement les données utiles au fonctionnement du service ;
- limiter les informations visibles selon le rôle de l’utilisateur ;
- empêcher un utilisateur d’accéder aux données d’un autre utilisateur ;
- éviter d’exposer inutilement des informations personnelles ou sensibles ;
- ne pas inclure de secrets ou de données confidentielles dans les journaux techniques ;
- utiliser des statistiques agrégées lorsqu’un détail nominatif n’est pas nécessaire ;
- permettre la suppression ou l’anonymisation des données devenues inutiles lorsque cela est possible.

Les contrôles d’accès doivent être appliqués par le back-end et ne pas dépendre uniquement de l’interface utilisateur.

## 4. Accès, conservation et traçabilité

Un utilisateur peut uniquement consulter les données liées à son propre espace et à ses propres comptes.

Les rôles administratifs ne doivent pas disposer d’un accès libre à l’ensemble des soldes, transactions ou informations personnelles.

L’accès à une donnée sensible doit être limité aux personnes qui en ont besoin pour accomplir leur mission.

Les actions importantes peuvent être enregistrées dans le journal d’audit, notamment :

- les modifications de statut ;
- les opérations administratives ;
- les consultations sensibles ;
- les décisions de prêt ;
- les traitements automatiques ;
- les opérations d’anonymisation ou de suppression.

Les traces enregistrées doivent rester limitées aux informations nécessaires à la compréhension de l’action.

Les données devenues inutiles doivent pouvoir être supprimées, archivées ou anonymisées selon les règles définies pour l’application.

Les durées exactes de conservation seront précisées avant un éventuel déploiement public.

## 5. Limites du projet

AlmostRich est une application de simulation bancaire.

Elle ne gère :

- aucun argent réel ;
- aucun véritable compte bancaire ;
- aucun virement bancaire réel ;
- aucune connexion avec une banque ;
- aucun moyen de paiement réel.

Les identifiants de compte AlmostRich ne doivent pas être confondus avec de véritables IBAN.

Ce document présente les intentions de confidentialité du projet, mais ne constitue pas une analyse juridique complète.

Une vérification complémentaire serait nécessaire avant toute utilisation réelle, publique ou commerciale de l’application.