# 07 – Modèle de données

## 1. Objectif du document

Ce document présente le modèle de données logique de l’application AlmostRich.

Il décrit :

- les principales entités manipulées par l’application ;
- leurs attributs essentiels ;
- les relations entre les entités ;
- les cardinalités ;
- les principales contraintes d’unicité.

Le modèle reste indépendant des détails d’implémentation propres à PostgreSQL. Les types exacts des colonnes, les index et les scripts de création de la base de données seront définis lors de la conception technique et du développement.

## 2. Diagramme entité-relation

Le diagramme entité-relation complet est conservé dans le dossier `docs/diagrams`.

Fichiers prévus :

- `docs/diagrams/modele-donnees.mdj`
- `docs/diagrams/modele-donnees.png`

Le fichier `.mdj` constitue la version modifiable dans StarUML.

Le fichier `.png` permet de consulter directement le diagramme depuis le dépôt GitHub.

![Diagramme entité-relation d’AlmostRich](../diagrams/modele-donnees.png)

Le diagramme regroupe les entités du cœur de l’application ainsi que les modules prévus pour les cartes, les produits financiers et les prêts.

## 3. Utilisateurs et rôles

### 3.1 Utilisateur

L’entité `utilisateur` représente une personne disposant d’un accès à l’application.

Elle contient notamment :

- un identifiant interne ;
- une adresse e-mail ;
- un mot de passe stocké sous forme protégée ;
- un statut ;
- une date de création ;
- une date de dernière mise à jour.

L’adresse e-mail doit être unique.

Un utilisateur peut posséder plusieurs comptes et recevoir plusieurs rôles.

### 3.2 Rôle

L’entité `role` représente un rôle applicatif.

Un rôle contient :

- un identifiant ;
- un code unique ;
- un libellé.

Exemples de rôles envisagés :

- utilisateur ;
- administrateur technique ;
- superviseur ;
- responsable de la confidentialité.

### 3.3 Attribution de rôle

L’entité `attribution_role` relie les utilisateurs et les rôles.

Elle permet de représenter une relation plusieurs-à-plusieurs :

- un utilisateur peut recevoir plusieurs rôles ;
- un rôle peut être attribué à plusieurs utilisateurs.

Chaque attribution concerne exactement un utilisateur et exactement un rôle.

La combinaison `utilisateur_id + role_id` doit être unique.

Cela empêche d’attribuer plusieurs fois le même rôle au même utilisateur.

## 4. Comptes et bénéficiaires

### 4.1 Compte

L’entité `compte` représente un compte bancaire simulé.

Elle contient notamment :

- un identifiant interne ;
- un identifiant AlmostRich unique ;
- un type de compte ;
- un statut ;
- un solde ;
- une date d’ouverture ;
- une indication permettant de distinguer les comptes système.

Un compte utilisateur est relié à un utilisateur.

La relation avec l’utilisateur reste facultative afin de permettre l’existence de comptes système, comme un compte de trésorerie ou un compte utilisé pour les automatisations.

Un utilisateur peut posséder plusieurs comptes.

### 4.2 Bénéficiaire

L’entité `beneficiaire` représente l’enregistrement d’un compte destinataire dans la liste personnelle d’un utilisateur.

Elle contient :

- un identifiant ;
- l’utilisateur propriétaire de la liste ;
- le compte cible ;
- un alias ;
- une date de création.

Un bénéficiaire ne représente pas une personne distincte. Il représente un raccourci créé par un utilisateur vers un compte AlmostRich.

Deux utilisateurs différents peuvent enregistrer le même compte cible avec des alias différents.

La combinaison `proprietaire_utilisateur_id + compte_cible_id` doit être unique.

Cette contrainte empêche un même utilisateur d’enregistrer plusieurs fois le même compte cible.

Elle n’empêche pas d’effectuer plusieurs virements vers ce bénéficiaire.

## 5. Virements et mouvements

### 5.1 Virement

L’entité `virement` représente une demande de transfert entre deux comptes.

Elle contient notamment :

- un compte source ;
- un compte destination ;
- un bénéficiaire éventuellement utilisé ;
- un montant ;
- une communication éventuelle ;
- un statut ;
- une date de création ;
- une date d’exécution éventuelle.

Le virement possède deux relations distinctes avec l’entité `compte` :

- le compte source est le compte débité ;
- le compte destination est le compte crédité.

Ces relations ne constituent pas un doublon, car elles représentent deux rôles différents.

Le bénéficiaire est facultatif. Un utilisateur peut en effet effectuer un virement :

- à partir d’un bénéficiaire enregistré ;
- en saisissant directement un identifiant de compte destinataire.

Un même bénéficiaire peut être utilisé dans plusieurs virements.

### 5.2 Mouvement

L’entité `mouvement` représente une écriture enregistrée dans l’historique d’un compte.

Elle contient notamment :

- le compte concerné ;
- le sens du mouvement ;
- son origine ;
- son montant ;
- sa date ;
- son statut.

Un mouvement peut être lié à :

- un virement ;
- une exécution automatique ;
- une opération par carte.

Ces relations sont facultatives, car un mouvement ne provient que d’une origine principale.

Lorsqu’un virement est exécuté, il produit normalement :

- un mouvement de débit sur le compte source ;
- un mouvement de crédit sur le compte destination.

Un mouvement reste toujours lié à un seul compte.

## 6. Cartes et opérations par carte

### 6.1 Carte

L’entité `carte` représente une carte bancaire simulée.

Elle contient notamment :

- un identifiant ;
- le compte associé ;
- un type de carte ;
- un numéro masqué ;
- un statut ;
- un plafond ;
- une date d’expiration.

