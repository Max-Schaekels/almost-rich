# 02 – Objectifs et périmètre

## 1. Objectif du document

Ce document a pour objectif de définir les objectifs du projet **AlmostRich** ainsi que son périmètre fonctionnel et technique.

Il permet de préciser ce que l’application doit couvrir, ce qui est volontairement exclu, les limites liées au caractère fictif du projet et les grandes étapes prévues pour son développement.

Cette étape permet de cadrer le projet afin d’éviter une extension trop large et de conserver une progression cohérente.

## 2. Objectif général du projet

L’objectif général du projet **AlmostRich** est de concevoir et développer une application web de simulation bancaire.

L’application doit permettre à des utilisateurs de manipuler des comptes fictifs, de consulter des soldes, de visualiser des mouvements, d’enregistrer des bénéficiaires, d’effectuer des virements internes simulés et d’interagir avec certains services bancaires fictifs.

Le projet vise à reproduire certaines logiques présentes dans une application bancaire réelle, sans manipuler d’argent réel et sans connexion à un établissement bancaire existant.

## 3. Objectifs fonctionnels principaux

Les objectifs fonctionnels représentent les principales actions que l’application devra permettre aux utilisateurs d’effectuer.

Le projet vise notamment à permettre :

* la création d’un compte utilisateur ;
* la connexion d’un utilisateur à son espace personnel ;
* l’attribution d’un solde fictif initial ;
* la consultation d’un ou plusieurs comptes fictifs ;
* la consultation du solde d’un compte ;
* la consultation de l’historique des mouvements ;
* le partage volontaire de son identifiant de compte AlmostRich ;
* l’enregistrement de bénéficiaires sauvegardés ;
* la réalisation de virements internes simulés ;
* la vérification du solde disponible avant un virement ;
* la création automatique de mouvements liés à une opération ;
* la gestion de statuts pour les comptes et les transactions ;
* la simulation de cartes de débit et de crédit ;
* la simulation de paiements ou retraits par carte ;
* la simulation de produits financiers simples ;
* la création de demandes de prêt fictives ;
* la distinction entre plusieurs rôles applicatifs ;
* la limitation de l’accès aux informations sensibles selon le rôle ;
* la journalisation de certaines actions sensibles ;
* la génération contrôlée de mouvements automatiques.

## 4. Objectifs liés aux comptes fictifs

L’application devra permettre à un utilisateur de disposer d’un ou plusieurs comptes fictifs.

Chaque compte devra posséder un identifiant interne inspiré du format IBAN, appelé **identifiant de compte AlmostRich** ou **IBAN simulé AlmostRich**.

Cet identifiant servira uniquement dans le cadre de l’application. Il ne correspondra à aucun IBAN réel et ne pourra pas être utilisé pour effectuer des opérations bancaires réelles.

Les objectifs liés aux comptes sont les suivants :

* créer un compte fictif ;
* associer un compte à un utilisateur ;
* générer un identifiant de compte AlmostRich ;
* attribuer un solde fictif initial ;
* consulter le solde disponible ;
* consulter l’historique des mouvements ;
* gérer le statut du compte ;
* bloquer ou désactiver un compte ;
* empêcher certaines opérations sur un compte bloqué ou clôturé.

## 5. Objectifs liés aux bénéficiaires

L’application devra permettre aux utilisateurs de gérer des bénéficiaires sauvegardés.

Un bénéficiaire représente un compte destinataire vers lequel l’utilisateur peut effectuer des virements internes simulés.

Les objectifs liés aux bénéficiaires sont les suivants :

* ajouter un bénéficiaire à partir d’un identifiant de compte AlmostRich ;
* vérifier l’existence du compte destinataire ;
* afficher une confirmation limitée du bénéficiaire trouvé ;
* enregistrer le bénéficiaire dans une liste personnelle ;
* utiliser un bénéficiaire sauvegardé lors d’un virement ;
* supprimer ou désactiver un bénéficiaire ;
* permettre à un utilisateur de partager volontairement son propre identifiant de compte ;
* éviter l’exposition d’un annuaire global des utilisateurs inscrits.

Pour faciliter les tests, des bénéficiaires de démonstration pourront être préconfigurés. Ces bénéficiaires devront être clairement fictifs.

## 6. Objectifs liés aux virements internes

Les virements internes constituent l’un des éléments centraux du projet.

L’application devra permettre à un utilisateur d’effectuer un virement simulé depuis l’un de ses comptes vers un autre compte existant dans l’application.

