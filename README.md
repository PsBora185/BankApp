# Bank App — learning project

Author: Pranav Singh Bora

Short description
- A compact console-based Java banking application I built to learn and showcase core Java concepts: object-oriented design (OOP), Collections, Java Streams, and custom exceptions. The program implements basic banking operations (open account, deposit, withdraw, transfer) with a simple in-memory repository.

Why I built this
- To practice organizing code into layers (app/service/repository/entity/util), to apply OOP principles, and to use Collections and Streams practically.
- Good for freshers who want a real small project to practice and learn.

Key concepts demonstrated
- OOP: entities (`Account`, `User`, `Transaction`), encapsulation, and a service layer (`BankService`) that contains business logic.
- Collections: `HashMap` (in-memory repositories), `ArrayList` / `List` for transaction history, and use of `Optional` for safe lookups.
- Java Streams & common methods: used for filtering, sorting and collecting transaction lists. Common Stream methods shown in the codebase include `stream()`, `filter()`, `map()`, `sorted()`, `collect()`, `forEach()`, `findFirst()`, and `count()`.
- Custom exceptions: `ValidationException`, `AccountNotFoundException`, and `InsufficientFundsException` model domain errors and keep error handling explicit.
- Small validation as a @FunctionalInterface `src/util/Validation.java`.

Features
- Create an account (SAVINGS / CURRENT)
- Deposit money to an account
- Withdraw money (with insufficient funds check)
- Transfer money between accounts
- View account statements (transaction history)
- List and search accounts (by customer name)

Project layout (important files)
- `src/app/Bank.java` — main CLI entry and menu (run this)
- `src/entity/` — `Account.java`, `User.java`, `Transaction.java`, `Type.java`
- `src/service/` — `BankService.java` (interface)
- `src/service/impl/BankServiceImpl.java` — service implementation with the core logic
- `src/repository/` — `AccountRepo.java`, `TransactionRepo.java`, `UserRepo.java` (in-memory)
- `src/exceptions/` — `ValidationException.java`, `AccountNotFoundException.java`, `InsufficientFundsException.java`
- `src/util/Validation.java` — helper validation utilities

Requirements
- JDK 11 or newer
- (Optional) An IDE like IntelliJ IDEA or VS Code — useful for running and debugging

Usage (what to expect)
- When you run the app you see a menu: open account, deposit, withdraw, transfer, statement, list/search accounts, exit.
- The app uses an in-memory store (HashMaps), so data is not persisted between runs — good for learning and focusing on logic.

Note:
- This project is intentionally small and focused.
- It demonstrates layered design: separation of concerns between the CLI (`app`), business rules (`service`), and storage (`repository`).
- Streams are used to process transaction lists; Collections power the in-memory repos.
- Custom exceptions make business errors explicit and easy to test.

Small improvements I might add next
- Convert to a Maven or Gradle project and add unit tests (JUnit) for `BankServiceImpl`.
- Add persistence (simple file-based JSON or a small DB) so accounts survive across runs.
- Add concurrency controls if multiple threads will access accounts.

This is a good project to practice core java before moving to Spring boot.

Happy learning!
