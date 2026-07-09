# 04 – Besoins fonctionnels

## 1. Objectif du document

Ce document a pour objectif de décrire les besoins fonctionnels du projet **AlmostRich** sous forme de user stories.

Les user stories permettent d’exprimer les besoins du point de vue d’un acteur ou d’une partie prenante. Elles servent à identifier ce que l’application doit permettre de faire, pour qui, et dans quel but.

Chaque user story suit la structure suivante :

En tant que `<acteur>`,
je veux `<fonctionnalité>`,
afin de `<bénéfice>`.

Ce document ne détaille pas les règles métier, les contraintes techniques, les exigences de sécurité ou les critères d’acceptation. Ces éléments seront précisés dans d’autres documents d’analyse.

## 2. Remarque sur le contexte du projet

AlmostRich est une application de simulation bancaire. Les fonctionnalités décrites dans ce document sont donc analysées comme celles d’une application bancaire en ligne, tout en conservant le cadre défini dans les documents précédents.

Le caractère fictif de l’application sera rappelé dans les éléments de présentation générale, d’accueil ou de disclaimer, mais les user stories ci-dessous sont formulées comme si elles répondaient à un besoin fonctionnel exprimé pour une application bancaire.

## 3. Acteurs utilisés dans les user stories

Les acteurs principaux utilisés dans ce document sont :

* visiteur ;
* utilisateur ;
* utilisateur connecté ;
* administrateur technique ;
* superviseur ;
* responsable de l’application ;
* responsable opérationnel ;
* responsable de la confidentialité ;
* développeur.

## 4. Accès public et découverte de l’application

### US-001 – Consulter la page d’accueil

En tant que visiteur,
je veux consulter la page d’accueil,
afin de comprendre le service proposé par l’application.

### US-002 – Accéder à la création de compte

En tant que visiteur,
je veux accéder à un formulaire de création de compte,
afin de créer mon espace personnel.

### US-003 – Accéder à la connexion

En tant que visiteur,
je veux accéder à une page de connexion,
afin d’ouvrir mon espace personnel si je possède déjà un compte.

### US-004 – Consulter les informations générales du service

En tant que visiteur,
je veux consulter les informations générales du service,
afin de comprendre les principales fonctionnalités disponibles.

## 5. Gestion du compte utilisateur

### US-005 – Créer un compte utilisateur

En tant que visiteur,
je veux créer un compte utilisateur,
afin d’accéder aux fonctionnalités de l’application.

### US-006 – Consulter mon profil

En tant qu’utilisateur connecté,
je veux consulter les informations de mon profil,
afin de vérifier les données associées à mon compte.

### US-007 – Modifier certaines informations de mon profil

En tant qu’utilisateur connecté,
je veux modifier certaines informations de mon profil,
afin de garder mes données à jour.

### US-008 – Demander la désactivation de mon compte

En tant qu’utilisateur connecté,
je veux demander la désactivation de mon compte,
afin de ne plus utiliser le service.

### US-009 – Suivre l’état de mon compte utilisateur

En tant qu’utilisateur connecté,
je veux connaître l’état de mon compte utilisateur,
afin de savoir si je peux utiliser normalement les fonctionnalités de l’application.

## 6. Authentification

### US-010 – Me connecter à mon espace personnel

En tant qu’utilisateur,
je veux me connecter à mon espace personnel,
afin d’accéder à mes comptes et opérations.

### US-011 – Me déconnecter

En tant qu’utilisateur connecté,
je veux me déconnecter,
afin de fermer ma session.

### US-012 – Accéder uniquement à mon espace personnel

En tant qu’utilisateur connecté,
je veux accéder uniquement aux informations liées à mon espace personnel,
afin que mes données restent séparées de celles des autres utilisateurs.

## 7. Rôles et autorisations

### US-013 – Définir des rôles applicatifs

En tant que responsable de l’application,
je veux que les utilisateurs disposent de rôles applicatifs,
afin de limiter l’accès aux fonctionnalités selon leurs responsabilités.

### US-014 – Gérer les droits d’accès

En tant qu’administrateur technique,
je veux gérer les droits d’accès des utilisateurs autorisés,
afin de contrôler les fonctionnalités disponibles pour chaque rôle.

### US-015 – Séparer les accès utilisateur, administration et supervision

En tant que responsable de l’application,
je veux séparer les accès utilisateur, administration et supervision,
afin d’éviter qu’un utilisateur accède à des fonctionnalités qui ne lui sont pas destinées.