Le système devra notamment :

* vérifier l’existence du compte source ;
* vérifier l’existence du compte destinataire ;
* vérifier que le compte source appartient à l’utilisateur connecté ;
* vérifier que le compte source est actif ;
* vérifier que le compte destinataire est actif ;
* vérifier que le solde disponible est suffisant ;
* vérifier les éventuels plafonds de virement ;
* refuser l’opération si une règle métier n’est pas respectée ;
* débiter le compte source ;
* créditer le compte destinataire ;
* enregistrer les mouvements correspondants ;
* attribuer un statut à l’opération ;
* garantir que l’opération est traitée de manière atomique.

Une opération atomique signifie que le virement doit être entièrement exécuté ou entièrement annulé en cas d’erreur.

## 7. Objectifs liés aux cartes fictives

L’application pourra intégrer une gestion simplifiée de cartes bancaires fictives.

Ces cartes ne correspondront à aucune carte réelle. Elles serviront uniquement à générer des mouvements et à simuler certaines opérations courantes.

Les objectifs liés aux cartes sont les suivants :

* créer une carte fictive liée à un compte ;
* distinguer une carte de débit et une carte de crédit ;
* activer ou bloquer une carte ;
* définir un plafond de paiement ;
* définir un plafond de retrait ;
* simuler un paiement par carte ;
* simuler un retrait ;
* refuser une opération si la carte est bloquée ;
* refuser une opération si le plafond est dépassé ;
* générer les mouvements correspondants.

La carte de crédit pourra être simulée de manière simplifiée, avec une limite de crédit, un montant utilisé et un montant disponible.

## 8. Objectifs liés aux produits financiers simulés

L’application pourra proposer certains produits financiers fictifs de manière rudimentaire.

Ces produits ne correspondront à aucun contrat réel. Ils serviront uniquement à enrichir la simulation et à générer de nouveaux cas d’utilisation.

Les produits envisagés sont notamment :

* compte épargne fictif ;
* pack bancaire fictif ;
* assurance fictive ;
* demande de prêt fictive.

Les objectifs liés à ces produits sont les suivants :

* permettre la souscription à un produit fictif ;
* afficher les produits disponibles ;
* gérer le statut d’un produit souscrit ;
* générer certains mouvements associés à un produit ;
* permettre une demande de prêt fictive ;
* attribuer un statut à une demande de prêt ;
* simuler l’acceptation ou le refus d’une demande ;
* créditer le compte en cas d’acceptation d’un prêt fictif.

Ces fonctionnalités devront rester simples afin de conserver un périmètre maîtrisable.

## 9. Objectifs liés à la simulation d’activité

AlmostRich devra pouvoir générer certains mouvements automatiquement afin de rendre l’application plus vivante.

Cette automatisation devra rester contrôlée afin d’éviter une croissance excessive de la base de données.

Les objectifs liés à la simulation d’activité sont les suivants :

* attribuer automatiquement un solde fictif initial à chaque nouvel utilisateur ;
* verser périodiquement un revenu fictif aux utilisateurs actifs ;
* générer occasionnellement un bonus fictif pour certains utilisateurs ;
* générer certains petits mouvements de démonstration ;
* créer des mouvements depuis des comptes système clairement identifiés ;
* limiter le nombre de mouvements automatiques par utilisateur ;
* permettre la désactivation de certaines automatisations selon l’environnement ;
* journaliser les opérations automatiques importantes.

Les automatisations principales seront prévues côté back-end à l’aide de tâches planifiées.

Une intégration avec un outil externe pourra être envisagée ultérieurement pour des notifications ou des scénarios complémentaires, sans être nécessaire au fonctionnement principal de l’application.

## 10. Objectifs liés à la confidentialité

Le projet prévoit une limitation de l’accès aux données sensibles.

L’application devra notamment prévoir :

* l’accès d’un utilisateur uniquement à ses propres comptes ;
* l’accès d’un utilisateur uniquement à ses propres bénéficiaires ;
* le masquage de certaines données dans les vues administratives ;
* la limitation de l’accès aux soldes détaillés ;
* la limitation de l’accès aux transactions nominatives ;
* l’absence d’annuaire global des utilisateurs ;
* la journalisation des accès à certaines données sensibles ;
* l’utilisation de données fictives pour les tests et démonstrations.

L’objectif est d’éviter qu’un rôle technique dispose automatiquement d’un accès complet à toutes les informations personnelles ou financières simulées.

