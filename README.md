# Mini Bank Engine --- Moteur bancaire

Petit système bancaire en Java avec interface en ligne de commande
(CLI), conçu pour pratiquer Java, la programmation orientée objet (POO),
l'architecture logicielle, les collections, les exceptions, les tests et
la persistance des données.

> **Type de projet :** simulation pédagogique\
> **Interface :** ligne de commande (CLI)\
> **Stockage initial :** collections Java en mémoire\
> **Devise :** MAD (dirham marocain)\
> **Méthode :** implémentation progressive, phase par phase

------------------------------------------------------------------------

## 1. Objectifs du projet

Créer une simulation bancaire dans laquelle des clients peuvent posséder
des comptes et effectuer des opérations bancaires simples.

Ce projet permet de pratiquer :

-   Classes, objets et constructeurs
-   Encapsulation et validation des données
-   `this`, `static` et `final`
-   Héritage, classes abstraites, interfaces, redéfinition et
    polymorphisme
-   Composition et relations entre objets
-   Enums et exceptions
-   `ArrayList`, `HashMap`, `List`, `Map` et `Optional`
-   Génériques, lambdas, streams et interfaces fonctionnelles
-   Entrées/sorties de fichiers et persistance
-   Tests unitaires et débogage
-   Séparation des responsabilités et architecture logicielle

L'objectif n'est pas de créer une véritable plateforme bancaire. Il
s'agit d'un projet d'apprentissage qui simule les opérations bancaires
de base. Il ne doit pas être utilisé pour gérer de l'argent réel.

------------------------------------------------------------------------

## 2. Fonctionnalités de l'application

### Gestion des clients

-   Inscrire un client
-   Consulter un client
-   Rechercher un client par identifiant
-   Modifier les informations d'un client
-   Afficher la liste des clients
-   Refuser les identifiants clients dupliqués
-   Valider les données saisies

### Gestion des comptes

-   Ouvrir un compte pour un client
-   Prendre en charge les comptes épargne et les comptes courants
-   Consulter les informations et le solde d'un compte
-   Rechercher un compte par numéro
-   Afficher les comptes d'un client
-   Clôturer un compte
-   Empêcher les opérations sur les comptes clôturés

### Opérations bancaires

-   Déposer de l'argent
-   Retirer de l'argent
-   Effectuer un virement entre comptes
-   Valider les montants des opérations
-   Empêcher les retraits supérieurs au solde disponible
-   Enregistrer l'historique des transactions
-   Afficher les détails des transactions

### Authentification et rôles (phase ultérieure)

-   Connexion et déconnexion
-   Rôles client et administrateur
-   Restreindre les opérations selon le rôle
-   Séparer l'authentification des données client et compte

### Persistance (phase ultérieure)

-   Enregistrer les données dans des fichiers
-   Charger les données au démarrage
-   Gérer les fichiers absents ou mal formés de manière sûre

------------------------------------------------------------------------

## 3. Technologies et contraintes

-   Java 21
-   Bibliothèque standard Java au début
-   Interface CLI utilisant `Scanner` ou une autre méthode standard de
    lecture
-   Pas de base de données dans la version initiale
-   Pas de bibliothèques externes au début
-   Utiliser des packages pour organiser le code
-   Utiliser `BigDecimal` pour tous les montants ; ne jamais utiliser
    `float` ou `double` pour l'argent
-   Utiliser `LocalDateTime` ou `Instant` pour les dates des
    transactions
-   Utiliser des noms explicites et un formatage cohérent
-   Séparer le code de l'interface de la logique métier
-   Ne pas exposer les collections internes modifiables des repositories

Une phase ultérieure pourra introduire un outil de build, un framework
de test ou une base de données lorsque l'application de base
fonctionnera.

------------------------------------------------------------------------

## 4. Architecture

L'application est divisée en couches.

### Couche UI (interface utilisateur)

Reçoit les saisies, affiche les menus et appelle les services. Elle ne
doit pas modifier directement les soldes ni implémenter les règles
bancaires.

### Couche Service

