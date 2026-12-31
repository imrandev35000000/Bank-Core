# Mini Bank Engine --- Moteur bancaire

Petit système bancaire en Java avec interface en ligne de commande
(CLI), conçu pour pratiquer Java, la programmation orientée objet (POO),
l'architecture logicielle, les collections, les exceptions, les tests et
la persistance des données.

> **Type de projet :** simulation pédagogique\
> **Interface :** ligne de commande (CLI)\
> **Stockage initial :** collections Java en mémoire\
> **Devise :** MAD (dirham marocain)\
> **Méthode :** implémentation progressive, une fonctionnalité à la fois

------------------------------------------------------------------------

## Où chaque notion est appliquée

Ce tableau indique, pour chaque notion vue en cours, l'endroit exact du
code où elle est utilisée.

### Programmation orientée objet

| Notion | Où dans le projet | Comment |
|---|---|---|
| Classes et objets | `model/Customer`, `model/Account`, `model/Transaction` | Chaque notion bancaire devient un objet qui porte ses données et ses méthodes |
| Encapsulation | Tous les attributs de `model/` | Attributs `private`, lecture par getters ; `balance` ne change que par `deposit()` et `withdraw()`, jamais directement |
| Constructeurs | `Customer(int, String)`, `Account(int, Customer)` | Les données sont validées dès la création : un client sans nom est refusé |
| Héritage | `CheckingAccount extends Account`, `SavingsAccount extends Account` | Les deux types de comptes réutilisent `deposit()`, `withdraw()`, `close()` sans réécrire le code |
| Classe abstraite | `model/Account` | `Account` ne peut pas être instanciée seule ; `getType()` est déclarée `abstract`, donc chaque fille doit la définir |
| Polymorphisme | `Bank.getAccounts()` renvoie `List<Account>`, parcourue dans `ConsoleMenu.listAccounts()` | La boucle appelle `toString()` sans savoir si le compte est courant ou épargne ; chaque objet répond selon sa classe réelle |
| Redéfinition (`@Override`) | `getType()` dans les deux comptes, `toString()` dans `SavingsAccount` | `SavingsAccount.toString()` appelle `super.toString()` puis ajoute le taux |
| Interfaces | `model/Identifiable`, `model/InterestBearing` | `Identifiable` impose `getId()` à `Customer` et `Account` ; `InterestBearing` n'est implémentée que par `SavingsAccount` |
| `instanceof` et transtypage | `Bank.addInterest()` | Vérifie `account instanceof InterestBearing` avant de convertir, sinon lève une exception |
| Mot-clé `final` | Champs de `model/Transaction` | Une transaction enregistrée ne peut plus être modifiée |

### Collections

| Notion | Où dans le projet | Comment |
|---|---|---|
| `Map` et `LinkedHashMap` | `Repository.items` | `Map<Integer, T>` : recherche directe par identifiant, dans l'ordre d'insertion |
| `List` et `ArrayList` | `Bank.transactions`, `Repository.findAll()` | Historique des transactions et listes renvoyées à l'appelant |
| Parcours (`for each`) | `ConsoleMenu.listAccounts()`, `listCustomers()` | Affiche tous les éléments d'une collection |
| Filtrage par boucle | `Bank.getAccountsOf()`, `Bank.getHistory()` | Parcourt une liste et en construit une nouvelle avec les éléments qui correspondent |
| Copie défensive | `Repository.findAll()`, `Bank.getAllTransactions()` | Renvoie un `new ArrayList<>(...)` pour que l'appelant ne modifie pas les données internes |
| Méthodes de `Map` | `Repository.add()`, `findById()`, `remove()`, `exists()` | `containsKey()`, `put()`, `get()`, `remove()`, `values()` |

### Exceptions

