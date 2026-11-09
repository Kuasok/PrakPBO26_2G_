# LAPORAN JOBSHEET 11 — SOLID PRINCIPLE DAN COLLECTIONS

## Identitas

- **Nama** : Muhammad Ferdi Afiyanto
- **NIM** : 254107020122
- **Kelas** : 2G
- **Mata Kuliah** : Praktikum Pemrograman Berbasis Objek
- **Pertemuan** : 11
- **Materi** : SOLID Principle dan Java Collections Framework

Proyek yang dikerjakan adalah `bank-mini` pada folder
`Jobsheet11/pertemuan-11-starter/bank-mini-pertemuan-11-starter/`. Seluruh kelas berada di
package `id.ac.polinema` sesuai jobsheet.

---

# 1. Tujuan

1. Membangun Bank Mini dasar (`Customer`, `Account`, `SavingsAccount`, `CheckingAccount`, dan
   `Bank` berbasis array) sebagai titik awal sebelum menerapkan prinsip SOLID.
2. Mengganti array biasa dengan `ArrayList` dan `Map` dari Java Collections Framework, serta
   menjelaskan keuntungannya dibandingkan array.
3. Menerapkan Single Responsibility Principle dengan memisahkan tanggung jawab pencatatan
   transaksi ke kelas tersendiri.
4. Menerapkan Dependency Inversion Principle dengan membuat kelas bergantung pada interface,
   bukan pada implementasi konkret.
5. Menelusuri dan membuktikan Open/Closed Principle, Liskov Substitution Principle, dan
   Interface Segregation Principle lewat kode `Account` dan `Bank` yang dibangun pada
   Langkah 1 sampai 3.
6. Menambahkan subclass `Account` baru tanpa mengubah kode `Account` dan `Bank` yang sudah
   ada, sebagai bukti kelima prinsip SOLID bekerja bersama.

# 2. Dasar Teori Singkat

### Array dan keterbatasannya

Array menyimpan elemen bertipe sama dalam jumlah tetap yang ditentukan saat pembuatan
(`new Account[10]`). Dua kelemahannya di Bank Mini:

- **Kapasitas kaku.** Dibuat 10, hanya 10 rekening yang muat; dibuat 1000, sebagian besar
  memori terbuang.
- **Pencarian manual.** `findAccount()` memeriksa elemen satu per satu dengan indeks dan
  penghitung `count`. Semakin banyak rekening, semakin banyak pemeriksaan.

### Java Collections Framework

`java.util` menyediakan struktur data siap pakai yang ukurannya menyesuaikan otomatis:

| Kebutuhan | Kelas | Ciri |
|---|---|---|
| Daftar berurutan yang bisa bertambah | `ArrayList` | Ukuran otomatis, akses lewat indeks |
| Pasangan kunci–nilai, urutan penambahan dijaga | `LinkedHashMap` | `put`, `get`, `containsKey`; iterasi urut penambahan |
| Pasangan kunci–nilai, urutan tidak dijamin | `HashMap` | Paling cepat, urutan tidak tentu |

`Map` memakai kunci untuk mencari nilai, sehingga `findAccount()` cukup memanggil
`accounts.get(accountNumber)` — tidak ada perulangan. Pada Bank Mini, nomor rekening
menjadi kunci dan objek `Account` menjadi nilainya.

### Generics

Tulisan `<String, Account>` pada `Map<String, Account>` adalah *type parameter*. Compiler
memastikan kunci selalu `String` dan nilai selalu `Account`, sehingga kesalahan tipe
tertangkap saat kompilasi. Tanpa generics, kesalahan baru muncul sebagai
`ClassCastException` ketika program berjalan.

### Single Responsibility Principle (SRP)

Satu kelas sebaiknya punya satu tanggung jawab, yaitu satu alasan untuk berubah. Kelas yang
mencampur banyak tanggung jawab sulit dipahami, dan perubahan pada satu tanggung jawab
berisiko merusak yang lain. Karena itu pencatatan transaksi dipisah ke kelas `Transaction`,
bukan ditulis sebagai atribut tambahan di `Account` atau di `Bank`.

### enum

`enum` mendeklarasikan sekumpulan konstanta bernama yang jumlahnya tetap, misalnya
`TransactionType.DEPOSIT` dan `TransactionType.WITHDRAW`. Compiler menolak nilai di luar
konstanta itu. Sebaliknya, salah ketik `"WITHDRAWL"` pada `String` tetap lolos kompilasi dan
baru ketahuan setelah riwayat transaksi tidak masuk akal.

### Dependency Inversion Principle (DIP)

Kelas tingkat tinggi (pengatur alur, yaitu `Bank`) sebaiknya bergantung pada abstraksi
(interface `AccountRepository`), bukan pada kelas konkret (`InMemoryAccountRepository` atau
`Map`). Implementasi konkret dipilih di luar, yaitu di `Main`. Akibatnya penyimpanan bisa
diganti tanpa mengubah `Bank`.