## 8. Comptes bancaires

### US-016 – Disposer d’un compte bancaire

En tant qu’utilisateur,
je veux disposer d’un compte bancaire,
afin de pouvoir consulter un solde et effectuer des opérations.

### US-017 – Consulter mes comptes

En tant qu’utilisateur connecté,
je veux consulter mes comptes bancaires,
afin de visualiser les comptes disponibles dans mon espace personnel.

### US-018 – Consulter le détail d’un compte

En tant qu’utilisateur connecté,
je veux consulter le détail d’un compte,
afin de connaître ses informations principales.

### US-019 – Consulter le solde d’un compte

En tant qu’utilisateur connecté,
je veux consulter le solde d’un compte,
afin de connaître le montant disponible.

### US-020 – Connaître l’état d’un compte

En tant qu’utilisateur connecté,
je veux connaître l’état d’un compte,
afin de savoir si je peux l’utiliser pour réaliser des opérations.

### US-021 – Gérer l’état d’un compte

En tant qu’administrateur technique,
je veux pouvoir modifier l’état d’un compte,
afin de bloquer, réactiver ou clôturer un compte lorsque cela est nécessaire.

## 9. Identifiants de compte

### US-022 – Consulter l’identifiant d’un compte

En tant qu’utilisateur connecté,
je veux consulter l’identifiant de mon compte,
afin de pouvoir le communiquer à une personne qui souhaite m’envoyer un virement.

### US-023 – Copier l’identifiant d’un compte

En tant qu’utilisateur connecté,
je veux copier facilement l’identifiant de mon compte,
afin de le partager sans erreur.

### US-024 – Utiliser un identifiant de compte pour un virement

En tant qu’utilisateur connecté,
je veux pouvoir utiliser l’identifiant d’un compte destinataire,
afin de réaliser un virement vers ce compte.

## 10. Bénéficiaires

### US-025 – Ajouter un bénéficiaire

En tant qu’utilisateur connecté,
je veux ajouter un bénéficiaire à partir de son identifiant de compte,
afin de pouvoir effectuer des virements vers ce destinataire.

### US-026 – Vérifier le bénéficiaire avant l’enregistrement

En tant qu’utilisateur connecté,
je veux vérifier les informations essentielles d’un bénéficiaire avant de l’enregistrer,
afin de limiter le risque d’erreur de destinataire.

### US-027 – Consulter mes bénéficiaires enregistrés

En tant qu’utilisateur connecté,
je veux consulter mes bénéficiaires enregistrés,
afin de choisir rapidement un destinataire pour un virement.

### US-028 – Modifier le nom d’affichage d’un bénéficiaire

En tant qu’utilisateur connecté,
je veux modifier le nom d’affichage d’un bénéficiaire,
afin d’organiser ma liste selon mes préférences.

### US-029 – Supprimer un bénéficiaire

En tant qu’utilisateur connecté,
je veux supprimer un bénéficiaire,
afin de garder ma liste de bénéficiaires à jour.

### US-030 – Proposer des bénéficiaires de démonstration

En tant que responsable de l’application,
je veux proposer des bénéficiaires de démonstration,
afin de permettre aux nouveaux utilisateurs de tester les virements plus facilement.

## 11. Virements

### US-031 – Créer un virement

En tant qu’utilisateur connecté,
je veux créer un virement,
afin de transférer un montant vers un autre compte.

### US-032 – Choisir le compte à débiter

En tant qu’utilisateur connecté,
je veux choisir le compte à débiter,
afin de décider depuis quel compte le virement sera effectué.

### US-033 – Choisir un bénéficiaire enregistré

En tant qu’utilisateur connecté,
je veux choisir un bénéficiaire enregistré,
afin de réaliser un virement plus rapidement.

### US-034 – Saisir manuellement un compte destinataire

En tant qu’utilisateur connecté,
je veux saisir manuellement un compte destinataire,
afin de réaliser un virement vers un bénéficiaire qui n’est pas encore enregistré.

### US-035 – Saisir le montant d’un virement

En tant qu’utilisateur connecté,
je veux saisir le montant d’un virement,
afin de définir la somme à transférer.

### US-036 – Ajouter une communication au virement

En tant qu’utilisateur connecté,
je veux ajouter une communication au virement,
afin d’indiquer le motif de l’opération.

### US-037 – Confirmer un virement avant exécution

En tant qu’utilisateur connecté,
je veux vérifier et confirmer les informations du virement avant son exécution,
afin d’éviter une erreur d’opération.