| Notion | Où dans le projet | Comment |
|---|---|---|
| Exceptions personnalisées | Package `exception/` | `BankException` est la classe mère ; `NotFoundException`, `InsufficientFundsException`, `AccountClosedException`, `InvalidAmountException` et `InvalidDataException` en héritent |
| Hiérarchie d'exceptions | `catch (BankException e)` dans `ConsoleMenu.start()` | Un seul `catch` attrape les cinq types grâce à l'héritage |
| Propagation (`throws`) | `Bank`, `Account`, `Repository` | L'erreur remonte de la couche modèle jusqu'à l'interface, qui seule affiche le message |
| Lever une exception (`throw`) | `Account.deposit()`, `withdraw()`, `close()` | Refuse un montant négatif, un solde insuffisant ou un compte déjà clôturé |
| Capture et affichage | `ConsoleMenu.start()`, `BankApp` | L'application affiche « Error: ... » et continue de tourner au lieu de planter |
| Exception standard | `ConsoleMenu.readInt()`, `BankApp.createAccount()` | `NumberFormatException` attrapée quand l'utilisateur tape du texte à la place d'un nombre |

### Généricité

| Notion | Où dans le projet | Comment |
|---|---|---|
| Classe générique | `repository/Repository<T>` | Une seule classe de stockage sert pour les clients **et** pour les comptes |
| Instanciation du type | `Bank.customers`, `Bank.accounts` | `Repository<Customer>` et `Repository<Account>` : le même code, deux types différents |
| Borne de type | `Repository<T extends Identifiable>` | Garantit que tout élément stocké sait donner son `getId()`, donc peut servir de clé |
| Méthodes génériques | `add(T item)`, `findById(int)` qui renvoie `T`, `findAll()` qui renvoie `List<T>` | Aucun transtypage n'est nécessaire chez l'appelant |
| Collection générique | `Map<Integer, T>`, `List<T>` | Le type des éléments est vérifié à la compilation |

### Entrées / Sorties

| Notion | Où dans le projet | Comment |
|---|---|---|
| Lecture au clavier | `ConsoleMenu.readText()`, `readInt()`, `readDouble()` | `Scanner` sur `System.in` ; une saisie comme `abc` est redemandée au lieu de faire planter le programme |
| Affichage console | `ConsoleMenu.printMenu()` et toutes les méthodes du menu | `System.out.println()` |
| Choix du menu | `ConsoleMenu.handle()` | `switch` qui dirige le choix vers la bonne méthode |
| Écriture dans un fichier | `Bank.saveTransactionsToFile()` | `FileWriter` écrit toutes les transactions dans un fichier texte, puis `close()` |
| Gestion de `IOException` | `ConsoleMenu.saveTransactions()` | Si le fichier ne peut pas être écrit, le menu affiche l'erreur et continue |

### JavaFX

| Notion | Où dans le projet | Comment |
|---|---|---|
| Classe `Application` | `ui/BankApp extends Application` | `main()` appelle `launch()`, qui appelle `start(Stage)` |
| Fenêtre (`Stage` et `Scene`) | `BankApp.start()` | `stage.setScene(new Scene(root, 300, 450))` puis `stage.show()` |
| Composants | `TextField`, `Button`, `ListView`, `Label` | Saisie du nom et de l'identifiant, boutons d'action, liste des comptes, message en bas |
| Disposition | `VBox` | Les composants sont empilés verticalement, dans l'ordre des `getChildren().add(...)` |
| Événements | `button.setOnAction(event -> ...)` | Chaque bouton appelle une méthode : `addCustomer()`, `createAccount()`, `showAccounts()` |
| Mise à jour de l'affichage | `accountList.getItems()`, `messageLabel.setText()` | La liste est vidée puis remplie à nouveau ; le label affiche la confirmation ou l'erreur |
| Réutilisation de la logique | `BankApp` utilise `service/Bank` | L'interface graphique ne contient aucune règle bancaire : elle appelle les mêmes méthodes que le menu console |

### Les trois piliers, en une phrase chacun

-   **Encapsulation :** on ne peut pas écrire `account.balance = 1000000`
    ; il faut passer par `deposit()`, qui refuse les montants négatifs et
    les comptes clôturés.
-   **Héritage :** `CheckingAccount` et `SavingsAccount` ne contiennent
    presque rien, car tout le travail commun est déjà dans `Account`.
-   **Polymorphisme :** `Bank` et `ConsoleMenu` ne manipulent que des
    `Account` ; ajouter un troisième type de compte ne demanderait
    aucune modification dans ces deux classes.