### Open/Closed, Liskov Substitution, dan Interface Segregation

- **OCP** — kelas terbuka untuk diperluas (subclass baru) tetapi tertutup untuk diubah (kode
  lama tidak disentuh).
- **LSP** — subclass harus dapat menggantikan superclass di mana pun tanpa membuat program
  salah.
- **ISP** — interface sebaiknya kecil dan fokus, sehingga kelas tidak dipaksa mengisi method
  yang tidak relevan.

# 3. Struktur Proyek

```text
Jobsheet11/
├── pertemuan-11-starter/
│   └── bank-mini-pertemuan-11-starter/
│       ├── pom.xml
│       ├── src/main/java/id/ac/polinema/
│       │   ├── Customer.java
│       │   ├── InsufficientBalanceException.java
│       │   ├── Account.java
│       │   ├── InterestBearing.java
│       │   ├── SavingsAccount.java
│       │   ├── CheckingAccount.java
│       │   ├── BusinessAccount.java              # Tugas mandiri
│       │   ├── Bank.java
│       │   ├── TransactionType.java              # Langkah 5
│       │   ├── Transaction.java                  # Langkah 5
│       │   ├── AccountRepository.java            # Langkah 6
│       │   ├── InMemoryAccountRepository.java    # Langkah 6
│       │   └── Main.java
│       ├── build/                                # hasil kompilasi (tidak di-commit)
│       └── out/                                  # bukti output tiap langkah
├── laporan.md
└── README.md
```

Kompilasi dan eksekusi (Maven tidak tersedia di lingkungan praktikum, jadi memakai `javac`
seperti pada catatan jobsheet):

```bash
cd Jobsheet11/pertemuan-11-starter/bank-mini-pertemuan-11-starter
mkdir -p build
javac -d build $(find src -name "*.java")
java -cp build id.ac.polinema.Main
```

Proyek diuji dengan **OpenJDK 27** (`javac 27`). Seluruh kode hanya memakai fitur yang stabil
sejak Java 17 (`instanceof` pattern matching, `List`, `Map`, `LinkedHashMap`), sehingga
checkpoint jobsheet tetap terpenuhi.

Bukti output setiap langkah disimpan sebagai berkas teks hasil eksekusi terminal di `out/`:
`langkah3.txt`, `langkah4.txt`, `langkah5.txt`, `langkah6.txt`, `tugas.txt`, dan
`verifikasi-langkah7.txt`. Berkas-berkas ini adalah salinan apa adanya dari terminal, jadi
dapat ditampilkan sebagai bukti output (screenshot) saat pengumpulan.

---

# 4. Langkah 1–3 — Baseline Bank Mini

## 4.1 Kode Program

### `Customer.java`

```java
package id.ac.polinema;

public class Customer {
    private String name;
    private String phone;

    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
```

### `InsufficientBalanceException.java`

```java
package id.ac.polinema;

public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
```

### `Account.java` (versi baseline, sebelum Langkah 5)

```java
package id.ac.polinema;

public abstract class Account {
    private String accountNumber;
    private Customer owner;
    private double balance;

    public Account(String accountNumber, Customer owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean deposit(double amount, String note) {
        if (!deposit(amount)) {
            return false;
        }
        System.out.println(accountNumber + " deposit note: " + note);
        return true;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (!canWithdraw(amount)) {
            throw new InsufficientBalanceException(
                    accountNumber + ": insufficient balance for a withdrawal of " + amount);
        }
        balance -= amount;
    }

    protected boolean canWithdraw(double amount) {
        return amount > 0 && amount <= balance;
    }

    public void printInfo() {
        System.out.println(accountNumber + " - " + owner.getName() + " - balance: " + balance);
    }

    public abstract double monthlyFee();
}
```

### `InterestBearing.java`

```java
package id.ac.polinema;

public interface InterestBearing {
    void applyInterest();
}
```

### `SavingsAccount.java`

```java
package id.ac.polinema;

public class SavingsAccount extends Account implements InterestBearing {
    private static final double MINIMUM_BALANCE = 50000;
    private double interestRate;

    public SavingsAccount(String accountNumber, Customer owner, double balance, double interestRate) {
        super(accountNumber, owner, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return amount > 0 && (getBalance() - amount) >= MINIMUM_BALANCE;
    }

    @Override
    public double monthlyFee() {
        return 0;
    }

    @Override
    public void applyInterest() {
        double interest = getBalance() * interestRate;
        deposit(interest);
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Account type: Savings, interest rate: " + interestRate);
    }
}
```

### `CheckingAccount.java`

```java
package id.ac.polinema;

public class CheckingAccount extends Account {
    private static final double MONTHLY_FEE = 15000;
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, Customer owner, double balance, double overdraftLimit) {
        super(accountNumber, owner, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return amount > 0 && amount <= getBalance() + overdraftLimit;
    }

    @Override
    public double monthlyFee() {
        return MONTHLY_FEE;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Account type: Checking, overdraft limit: " + overdraftLimit);
    }
}
```