## 11. Objectifs liés à l’administration et à la supervision

L’application devra prévoir des fonctionnalités d’administration et de supervision limitées.

Ces fonctionnalités devront permettre de gérer le bon fonctionnement du système sans exposer inutilement les données sensibles.

Les objectifs sont les suivants :

* consulter des statistiques générales ;
* gérer certains statuts utilisateur ;
* gérer certains statuts de compte ;
* bloquer ou débloquer un compte ;
* consulter des transactions sous forme limitée ou masquée ;
* consulter le journal d’audit ;
* suivre les mouvements générés automatiquement ;
* suivre le volume de données générées ;
* suspendre les inscriptions si une limite est atteinte ;
* préparer un nettoyage ou une anonymisation de comptes inactifs.

## 12. Objectifs liés au déploiement éventuel

L’application pourra être conçue afin de permettre un déploiement ultérieur dans un environnement de démonstration public.

Cette possibilité doit être prise en compte dès la conception.

Les objectifs liés au déploiement sont les suivants :

* séparer les environnements local, test et démo ;
* utiliser des variables d’environnement ;
* éviter de stocker des secrets dans le dépôt Git ;
* prévoir des données de démonstration fictives ;
* limiter le nombre d’utilisateurs actifs ;
* suspendre les inscriptions lorsque la limite est atteinte ;
* prévoir un nettoyage ou une anonymisation des comptes inactifs ;
* limiter le nombre de mouvements automatiques ;
* prévoir une configuration permettant d’activer ou désactiver certaines fonctionnalités ;
* afficher clairement que l’application est une simulation.

L’objectif est de pouvoir rendre l’application accessible tout en gardant un contrôle sur les coûts, la sécurité, le volume de données et la maintenance.

## 13. Objectifs techniques

Le projet poursuit plusieurs objectifs techniques.

L’application devra permettre de mettre en place :

* une architecture séparant clairement le front-end, le back-end et la base de données ;
* une API REST développée avec Java et Spring Boot ;
* une interface web développée avec React et TypeScript ;
* une base de données relationnelle PostgreSQL ;
* une communication entre le front-end et le back-end via des endpoints REST ;
* une gestion des erreurs claire et centralisée ;
* une validation des données reçues par l’API ;
* une gestion transactionnelle des opérations sensibles ;
* une authentification basée sur un mécanisme sécurisé ;
* une gestion des rôles et autorisations ;
* une documentation technique et fonctionnelle progressive ;
* une organisation du projet dans un dépôt Git unique ;
* des tests sur les règles métier importantes ;
* des tâches planifiées pour certaines automatisations.

## 14. Périmètre fonctionnel inclus

Le périmètre fonctionnel inclus correspond aux fonctionnalités que le projet prévoit de couvrir.

### 14.1 Gestion des utilisateurs

L’application devra permettre :

* l’inscription d’un utilisateur ;
* la connexion d’un utilisateur ;
* la déconnexion ;
* la consultation de certaines informations du profil utilisateur ;
* la distinction entre les rôles applicatifs ;
* la désactivation éventuelle d’un utilisateur.

### 14.2 Gestion des comptes fictifs

L’application devra permettre :

* la création de comptes bancaires fictifs ;
* l’association d’un ou plusieurs comptes à un utilisateur ;
* l’attribution d’un solde fictif initial ;
* la consultation des comptes d’un utilisateur ;
* la consultation du solde d’un compte ;
* la gestion du statut d’un compte ;
* le blocage ou la désactivation d’un compte.

Les comptes créés dans l’application ne correspondent à aucun compte bancaire réel.

### 14.3 Gestion des bénéficiaires

L’application devra permettre :

* l’ajout d’un bénéficiaire à partir d’un identifiant de compte AlmostRich ;
* la vérification de l’existence du compte destinataire ;
* l’enregistrement du bénéficiaire dans une liste personnelle ;
* l’utilisation d’un bénéficiaire sauvegardé pour un virement ;
* la suppression ou désactivation d’un bénéficiaire ;
* l’accès à des bénéficiaires de démonstration clairement fictifs.

### 14.4 Gestion des mouvements

L’application devra permettre :

* l’enregistrement de mouvements liés aux comptes ;
* l’affichage de l’historique des mouvements ;
* la distinction entre les mouvements entrants et sortants ;
* l’affichage d’un libellé pour chaque mouvement ;
* l’affichage d’une date d’opération ;
* l’association d’un mouvement à une opération bancaire simulée.

