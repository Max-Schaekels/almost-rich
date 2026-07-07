# 03 – Acteurs et cas d’utilisation

## 1. Objectif du document

Ce document a pour objectif d’identifier les principaux acteurs du projet **AlmostRich** ainsi que les cas d’utilisation associés.

Il permet de préciser qui interagit avec l’application, quelles actions chaque acteur peut réaliser et quelles limites doivent être respectées selon son rôle.

Cette étape permet de mieux structurer les fonctionnalités prévues et de préparer les prochaines phases d’analyse, notamment les besoins fonctionnels, les règles métier et le modèle de données.

## 2. Présentation générale des acteurs

L’application AlmostRich prévoit plusieurs types d’acteurs.

Les acteurs principaux sont :

* le visiteur ;
* l’utilisateur connecté ;
* l’administrateur technique ;
* le rôle de supervision ;
* les comptes système ;
* le système de planification.

Certains acteurs représentent des utilisateurs humains de l’application. D’autres représentent des éléments techniques ou automatisés nécessaires au fonctionnement de la simulation.

## 3. Visiteur

Le visiteur est une personne qui accède à l’application sans être connectée.

Il peut consulter les informations publiques de l’application et décider de créer un compte utilisateur.

### 3.1 Objectif du visiteur

L’objectif du visiteur est de découvrir l’application et, s’il le souhaite, de créer un compte afin d’accéder aux fonctionnalités de simulation bancaire.

### 3.2 Cas d’utilisation du visiteur

Le visiteur peut :

* consulter la page d’accueil ;
* consulter une présentation générale de l’application ;
* consulter un avertissement indiquant que l’application est une simulation ;
* créer un compte utilisateur ;
* accéder à la page de connexion.

### 3.3 Limites du visiteur

Le visiteur ne peut pas :

* consulter des comptes bancaires fictifs ;
* consulter des soldes ;
* effectuer des virements ;
* enregistrer des bénéficiaires ;
* accéder à des données utilisateur ;
* accéder à l’espace d’administration.

## 4. Utilisateur connecté

L’utilisateur connecté est une personne inscrite dans l’application et authentifiée.

Il représente l’acteur principal de la simulation bancaire.

### 4.1 Objectif de l’utilisateur connecté

L’objectif de l’utilisateur connecté est d’utiliser AlmostRich comme un espace bancaire fictif.

Il peut consulter ses comptes, visualiser ses mouvements, enregistrer des bénéficiaires, effectuer des virements internes simulés et interagir avec certains services fictifs.

### 4.2 Cas d’utilisation liés au profil

L’utilisateur connecté peut :

* se connecter à son espace personnel ;
* se déconnecter ;
* consulter certaines informations de son profil ;
* modifier certaines informations personnelles non sensibles ;
* consulter son statut utilisateur ;
* demander éventuellement la désactivation de son compte.

### 4.3 Cas d’utilisation liés aux comptes

L’utilisateur connecté peut :

* consulter la liste de ses comptes fictifs ;
* consulter le détail d’un compte ;
* consulter le solde disponible d’un compte ;
* consulter l’identifiant de compte AlmostRich associé à un compte ;
* copier ou partager volontairement son identifiant de compte AlmostRich ;
* consulter le statut d’un compte ;
* consulter l’historique des mouvements liés à un compte.

### 4.4 Cas d’utilisation liés aux bénéficiaires

L’utilisateur connecté peut :

* ajouter un bénéficiaire à partir d’un identifiant de compte AlmostRich ;
* vérifier l’existence d’un compte destinataire ;
* consulter une confirmation limitée du bénéficiaire trouvé ;
* enregistrer un bénéficiaire dans sa liste personnelle ;
* consulter ses bénéficiaires sauvegardés ;
* modifier l’alias d’un bénéficiaire ;
* désactiver ou supprimer un bénéficiaire de sa liste ;
* utiliser un bénéficiaire sauvegardé lors d’un virement.

L’utilisateur ne peut pas consulter un annuaire global des utilisateurs inscrits.

### 4.5 Cas d’utilisation liés aux virements

