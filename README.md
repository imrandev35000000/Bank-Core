# Mini Bank Engine --- Moteur bancaire

Petit système bancaire en Java, écrit pour mettre en pratique la
programmation orientée objet, les collections, les exceptions, la
généricité, les entrées/sorties, JDBC et JavaFX.

> **Type de projet :** simulation pédagogique\
> **Interfaces :** menu console et fenêtre JavaFX\
> **Stockage :** collections en mémoire, export en fichier texte,
> sauvegarde MySQL (JDBC)\
> **Devise :** MAD (dirham marocain)

------------------------------------------------------------------------

## Où chaque notion est appliquée

### Programmation orientée objet

| Notion | Où dans le code | Comment |
|---|---|---|
| Encapsulation | `model/` | Attributs `private` ; `balance` ne change que par `deposit()` / `withdraw()` |
| Héritage | `CheckingAccount`, `SavingsAccount` | Héritent de `Account` et réutilisent dépôt, retrait, clôture |
| Classe abstraite | `model/Account` | Non instanciable ; `getType()` est `abstract` |
| Polymorphisme | `Bank.getAccounts()`, `ConsoleMenu.listAccounts()` | Une `List<Account>` parcourue sans connaître le type réel |
| Interfaces | `Identifiable`, `InterestBearing` | `getId()` pour tous ; intérêts pour l'épargne seulement |
| `instanceof` | `Bank.addInterest()` | Vérifie avant de convertir en `InterestBearing` |
| `final` | Champs de `Transaction` | Une transaction est immuable |

### Collections

| Notion | Où dans le code | Comment |
|---|---|---|
| `Map` / `LinkedHashMap` | `Repository.items` | Recherche par identifiant |
| `List` / `ArrayList` | `Bank.transactions` | Historique des opérations |
| Filtrage par boucle | `getAccountsOf()`, `getHistory()` | Construit une nouvelle liste à partir d'une autre |
| Copie défensive | `findAll()`, `getAllTransactions()` | Renvoie `new ArrayList<>(...)` |

### Exceptions

| Notion | Où dans le code | Comment |
|---|---|---|
| Exceptions personnalisées | Package `exception/` | `BankException` et ses cinq filles |
| Hiérarchie | `catch (BankException e)` | Un seul `catch` pour les cinq types |
| `throw` / `throws` | `Account`, `Bank`, `Repository` | L'erreur remonte jusqu'à l'interface |
| Exception standard | `readInt()`, `BankApp` | `NumberFormatException` sur une saisie invalide |

### Généricité

| Notion | Où dans le code | Comment |
|---|---|---|
| Classe générique | `Repository<T>` | Un seul stockage pour `Customer` et `Account` |
| Borne de type | `<T extends Identifiable>` | Garantit que chaque élément a un `getId()` |
| Méthodes génériques | `add(T)`, `findById()`, `findAll()` | Aucun transtypage chez l'appelant |

### Entrées / Sorties

| Notion | Où dans le code | Comment |
|---|---|---|
| `Scanner` | `ConsoleMenu.readInt()`, `readDouble()` | Saisie clavier, `abc` est redemandé |
| `FileWriter` | `Bank.saveTransactionsToFile()` | Écrit les transactions dans un fichier texte |
| `IOException` | `ConsoleMenu.saveTransactions()` | Le menu continue si l'écriture échoue |

### Base de données (JDBC)

| Notion | Où dans le code | Comment |
|---|---|---|
| Pilote JDBC | `mysql-connector-j` | Ajouté au classpath du projet |
| `Connection` | `DriverManager.getConnection(url, user, password)` | `jdbc:mysql://localhost:3306/java_bank` |
| `Statement` | `BankDatabase.createTables()` | `CREATE TABLE IF NOT EXISTS` pour les trois tables |
| `PreparedStatement` | `saveCustomers()`, `saveAccounts()`, `saveTransactions()` | Paramètres `?` au lieu de concaténer du SQL |
| `executeUpdate()` | Les trois méthodes de sauvegarde | `REPLACE INTO` met à jour au lieu de dupliquer |
| `SQLException` | `ConsoleMenu.saveInDatabase()` | Le menu affiche l'erreur et continue |
| Fermeture | `close()` sur `Statement` et `Connection` | Libère la connexion après la sauvegarde |

Tables créées : `customers(id, name)`,
`accounts(number, type, owner_id, balance, closed)` et
`transactions(id, type, amount, from_account, to_account)`.
Le lien entre un compte et son client se fait par `owner_id`.

### JavaFX

| Notion | Où dans le code | Comment |
|---|---|---|
| `Application` | `ui/BankApp` | `launch()` appelle `start(Stage)` |
| `Stage` et `Scene` | `BankApp.start()` | Fenêtre de 300 x 450 |
| Composants | `TextField`, `Button`, `ListView`, `Label` | Saisie, boutons, liste des comptes, message |
| `VBox` | `BankApp.start()` | Empile les composants verticalement |
| Événements | `setOnAction(event -> ...)` | Ajouter un client, créer un compte, afficher les comptes |
| Réutilisation | `BankApp.setBank()` | La fenêtre partage le `Bank` du menu console |