### `Bank.java` (versi baseline, array)

```java
package id.ac.polinema;

public class Bank {
    private Account[] accounts;
    private int count;

    public Bank(int capacity) {
        accounts = new Account[capacity];
        count = 0;
    }

    public boolean addAccount(Account account) {
        if (count >= accounts.length) {
            return false;
        }
        accounts[count] = account;
        count++;
        return true;
    }

    public Account findAccount(String accountNumber) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }
        return null;
    }

    public void printAllAccounts() {
        for (int i = 0; i < count; i++) {
            accounts[i].printInfo();
        }
    }

    public void printMonthlyFees() {
        for (int i = 0; i < count; i++) {
            System.out.println(accounts[i].getAccountNumber() + " fee: " + accounts[i].monthlyFee());
        }
    }

    public void processMonthEnd() {
        for (int i = 0; i < count; i++) {
            Account acc = accounts[i];
            if (acc instanceof InterestBearing bearing) {
                bearing.applyInterest();
                System.out.println(acc.getAccountNumber() + " interest applied, new balance: " + acc.getBalance());
            }
            System.out.println(acc.getAccountNumber() + " monthly fee: " + acc.monthlyFee());
        }
    }
}
```

### `Main.java` (versi baseline)

```java
package id.ac.polinema;

public class Main {
    public static void main(String[] args) {
        Customer customer1 = new Customer("Nadia", "0812-0000-0001");
        SavingsAccount acc1 = new SavingsAccount("A001", customer1, 500000, 0.01);

        Customer customer2 = new Customer("Sari", "0812-0000-0002");
        CheckingAccount acc2 = new CheckingAccount("A002", customer2, 200000, 50000);

        Customer customer3 = new Customer("Rian", "0812-0000-0003");
        SavingsAccount savings = new SavingsAccount("A003", customer3, 100000, 0.02);

        try {
            savings.withdraw(70000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        try {
            savings.withdraw(30000);
            System.out.println("Withdrawal succeeded, new balance: " + savings.getBalance());
        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        Bank bank = new Bank(10);
        bank.addAccount(acc1);
        bank.addAccount(acc2);
        bank.addAccount(savings);
        bank.processMonthEnd();
    }
}
```

## 4.2 Output Langkah 3 (`out/langkah3.txt`)

```text
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
```

Tujuh baris ini sama persis dengan checkpoint jobsheet. Alasan tiap baris:

- **Penarikan 70.000 ditolak.** Saldo A003 = 100.000; jika ditarik 70.000 sisanya 30.000,
  kurang dari `MINIMUM_BALANCE` 50.000, sehingga `canWithdraw()` bernilai `false` dan
  `withdraw()` melempar `InsufficientBalanceException`. Exception ditangkap di `Main`.
- **Penarikan 30.000 berhasil.** Sisa 70.000 masih di atas saldo minimum.
- **A001 dan A003 mendapat bunga** karena `SavingsAccount implements InterestBearing`:
  1% × 500.000 = 5.000 → 505.000, dan 2% × 70.000 = 1.400 → 71.400.
- **A002 tidak mendapat bunga** karena `CheckingAccount` bukan `InterestBearing`.
- **Biaya bulanan berbeda** (0,0 untuk tabungan; 15.000 untuk giro), padahal
  `processMonthEnd()` hanya memanggil satu baris `acc.monthlyFee()`.

✅ Checkpoint Langkah 3 tercapai: output tujuh baris identik dengan jobsheet. Output ini menjadi
acuan — perilaku tidak boleh berubah saat kode direstrukturisasi pada langkah berikutnya.

---

# 5. Langkah 4 — Bank Beralih dari Array ke Map

## 5.1 Kode Program

### `Bank.java` (setelah Langkah 4)

```java
package id.ac.polinema;

import java.util.LinkedHashMap;
import java.util.Map;

public class Bank {
    private Map<String, Account> accounts = new LinkedHashMap<>();

    public boolean addAccount(Account account) {
        if (accounts.containsKey(account.getAccountNumber())) {
            return false;
        }
        accounts.put(account.getAccountNumber(), account);
        return true;
    }

    public Account findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void printAllAccounts() {
        for (Account acc : accounts.values()) {
            acc.printInfo();
        }
    }

    public void printMonthlyFees() {
        for (Account acc : accounts.values()) {
            System.out.println(acc.getAccountNumber() + " fee: " + acc.monthlyFee());
        }
    }

    public void processMonthEnd() {
        for (Account acc : accounts.values()) {
            if (acc instanceof InterestBearing bearing) {
                bearing.applyInterest();
                System.out.println(acc.getAccountNumber() + " interest applied, new balance: " + acc.getBalance());
            }
            System.out.println(acc.getAccountNumber() + " monthly fee: " + acc.monthlyFee());
        }
    }
}
```

### `Main.java` (perubahan Langkah 4)