Contient les règles métier et coordonne les opérations. Exemples :
ouverture de compte, dépôt, retrait, virement et authentification.

### Couche Repository

Stocke et récupère les objets du modèle. Au départ, les repositories
utilisent des collections en mémoire, comme `HashMap`.

### Couche Model

Représente les entités métier : clients, comptes, utilisateurs et
transactions.

### Couche Utilitaire

Contient des outils réutilisables, comme la génération d'identifiants et
la validation des données.

### Couche Exception

Contient les exceptions métier correspondant aux erreurs attendues.

### Couche Test

Contient les tests automatisés des modèles, repositories et services.

**Sens des dépendances :** l'UI appelle les services ; les services
utilisent les repositories et les modèles ; les repositories stockent
les modèles. Les modèles ne doivent pas dépendre de l'interface
utilisateur.

------------------------------------------------------------------------

## 5. Hiérarchie prévue des fichiers

Utiliser l'organisation standard des sources Java :

``` text
MiniBank/
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── Main.java
│   │       ├── model/
│   │       │   ├── Customer.java
│   │       │   ├── Account.java
│   │       │   ├── SavingsAccount.java
│   │       │   ├── CheckingAccount.java
│   │       │   ├── Transaction.java
│   │       │   ├── BankUser.java
│   │       │   └── enums/
│   │       │       ├── AccountType.java
│   │       │       ├── TransactionType.java
│   │       │       └── AccountStatus.java
│   │       ├── service/
│   │       │   ├── BankService.java
│   │       │   ├── CustomerService.java
│   │       │   ├── AccountService.java
│   │       │   ├── TransactionService.java
│   │       │   └── AuthenticationService.java
│   │       ├── repository/
│   │       │   ├── CustomerRepository.java
│   │       │   ├── AccountRepository.java
│   │       │   └── TransactionRepository.java
│   │       ├── exception/
│   │       │   ├── InsufficientFundsException.java
│   │       │   ├── AccountNotFoundException.java
│   │       │   ├── CustomerNotFoundException.java
│   │       │   ├── DuplicateCustomerException.java
│   │       │   └── InvalidTransactionException.java
│   │       ├── util/
│   │       │   ├── IdGenerator.java
│   │       │   └── InputValidator.java
│   │       └── ui/
│   │           ├── MainMenu.java
│   │           ├── CustomerMenu.java
│   │           └── AdminMenu.java
│   └── test/
│       └── java/
│           ├── CustomerTest.java
│           ├── CustomerRepositoryTest.java
│           ├── AccountTest.java
│           └── TransactionServiceTest.java
```

Ne créer les fichiers que lorsque leur phase commence. Cette hiérarchie
est la structure cible ; il n'est pas nécessaire de créer immédiatement
tous les fichiers vides.

------------------------------------------------------------------------

## 6. Responsabilités de chaque fichier

### `Main.java`

-   Point d'entrée de l'application
-   Crée ou assemble les services et repositories nécessaires
-   Lance l'interface CLI
-   Ne contient pas les règles bancaires

### Package `model/`

#### `Customer.java`

Représente un client de la banque.

Champs prévus :

-   `id` : identifiant unique positif et immuable
-   `firstName` : prénom non vide
-   `lastName` : nom non vide
-   `email` : adresse non vide, normalisée et validée

Comportement requis :

-   Le constructeur valide tous les champs
-   Les getters donnent accès aux champs
-   Les setters valident les champs modifiables
-   `toString()` fournit une représentation lisible
-   `equals()` et `hashCode()` utilisent l'identifiant client de manière
    cohérente

#### `Account.java`

Classe abstraite de base pour tous les types de comptes.

Champs prévus :

-   Numéro de compte : immuable et unique
-   Propriétaire : client
-   Solde : `BigDecimal`
-   Statut : `AccountStatus`
-   Date/heure de création

Comportement requis :

-   Méthodes de dépôt et de retrait
-   Le solde ne peut pas devenir négatif, sauf si un type de compte
    ultérieur autorise explicitement un découvert
-   Le montant doit être positif
-   Un compte clôturé ne peut pas effectuer d'opérations
-   L'état du compte est protégé par l'encapsulation

