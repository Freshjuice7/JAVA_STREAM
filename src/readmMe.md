# Java Stream API a funkcionální rozhraní: klíčová slova

Tahák k `Main.java` a k testu.

## Co je stream
- Sekvence prvků, nad kterou řetězíme operace (od Javy 8, balíček `java.util.stream`).
- Postup: **zdroj → mezioperace → koncová operace**.
- Mezioperace se spustí až ve chvíli, kdy přijde koncová operace.
- Stream zdrojovou kolekci sám nemění a dá se použít jen jednou.

```java
List<String> result = names.stream()      // zdroj
        .filter(n -> n.length() > 3)      // mezioperace
        .map(String::toUpperCase)         // mezioperace
        .sorted()                         // mezioperace
        .toList();                        // koncová operace
```

## Zdroje streamů

| Zápis | Co vytvoří |
|---|---|
| `list.stream()` | stream z kolekce (`List`, `Set`, `Queue`) |
| `list.parallelStream()` | paralelní stream (více vláken) |
| `Arrays.stream(pole)` | stream z pole |
| `Stream.of("a", "b")` | stream z hodnot |
| `IntStream.range(1, 5)` | 1, 2, 3, 4 |
| `IntStream.rangeClosed(1, 5)` | 1, 2, 3, 4, 5 |
| `text.chars()` | kódy znaků (`IntStream`) |
| `Stream.generate(supplier)` | nekonečný stream, nutný `limit` |

## Mezioperace (vracejí stream)

| Pojem | Co dělá |
|---|---|
| `filter` | ponechá prvky splňující podmínku |
| `map` | převede prvek na něco jiného |
| `mapToInt` | převede na `IntStream` |
| `boxed` | z `IntStream` udělá `Stream<Integer>` |
| `sorted` | seřadí |
| `distinct` | odstraní duplicity |
| `limit(n)` | vezme prvních n prvků |
| `skip(n)` | přeskočí prvních n prvků |

## Koncové operace (vracejí výsledek)

| Pojem | Co dělá |
|---|---|
| `forEach` | s každým prvkem něco provede |
| `toList` | neměnitelný seznam |
| `collect` | posbírá výsledek pomocí `Collectors` |
| `count` | počet prvků (`long`) |
| `average` | průměr číselného streamu (`OptionalDouble`) |
| `findFirst` | první prvek (`Optional`) |
| `anyMatch` | vyhovuje aspoň jeden? |
| `allMatch` | vyhovují všechny? |
| `noneMatch` | nevyhovuje žádný? |

## Collectors

| Zápis | Výsledek |
|---|---|
| `Collectors.toList()` | seznam |
| `Collectors.toSet()` | množina (bez duplicit) |
| `Collectors.joining(", ")` | jeden spojený text |
| `Collectors.groupingBy(klíč)` | `Map<klíč, List<prvek>>` |
| `Collectors.partitioningBy(podmínka)` | `Map<Boolean, List<prvek>>` |
| `Collectors.mapping(funkce, collector)` | před uložením do skupiny prvek převede |

```java
// Osoby podle věkových dekád: 10, 20, 30...
Map<Integer, List<Person>> dekady = listik.stream()
                .collect(Collectors.groupingBy(p -> p.getVek() / 10 * 10));

// Dvě skupiny: true = dospělí, false = nezletilí
Map<Boolean, List<Person>> skupiny = listik.stream()
        .collect(Collectors.partitioningBy(p -> p.getVek() >= 18));
```

## Funkcionální rozhraní
Rozhraní s **právě jednou abstraktní metodou**, takže ho lze zapsat lambdou nebo referencí na metodu.

| Rozhraní | Vstup → výstup | Metoda | Kde ve streamu |
|---|---|---|---|
| `Predicate<T>` | `T` → `boolean` | `test` | `filter` |
| `Function<T, R>` | `T` → `R` | `apply` | `map` |
| `Consumer<T>` | `T` → nic | `accept` | `forEach` |
| `Supplier<T>` | nic → `T` | `get` | `generate` |
| `Comparator<T>` | `(a, b)` → `int` | `compare` | `sorted` |

```java
// 5 náhodných čísel od 1 do 100
Supplier<Integer> nahodne = () -> (int) (Math.random() * 100) + 1;
Stream.generate(nahodne).limit(5).forEach(System.out::println);
```

## Řazení

| Zápis | Řazení |
|---|---|
| `sorted()` | přirozené (čísla vzestupně, texty podle kódů znaků) |
| `sorted(Comparator.comparingInt(String::length))` | podle délky |
| `sorted(Comparator.comparingInt(Person::getVek).reversed())` | podle věku sestupně |
| `sorted(Comparator.comparing(s -> s.charAt(s.length() - 1)))` | podle posledního znaku |

## Optional
Hodnota, která může chybět. Používá se místo vracení `null`.

| Pojem | Co dělá |
|---|---|
| `Optional.of(x)` | s hodnotou (`x` nesmí být `null`) |
| `Optional.empty()` | prázdný |
| `isPresent` | obsahuje hodnotu? |
| `ifPresent` | provede akci, jen když hodnota existuje |
| `map` | upraví hodnotu, pokud existuje |
| `orElse(y)` | hodnota, nebo náhradní `y` |
| `orElseThrow()` | hodnota, nebo výjimka |

## Na co si dát pozor
- `range` horní mez nezahrnuje, `rangeClosed` ano.
- „Více než 18“ je `> 18`, „alespoň 18“ je `>= 18`.
- Při dělení textu na slova: `text.split("\\P{L}+")` rozdělí podle všeho, co není písmeno, takže tečka nezůstane u slova.
- Lambda: `x -> x % 2 == 0`. Reference na metodu: `System.out::println`.