### US-038 – Suivre le statut d’un virement

En tant qu’utilisateur connecté,
je veux suivre le statut d’un virement,
afin de savoir si l’opération est en attente, exécutée, refusée, annulée ou échouée.

### US-039 – Être informé du refus d’un virement

En tant qu’utilisateur connecté,
je veux être informé lorsqu’un virement est refusé,
afin de comprendre pourquoi l’opération n’a pas été réalisée.

## 12. Mouvements et historique

### US-040 – Consulter l’historique de mes mouvements

En tant qu’utilisateur connecté,
je veux consulter l’historique des mouvements de mes comptes,
afin de suivre mes opérations.

### US-041 – Consulter le détail d’un mouvement

En tant qu’utilisateur connecté,
je veux consulter le détail d’un mouvement,
afin de comprendre l’origine et le contenu de l’opération.

### US-042 – Filtrer mes mouvements

En tant qu’utilisateur connecté,
je veux filtrer mes mouvements,
afin de retrouver plus facilement une opération.

### US-043 – Distinguer l’origine d’un mouvement

En tant qu’utilisateur connecté,
je veux distinguer l’origine d’un mouvement,
afin de savoir s’il provient d’un virement, d’une carte, d’un produit ou d’une opération automatique.

## 13. Cartes bancaires

### US-044 – Demander une carte bancaire

En tant qu’utilisateur connecté,
je veux demander une carte bancaire,
afin de pouvoir réaliser des opérations liées à cette carte.

### US-045 – Consulter mes cartes

En tant qu’utilisateur connecté,
je veux consulter mes cartes,
afin de connaître leur état et leurs principales informations.

### US-046 – Bloquer une carte

En tant qu’utilisateur connecté,
je veux bloquer une carte,
afin d’empêcher son utilisation.

### US-047 – Simuler un paiement par carte

En tant qu’utilisateur connecté,
je veux effectuer un paiement par carte,
afin de générer un mouvement sur mon compte.

### US-048 – Simuler un retrait

En tant qu’utilisateur connecté,
je veux effectuer un retrait par carte,
afin de générer un mouvement correspondant sur mon compte.

### US-049 – Suivre mes plafonds de carte

En tant qu’utilisateur connecté,
je veux consulter les plafonds de mes cartes,
afin de connaître les limites d’utilisation.

### US-050 – Gérer les cartes des utilisateurs

En tant qu’administrateur technique,
je veux gérer l’état des cartes des utilisateurs,
afin d’intervenir en cas de blocage, suspension ou anomalie.

## 14. Produits financiers

### US-051 – Consulter les produits disponibles

En tant qu’utilisateur connecté,
je veux consulter les produits disponibles,
afin de connaître les services proposés par l’application.

### US-052 – Souscrire à un produit

En tant qu’utilisateur connecté,
je veux souscrire à un produit,
afin d’ajouter un service à mon espace personnel.

### US-053 – Consulter mes produits souscrits

En tant qu’utilisateur connecté,
je veux consulter les produits auxquels j’ai souscrit,
afin de suivre leur état.

### US-054 – Résilier un produit

En tant qu’utilisateur connecté,
je veux résilier un produit,
afin de mettre fin à son utilisation.

### US-055 – Gérer le catalogue de produits

En tant qu’administrateur technique,
je veux gérer le catalogue de produits,
afin de contrôler les services disponibles dans l’application.

## 15. Demandes de prêt

### US-056 – Créer une demande de prêt

En tant qu’utilisateur connecté,
je veux créer une demande de prêt,
afin de solliciter un financement.

### US-057 – Renseigner les informations de ma demande

En tant qu’utilisateur connecté,
je veux renseigner les informations nécessaires à ma demande de prêt,
afin de permettre son analyse.

### US-058 – Suivre mes demandes de prêt

En tant qu’utilisateur connecté,
je veux suivre mes demandes de prêt,
afin de connaître leur évolution et leur statut.

### US-059 – Analyser une demande de prêt

En tant que superviseur,
je veux analyser une demande de prêt,
afin de décider si elle peut être acceptée ou refusée.

### US-060 – Valider ou refuser une demande de prêt

En tant que superviseur,
je veux valider ou refuser une demande de prêt,
afin de finaliser le traitement de la demande.

## 16. Confidentialité et protection des données

### US-061 – Limiter les données visibles par l’administration

