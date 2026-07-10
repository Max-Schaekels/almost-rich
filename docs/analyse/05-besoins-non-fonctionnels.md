# 05 – Besoins non fonctionnels

## 1. Objectif du document

Ce document présente les besoins non fonctionnels de l’application AlmostRich.

Ces besoins décrivent les qualités et contraintes générales que l’application doit respecter, notamment en matière de sécurité, de confidentialité, de performance, de fiabilité et de maintenance.

Ils ne décrivent pas directement les fonctionnalités offertes aux utilisateurs.

## 2. Liste des besoins non fonctionnels

| ID | Catégorie | Besoin non fonctionnel | Vérification envisagée |
|---|---|---|---|
| DNF-01 | Sécurité | Les fonctionnalités privées doivent être accessibles uniquement aux utilisateurs authentifiés. | Test d’accès sans connexion |
| DNF-02 | Sécurité | Les fonctionnalités réservées à un rôle doivent être inaccessibles aux autres rôles. | Tests des autorisations |
| DNF-03 | Confidentialité | Un utilisateur ne doit pas pouvoir consulter les données appartenant à un autre utilisateur. | Tests avec plusieurs comptes |
| DNF-04 | Confidentialité | Les données sensibles ne doivent pas être affichées aux rôles qui n’en ont pas besoin. | Vérification des interfaces et réponses de l’API |
| DNF-05 | Sécurité | Les mots de passe, clés et autres secrets ne doivent pas être enregistrés dans le code ni publiés dans le dépôt Git. | Vérification du dépôt et de la configuration |
| DNF-06 | Sécurité | Les messages d’erreur affichés à l’utilisateur ne doivent pas révéler d’informations techniques sensibles. | Tests provoquant des erreurs |
| DNF-07 | Traçabilité | Les opérations administratives et les traitements automatiques importants doivent être enregistrés dans un journal d’audit. | Vérification des traces créées |
| DNF-08 | Performance | Les pages et opérations courantes doivent répondre dans un délai raisonnable dans les conditions normales d’utilisation de l’application. | Test manuel et mesure des temps de réponse |
| DNF-09 | Fiabilité | Une opération échouée ne doit pas laisser les données dans un état incomplet ou incohérent. | Tests d’erreur lors d’une opération |
| DNF-10 | Fiabilité | Une même opération sensible ne doit pas être exécutée plusieurs fois involontairement. | Tests de soumissions répétées |
| DNF-11 | Sauvegarde | Les données de l’environnement déployé doivent pouvoir être sauvegardées et restaurées. | Test de sauvegarde et de restauration |
| DNF-12 | Capacité | Le nombre d’utilisateurs et la quantité de données générées doivent pouvoir être limités afin de rester adaptés aux ressources disponibles. | Vérification des limites configurées |
| DNF-13 | Automatisation | Les traitements automatiques doivent pouvoir être configurés, surveillés et désactivés selon l’environnement. | Vérification de la configuration |
| DNF-14 | Compatibilité | L’application doit être utilisable sur les versions récentes des principaux navigateurs web. | Tests sur plusieurs navigateurs |
| DNF-15 | Ergonomie | L’interface doit rester claire et utilisable sur ordinateur, tablette et téléphone. | Tests manuels sur différentes tailles d’écran |
| DNF-16 | Maintenabilité | Le code doit être organisé de manière claire, avec une séparation entre les responsabilités principales de l’application. | Relecture de la structure du projet |
| DNF-17 | Maintenabilité | Les fonctionnalités importantes doivent être couvertes par des tests adaptés. | Exécution des tests automatisés |
| DNF-18 | Documentation | La documentation doit expliquer au minimum l’installation, la configuration et le lancement du projet. | Vérification de la documentation |

## 3. Remarques

Les valeurs précises, comme les temps de réponse maximaux, les limites d’utilisateurs ou la durée de conservation des données, pourront être définies plus tard lorsque les conditions de déploiement seront connues.

Les choix techniques utilisés pour répondre à ces besoins seront détaillés dans le document consacré à l’architecture technique et, si nécessaire, dans les décisions techniques du projet.