#### `SavingsAccount.java`

Hérite de `Account`.

-   Ajoute le comportement spécifique au compte épargne, par exemple un
    taux d'intérêt
-   Illustre l'héritage et la redéfinition de méthodes
-   Le calcul des intérêts utilise `BigDecimal` et une règle d'arrondi
    documentée

#### `CheckingAccount.java`

Hérite de `Account`.

-   Ajoute le comportement spécifique au compte courant
-   Pour la version initiale, aucun découvert n'est autorisé
-   Un plafond de découvert configurable pourra être ajouté
    ultérieurement

#### `Transaction.java`

Représente une opération bancaire terminée.

Champs prévus :

-   Identifiant de transaction
-   Type de transaction
-   Montant
-   Horodatage
-   Numéro du compte source, si applicable
-   Numéro du compte destination, si applicable

Une transaction doit être immuable après sa création, autant que
possible.

#### `BankUser.java`

Représente l'identité de connexion et le rôle. Elle est séparée de
`Customer` afin que les informations d'authentification ne fassent pas
partie du profil client.

### Package `model/enums/`

#### `AccountType.java`

Valeurs possibles : `SAVINGS`, `CHECKING`.

#### `TransactionType.java`

Valeurs possibles : `DEPOSIT`, `WITHDRAWAL`, `TRANSFER`.

#### `AccountStatus.java`

Valeurs possibles : `ACTIVE`, `CLOSED`, `FROZEN`.

### Package `service/`

#### `BankService.java`

Coordonne les workflows principaux de la banque et relie les services si
nécessaire.

#### `CustomerService.java`

-   Inscrit les clients
-   Modifie les informations client
-   Récupère les clients
-   Applique les règles métier liées aux clients

#### `AccountService.java`

-   Ouvre des comptes
-   Clôture des comptes
-   Recherche des comptes
-   Affiche les comptes d'un client
-   Vérifie le statut du compte et les règles de propriété

#### `TransactionService.java`

-   Dépôts
-   Retraits
-   Virements
-   Validation des règles de transaction
-   Enregistrement des transactions réussies
-   Garantit qu'un virement ne laisse pas un seul compte modifié

#### `AuthenticationService.java`

-   Authentifie les utilisateurs
-   Gère la connexion et la déconnexion
-   Applique les règles d'accès selon le rôle lors de la phase
    d'authentification

### Package `repository/`

Les repositories fournissent les opérations de stockage et ne
contiennent pas de logique d'interface utilisateur.

#### `CustomerRepository.java`

-   Ajouter un client
-   Rechercher par identifiant
-   Lister tous les clients
-   Supprimer un client si autorisé
-   Vérifier l'existence d'un identifiant

#### `AccountRepository.java`

-   Ajouter un compte
-   Rechercher par numéro de compte
-   Lister les comptes
-   Lister les comptes d'un client
-   Vérifier l'existence d'un compte

#### `TransactionRepository.java`

-   Ajouter une transaction
-   Rechercher une transaction
-   Lister les transactions d'un compte
-   Récupérer l'historique des transactions

La première version utilise des maps/listes en mémoire. Les méthodes des
repositories doivent permettre de changer de stockage ultérieurement.

### Package `exception/`

Utiliser des exceptions explicites pour les erreurs métier attendues :

-   `InsufficientFundsException`
-   `AccountNotFoundException`
-   `CustomerNotFoundException`
-   `DuplicateCustomerException`
-   `InvalidTransactionException`

Utiliser `IllegalArgumentException` pour les arguments invalides d'un
constructeur ou d'une méthode lorsqu'une exception métier spécifique
n'est pas nécessaire.

### Package `util/`

#### `IdGenerator.java`

Génère des identifiants uniques ou des numéros de compte. L'unicité doit
être maintenue pendant l'exécution ; la persistance exigera que les
identifiants restent uniques après un redémarrage.

#### `InputValidator.java`

Contient des fonctions réutilisables de validation. La validation doit
également être effectuée au niveau approprié du modèle ou du service ;
la validation dans la CLI seule ne suffit pas.