```java
Bank bank = new Bank();          // konstruktor tidak lagi memerlukan kapasitas
bank.addAccount(acc1);
bank.addAccount(acc2);
bank.addAccount(savings);
bank.processMonthEnd();
```

## 5.2 Output (`out/langkah4.txt`)

```text
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
```

## 5.3 Pembahasan

- **Output tidak berubah.** `diff out/langkah3.txt out/langkah4.txt` tidak menghasilkan
  perbedaan sama sekali; yang berubah hanya cara penyimpanan, bukan perilaku `Bank`.
- **`LinkedHashMap` menjaga urutan penambahan**, sehingga A001, A002, A003 tetap berurutan
  seperti pada array. Jika dipakai `HashMap`, urutan tampilan bisa berubah.
- **Pencarian menjadi langsung.** `findAccount()` memakai `accounts.get(...)`, bukan
  perulangan `for` dengan indeks; nomor rekening berfungsi sebagai kunci.
- **Tidak ada lagi batas kapasitas.** `addAccount()` tidak memiliki kondisi `count >=
  accounts.length`; rekening dapat terus ditambah. Pemeriksaan duplikat memakai
  `containsKey()`.
- **`accounts.values()` menggantikan perulangan indeks** pada `printAllAccounts()`,
  `printMonthlyFees()`, dan `processMonthEnd()`. Map tidak bisa di-foreach langsung, jadi
  harus lewat `values()`.

✅ Checkpoint Langkah 4 tercapai: output sama dengan Langkah 3.

---

# 6. Langkah 5 — Transaction dan Single Responsibility Principle

## 6.1 Kode Program

### `TransactionType.java`

```java
package id.ac.polinema;

public enum TransactionType {
    DEPOSIT, WITHDRAW
}
```

### `Transaction.java`

```java
package id.ac.polinema;

public class Transaction {
    private TransactionType type;
    private double amount;

    public Transaction(TransactionType type, double amount) {
        this.type = type;
        this.amount = amount;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return type + " " + amount;
    }
}
```

### `Account.java` (setelah Langkah 5)

```java
package id.ac.polinema;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private String accountNumber;
    private Customer owner;
    private double balance;
    private List<Transaction> history = new ArrayList<>();

    public Account(String accountNumber, Customer owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getHistory() {
        return history;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        history.add(new Transaction(TransactionType.DEPOSIT, amount));
        return true;
    }

    public boolean deposit(double amount, String note) {
        if (!deposit(amount)) {
            return false;
        }
        System.out.println(accountNumber + " deposit note: " + note);
        return true;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (!canWithdraw(amount)) {
            throw new InsufficientBalanceException(
                    accountNumber + ": insufficient balance for a withdrawal of " + amount);
        }
        balance -= amount;
        history.add(new Transaction(TransactionType.WITHDRAW, amount));
    }

    protected boolean canWithdraw(double amount) {
        return amount > 0 && amount <= balance;
    }

    public void printInfo() {
        System.out.println(accountNumber + " - " + owner.getName() + " - balance: " + balance);
    }

    public abstract double monthlyFee();
}
```

### `Bank.java` — tambahan `printHistory()`

```java
public void printHistory(String accountNumber) {
    Account acc = findAccount(accountNumber);
    if (acc == null) {
        System.out.println("Account not found: " + accountNumber);
        return;
    }
    for (Transaction t : acc.getHistory()) {
        System.out.println(accountNumber + " " + t);
    }
}
```

### `Main.java` — tambahan pemanggilan

```java
bank.processMonthEnd();

bank.printHistory("A003");
```

## 6.2 Output (`out/langkah5.txt`)

```text
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
A003 WITHDRAW 30000.0
A003 DEPOSIT 1400.0
```

## 6.3 Pembahasan

- **Tujuh baris pertama tetap sama** dengan Langkah 3 dan 4; dua baris terakhir adalah
  riwayat A003.
- **Penarikan 70.000 tidak tercatat.** `history.add(...)` baru dijalankan setelah validasi
  `canWithdraw()` berhasil, sehingga transaksi yang ditolak tidak masuk riwayat.
- **Penarikan 30.000 tercatat sebagai `WITHDRAW`.**
- **Bunga tercatat sebagai `DEPOSIT 1400.0`**, karena `SavingsAccount.applyInterest()`
  menyetor bunga lewat `deposit()` (2% × 70.000 = 1.400), bukan mengubah saldo langsung.
  Efek sampingnya: seluruh mutasi tetap tercatat di satu tempat.
- **SRP terlihat dari pembagian tanggung jawab:** `Transaction` hanya mewakili satu transaksi
  (tipe + nominal + cara mencetaknya), `Account` hanya mencatat transaksi miliknya, dan
  `Bank` hanya menampilkan riwayat lewat `printHistory()` tanpa tahu isi `Transaction`.
- **`enum` mencegah salah ketik tipe transaksi.** `TransactionType.WITHDRAW` diperiksa
  compiler; `"WITHDRAWL"` sebagai `String` tidak akan diperiksa.