### 14.5 Gestion des virements internes

L’application devra permettre à un utilisateur d’effectuer un virement simulé entre deux comptes internes à l’application.

Le système devra vérifier les règles métier nécessaires et garantir la cohérence de l’opération en base de données.

### 14.6 Gestion des cartes fictives

L’application pourra permettre :

* la création d’une carte fictive ;
* l’association d’une carte à un compte ;
* la simulation d’un paiement ;
* la simulation d’un retrait ;
* la gestion de plafonds ;
* le blocage ou la désactivation d’une carte.

### 14.7 Gestion des produits fictifs

L’application pourra permettre :

* la consultation de produits fictifs ;
* la souscription à certains produits ;
* la simulation d’une demande de prêt ;
* la simulation d’un compte épargne ;
* la génération de mouvements liés à certains produits.

### 14.8 Gestion des rôles

L’application devra prévoir plusieurs rôles applicatifs.

Les rôles envisagés sont :

* utilisateur ;
* administrateur technique ;
* rôle de supervision.

Chaque rôle devra disposer d’autorisations différentes.

### 14.9 Simulation d’activité

L’application devra pouvoir générer certains mouvements automatiques contrôlés.

Ces mouvements pourront provenir de comptes système fictifs.

### 14.10 Journalisation

L’application devra prévoir une journalisation de certaines actions importantes.

Les actions pouvant être journalisées sont notamment :

* la connexion d’un utilisateur ;
* la création d’un compte ;
* la désactivation d’un compte ;
* la réalisation d’un virement ;
* l’échec d’une opération sensible ;
* la consultation d’une information sensible par un rôle privilégié ;
* la modification d’un statut utilisateur ou compte ;
* l’exécution d’un traitement automatique.

## 15. Périmètre technique inclus

Le périmètre technique inclus correspond aux éléments techniques prévus dans le projet.

Le projet prévoit :

* un dépôt Git unique ;
* une structure séparant documentation, back-end, front-end, base de données et module batch éventuel ;
* une API REST avec Spring Boot ;
* une interface utilisateur avec React et TypeScript ;
* une base de données PostgreSQL ;
* une gestion des entités via un ORM ;
* une validation des entrées côté back-end ;
* une gestion centralisée des erreurs ;
* une gestion transactionnelle pour les virements ;
* une authentification sécurisée ;
* une gestion des autorisations ;
* des tâches planifiées pour certaines automatisations ;
* des tests au minimum sur les règles métier importantes.

## 16. Périmètre exclu

Certaines fonctionnalités ne font pas partie du périmètre du projet.

Le projet ne prévoit pas :

* la gestion d’argent réel ;
* la connexion à un établissement bancaire réel ;
* l’intégration avec une API bancaire réelle ;
* l’exécution de virements SEPA réels ;
* la gestion de cartes bancaires réelles ;
* le traitement de paiements en ligne réels ;
* l’utilisation de vrais IBAN actifs ;
* l’envoi réel de documents bancaires officiels ;
* la conformité complète à un cadre bancaire professionnel ;
* la gestion complète de la réglementation financière ;
* la gestion avancée de la fraude ;
* la gestion de crédits ou prêts réels ;
* la gestion d’investissements réels ;
* la connexion avec un système comptable externe ;
* l’exposition d’un annuaire global des utilisateurs inscrits.

Ces éléments sont volontairement exclus afin de conserver un périmètre réaliste et adapté à une application de simulation.

## 17. Limites de la simulation

AlmostRich reste une application de simulation.

Les données utilisées seront fictives. Les comptes, soldes, mouvements, utilisateurs, bénéficiaires et transactions n’auront aucune valeur réelle.

Les montants manipulés dans l’application serviront uniquement à simuler des opérations. Ils ne représenteront pas de l’argent réel et ne devront pas être utilisés comme preuve financière.

Les comptes générés dans l’application pourront utiliser des identifiants internes inspirés du format IBAN, mais ils ne devront pas correspondre à des comptes bancaires actifs.

## 18. Découpage en étapes

Le projet devra être développé progressivement afin de limiter la complexité.

### Étape 0 – Analyse et structure du projet

Cette étape consiste à poser les bases du projet :

* création de la structure du dépôt ;
* rédaction de la présentation du projet ;
* définition des objectifs et du périmètre ;
* identification des acteurs ;
* rédaction des besoins fonctionnels ;
* rédaction des règles métier ;
* première modélisation des données ;
* définition de l’architecture technique.

