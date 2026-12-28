# deSort

A relational database management system being built
from scratch in Java 21.

## Project Overview

deSort is an experimental relational database engine
designed to explore database internals, storage systems,
query processing, concurrency and transaction management.

The core database components will be implemented without
relying on an existing database engine.

## Project Status

Currently under active development.

### Implemented

- Maven multi-module architecture
- CLI application entry point
- Executable JAR packaging
- JUnit 5 testing infrastructure
- CLI welcome message unit test

### Planned Features

- Interactive SQL shell
- Custom binary storage engine
- 8 KB slotted pages
- B+ Tree indexing
- SQL lexer and parser
- Volcano query execution engine
- Write-Ahead Logging (WAL)
- Multi-Version Concurrency Control (MVCC)
- Transaction management
- Crash recovery
- TCP-based client-server architecture
- JDBC, Python and Node.js drivers
- deSort Studio desktop application

## Technology Stack

| Component | Technology |
|-----------|------------|
| Language | Java 21 |
| Build Tool | Apache Maven |
| Testing | JUnit 5 |
| Test Runner | Maven Surefire |
| Development Environment | Ubuntu 24.04, WSL2 |
| Editor | VS Code |
| Version Control | Git |

## Getting Started

### Prerequisites

- JDK 21
- Apache Maven
- Git

### Clone the Repository

```bash
git clone https://github.com/samradh1718/deSort.git
cd deSort
```

### Build the Project

```bash
mvn clean package
```

### Run the Application

```bash
java -jar desort-cli/target/desort-cli-0.1.0-SNAPSHOT.jar
```

### Run Tests

```bash
mvn test
```

## Development Roadmap

- [x] Project setup and architecture planning
- [x] CLI module initialization
- [x] Automated testing setup
- [ ] Interactive database shell
- [ ] In-memory storage engine
- [ ] Persistent storage engine
- [ ] SQL processing
- [ ] Indexing and query optimization
- [ ] Transactions and recovery
- [ ] Networking and connectivity
- [ ] Desktop management interface

## Author

Samradh Dubey

GitHub: https://github.com/samradh1718