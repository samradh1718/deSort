## Current Development Status

deSort is under active development.

| Phase | Description | Status |
|-------|-------------|--------|
| 1 | Project Foundation and Architecture | Completed |
| 2 | Interactive Database Shell | Implemented |

The current implementation provides an interactive
command-line shell with built-in commands, input handling,
error reporting and graceful shutdown.

SQL parsing, query execution and persistent data storage
are planned for subsequent development phases.

## Technology Stack

- Java 21
- Apache Maven
- JUnit 5
- Bash
- Git

## Prerequisites

- JDK 21
- Apache Maven
- Git
- Bash for the Linux and WSL launcher

## Build the Project

```bash
git clone https://github.com/samradh1718/deSort.git
cd deSort
mvn clean verify
```

## Start deSort

### Using the Bash launcher

From the project root, run

```bash
./bin/desort
```

### Using the executable JAR

```bash
java -jar desort-cli/target/desort-cli-0.1.0-SNAPSHOT.jar
```

## Interactive Shell

```text
Welcome to deSort
version 0.1.0-SNAPSHOT
desort> .help
Available commands
.help     Show available commands
.version  Show the deSort version
.exit     Exit deSort
desort> .version
0.1.0-SNAPSHOT
desort> .exit
Goodbye!
```

## Supported Commands

| Command | Description |
|---------|-------------|
| `.help` | Display available commands |
| `.version` | Display the current deSort version |
| `.exit` | Exit the interactive shell |

## Run Tests

Run the complete project test suite

```bash
mvn clean verify
```

Run the CLI tests and required modules

```bash
mvn -pl desort-cli -am clean test
```

## Documentation

- [Database Architecture](docs/architecture.md)
- [Interactive Shell](docs/interactive-shell.md)