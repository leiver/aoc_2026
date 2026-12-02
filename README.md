# Advent of Code 2026 – Java

Java 25 + Maven.

## Ny dag
1. Lagre input i `inputs/dayNN.txt` (gitignored).
2. Løs `part1`/`part2` i `src/main/java/aoc/days/DayNN.java` – returner svaret (`null` = ikke løst).
3. Lim eksempel + forventet svar inn i `DayNNTest`, fjern `@Disabled`.

## Kjøring
```bash
mvn -q compile exec:java                      # alle dager
mvn -q compile exec:java -Dexec.args="3"      # dag 3
mvn -q compile exec:java -Dexec.args="1 4"    # dag 1 og 4
mvn -q compile exec:java -Dexec.args="2-5"    # dag 2–5
mvn test                                      # tester
mvn test -Dtest=Day03Test                     # én dag
java -cp target/classes aoc.Main 3            # uten Maven (etter compile)
```
IntelliJ: ferdige kjørekonfigurasjoner i `.run/` («Alle dager», «Dag 01»–«Dag 12»), mappe «Advent of Code».

## Struktur
- `aoc.Main` – parser argumenter
- `aoc.common` – felles kode: `Day`, `Runner`, `Input`, `Grid`, `Point`, `Direction`, `MathUtil`
- `aoc.days` – `Day01`–`Day12`, finnes automatisk via refleksjon (legg til `Day13` osv. ved behov og øk `Runner.DAYS`)