En tant que responsable de la confidentialité,
je veux limiter les données visibles par les profils d’administration,
afin de réduire l’exposition des informations sensibles.

### US-062 – Masquer certaines informations sensibles

En tant que responsable de la confidentialité,
je veux que certaines informations sensibles soient masquées dans les vues non indispensables,
afin de limiter les consultations inutiles.

### US-063 – Journaliser les consultations sensibles

En tant que responsable de la confidentialité,
je veux que les consultations sensibles soient journalisées,
afin de conserver une trace des accès importants.

### US-064 – Prévoir une suppression logique ou une anonymisation

En tant que responsable de la confidentialité,
je veux prévoir une suppression logique ou une anonymisation de certains comptes,
afin de limiter les données conservées tout en préservant la cohérence de l’historique.

### US-065 – Éviter l’exposition d’un annuaire global

En tant que responsable de la confidentialité,
je veux éviter l’exposition d’un annuaire global des utilisateurs,
afin de limiter la diffusion d’informations personnelles.

## 17. Administration technique

### US-066 – Consulter des statistiques générales

En tant qu’administrateur technique,
je veux consulter des statistiques générales,
afin de suivre l’état global de l’application.

### US-067 – Gérer les statuts des utilisateurs

En tant qu’administrateur technique,
je veux gérer les statuts des utilisateurs,
afin de contrôler l’accès au service.

### US-068 – Gérer les statuts des comptes

En tant qu’administrateur technique,
je veux gérer les statuts des comptes,
afin de contrôler les opérations possibles.

### US-069 – Suspendre les inscriptions

En tant qu’administrateur technique,
je veux suspendre temporairement les inscriptions,
afin de contrôler le nombre d’utilisateurs actifs.

### US-070 – Consulter l’état des automatisations

En tant qu’administrateur technique,
je veux consulter l’état des automatisations,
afin de vérifier leur bon fonctionnement.

### US-071 – Déclencher une action de maintenance

En tant qu’administrateur technique,
je veux déclencher certaines actions de maintenance,
afin de gérer l’environnement applicatif.

## 18. Supervision

### US-072 – Consulter le journal d’audit

En tant que superviseur,
je veux consulter le journal d’audit,
afin de contrôler les actions sensibles.

### US-073 – Analyser une opération sensible

En tant que superviseur,
je veux analyser une opération sensible ou échouée,
afin d’en comprendre la cause.

### US-074 – Contrôler les mouvements générés automatiquement

En tant que superviseur,
je veux contrôler les mouvements générés automatiquement,
afin de vérifier leur cohérence.

### US-075 – Consulter certaines données détaillées avec traçabilité

En tant que superviseur,
je veux consulter certaines données détaillées avec traçabilité,
afin de vérifier une opération lorsque cela est nécessaire.

## 19. Simulation d’activité

### US-076 – Recevoir un solde de départ

En tant que nouvel utilisateur,
je veux recevoir un solde de départ lors de la création de mon compte,
afin de pouvoir utiliser immédiatement l’application.

### US-077 – Recevoir un revenu périodique

En tant qu’utilisateur,
je veux recevoir un revenu périodique,
afin de disposer régulièrement de nouveaux mouvements entrants.

### US-078 – Recevoir occasionnellement un bonus

En tant qu’utilisateur,
je veux recevoir occasionnellement un bonus,
afin de voir apparaître des mouvements positifs imprévus dans mon historique.

### US-079 – Disposer de mouvements d’activité

En tant qu’utilisateur,
je veux disposer de mouvements d’activité réguliers,
afin que mon historique soit plus représentatif d’un usage réel.

### US-080 – Configurer les automatisations

En tant que responsable opérationnel,
je veux configurer les automatisations,
afin de contrôler leur fréquence, leurs montants et leurs limites.

### US-081 – Limiter les automatisations

En tant que responsable opérationnel,
je veux limiter les automatisations,
afin d’éviter une croissance excessive des données.

## 20. Déploiement et maintenance

### US-082 – Limiter le nombre d’utilisateurs inscrits

En tant que responsable de l’application,
je veux limiter le nombre d’utilisateurs inscrits,
afin de maîtriser les coûts, les ressources et le volume de données.

### US-083 – Bloquer les inscriptions lorsque la limite est atteinte

En tant que responsable de l’application,
je veux bloquer les inscriptions lorsque la limite est atteinte,
afin de préserver la stabilité de l’environnement.

### US-084 – Être prévenu lorsqu’une limite importante est atteinte