✅ Checkpoint Langkah 5 tercapai: tujuh baris lama tetap sama, diikuti
`A003 WITHDRAW 30000.0` dan `A003 DEPOSIT 1400.0`.

---

# 7. Langkah 6 — AccountRepository dan Dependency Inversion Principle

## 7.1 Kode Program

### `AccountRepository.java`

```java
package id.ac.polinema;

import java.util.Collection;

public interface AccountRepository {
    void save(Account account);

    Account findByNumber(String accountNumber);

    Collection<Account> findAll();
}
```

### `InMemoryAccountRepository.java`

```java
package id.ac.polinema;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class InMemoryAccountRepository implements AccountRepository {
    private Map<String, Account> accounts = new LinkedHashMap<>();

    @Override
    public void save(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    @Override
    public Account findByNumber(String accountNumber) {
        return accounts.get(accountNumber);
    }

    @Override
    public Collection<Account> findAll() {
        return accounts.values();
    }
}
```

### `Bank.java` (setelah Langkah 6, versi final)

```java
package id.ac.polinema;

public class Bank {
    private AccountRepository repository;

    public Bank(AccountRepository repository) {
        this.repository = repository;
    }

    public boolean addAccount(Account account) {
        if (repository.findByNumber(account.getAccountNumber()) != null) {
            return false;
        }
        repository.save(account);
        return true;
    }

    public Account findAccount(String accountNumber) {
        return repository.findByNumber(accountNumber);
    }

    public void printAllAccounts() {
        for (Account acc : repository.findAll()) {
            acc.printInfo();
        }
    }

    public void printMonthlyFees() {
        for (Account acc : repository.findAll()) {
            System.out.println(acc.getAccountNumber() + " fee: " + acc.monthlyFee());
        }
    }

    public void processMonthEnd() {
        for (Account acc : repository.findAll()) {
            if (acc instanceof InterestBearing bearing) {
                bearing.applyInterest();
                System.out.println(acc.getAccountNumber() + " interest applied, new balance: " + acc.getBalance());
            }
            System.out.println(acc.getAccountNumber() + " monthly fee: " + acc.monthlyFee());
        }
    }

    public void printHistory(String accountNumber) {
        Account acc = findAccount(accountNumber);
        if (acc == null) {
            System.out.println("Account not found: " + accountNumber);
            return;
        }
        for (Transaction t : acc.getHistory()) {
            System.out.println(accountNumber + " " + t);
        }
    }
}
```

### `Main.java` (perubahan Langkah 6)

```java
Bank bank = new Bank(new InMemoryAccountRepository());
```

## 7.2 Output (`out/langkah6.txt`)

```text
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
A003 WITHDRAW 30000.0
A003 DEPOSIT 1400.0
```

## 7.3 Pembahasan

- **Output identik dengan Langkah 5.** `diff out/langkah5.txt out/langkah6.txt` kosong; yang
  berganti hanya cara penyimpanan.
- **`Bank` tidak lagi mengetahui `Map`.** Ia hanya memanggil `save()`, `findByNumber()`, dan
  `findAll()` milik interface. Kata `Map` maupun `LinkedHashMap` tidak muncul di `Bank.java`.
- **Implementasi dipilih di `Main`** (*composition root*): `new Bank(new
  InMemoryAccountRepository())`. Inilah DIP — kelas tingkat tinggi bergantung pada abstraksi,
  sedangkan kelas tingkat rendah mengimplementasikan abstraksi itu.
- **`printHistory()` tidak diubah**, karena sejak awal ia memakai `findAccount()`, bukan
  mengakses `Map` langsung. Perubahan penyimpanan tidak merambat ke method ini.
- **Interface sengaja tidak generik** (`Repository<T>`) karena Bank Mini baru menyimpan satu
  jenis data, yaitu `Account`; generik baru bermanfaat bila ada beberapa jenis entitas.

✅ Checkpoint Langkah 6 tercapai: output sama dengan Langkah 5.

---

# 8. Langkah 7 — Menelusuri OCP, LSP, dan ISP

## 8.1 Open/Closed Principle (7a)

Mencari nama kelas konkret di `Account.java` dan `Bank.java`:

```text
$ grep -n "SavingsAccount\|CheckingAccount" \
      src/main/java/id/ac/polinema/Account.java src/main/java/id/ac/polinema/Bank.java
(tidak ada keluaran — exit status 1)
```

✅ Checkpoint 7a tercapai: **tidak ada satu pun kemunculan** `SavingsAccount` maupun
`CheckingAccount` di kedua berkas. Aturan penarikan tabungan (menahan saldo minimum) dan giro
(mengizinkan overdraft) hanya ditulis lewat override `canWithdraw()`. Menambah jenis rekening
berarti menambah berkas baru, bukan mengubah `Account` atau `Bank` — kelas tertutup untuk
diubah, terbuka untuk diperluas.

## 8.2 Liskov Substitution Principle (7b)

