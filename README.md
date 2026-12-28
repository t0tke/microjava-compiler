# MicroJava Compiler

A Java implementation of a compiler for the MicroJava programming language, developed for the Programming Language Translators 1 (PP1) course at the University of Belgrade, School of Electrical Engineering.

The project implements the full compilation pipeline from MicroJava source code to executable bytecode for the MicroJava virtual machine.

## Compilation pipeline

```mermaid
flowchart TD
    A[MicroJava source .mj] --> B[Lexical analysis - JFlex]
    B --> C[Syntax analysis - Java CUP]
    C --> D[Abstract syntax tree]
    D --> E[Semantic analysis and symbol table]
    E --> F[Bytecode generation]
    F --> G[MicroJava object .obj]
    G --> H[MicroJava VM / disassembler]
```

## Implemented functionality

- Lexical analysis using JFlex and syntax analysis using Java CUP.
- Automatic abstract syntax tree (AST) generation.
- Symbol-table management, type checking and semantic validation.
- Reporting of lexical, syntax and semantic errors.
- Bytecode generation for the MicroJava virtual machine.
- AST and symbol-table output, disassembly and bytecode execution.

Supported language constructs include:

- Constants, variables, arrays and enumerations.
- Methods with formal and actual parameters.
- Arithmetic, relational and logical expressions.
- `if-else`, conditional expressions, `for`, `foreach` and `do-while` loops.
- `break`, `continue`, `switch-case-default`, labels and `goto`.
- `read`, `print` and method return values.
- `length`, `max` and array-element summation operations.

## Technology stack

Java · JFlex · Java CUP · Apache Ant · Log4j · MicroJava Runtime · ETF symbol-table library

## Repository structure

```text
config/                              Log4j configuration
lib/                                 Required JAR libraries
spec/
  mjlexer.lex                        Lexer specification
  mjparser.cup                        Parser grammar
src/rs/ac/bg/etf/pp1/
  ast/                               Abstract syntax tree classes
  CodeGenerator.java                 Bytecode generation
  SemAnalyzer.java                   Semantic analysis
  MJParser.java                      Generated parser
  Yylex.java                          Generated lexer
test/
  rs/ac/bg/etf/pp1/Compiler.java       Compiler entry point
  program.mj                         Input program
  inputs.txt                         Runtime input
build.xml                            Ant build configuration
```

## Build and run

Requirements: a JDK, Apache Ant, and the dependencies in `lib/`. Eclipse is optional but supported by the existing project configuration.

```bash
git clone https://github.com/t0tke/MJCompiler.git
cd MJCompiler
ant compile
```

To compile a MicroJava source program in Eclipse:

1. Import the repository using **File → Import → Existing Projects into Workspace**.
2. Place the MicroJava source in `test/program.mj`.
3. Run `test/rs/ac/bg/etf/pp1/Compiler.java` as a Java Application.

After successful lexical, syntax and semantic analysis and code generation, the result is saved to `test/program.obj`.

Additional Ant targets:

| Command | Purpose |
| --- | --- |
| `ant compile` | Generate lexer/parser and compile Java sources |
| `ant disasm` | Disassemble generated MicroJava bytecode |
| `ant debugObj` | Execute in debugging mode |
| `ant runObj` | Run the generated MicroJava program |

Runtime input values can be supplied in `test/inputs.txt`.

## Testing

The `test/` directory contains sample MicroJava programs for exercising supported language constructs. Replace `test/program.mj` with a test program, run the compiler and execute the resulting object file. These instructions reflect the original project; the build and tests have not been rerun as part of this documentation update.

## Author

Mihailo Todorović · School of Electrical Engineering, University of Belgrade

Bundled course libraries and tools retain their respective ownership and licensing terms.
