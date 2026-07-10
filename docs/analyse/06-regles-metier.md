# 06 – Règles métier

## 1. Objectif du document

Ce document décrit les principales règles métier qui encadrent le fonctionnement de l’application AlmostRich.

Une règle métier précise une condition, une obligation, une interdiction ou une conséquence liée au fonctionnement de l’application.

Les règles sont exprimées indépendamment des technologies qui seront utilisées pour les mettre en œuvre. Les choix concernant le code, la base de données, les interfaces et l’architecture seront détaillés dans les documents correspondants.

Certaines valeurs, comme les montants, les plafonds ou les durées, pourront être précisées ou rendues configurables au cours du développement.

## 2. Utilisateurs et accès

| ID | Règle métier |
|---|---|
| RM-01 | Une adresse e-mail ne peut être associée qu’à un seul utilisateur actif. |
| RM-02 | Chaque utilisateur possède un statut qui détermine s’il peut accéder à son espace et utiliser les fonctionnalités de l’application. |
| RM-03 | Un utilisateur suspendu ne peut plus se connecter ni réaliser de nouvelle opération. |
| RM-04 | La suspension d’un utilisateur ne supprime pas automatiquement ses comptes, ses mouvements ou son historique. |
| RM-05 | Les fonctionnalités accessibles à une personne dépendent du ou des rôles qui lui sont attribués. |

## 3. Comptes

| ID | Règle métier |
|---|---|
| RM-06 | Chaque nouvel utilisateur reçoit au moins un compte lors de la création de son espace. |
| RM-07 | Chaque compte possède un identifiant AlmostRich unique. |
| RM-08 | Un identifiant de compte AlmostRich ne peut pas être réattribué à un autre compte. |
| RM-09 | Chaque nouveau compte principal reçoit un solde initial positif dont le montant est défini par la configuration fonctionnelle de l’application. |
| RM-10 | Un compte possède un statut déterminant les opérations qui peuvent être réalisées sur celui-ci. |
| RM-11 | Un compte bloqué ou clôturé ne peut plus être utilisé pour initier un nouveau virement. |
| RM-12 | Le solde d’un compte est déterminé par les mouvements enregistrés sur ce compte. Il ne peut pas être modifié directement sans qu’une opération correspondante soit enregistrée. |

## 4. Bénéficiaires

| ID | Règle métier |
|---|---|
| RM-13 | Un bénéficiaire est associé à un utilisateur et n’est pas visible par les autres utilisateurs. |
| RM-14 | Un bénéficiaire doit correspondre à un identifiant de compte AlmostRich existant et utilisable. |
| RM-15 | Un utilisateur ne peut pas enregistrer plusieurs fois le même compte bénéficiaire dans sa liste. |
| RM-16 | L’alias d’un bénéficiaire peut être modifié sans modifier le compte auquel il est associé. |
| RM-17 | La suppression d’un bénéficiaire ne supprime pas les virements déjà réalisés vers celui-ci. |
| RM-18 | La suppression d’un bénéficiaire empêche uniquement son utilisation pour de nouveaux virements. |

## 5. Virements

| ID | Règle métier |
|---|---|
| RM-19 | Un virement doit comporter un compte débiteur, un compte destinataire et un montant strictement positif. |
| RM-20 | Le compte débiteur doit appartenir à l’utilisateur qui initie le virement. |
| RM-21 | Le compte débiteur et le compte destinataire doivent être différents. |
| RM-22 | Le compte débiteur doit être actif et autorisé à effectuer des virements. |
| RM-23 | Le compte destinataire doit exister et être autorisé à recevoir des virements. |
| RM-24 | Un virement ne peut pas être exécuté si le solde disponible du compte débiteur est insuffisant. |
| RM-25 | Un virement refusé ne doit modifier le solde d’aucun compte. |
| RM-26 | Un virement exécuté doit générer un mouvement de débit sur le compte émetteur et un mouvement de crédit sur le compte destinataire. |
| RM-27 | Les mouvements de débit et de crédit d’un même virement doivent être liés à la même opération. |
| RM-28 | Un virement possède un statut permettant de suivre son traitement, par exemple en attente, exécuté, refusé ou échoué. |
| RM-29 | Un virement exécuté ne peut pas être supprimé de l’historique. |
| RM-30 | Une même demande de virement ne peut pas être exécutée plusieurs fois involontairement. |
| RM-31 | Une communication peut être associée à un virement dans la limite de longueur définie par l’application. |
| RM-32 | Les plafonds éventuels applicables aux virements sont définis dans la configuration fonctionnelle de l’application. |

## 6. Mouvements