L’utilisateur connecté peut :

* créer un virement interne simulé ;
* sélectionner un compte source ;
* sélectionner un bénéficiaire sauvegardé ;
* saisir un identifiant de compte AlmostRich destinataire ;
* saisir un montant ;
* saisir une communication ;
* confirmer l’opération ;
* consulter le statut du virement ;
* consulter les mouvements générés par le virement.

Le système doit vérifier les règles nécessaires avant d’exécuter le virement.

### 4.6 Cas d’utilisation liés aux cartes fictives

L’utilisateur connecté pourra éventuellement :

* consulter ses cartes fictives ;
* demander une carte fictive ;
* consulter le statut d’une carte ;
* bloquer une carte ;
* simuler un paiement par carte ;
* simuler un retrait ;
* consulter les mouvements générés par ces opérations.

Ces cartes restent fictives et ne correspondent à aucune carte bancaire réelle.

### 4.7 Cas d’utilisation liés aux produits fictifs

L’utilisateur connecté pourra éventuellement :

* consulter les produits fictifs disponibles ;
* souscrire à un produit fictif ;
* consulter ses produits souscrits ;
* effectuer une demande de prêt fictive ;
* consulter le statut d’une demande de prêt ;
* consulter les mouvements générés par certains produits.

Les produits proposés restent des simulations et ne correspondent à aucun contrat réel.

### 4.8 Limites de l’utilisateur connecté

L’utilisateur connecté ne peut pas :

* consulter les comptes d’un autre utilisateur sans action volontaire de partage ;
* consulter l’historique complet d’un autre utilisateur ;
* accéder à un annuaire global des utilisateurs ;
* accéder aux fonctions d’administration ;
* modifier directement son solde ;
* modifier directement les mouvements enregistrés ;
* contourner les règles de virement ;
* utiliser un compte bloqué ou clôturé pour certaines opérations.

## 5. Administrateur technique

L’administrateur technique est un utilisateur disposant d’autorisations particulières pour gérer certains aspects du système.

Il ne doit pas être considéré comme un utilisateur ayant accès librement à toutes les données sensibles.

### 5.1 Objectif de l’administrateur technique

L’objectif de l’administrateur technique est de gérer le bon fonctionnement de l’application sans accéder inutilement aux informations personnelles ou financières simulées des utilisateurs.

### 5.2 Cas d’utilisation de l’administrateur technique

L’administrateur technique peut :

* consulter des statistiques générales de l’application ;
* consulter le nombre d’utilisateurs inscrits ;
* consulter le nombre de comptes actifs ;
* consulter le nombre total de mouvements ;
* gérer certains statuts utilisateur ;
* bloquer ou débloquer un utilisateur ;
* gérer certains statuts de compte ;
* bloquer ou débloquer un compte ;
* suspendre temporairement les inscriptions ;
* consulter l’état des automatisations ;
* consulter l’état général de la base de données ;
* consulter certains journaux techniques.

### 5.3 Données visibles par l’administrateur technique

L’administrateur technique peut accéder à des informations nécessaires à la gestion du système, mais les données sensibles doivent être limitées ou masquées.

Par exemple, il peut voir :

* un identifiant utilisateur interne ;
* un statut utilisateur ;
* une date de création ;
* une date de dernière connexion ;
* un nombre de comptes associés ;
* un nombre de mouvements ;
* un statut de compte.

En revanche, il ne doit pas voir par défaut :

* le solde détaillé d’un utilisateur ;
* l’historique nominatif complet d’un utilisateur ;
* les transactions détaillées entre utilisateurs ;
* les informations personnelles inutiles à sa mission.

### 5.4 Limites de l’administrateur technique

L’administrateur technique ne peut pas :

* accéder librement à toutes les données sensibles ;
* consulter sans justification les soldes détaillés ;
* consulter sans justification les transactions nominatives ;
* modifier directement les soldes ;
* supprimer directement des mouvements critiques ;
* contourner les règles de journalisation.

Les actions sensibles réalisées par l’administrateur technique doivent être journalisées.