`processMonthEnd()` memanggil `acc.monthlyFee()` satu kali lewat tipe `Account`, tanpa
`if/else` per jenis rekening. Hasilnya dari `out/langkah6.txt`:

```text
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 monthly fee: 0.0
```

✅ Checkpoint 7b tercapai: A001 dan A003 (`SavingsAccount`) menghasilkan 0.0, sedangkan A002
(`CheckingAccount`) menghasilkan 15000.0, padahal pemanggilnya sama. Kedua subclass
menggantikan `Account` tanpa membuat program salah — inilah LSP. Hal yang sama berlaku untuk
`printInfo()` dan `canWithdraw()`: `Bank` memanggil versi `Account`, dan subclass menjawab
dengan aturannya sendiri.

## 8.3 Interface Segregation Principle (7c)

```text
$ grep -n "InterestBearing" src/main/java/id/ac/polinema/CheckingAccount.java
(tidak ada keluaran — exit status 1)

$ grep -rn "implements InterestBearing" src/main/java/id/ac/polinema/
src/main/java/id/ac/polinema/SavingsAccount.java:3:public class SavingsAccount extends Account implements InterestBearing {
```

✅ Checkpoint 7c tercapai: `InterestBearing` muncul di `SavingsAccount.java` (pada baris
`implements`), tetapi tidak muncul sama sekali di `CheckingAccount.java`. `CheckingAccount`
tidak dipaksa mengimplementasikan `applyInterest()` yang tidak masuk akal baginya, karena
interface itu hanya berisi satu method yang fokus.

## 8.4 Ringkasan Bukti

| Prinsip | Bukti pada kode | Bukti pada output |
|---|---|---|
| SRP | `Transaction` hanya mewakili satu transaksi; `Account` mencatat riwayat; `Bank` menampilkan | riwayat A003 terpisah dari saldo |
| OCP | tidak ada nama subclass di `Account.java`/`Bank.java`; aturan ditulis lewat override | penarikan 70.000 ditolak, 30.000 diterima, tanpa cabang di `Account` |
| LSP | `acc.monthlyFee()`, `acc.printInfo()`, `canWithdraw()` dipanggil lewat tipe `Account` | biaya 0.0 vs 15000.0 dari satu baris pemanggilan |
| ISP | `InterestBearing` hanya satu method dan hanya dipakai `SavingsAccount` | hanya A001/A003 yang mendapat baris bunga |
| DIP | `Bank` bergantung pada `AccountRepository`; implementasi dibuat di `Main` | output tidak berubah saat penyimpanan diganti |

---

# 9. Tugas Mandiri — BusinessAccount

## 9.1 Kode Program

### `BusinessAccount.java`

```java
package id.ac.polinema;

public class BusinessAccount extends Account {
    private static final double MINIMUM_BALANCE = 1000000;

    public BusinessAccount(String accountNumber, Customer owner, double balance) {
        super(accountNumber, owner, balance);
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return amount > 0 && (getBalance() - amount) >= MINIMUM_BALANCE;
    }

    @Override
    public double monthlyFee() {
        return 0;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Account type: Business, minimum balance: " + MINIMUM_BALANCE);
    }
}
```

### `Main.java` (setelah tugas)

```java
package id.ac.polinema;

public class Main {
    public static void main(String[] args) {
        Customer customer1 = new Customer("Nadia", "0812-0000-0001");
        SavingsAccount acc1 = new SavingsAccount("A001", customer1, 500000, 0.01);

        Customer customer2 = new Customer("Sari", "0812-0000-0002");
        CheckingAccount acc2 = new CheckingAccount("A002", customer2, 200000, 50000);

        Customer customer3 = new Customer("Rian", "0812-0000-0003");
        SavingsAccount savings = new SavingsAccount("A003", customer3, 100000, 0.02);

        try {
            savings.withdraw(70000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        try {
            savings.withdraw(30000);
            System.out.println("Withdrawal succeeded, new balance: " + savings.getBalance());
        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        Customer customer4 = new Customer("Budi", "0812-0000-0004");
        BusinessAccount business = new BusinessAccount("A004", customer4, 2000000);

        Bank bank = new Bank(new InMemoryAccountRepository());
        bank.addAccount(acc1);
        bank.addAccount(acc2);
        bank.addAccount(savings);
        bank.addAccount(business);
        bank.processMonthEnd();
        bank.printAllAccounts();

        bank.printHistory("A003");
    }
}
```

`Account.java` dan `Bank.java` **tidak diubah satu baris pun** untuk tugas ini.

## 9.2 Output (`out/tugas.txt`)

```text
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
A004 monthly fee: 0.0
A001 - Nadia - balance: 505000.0
Account type: Savings, interest rate: 0.01
A002 - Sari - balance: 200000.0
Account type: Checking, overdraft limit: 50000.0
A003 - Rian - balance: 71400.0
Account type: Savings, interest rate: 0.02
A004 - Budi - balance: 2000000.0
Account type: Business, minimum balance: 1000000.0
A003 WITHDRAW 30000.0
A003 DEPOSIT 1400.0
```