| ID | Règle métier |
|---|---|
| RM-33 | Toute modification du solde d’un compte doit être représentée par un mouvement. |
| RM-34 | Un mouvement doit indiquer au minimum son montant, sa date, son sens et son origine. |
| RM-35 | Un mouvement peut notamment provenir d’un virement, d’une opération par carte, d’un produit financier ou d’une automatisation. |
| RM-36 | Un mouvement validé ne peut pas être modifié ou supprimé afin de préserver la cohérence de l’historique. |
| RM-37 | Lorsqu’une correction est nécessaire, elle doit être réalisée par une nouvelle opération identifiable. |

## 7. Automatisations et comptes système

| ID | Règle métier |
|---|---|
| RM-38 | Les opérations automatiques doivent être réalisées au moyen de comptes système identifiés. |
| RM-39 | Un compte système ne peut pas appartenir à un utilisateur ordinaire. |
| RM-40 | Les montants et les fréquences des opérations automatiques doivent être configurables. |
| RM-41 | Une automatisation désactivée ne doit créer aucune nouvelle opération. |
| RM-42 | Chaque exécution automatique doit produire une trace permettant d’en connaître le résultat. |
| RM-43 | Une même opération périodique ne doit pas être attribuée plusieurs fois au même utilisateur pour une même période. |
| RM-44 | Les opérations automatiques doivent suivre les mêmes règles de cohérence que les opérations initiées manuellement. |
| RM-45 | Les comptes et opérations de démonstration doivent être clairement distingués des comptes utilisateurs ordinaires. |

## 8. Cartes, produits financiers et prêts

Les règles de cette section concernent des modules prévus pour une version ultérieure du projet. Elles pourront être complétées lors de leur analyse détaillée.

| ID | Règle métier |
|---|---|
| RM-46 | Une carte doit être associée à un utilisateur et à un compte compatible. |
| RM-47 | Une carte bloquée ou expirée ne peut plus être utilisée pour une nouvelle opération. |
| RM-48 | Une opération par carte ne peut pas dépasser les plafonds applicables à la carte. |
| RM-49 | Un utilisateur ne peut souscrire qu’à un produit disponible dans le catalogue au moment de la demande. |
| RM-50 | La résiliation d’un produit ne supprime pas l’historique des opérations liées à celui-ci. |
| RM-51 | Une demande de prêt possède un statut permettant de suivre son traitement. |
| RM-52 | Une demande de prêt doit être analysée avant de pouvoir être acceptée ou refusée. |
| RM-53 | Une décision concernant une demande de prêt doit conserver sa date, son statut et l’identité du rôle ayant pris la décision. |

## 9. Administration, supervision et confidentialité

| ID | Règle métier |
|---|---|
| RM-54 | Un administrateur technique ne peut pas consulter librement les soldes détaillés et les transactions nominatives des utilisateurs. |
| RM-55 | L’accès à une donnée sensible doit être limité aux rôles qui en ont besoin pour accomplir leur mission. |
| RM-56 | Toute consultation administrative d’informations sensibles doit être justifiée et journalisée. |
| RM-57 | Le superviseur peut consulter les informations nécessaires à l’analyse d’une opération sensible, refusée ou échouée. |
| RM-58 | Les statistiques générales destinées à l’administration doivent être présentées sous une forme agrégée lorsqu’un détail nominatif n’est pas nécessaire. |
| RM-59 | La suspension des inscriptions empêche la création de nouveaux utilisateurs sans empêcher les utilisateurs existants d’accéder à leur espace. |
| RM-60 | Une intervention administrative sur le statut d’un utilisateur, d’un compte ou d’une opération doit être enregistrée dans le journal d’audit. |

## 10. Cycle de vie des données

| ID | Règle métier |
|---|---|
| RM-61 | La suppression d’un utilisateur ne doit pas entraîner la disparition immédiate des données nécessaires à la cohérence des opérations déjà enregistrées. |
| RM-62 | Lorsqu’une suppression complète n’est pas possible, les données personnelles devenues inutiles doivent pouvoir être anonymisées. |
| RM-63 | Un compte inactif peut être suspendu, archivé ou anonymisé selon une durée et des conditions définies par le responsable de l’application. |
| RM-64 | Une donnée anonymisée ne doit plus permettre d’identifier directement l’utilisateur concerné dans l’utilisation normale de l’application. |
| RM-65 | Les données techniques et journaux devenus inutiles peuvent être supprimés ou archivés selon une durée de conservation définie. |

## 11. Valeurs à préciser

Les valeurs suivantes seront définies ultérieurement ou rendues configurables :

- le montant du solde initial ;
- les plafonds des virements ;
- les plafonds des cartes ;
- le montant et la fréquence des revenus automatiques ;
- les conditions d’attribution des bonus ;
- la longueur maximale des communications ;
- la limite du nombre d’utilisateurs ;
- la durée d’inactivité avant suspension ou anonymisation ;
- la durée de conservation des journaux ;
- les conditions détaillées d’analyse des demandes de prêt.

Ces valeurs devront être fixées avant le développement des fonctionnalités auxquelles elles s’appliquent.