## 6. Rôle de supervision

Le rôle de supervision représente un profil disposant d’un accès plus avancé à certaines informations, dans un cadre limité et justifié.

Ce rôle peut être utilisé pour vérifier des opérations, analyser des anomalies ou contrôler certains mouvements générés automatiquement.

### 6.1 Objectif du rôle de supervision

L’objectif du rôle de supervision est de permettre un contrôle ciblé de certaines opérations sensibles, tout en conservant une traçabilité des consultations et actions effectuées.

### 6.2 Cas d’utilisation du rôle de supervision

Le rôle de supervision peut :

* consulter certaines opérations plus détaillées ;
* analyser un virement échoué ;
* consulter certaines transactions nominatives si nécessaire ;
* vérifier un mouvement généré automatiquement ;
* consulter le journal d’audit ;
* consulter les anomalies détectées ;
* contrôler les opérations liées aux comptes système ;
* valider ou refuser certaines demandes fictives, comme une demande de prêt.

### 6.3 Limites du rôle de supervision

Le rôle de supervision ne doit pas permettre un accès illimité et non tracé aux données sensibles.

Il doit respecter les principes suivants :

* accès limité aux informations nécessaires ;
* journalisation des consultations sensibles ;
* justification ou contexte d’accès lorsque cela est pertinent ;
* séparation claire avec le rôle d’administrateur technique.

## 7. Comptes système

Les comptes système sont des comptes fictifs gérés par l’application.

Ils ne correspondent pas à des utilisateurs humains. Ils servent à générer certains mouvements dans le cadre de la simulation.

### 7.1 Objectif des comptes système

L’objectif des comptes système est de rendre l’application plus vivante en permettant la génération de mouvements automatiques contrôlés.

Ils peuvent également faciliter les tests dans un environnement de démonstration.

### 7.2 Exemples de comptes système

Les comptes système envisagés sont notamment :

* **AlmostRich Treasury** : compte utilisé pour attribuer un solde initial ou verser un revenu fictif ;
* **Bonne Fortune** : compte utilisé pour envoyer occasionnellement un bonus fictif ;
* **Bénéficiaires de démonstration** : comptes utilisés pour générer ou recevoir certains mouvements fictifs ;
* **Comptes de services fictifs** : comptes représentant des dépenses simulées, comme un abonnement ou un achat.

### 7.3 Cas d’utilisation des comptes système

Les comptes système peuvent :

* verser un solde initial à un nouvel utilisateur ;
* verser un revenu fictif périodique ;
* envoyer un bonus fictif à un utilisateur ;
* générer de petits mouvements automatiques ;
* servir de bénéficiaires de démonstration ;
* alimenter l’historique de mouvements d’un compte.

### 7.4 Limites des comptes système

Les comptes système doivent rester contrôlés.

Ils ne doivent pas :

* générer un nombre excessif de mouvements ;
* rendre la base de données difficile à maintenir ;
* être confondus avec de vrais utilisateurs ;
* produire des opérations non traçables ;
* contourner les règles métier principales.

Chaque mouvement généré par un compte système doit être identifiable comme une opération simulée.

## 8. Système de planification

Le système de planification représente les tâches automatiques exécutées par l’application.

Ces tâches pourront être utilisées pour générer certains mouvements ou effectuer certaines opérations de maintenance.

### 8.1 Objectif du système de planification

L’objectif du système de planification est d’automatiser certaines opérations répétitives de manière contrôlée.

Il peut notamment servir à simuler des traitements réguliers et à maintenir l’environnement de démonstration.

### 8.2 Cas d’utilisation du système de planification

Le système de planification peut :

* déclencher le versement d’un revenu fictif périodique ;
* sélectionner un utilisateur pour un bonus fictif ;
* générer certains mouvements de démonstration ;
* vérifier le nombre d’utilisateurs actifs ;
* suspendre les inscriptions si une limite est atteinte ;
* identifier les comptes inactifs ;
* préparer un nettoyage ou une anonymisation ;
* générer un rapport de traitement ;
* journaliser l’exécution d’une tâche automatique.