### Étape 1 – Socle bancaire

Cette étape consiste à développer les premières fonctionnalités essentielles :

* initialisation du back-end Spring Boot ;
* connexion à PostgreSQL ;
* gestion des utilisateurs ;
* gestion des comptes fictifs ;
* attribution d’un solde fictif initial ;
* consultation des comptes ;
* consultation du solde ;
* création des premiers mouvements.

### Étape 2 – Bénéficiaires et virements

Cette étape concerne le cœur des opérations bancaires simulées :

* ajout de bénéficiaires sauvegardés ;
* vérification d’un identifiant de compte AlmostRich ;
* réalisation de virements internes ;
* vérification du solde ;
* gestion transactionnelle ;
* refus des opérations invalides ;
* historique des mouvements.

### Étape 3 – Sécurité et confidentialité

Cette étape consiste à renforcer la sécurité de l’application :

* authentification ;
* gestion des rôles ;
* limitation des accès ;
* masquage des données sensibles ;
* journalisation des actions sensibles ;
* séparation entre utilisateur, administrateur technique et supervision.

### Étape 4 – Interface utilisateur

Cette étape consiste à développer l’interface front-end :

* page d’accueil ;
* inscription ;
* connexion ;
* tableau de bord ;
* détail des comptes ;
* historique ;
* gestion des bénéficiaires ;
* formulaire de virement ;
* vues administratives limitées.

### Étape 5 – Simulation d’activité

Cette étape consiste à ajouter des mouvements automatiques contrôlés :

* revenu fictif mensuel ;
* bonus ponctuel ;
* petits mouvements de démonstration ;
* comptes système ;
* limitation du nombre de mouvements générés ;
* journalisation des traitements automatiques.

### Étape 6 – Cartes et produits simulés

Cette étape consiste à enrichir l’application :

* cartes de débit fictives ;
* cartes de crédit fictives ;
* paiements simulés ;
* retraits simulés ;
* produits financiers simples ;
* demandes de prêt fictives ;
* compte épargne fictif.

### Étape 7 – Déploiement de démonstration

Cette étape consiste à préparer une mise en ligne éventuelle :

* configuration par environnement ;
* variables d’environnement ;
* données fictives de démonstration ;
* limite d’utilisateurs ;
* suspension des inscriptions ;
* nettoyage ou anonymisation des comptes inactifs ;
* limitation du volume de données générées ;
* documentation de déploiement.

### Étape 8 – Extensions éventuelles

Des extensions pourront être envisagées plus tard :

* notifications via outil externe ;
* intégration n8n ;
* traitement batch complémentaire ;
* génération de rapports ;
* export de données ;
* amélioration des tests ;
* automatisation CI/CD.

## 19. Critères de réussite

Le projet pourra être considéré comme réussi si l’application permet au minimum :

* de créer un utilisateur ;
* de connecter un utilisateur ;
* d’attribuer un solde fictif initial ;
* de créer ou associer des comptes fictifs ;
* de consulter les comptes d’un utilisateur ;
* de consulter le solde d’un compte ;
* d’ajouter un bénéficiaire ;
* de réaliser un virement interne valide ;
* de refuser un virement invalide ;
* d’enregistrer correctement les mouvements ;
* de garantir la cohérence des soldes après une opération ;
* de limiter l’accès aux données selon le rôle ;
* de documenter les choix fonctionnels et techniques principaux.

Une version plus avancée devra également permettre :

* une gestion plus fine des rôles ;
* une journalisation des actions sensibles ;
* un masquage des données dans les vues administratives ;
* une génération contrôlée de mouvements automatiques ;
* une simulation de cartes ;
* une simulation de produits financiers simples ;
* une interface utilisateur complète ;
* des tests sur les règles métier principales ;
* une préparation à un déploiement de démonstration.

## 20. Conclusion

Le périmètre du projet **AlmostRich** est volontairement limité à une simulation bancaire interne afin de conserver un cadre réaliste et maîtrisable.

L’application doit permettre de travailler sur des fonctionnalités représentatives d’un contexte bancaire fictif : utilisateurs, comptes, bénéficiaires, soldes, mouvements, virements, cartes simulées, produits fictifs, rôles, sécurité, confidentialité, automatisation contrôlée et cohérence des données.

Cette définition du périmètre servira de référence pour orienter les prochaines étapes d’analyse et de développement.
