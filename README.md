# MJCompiler

Kompajler za programski jezik **MicroJava**, razvijen u okviru predmeta
**Programski prevodioci 1** na Elektrotehničkom fakultetu Univerziteta u
Beogradu.

Projekat obuhvata kompletan proces prevođenja MicroJava izvornog programa:
leksičku i sintaksnu analizu, izgradnju apstraktnog sintaksnog stabla,
semantičku analizu i generisanje MicroJava bajtkoda.

## Funkcionalnosti

- leksička analiza pomoću alata **JFlex**
- sintaksna analiza pomoću alata **Java CUP**
- automatsko formiranje apstraktnog sintaksnog stabla (AST)
- rad sa tabelom simbola
- provera tipova i semantičkih pravila
- prijavljivanje leksičkih, sintaksnih i semantičkih grešaka
- generisanje izvršnog `.obj` fajla za MicroJava virtuelnu mašinu
- ispis AST-a i sadržaja tabele simbola
- disasembliranje i izvršavanje generisanog bajtkoda

Pored osnovnih konstrukcija jezika, implementacija podržava:

- konstante, promenljive, nizove i enumeracije
- metode sa formalnim i stvarnim parametrima
- aritmetičke, relacione i logičke izraze
- `if-else` i ternarni operator
- `for`, `foreach` i `do-while` petlje
- `break` i `continue`
- `switch-case-default`
- labele i `goto`
- `read`, `print` i povratne vrednosti metoda
- operacije `length`, `max` i sumiranje elemenata niza

## Tehnologije

- Java
- JFlex
- Java CUP
- Ant
- Log4j
- MicroJava Runtime
- ETF biblioteka za tabelu simbola

## Struktura projekta

```text
MJCompiler/
├── config/                         # Log4j konfiguracija
├── lib/                            # Potrebne biblioteke
├── spec/
│   ├── mjlexer.lex                 # Specifikacija leksičkog analizatora
│   └── mjparser.cup                # Gramatika i specifikacija parsera
├── src/rs/ac/bg/etf/pp1/
│   ├── ast/                        # Klase apstraktnog sintaksnog stabla
│   ├── CodeGenerator.java          # Generisanje MicroJava bajtkoda
│   ├── SemAnalyzer.java            # Semantička analiza
│   ├── MJParser.java               # Generisani parser
│   └── Yylex.java                  # Generisani leksički analizator
├── test/
│   ├── rs/ac/bg/etf/pp1/
│   │   └── Compiler.java           # Ulazna tačka kompajlera
│   ├── program.mj                  # Ulazni MicroJava program
│   └── inputs.txt                  # Ulaz za izvršavanje programa
└── build.xml                       # Ant konfiguracija
```

## Preduslovi

Za pokretanje projekta potrebni su:

- JDK
- Apache Ant
- Eclipse IDE, preporučeno zbog postojeće konfiguracije projekta

Sve dodatne JAR biblioteke već se nalaze u direktorijumu `lib`.

## Pokretanje u Eclipse-u

1. Klonirati repozitorijum:

   ```bash
   git clone https://github.com/t0tke/MJCompiler.git
   ```

2. U Eclipse-u izabrati **File → Import → Existing Projects into Workspace**.
3. Izabrati klonirani direktorijum `MJCompiler`.
4. MicroJava program koji se prevodi upisati u `test/program.mj`.
5. Pokrenuti klasu `test/rs/ac/bg/etf/pp1/Compiler.java` kao Java Application.

Ako su leksička, sintaksna i semantička analiza uspešne, generisani bajtkod biće
sačuvan u:

```text
test/program.obj
```

## Ant komande

Generisanje leksičkog analizatora i parsera, a zatim kompajliranje izvornog
koda:

```bash
ant compile
```

Prikaz instrukcija generisanog `.obj` fajla:

```bash
ant disasm
```

Pokretanje programa u režimu za otklanjanje grešaka:

```bash
ant debugObj
```

Pokretanje generisanog MicroJava programa:

```bash
ant runObj
```

Ulazne vrednosti za program mogu se zadati u fajlu `test/inputs.txt`.

## Proces prevođenja

```text
MicroJava izvorni kod
        ↓
Leksička analiza
        ↓
Sintaksna analiza i formiranje AST-a
        ↓
Semantička analiza i tabela simbola
        ↓
Generisanje MicroJava bajtkoda
        ↓
program.obj
```

## Testiranje

Direktorijum `test` sadrži primere MicroJava programa za proveru podržanih
jezičkih konstrukcija. Za testiranje drugog programa potrebno je njegov sadržaj
postaviti u `test/program.mj`, pokrenuti kompajler i zatim izvršiti generisani
`program.obj`.

## Autor

**Mihailo Todorović**  
Elektrotehnički fakultet, Univerzitet u Beogradu