### 8.3 Limites du système de planification

Le système de planification doit respecter certaines limites :

* ne pas générer trop de mouvements ;
* ne pas modifier directement les données sans passer par les services métier ;
* journaliser les opérations importantes ;
* pouvoir être activé ou désactivé selon l’environnement ;
* éviter de créer une dépendance excessive à des traitements automatiques.

## 9. Outil d’automatisation externe éventuel

Un outil d’automatisation externe pourra être envisagé plus tard pour certaines tâches complémentaires, comme l’envoi de notifications.

Cet outil ne constitue pas une dépendance obligatoire du fonctionnement principal de l’application.

### 9.1 Objectif de l’outil externe

L’objectif éventuel d’un outil externe est de compléter l’application par des workflows périphériques.

Par exemple, il pourrait être utilisé pour envoyer une notification lorsqu’une limite d’utilisateurs est atteinte.

### 9.2 Cas d’utilisation éventuels

Un outil externe pourrait permettre :

* l’envoi d’une notification par e-mail ;
* l’envoi d’une notification via webhook ;
* la notification d’une limite d’utilisateurs atteinte ;
* la notification d’un nettoyage effectué ;
* la notification d’une anomalie détectée.

### 9.3 Limites de l’outil externe

L’outil externe ne doit pas être nécessaire au fonctionnement principal de l’application.

Les opérations métier importantes doivent rester gérées par le back-end de l’application afin de conserver une logique centralisée et maîtrisée.

## 10. Résumé des principaux cas d’utilisation

| Acteur                   | Cas d’utilisation principaux                                                                              |
| ------------------------ | --------------------------------------------------------------------------------------------------------- |
| Visiteur                 | Consulter l’accueil, créer un compte, se connecter                                                        |
| Utilisateur connecté     | Consulter ses comptes, gérer ses bénéficiaires, effectuer des virements, consulter ses mouvements         |
| Administrateur technique | Gérer les statuts, suivre les statistiques, suspendre les inscriptions, consulter les journaux techniques |
| Rôle de supervision      | Contrôler certaines opérations, consulter l’audit, analyser les anomalies                                 |
| Comptes système          | Générer des mouvements fictifs, verser un solde initial, verser un revenu fictif                          |
| Système de planification | Déclencher des tâches automatiques, limiter les volumes, préparer la maintenance                          |
| Outil externe éventuel   | Envoyer des notifications ou déclencher des workflows périphériques                                       |

## 11. Cas d’utilisation prioritaires

Les cas d’utilisation prioritaires pour une première version sont :

* créer un compte utilisateur ;
* se connecter ;
* consulter ses comptes fictifs ;
* consulter son solde ;
* consulter son historique ;
* ajouter un bénéficiaire ;
* effectuer un virement interne ;
* refuser un virement invalide ;
* générer les mouvements liés à un virement ;
* limiter l’accès aux données selon le rôle.

Ces cas d’utilisation constituent le cœur fonctionnel de l’application.

## 12. Cas d’utilisation secondaires

Les cas d’utilisation secondaires pourront être développés après la mise en place du socle principal.

Ils comprennent notamment :

* simuler une carte de débit ;
* simuler une carte de crédit ;
* simuler une demande de prêt ;
* souscrire à un produit fictif ;
* générer des mouvements automatiques ;
* verser un revenu fictif périodique ;
* envoyer un bonus fictif ;
* suspendre automatiquement les inscriptions ;
* nettoyer ou anonymiser des comptes inactifs ;
* envoyer des notifications via un outil externe.

## 13. Conclusion

L’identification des acteurs et des cas d’utilisation permet de clarifier les interactions prévues dans AlmostRich.

Le projet ne se limite pas à un simple utilisateur effectuant des virements. Il prévoit également des rôles techniques, un rôle de supervision, des comptes système, des tâches planifiées et éventuellement des workflows externes.

Cette distinction permet de mieux structurer les prochaines étapes d’analyse, notamment les besoins fonctionnels, les règles métier, les autorisations et le modèle de données.