## 9.3 Pembuktian Checkpoint Tugas

**(Open/Closed + Liskov Substitution)** Baris `A004 monthly fee: 0.0` muncul di antara baris
`processMonthEnd()` yang lain, yaitu tepat setelah `A003 monthly fee: 0.0`. Artinya `Bank`
memproses `BusinessAccount` lewat jalur yang sama tanpa tahu kelasnya. Pada
`printAllAccounts()`, `A004 - Budi - balance: 2000000.0` diikuti
`Account type: Business, minimum balance: 1000000.0`, persis seperti `SavingsAccount` dan
`CheckingAccount` diproses sebelumnya:

```text
A003 - Rian - balance: 71400.0
Account type: Savings, interest rate: 0.02
A004 - Budi - balance: 2000000.0
Account type: Business, minimum balance: 1000000.0
```

**(Interface Segregation)** Tidak ada baris `A004 interest applied` pada output, sebab
`BusinessAccount` tidak meng-implement `InterestBearing`. Pemeriksaan pendukung:

```text
$ grep -n "InterestBearing" src/main/java/id/ac/polinema/BusinessAccount.java
(tidak ada keluaran)
$ grep -n "A004 interest" out/tugas.txt
(tidak ada keluaran)
```

Pemeriksaan tambahan bahwa `Account.java` dan `Bank.java` tidak menyebut kelas konkret:

```text
$ grep -n "SavingsAccount\|CheckingAccount\|BusinessAccount" \
      src/main/java/id/ac/polinema/Account.java src/main/java/id/ac/polinema/Bank.java
(tidak ada keluaran)
```

## 9.4 Jawaban Pertanyaan

### (a) Prinsip SOLID mana yang dibuktikan oleh fakta bahwa `Account.java` dan `Bank.java` tidak berubah setelah `BusinessAccount` ditambahkan? Jelaskan.

Yang paling langsung dibuktikan adalah **Open/Closed Principle**. `BusinessAccount` memperluas
perilaku sistem lewat subclass baru (`extends Account`), sedangkan `Account` dan `Bank` tetap
tertutup untuk diubah karena keduanya hanya bekerja dengan tipe abstrak `Account` dan
memanggil method polimorfik (`canWithdraw()`, `monthlyFee()`, `printInfo()`). Fakta itu
sekaligus membuktikan **Liskov Substitution Principle**: `BusinessAccount` dapat menggantikan
`Account` di `repository.findAll()` dan `processMonthEnd()` tanpa mengubah hasil pemrosesan
rekening lain, sehingga subclass benar-benar *substitutable*.

### (b) `processMonthEnd()` memakai `instanceof InterestBearing`, bukan `instanceof SavingsAccount`. Mengapa `BusinessAccount` otomatis diperlakukan benar (tidak dikenai bunga) tanpa `Bank` perlu tahu apa pun tentang keberadaannya?

`instanceof InterestBearing` memeriksa **kemampuan** yang dimiliki objek, bukan identitas
kelasnya. Karena `BusinessAccount` tidak meng-implement `InterestBearing`, hasil pemeriksaan
bernilai `false`, sehingga blok `applyInterest()` dilewati dan hanya biaya bulanan yang
dicetak. `Bank` tidak perlu menyebut nama `BusinessAccount` sama sekali: aturan "hanya rekening
yang berbunga yang dikenai bunga" sudah diwakili oleh interface kecil itu (ISP), dan
pemeriksaan terhadap interface lebih stabil daripada pemeriksaan terhadap kelas konkret (OCP).

### (c) Jika `InMemoryAccountRepository` diganti kelas lain yang menyimpan ke database, mengapa `Bank.java` tidak perlu diubah, dan prinsip apa yang membuatnya mungkin?

`Bank` hanya memegang referensi bertipe `AccountRepository` dan hanya memanggil `save()`,
`findByNumber()`, serta `findAll()`, sehingga ia tidak tahu (dan tidak peduli) apakah datanya
disimpan di `Map` atau di database. Kelas repository baru cukup meng-implements
`AccountRepository` dengan kontrak yang sama, lalu `Main` yang memilih implementasinya lewat
`new Bank(new DatabaseAccountRepository())`. Inilah **Dependency Inversion Principle**: kelas
tingkat tinggi bergantung pada abstraksi, bukan pada detail implementasi, sehingga detail
tersebut dapat diganti tanpa menyentuh `Bank`.

## 9.5 UML Akhir

