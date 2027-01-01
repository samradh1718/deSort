# deSort Interactive Shell

## Overview

The deSort interactive shell provides a text-based
interface for interacting with the database.

The shell is implemented using Java 21 and the Java
standard library.

## Starting the Shell

Build the project from its root directory.

```bash
mvn clean verify
```

Start the shell.

```bash
./bin/desort
```

Alternatively, execute the packaged JAR.

```bash
java -jar desort-cli/target/desort-cli-0.1.0-SNAPSHOT.jar
```

## Optional User-Local Installation

On Linux or WSL, run the following commands from
the project root to create a symbolic link.

```bash
mkdir -p "$HOME/.local/bin"
ln -sT "$PWD/bin/desort" "$HOME/.local/bin/desort"
```

If the destination already exists, inspect the
existing command before replacing anything.

Ensure that `$HOME/.local/bin` is included in PATH.

```bash
export PATH="$HOME/.local/bin:$PATH"
```

To persist this configuration, add the export to
your Bash configuration if it is not already present.

The shell can then be started from any directory.

```bash
desort
```

The symbolic link depends on the original repository
remaining available. Rebuild after Java source changes.

## Shell Prompt

The interactive shell displays the following prompt.

```text
desort>
```

## Built-in Commands

### .help

Displays all supported shell commands.

```text
desort> .help
Available commands
.help     Show available commands
.version  Show the deSort version
.exit     Exit deSort
```

### .version

Displays the current version.

```text
desort> .version
0.1.0-SNAPSHOT
```

### .exit

Terminates the current session.

```text
desort> .exit
Goodbye!
```

## Input Handling

| Input | Behaviour |
|-------|-----------|
| Empty line | Display the next prompt |
| Whitespace-only input | Display the next prompt |
| Surrounding whitespace | Remove before dispatch |
| Supported command | Execute the command |
| Unknown dot command | Display a helpful message |
| SQL or other text | Display the SQL placeholder |
| End-of-file | Exit gracefully |

## Unknown Commands

```text
desort> .unknown
Unknown command. Type .help for available commands.
```

## SQL Input

```text
desort> SELECT * FROM students;
SQL execution is not implemented yet.
```

The current shell processes one line at a time.

SQL parsing and execution will be introduced during
future database engine development.

## Piped Input

The shell supports reading input from a pipeline.

```bash
printf '.version\n.exit\n' | ./bin/desort
```

## Shutdown Behaviour

The shell supports graceful termination through

- The `.exit` command
- End-of-file (EOF)

On Linux and WSL, pressing Ctrl+D at an empty prompt
signals end-of-file.

## Error Handling

Input and output failures are reported through
standard error.

| Exit status | Meaning |
|-------------|---------|
| 0 | Successful termination |
| 1 | Shell I/O failure |

## Testing

Run the CLI tests.

```bash
mvn -pl desort-cli -am clean test
```

Run the complete project verification.

```bash
mvn clean verify
```

### Test Classes

| Class | Purpose |
|-------|---------|
| MainTest | Application entry-point behaviour |
| ShellTest | Command processing |
| ShellShutdownTest | Shutdown and I/O behaviour |
| ShellSessionTest | Interactive session scenarios |

## Current Limitations

- SQL execution is unavailable.
- Persistent database storage is unavailable.
- Multiline SQL statements are unsupported.
- The interactive shell operates locally.