En tant que responsable de l’application,
je veux être prévenu lorsqu’une limite importante est atteinte,
afin de pouvoir intervenir si nécessaire.

### US-085 – Identifier les comptes inactifs

En tant que responsable opérationnel,
je veux identifier les comptes inactifs,
afin de préparer leur nettoyage ou leur anonymisation.

### US-086 – Nettoyer ou anonymiser les comptes inactifs

En tant que responsable opérationnel,
je veux nettoyer ou anonymiser les comptes inactifs,
afin de limiter les données conservées inutilement.

### US-087 – Séparer les environnements

En tant que développeur,
je veux séparer les environnements local, test et démonstration,
afin d’adapter la configuration selon le contexte d’exécution.

## 21. User stories prioritaires

Les user stories prioritaires pour une première version sont :

* US-005 – Créer un compte utilisateur ;
* US-010 – Me connecter à mon espace personnel ;
* US-016 – Disposer d’un compte bancaire ;
* US-017 – Consulter mes comptes ;
* US-019 – Consulter le solde d’un compte ;
* US-022 – Consulter l’identifiant d’un compte ;
* US-025 – Ajouter un bénéficiaire ;
* US-031 – Créer un virement ;
* US-037 – Confirmer un virement avant exécution ;
* US-038 – Suivre le statut d’un virement ;
* US-040 – Consulter l’historique de mes mouvements ;
* US-061 – Limiter les données visibles par l’administration ;
* US-076 – Recevoir un solde de départ.

Ces user stories constituent le socle minimal de l’application.

## 22. Fonctionnalités déduites des user stories

Les user stories permettent d’identifier les fonctionnalités principales suivantes :

### Accès public

* page d’accueil ;
* informations générales ;
* accès à l’inscription ;
* accès à la connexion.

### Gestion utilisateur

* création de compte utilisateur ;
* profil utilisateur ;
* modification d’informations ;
* demande de désactivation ;
* statut du compte utilisateur.

### Authentification et autorisations

* connexion ;
* déconnexion ;
* séparation des espaces ;
* rôles applicatifs ;
* gestion des droits d’accès.

### Comptes bancaires

* création de compte ;
* consultation des comptes ;
* détail d’un compte ;
* consultation du solde ;
* état du compte ;
* blocage ;
* clôture ou désactivation.

### Identifiants de compte

* affichage d’un identifiant de compte ;
* copie de l’identifiant ;
* utilisation d’un identifiant pour un virement.

### Bénéficiaires

* ajout de bénéficiaire ;
* vérification du bénéficiaire ;
* liste de bénéficiaires ;
* alias de bénéficiaire ;
* suppression de bénéficiaire ;
* bénéficiaires de démonstration.

### Virements

* création de virement ;
* choix du compte source ;
* choix du bénéficiaire ;
* saisie d’un compte destinataire ;
* saisie du montant ;
* communication ;
* confirmation ;
* statut ;
* message en cas de refus.

### Mouvements

* historique ;
* détail ;
* filtres ;
* origine du mouvement.

### Cartes bancaires

* demande de carte ;
* consultation des cartes ;
* blocage ;
* paiement par carte ;
* retrait ;
* plafonds ;
* gestion administrative des cartes.

### Produits financiers

* catalogue de produits ;
* souscription ;
* consultation des produits souscrits ;
* résiliation ;
* gestion du catalogue.

### Demandes de prêt

* création de demande ;
* saisie des informations ;
* suivi ;
* analyse ;
* validation ou refus.

### Confidentialité

* limitation des données visibles ;
* masquage d’informations ;
* journalisation des consultations sensibles ;
* suppression logique ou anonymisation ;
* absence d’annuaire global.

### Administration

* statistiques générales ;
* gestion des statuts utilisateurs ;
* gestion des statuts comptes ;
* suspension des inscriptions ;
* suivi des automatisations ;
* actions de maintenance.

### Supervision

* journal d’audit ;
* analyse des opérations sensibles ;
* contrôle des mouvements automatiques ;
* consultation détaillée avec traçabilité.

### Simulation d’activité

* solde de départ ;
* revenu périodique ;
* bonus occasionnel ;
* mouvements d’activité ;
* configuration des automatisations ;
* limitation des automatisations.

### Déploiement et maintenance

* limite d’utilisateurs inscrits ;
* blocage des inscriptions ;
* notification de limite atteinte ;
* identification des comptes inactifs ;
* nettoyage ou anonymisation ;
* séparation des environnements.
