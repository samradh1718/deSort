# deSort Architecture

## 1. Overview

deSort is a relational database management system designed
around a modular, row-oriented, client-server architecture.

The database engine is being developed from scratch using
Java 21.

This document describes the planned architecture.

## 2. System Architecture

```mermaid
flowchart TD
    A[deSort CLI] --> D[Database Server]
    B[deSort Studio] --> D
    C[Database Drivers] --> D

    D --> E[Authentication and Authorization]
    E --> F[SQL Lexer]
    F --> G[SQL Parser]
    G --> H[Query Planner]
    H --> I[Query Optimizer]
    I --> J[Execution Engine]

    J --> K[Transaction Manager]
    J --> L[Storage Engine]
    J --> M[B+ Tree Index Manager]

    K --> N[MVCC]
    K --> O[Write-Ahead Log]

    L --> P[Buffer Pool Manager]
    M --> P

    P --> Q[Disk Storage]
    O --> R[WAL Files]
```

## 3. Core Design Decisions

| Component | Decision |
|-----------|----------|
| Programming Language | Java 21 |
| Database Model | Relational |
| Architecture | Client-Server |
| Storage Model | Row-Oriented |
| File Format | Custom Binary (.dsdb) |
| Page Size | 8 KB (8192 bytes) |
| Page Layout | Slotted Pages |
| Byte Order | Big-Endian |
| Indexing | B+ Tree |
| Query Language | Extended SQL |
| Query Execution | Volcano Iterator Model |
| Query Optimization | Rule-Based and Cost-Based |
| Concurrency Control | MVCC |
| Default Isolation | Read Committed |
| Recovery | Write-Ahead Logging |
| Buffer Replacement | LRU-K (K=2) |
| Page Checksum | CRC32C |
| Communication | Custom TCP Binary Protocol |
| Threading | Java Virtual Threads |
| Configuration | desort.properties |

## 4. Planned Module Structure

| Module | Responsibility |
|--------|----------------|
| desort-cli | Interactive database shell |
| desort-parser | SQL tokenization and parsing |
| desort-catalog | Schema and metadata management |
| desort-storage | Persistent data management |
| desort-buffer | Database page caching |
| desort-index | B+ Tree indexing |
| desort-engine | Query execution |
| desort-optimizer | Query optimization |
| desort-transaction | Transaction management |
| desort-recovery | WAL and crash recovery |
| desort-server | Client connections |
| desort-jdbc | Java database connectivity |

## 5. Storage Architecture

The storage engine will use a custom binary file format.

- Fixed-size 8192-byte pages
- Slotted page layout
- Variable-length records
- Overflow pages for oversized values
- CRC32C page checksums
- Separate table and index files
- Shared metadata catalog
- Off-heap page buffers

## 6. Supported Data Types

The initial implementation will target seven data types.

- INT
- BIGINT
- DOUBLE
- BOOLEAN
- VARCHAR
- DATE
- TIMESTAMP

## 7. Transaction Management

The transaction subsystem will target ACID properties
using the following mechanisms.

- Multi-Version Concurrency Control
- Read Committed isolation
- Write-Ahead Logging
- Commit and rollback
- Crash recovery

## 8. Query Processing

```mermaid
flowchart TD
    A[SQL Query] --> B[Lexer]
    B --> C[Parser]
    C --> D[Abstract Syntax Tree]
    D --> E[Semantic Analysis]
    E --> F[Logical Plan]
    F --> G[Query Optimization]
    G --> H[Physical Execution Plan]
    H --> I[Execution Engine]
    I --> J[Query Result]
```

## 9. Security

- Username and password authentication
- Role-Based Access Control
- Database-level permissions
- Table-level permissions

## 10. Development Philosophy

The core database algorithms will be implemented
from scratch.

External libraries may be used selectively for
testing, security, logging and supporting utilities.

## 11. Current Implementation Status

- [x] Maven multi-module project
- [x] CLI module initialization
- [x] Executable JAR configuration
- [x] JUnit testing infrastructure
- [ ] Interactive SQL shell
- [ ] Storage engine
- [ ] Query processing
- [ ] Transaction management
- [ ] Networking