### Package `ui/`

-   `MainMenu.java` : navigation principale
-   `CustomerMenu.java` : opérations client
-   `AdminMenu.java` : opérations administrateur

Les menus collectent les saisies et affichent les résultats. Ils
appellent les services au lieu de modifier directement les champs des
modèles.

------------------------------------------------------------------------

## 7. Règles bancaires essentielles

Ces règles sont obligatoires pour le moteur bancaire initial.

### Argent

-   Utiliser `BigDecimal`
-   Ne jamais utiliser `double` ou `float` pour les soldes
-   Refuser les montants nuls ou négatifs
-   Utiliser une échelle et une règle d'arrondi cohérentes
-   Comparer les montants avec `compareTo()`, pas avec `equals()`

### Comptes

-   Les numéros de compte doivent être uniques
-   Chaque compte possède un seul propriétaire
-   Un compte doit être actif pour effectuer une opération
-   Un compte clôturé ne peut recevoir ni dépôt, ni retrait, ni virement
-   Le solde initial est nul, sauf si une fonctionnalité de dépôt
    initial est explicitement ajoutée

### Dépôts

-   Le montant doit être positif
-   Le compte doit exister et être actif
-   Le solde augmente du montant
-   Une transaction est créée uniquement après la réussite de
    l'opération

### Retraits

-   Le montant doit être positif
-   Le compte doit exister et être actif
-   Le compte doit disposer de fonds suffisants
-   Le solde diminue du montant
-   Une transaction est créée uniquement après la réussite de
    l'opération

### Virements

-   Les comptes source et destination doivent exister
-   Les deux comptes doivent être actifs
-   Le montant doit être positif
-   Le compte source et le compte destination doivent être différents
-   Le compte source doit disposer de fonds suffisants
-   Les deux soldes doivent être mis à jour comme une seule opération
    logique
-   Un virement réussi doit être enregistré dans l'historique

### Suppression des clients et comptes

-   Ne pas supprimer un client qui possède encore des comptes
-   Préférer la clôture des comptes à la suppression de l'historique
-   Conserver l'historique des transactions après la clôture d'un compte

------------------------------------------------------------------------

## 8. Phases de développement