```mermaid
classDiagram
    class Customer {
        -String name
        -String phone
        +getName() String
        +getPhone() String
    }

    class Account {
        <<abstract>>
        -String accountNumber
        -Customer owner
        -double balance
        -List~Transaction~ history
        +deposit(amount) boolean
        +deposit(amount, note) boolean
        +withdraw(amount) void
        #canWithdraw(amount) boolean
        +printInfo() void
        +monthlyFee()* double
        +getHistory() List~Transaction~
    }

    class SavingsAccount {
        -double interestRate
        #canWithdraw(amount) boolean
        +monthlyFee() double
        +applyInterest() void
    }

    class CheckingAccount {
        -double overdraftLimit
        #canWithdraw(amount) boolean
        +monthlyFee() double
    }

    class BusinessAccount {
        -MINIMUM_BALANCE = 1000000
        #canWithdraw(amount) boolean
        +monthlyFee() double
    }

    class InterestBearing {
        <<interface>>
        +applyInterest() void
    }

    class Transaction {
        -TransactionType type
        -double amount
        +toString() String
    }

    class TransactionType {
        <<enumeration>>
        DEPOSIT
        WITHDRAW
    }

    class AccountRepository {
        <<interface>>
        +save(account) void
        +findByNumber(accountNumber) Account
        +findAll() Collection~Account~
    }

    class InMemoryAccountRepository {
        -Map~String, Account~ accounts
    }

    class Bank {
        -AccountRepository repository
        +addAccount(account) boolean
        +findAccount(accountNumber) Account
        +printAllAccounts() void
        +processMonthEnd() void
        +printHistory(accountNumber) void
    }

    Account <|-- SavingsAccount
    Account <|-- CheckingAccount
    Account <|-- BusinessAccount
    InterestBearing <|.. SavingsAccount
    Account --> Customer
    Account "1" o-- "*" Transaction
    Transaction --> TransactionType
    AccountRepository <|.. InMemoryAccountRepository
    Bank --> AccountRepository
```

Keterangan notasi: garis segitiga kosong penuh = `extends`; garis putus-putus = `implements`;
`o--` = composition (satu `Account` memiliki banyak `Transaction`).

---

# 10. Kesimpulan

1. `Java Collections Framework` menghilangkan dua kelemahan array pada Bank Mini: kapasitas
   tetap digantikan `LinkedHashMap` yang tumbuh otomatis, dan pencarian satu per satu
   digantikan `get(kunci)`. Karena `LinkedHashMap` menjaga urutan penambahan, output program
   tetap sama persis setelah konversi.
2. **Generics** (`Map<String, Account>`, `List<Transaction>`) memindahkan pemeriksaan tipe ke
   waktu kompilasi, sehingga kesalahan seperti menyimpan `Customer` ke daftar rekening
   langsung ditolak compiler, bukan menjadi `ClassCastException` saat berjalan.
3. **Single Responsibility Principle** diterapkan dengan memisahkan `Transaction` (mewakili
   satu transaksi), `TransactionType` (enum tipe yang valid), `Account` (pemilik riwayat), dan
   `Bank` (menampilkan riwayat). Pencatatan hanya terjadi setelah validasi berhasil, sehingga
   penarikan yang ditolak tidak masuk riwayat.
4. **Dependency Inversion Principle** diterapkan dengan `AccountRepository` sebagai abstraksi.
   `Bank` tidak lagi mengetahui `Map`; implementasi `InMemoryAccountRepository` dipilih di
   `Main`. Pergantian ke penyimpanan database nanti hanya menambah kelas baru.
5. **Open/Closed Principle** terbukti karena tidak ada nama kelas konkret di `Account.java`
   maupun `Bank.java` (diverifikasi dengan `grep`), sedangkan aturan baru cukup ditulis lewat
   override `canWithdraw()`, `monthlyFee()`, dan `printInfo()`.
6. **Liskov Substitution Principle** terbukti dari satu baris `acc.monthlyFee()` yang
   menghasilkan 0.0 untuk tabungan dan 15000.0 untuk giro, serta dari `BusinessAccount` yang
   masuk ke `processMonthEnd()` tanpa mengubah hasil rekening lain.
7. **Interface Segregation Principle** terbukti karena `InterestBearing` hanya berisi satu
   method dan hanya dipasang pada `SavingsAccount`; `CheckingAccount` dan `BusinessAccount`
   tidak dipaksa mengisi `applyInterest()`, sehingga tidak pernah muncul baris bunga untuk
   rekening yang tidak berbunga.
8. Tugas mandiri berhasil: `BusinessAccount` (saldo minimum Rp 1.000.000, tanpa bunga, biaya
   bulanan 0) didaftarkan ke `Bank` tanpa mengubah `Account.java` dan `Bank.java`. Output
   menunjukkan `A004 monthly fee: 0.0`, `A004 - Budi - balance: 2000000.0` diikuti
   `Account type: Business`, dan tidak ada baris `A004 interest applied`.
9. Kesimpulannya, kelima prinsip SOLID bukan hafalan terpisah, melainkan satu rangkaian:
   tanggung jawab dipisah (SRP), kemampuan khusus dijadikan interface kecil (ISP), kelas
   bergantung pada abstraksi (DIP), sehingga subclass baru dapat ditambahkan (OCP) dan
   menggantikan induknya dengan aman (LSP).