Une carte est reliée directement à un compte.

Il n’est pas nécessaire de la relier également à l’utilisateur, car le propriétaire peut être retrouvé par le compte.

Un compte peut disposer de plusieurs cartes.

### 6.2 Opération par carte

L’entité `operation_carte` représente une opération réalisée avec une carte simulée.

Elle contient notamment :

- la carte utilisée ;
- le montant ;
- un libellé marchand ;
- un statut ;
- une date d’opération.

Une carte peut être utilisée pour plusieurs opérations.

Une opération par carte peut produire un ou plusieurs mouvements dans l’historique du compte.

Le compte concerné est retrouvé par la relation entre l’opération et la carte.

## 7. Produits financiers et souscriptions

### 7.1 Produit financier

L’entité `produit_financier` représente un produit proposé dans le catalogue AlmostRich.

Elle contient notamment :

- un identifiant ;
- un type de produit ;
- un nom ;
- un statut ;
- une description.

Exemples de produits envisagés :

- produit d’épargne ;
- assurance simulée ;
- pack bancaire ;
- produit financier simple.

### 7.2 Souscription

L’entité `souscription` représente la souscription d’un compte à un produit financier.

Elle contient :

- un identifiant ;
- le produit concerné ;
- le compte concerné ;
- un statut ;
- une date de souscription ;
- une date de fin éventuelle.

La souscription sert d’entité intermédiaire entre `compte` et `produit_financier`.

La relation peut être lue de la manière suivante :

- un compte peut posséder plusieurs souscriptions ;
- un produit financier peut faire l’objet de plusieurs souscriptions ;
- chaque souscription concerne exactement un compte ;
- chaque souscription concerne exactement un produit financier.

L’utilisateur concerné est retrouvé par le compte. Il n’est donc pas nécessaire de stocker également son identifiant dans la souscription.

## 8. Demandes et décisions de prêt

### 8.1 Demande de prêt

L’entité `demande_pret` représente une demande introduite pour un compte.

Elle contient notamment :

- un identifiant ;
- le compte concerné ;
- le montant demandé ;
- la durée souhaitée ;
- un motif ;
- un statut ;
- une date de création.

Une demande de prêt est directement reliée à un compte.

L’utilisateur demandeur est retrouvé par l’intermédiaire de ce compte.

Un compte peut être associé à plusieurs demandes de prêt.

### 8.2 Décision de prêt

L’entité `decision_pret` représente la décision prise concernant une demande.

Elle contient notamment :

- un identifiant ;
- la demande concernée ;
- un décideur éventuel ;
- le mode de décision ;
- la décision prise ;
- un commentaire éventuel ;
- la date de décision.

Une demande de prêt peut ne pas encore posséder de décision.

Une fois prise, une décision concerne exactement une demande.

La relation avec la demande est unique afin qu’une demande ne possède qu’une seule décision définitive.

Le mode de décision permet de distinguer :

- une décision automatique ;
- une décision manuelle.

Dans le cas d’une décision manuelle, l’utilisateur ayant pris la décision doit être renseigné.

Dans le cas d’une décision automatique, le décideur utilisateur peut rester vide.

La décision automatique peut notamment tenir compte :

- du montant demandé ;
- du solde du compte ;
- des règles métier définies pour l’analyse du prêt.

## 9. Automatisations et journal d’audit

### 9.1 Exécution automatique

L’entité `execution_auto` représente l’exécution d’un traitement automatique.

Elle contient notamment :

- un identifiant ;
- un type d’exécution ;
- un statut ;
- une date de début ;
- une date de fin éventuelle ;
- un résultat éventuel.

Une exécution automatique peut générer plusieurs mouvements.

Un mouvement peut ne pas être relié à une exécution automatique lorsqu’il provient d’un virement ou d’une opération par carte.

### 9.2 Journal d’audit

L’entité `journal_audit` conserve la trace des actions importantes ou sensibles.

Elle contient notamment :

- un identifiant ;
- l’utilisateur ayant réalisé l’action, lorsqu’il existe ;
- le type d’action ;
- le type d’élément concerné ;
- l’identifiant de la cible ;
- une justification éventuelle ;
- une date de création.

La relation avec l’utilisateur est facultative, car certaines actions peuvent être produites automatiquement par l’application.

La combinaison `type_cible` et `cible_id` permet de désigner différents types d’éléments sans créer une relation vers chaque entité du modèle.

## 10. Contraintes principales

Les principales contraintes prévues sont les suivantes :

| Entité | Contrainte |
|---|---|
| `utilisateur` | l’adresse e-mail doit être unique |
| `role` | le code du rôle doit être unique |
| `attribution_role` | la combinaison utilisateur et rôle doit être unique |
| `compte` | l’identifiant AlmostRich doit être unique |
| `beneficiaire` | la combinaison propriétaire et compte cible doit être unique |
| `decision_pret` | une demande de prêt ne peut posséder qu’une seule décision définitive |

Les clés étrangères devront toujours référencer des enregistrements existants.

Les données facultatives sont notamment :

- le propriétaire d’un compte système ;
- le bénéficiaire utilisé pour un virement ;
- la date d’exécution d’un virement non encore exécuté ;
- l’origine spécifique d’un mouvement ;
- la date de fin d’une souscription ;
- le décideur humain d’une décision automatique ;
- la date de fin et le résultat d’une exécution automatique ;
- la justification ou la cible précise d’une entrée du journal d’audit.

Le modèle pourra évoluer au cours du développement, mais toute modification devra rester cohérente avec les règles métier définies dans le document précédent.