> **Branche `functional` :** on y suit une feuille de route plus simple,
> une fonctionnalité à la fois. Voir la [section 14](#14-feuille-de-route-de-la-branche-functional).

### Phase 1 --- Gestion des clients

Implémenter :

-   `Customer.java`
-   `DuplicateCustomerException.java`
-   `CustomerRepository.java`
-   `Main.java` de base

Concepts à pratiquer :

-   Classes et objets
-   Encapsulation
-   Constructeurs
-   Getters et setters
-   `this`, `final`
-   Validation
-   `toString()`
-   `equals()` et `hashCode()`
-   `HashMap`
-   `Optional`

Critères d'acceptation :

-   Les clients valides peuvent être créés
-   Les données invalides sont refusées
-   Les identifiants sont immuables
-   Les identifiants dupliqués sont refusés par le repository
-   Les clients peuvent être recherchés, listés et supprimés
-   Les collections internes du repository ne sont pas exposées

### Phase 2 --- Système de comptes

Implémenter :

-   `Account.java`
-   `SavingsAccount.java`
-   `CheckingAccount.java`
-   Les enums des comptes
-   `AccountRepository.java`
-   `AccountService.java`

Concepts à pratiquer :

-   Classes abstraites
-   Héritage
-   Interfaces
-   Redéfinition de méthodes
-   Polymorphisme
-   Composition
-   `BigDecimal`

Critères d'acceptation :

-   Les comptes appartiennent à des clients
-   Les deux types de comptes peuvent être stockés comme `Account`
-   Les numéros de compte sont uniques
-   Les soldes sont protégés
-   Le statut du compte est respecté

### Phase 3 --- Transactions

Implémenter :

-   `Transaction.java`
-   `TransactionService.java`
-   `TransactionRepository.java`
-   Les exceptions de transaction

Concepts à pratiquer :

-   Logique métier
-   Exceptions
-   Enums
-   Objets immuables
-   API date/heure

Critères d'acceptation :

-   Les dépôts et retraits fonctionnent
-   Les fonds insuffisants sont refusés
-   Les virements mettent correctement à jour les deux comptes
-   Les opérations échouées ne créent pas de transaction réussie
-   L'historique des transactions est disponible

### Phase 4 --- Gestion de la banque

Implémenter :

-   `BankService.java`
-   Les workflows client et compte
-   Les fonctionnalités de recherche et de filtrage

Concepts à pratiquer :

-   Collections
-   Itération
-   `List`, `Map`, `ArrayList`, `HashMap`
-   `Comparator`
-   Recherche et tri

Critères d'acceptation :

-   Les clients et comptes sont gérés via les services
-   Les clients peuvent afficher leurs comptes
-   Les comptes peuvent être recherchés et filtrés
-   La suppression d'un client respecte la propriété des comptes

### Phase 5 --- Amélioration de l'architecture

Refactoriser l'application en couches claires.

Concepts à pratiquer :

-   Interfaces
-   Génériques
-   Concepts d'injection de dépendances
-   Séparation des responsabilités
-   Composition plutôt qu'héritage inutile

Critères d'acceptation :

-   L'UI ne contient aucune règle bancaire
-   Les services contiennent la logique métier
-   Les repositories gèrent le stockage
-   Les modèles ne dépendent pas de l'UI
-   Les services peuvent être testés sans lancer la CLI

### Phase 6 --- Persistance et tests

Implémenter :

-   Persistance dans des fichiers
-   Workflows de sauvegarde et de chargement
-   Tests automatisés

Concepts à pratiquer :

-   Entrées/sorties de fichiers
-   Sérialisation ou formats de fichiers structurés
-   Streams et lambdas
-   Tests unitaires
-   Débogage

Critères d'acceptation :

-   Les données survivent au redémarrage de l'application
-   Les fichiers manquants sont gérés correctement
-   Les données mal formées ne corrompent pas silencieusement les soldes
-   Les règles métier principales possèdent des tests automatisés

### Phase 7 --- Authentification et CLI finale

Implémenter :

-   `BankUser.java`
-   `AuthenticationService.java`
-   Menus client et administrateur
-   Permissions selon les rôles

Concepts à pratiquer :

-   Interfaces et enums
-   Contrôle d'accès
-   Concepts de gestion sécurisée des identifiants
-   Gestion des saisies CLI

Critères d'acceptation :

-   Les utilisateurs peuvent se connecter et se déconnecter
-   Les opérations client sont limitées à l'utilisateur approprié
-   Les opérations administrateur nécessitent les permissions
    administrateur
-   Une saisie de menu invalide ne fait pas planter l'application

------------------------------------------------------------------------

## 9. Stratégie de test

Tester chaque couche indépendamment.

### Tests des modèles

-   Création d'objets valides
-   Arguments de constructeur invalides
-   Validation des setters
-   Égalité et hash code
-   Règles de solde des comptes

### Tests des repositories

-   Ajouter et récupérer
-   Refuser les doublons
-   Comportement en cas d'élément absent
-   Comportement de suppression
-   Les collections retournées ne peuvent pas modifier l'état du
    repository

### Tests des services

-   Dépôt réussi
-   Retrait réussi
-   Fonds insuffisants
-   Montant invalide
-   Virement entre comptes
-   Virement vers le même compte
-   Restrictions des comptes clôturés
-   Cohérence de l'historique des transactions

### Invariant important pour un virement

Pour un virement réussi de montant `A` :

``` text
soldeSourceAprès = soldeSourceAvant - A
soldeDestinationAprès = soldeDestinationAvant + A
```

La somme des deux soldes doit rester identique pour un virement sans
frais.

------------------------------------------------------------------------

## 10. Définition de la fin du projet

Le projet est terminé lorsque :

-   Les clients peuvent s'inscrire et être gérés
-   Les clients peuvent posséder plusieurs comptes
-   Les comptes épargne et courants respectent leurs règles
-   Les dépôts, retraits et virements fonctionnent correctement
-   Les transactions sont enregistrées et recherchables
-   Les données peuvent être sauvegardées et restaurées
-   L'authentification et les rôles fonctionnent dans la CLI
-   Le comportement principal est couvert par des tests
-   Le code est organisé selon les couches prévues
-   Le README explique comment compiler et lancer l'application

------------------------------------------------------------------------

## 11. Méthode de travail

Pour chaque phase :

1.  Lire les exigences techniques.
2.  Implémenter la tâche indépendamment.
3.  Comparer le code avec l'implémentation de référence.
4.  Exécuter les tests.
5.  Corriger les erreurs et refactoriser.
6.  Valider la phase avant de passer à la suivante.

Pour chaque tâche d'implémentation, le support d'apprentissage doit
inclure :

-   Exigences techniques détaillées
-   Concepts Java/POO concernés
-   Implémentation de référence correcte
-   Cas de test et comportement attendu
-   Revue et explication du code

------------------------------------------------------------------------

## 12. Limites importantes

Ce projet est une simulation pédagogique.

Il n'implémente pas la sécurité bancaire de production, la conformité
réglementaire, le traitement réel des paiements, les transactions de
base de données, le verrouillage distribué, un registre comptable
immuable de niveau audit ni une authentification de production
sécurisée.

Ne pas l'utiliser pour gérer de l'argent réel ou des données financières
réelles de clients.

------------------------------------------------------------------------

## 13. Démarrage

1.  Installer Java 21.
2.  Créer le projet `MiniBank`.
3.  Créer uniquement la structure nécessaire à la Phase 1.
4.  Implémenter `Customer.java`.
5.  Implémenter `DuplicateCustomerException.java`.
6.  Implémenter `CustomerRepository.java`.
7.  Tester les opérations client.
8.  Passer à la Phase 2 uniquement lorsque la Phase 1 fonctionne
    correctement.

**Premier objectif :** un client peut être créé, validé, stocké,
recherché, listé et supprimé via le repository.

------------------------------------------------------------------------

## 14. Feuille de route de la branche `functional`

Sur la branche `functional`, on suit une stratégie plus simple que celle
de la section 8 : d'abord une version **minimale qui fonctionne**, puis
**une seule fonctionnalité à la fois**.

Chaque phase suit la même routine :

``` text
petite modification → compiler → exécuter → commit → push
```

Après chaque push, les autres membres de l'équipe récupèrent les
changements avec `git pull` sur la branche `functional`.

### Phases terminées

-   [x] **Phase 1 --- Banque minimale** : `Customer`, `Account`, `Bank`,
    `Main` ; dépôt, retrait, virement.
-   [x] **Phase 2 --- Comptes courants et épargne** : `Account`
    abstraite, `CheckingAccount`, `SavingsAccount`, polymorphisme.

### Partie A --- Uniquement avec les notions déjà étudiées

#### Phase 3 --- Exceptions bancaires

-   [ ] Terminée
-   **Notion :** exceptions (exceptions vérifiées, `throws`,
    héritage des exceptions)
-   **Ajouter :** `exception/BankException` (classe parente),
    `InsufficientFundsException`, `InvalidAmountException`,
    `AccountNotFoundException`
-   **Modifier :** `Account` et `Bank` lèvent ces exceptions à la place
    de `IllegalArgumentException` ; `Main` attrape `BankException`
-   **Terminé quand :** un seul `catch (BankException e)` traite toutes
    les erreurs bancaires

#### Phase 4 --- Intérêts du compte épargne

-   [ ] Terminée
-   **Notion :** interfaces
-   **Ajouter :** `model/InterestBearing` avec `calculateInterest()` et
    `addInterest()`
-   **Modifier :** `SavingsAccount implements InterestBearing` ;
    `Bank.addInterest(number)` refuse les comptes courants
    (`instanceof`)
-   **Terminé quand :** un compte épargne de 1000 MAD à 0.02 reçoit
    20 MAD, et un compte courant est refusé

#### Phase 5 --- Validation et clôture des comptes

-   [ ] Terminée
-   **Notion :** encapsulation et règles sur l'état d'un objet
-   **Modifier :**
    -   `Customer` refuse un nom vide et un identifiant non positif
    -   `Account` reçoit `close()` et `isClosed()` ; un compte clôturé
        refuse toute opération ; un compte ne peut être clôturé que si
        son solde est 0
    -   Un virement vérifie les deux comptes **avant** de déplacer
        l'argent
-   **Terminé quand :** les opérations sur un compte clôturé sont
    refusées, et un virement échoué ne modifie rien

#### Phase 6 --- Stockage générique

-   [ ] Terminée
-   **Notions :** généricité, interfaces, `HashMap`
-   **Ajouter :** `model/Identifiable` (`getId()`) et
    `repository/Repository<T extends Identifiable>` avec `add`,
    `findById`, `findAll`, `remove`, `exists`
-   **Modifier :** `Customer` et `Account` implémentent `Identifiable` ;
    `Bank` utilise `Repository<Customer>` et `Repository<Account>` au
    lieu de deux listes
-   **Terminé quand :** les identifiants dupliqués sont refusés, un
    identifiant inconnu lève `NotFoundException`, et `findAll()` renvoie
    une copie

#### Phase 7 --- Historique des transactions

-   [ ] Terminée
-   **Notions :** classe immuable, `ArrayList`
-   **Ajouter :** `model/Transaction` (identifiant, type, montant,
    compte source, compte destination) avec uniquement des champs
    `final` et aucun setter
-   **Modifier :** `Bank` enregistre une transaction **uniquement après**
    un dépôt, un retrait, un virement ou un versement d'intérêts réussi ;
    ajouter `getHistory(accountNumber)`
-   **Terminé quand :** les opérations échouées n'enregistrent rien, et
    l'historique d'un compte liste ses opérations dans l'ordre

#### Phase 8 --- Gestion des clients

-   [ ] Terminée
-   **Notion :** collections (recherche et filtrage avec des boucles)
-   **Modifier :** `Bank` reçoit `findCustomer(id)`, `getAllCustomers()`,
    `renameCustomer(id, name)`, `getAccountsOf(customerId)` et
    `deleteCustomer(id)` (refusé tant que le client possède des
    comptes)
-   **Terminé quand :** un client peut posséder plusieurs comptes, et la
    suppression d'un client qui a des comptes est refusée

#### Phase 9 --- Menu en ligne de commande

-   [ ] Terminée
-   **Notions :** `Scanner`, boucles, gestion des saisies invalides
-   **Ajouter :** `ui/ConsoleMenu` avec des options numérotées pour
    toutes les fonctionnalités ci-dessus
-   **Modifier :** `Main` lance uniquement le menu ; la démonstration
    actuelle est déplacée dans `Demo.java`
-   **Terminé quand :** un utilisateur peut utiliser toute la banque au
    clavier, et une saisie comme `abc` ou un choix inconnu ne fait
    jamais planter l'application

**Après la phase 9, la version complète fonctionne.** C'est le bon
moment pour fusionner `functional` dans `main`.

### Partie B --- Nouvelles notions, une petite étape à la fois

| Phase | Fonctionnalité | Nouvelle notion | Terminée |
|---|---|---|---|
| 10 | `BigDecimal` à la place de `double` pour l'argent | Nombres décimaux exacts | ⬜ |
| 11 | Enums pour le type de compte, le statut et le type de transaction | `enum` | ⬜ |
| 12 | Date et heure de chaque transaction | `LocalDateTime` | ⬜ |
| 13 | Trier et rechercher les comptes et les clients | `Comparator` | ⬜ |
| 14 | `equals()` et `hashCode()` dans `Customer` et `Account` | Méthodes de `Object` | ⬜ |
| 15 | Sauvegarder et charger les données après un redémarrage | Entrées/sorties de fichiers | ⬜ |
| 16 | Tests automatisés | JUnit | ⬜ |
| 17 | Connexion avec les rôles client et administrateur | Contrôle d'accès | ⬜ |
