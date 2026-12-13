//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    // ===== 1) Základy streamů: filter a forEach =====

    List<Integer> cisla = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

    // Vypíše jen sudá čísla (zbytek po dělení 2 je nula)
    cisla.stream()
            .filter(x -> x % 2 == 0)
            .forEach(System.out::println);


    // ===== 2) IntStream: stream primitivních čísel =====

    // Čísla 10 až 20 (včetně 20) dělitelná třemi: 12, 15, 18
    IntStream.rangeClosed(10, 20).filter(x -> x % 3== 0).forEach(System.out::println);

    // Zakomentované druhé řešení: průměr čísel dělitelných třemi.
    // Pozor: range() na rozdíl od rangeClosed() horní mez nezahrnuje.
 /*   OptionalDouble cisla2 = IntStream.range(10, 20).filter(x -> x % 3== 0).average();
    cisla2.ifPresent(System.out::println);     //druhé řešení */

    // Průměr čísel 10 až 20 dělitelných třemi.
    // average() vrací OptionalDouble, orElse dá náhradní hodnotu pro prázdný stream.
    double avg = IntStream.rangeClosed(10, 20).filter(x -> x % 3 == 0).average().orElse(0.0);
    System.out.println(avg);


    // ===== 3) Transformace: map =====

    List<String> names = Arrays.asList("Anna", "Petr", "Karel");

    // Každé jméno převede na jeho délku: 4, 4, 5
    names.stream()
            .map(String::length)
            .forEach(System.out::println);


    // Jména s alespoň 4 znaky převede na velká písmena a uloží do seznamu
    List<String> names2 = names.stream().filter(x -> x.length() >= 4).map(String::toUpperCase).toList();
    System.out.println(names2);

    // Jména začínající na "A"
    List<String> aNames = names.stream().filter(name -> name.startsWith("A")).toList();
    System.out.println(aNames);

    // První písmeno každého jména: [A, P, K]
    List<String> firstLetters = names.stream().map(name -> name.substring(0, 1)).collect(Collectors.toList());
    System.out.println(firstLetters);


    // Zakomentováno: vytvořilo by seznam s jediným prvkem, spojeným řetězcem
    /*

    List<String> collectJoin = Collections.singletonList(String.join(", ", names));
    System.out.println(collectJoin);*/


    // ===== 4) Počítání a ověřování =====

    // Počet jmen delších než 3 znaky
    long count =  names.stream().filter(name -> name.length()>3).count();
    System.out.println(count);

    // Počet jmen začínajících na "A"
    long count2 = names.stream().filter(name -> name.startsWith("A")).count();
    System.out.println(count2);

    // Počet jmen obsahujících "e"
    long count3 = names.stream().filter(name -> name.contains("e")).count();
    System.out.println(count3);
    // Obsahuje aspoň jedno jméno "e"? Vrací true/false
    boolean result = names.stream().anyMatch(name -> name.contains("e"));
    System.out.println(result);


    // Spojí všechna jména do jednoho textu oddělěného čárkou
    String collectJoin = names.stream().collect(Collectors.joining(", "));
    System.out.println(collectJoin);


    // ===== 5) Optional: hodnota, která může chybět =====

    Optional<String> o1 = Optional.of("Ahoj");     // obsahuje hodnotu
    Optional<String> empty = Optional.empty();     // prázdný

    Optional<String> name = Optional.of("Honza");
    Optional<String> o2 = Optional.empty();

    o1.ifPresent(System.out::println);    // vypíše "Ahoj"
    System.out.println(o2.isPresent());   // false, Optional je prázdný


    String a = name.orElse("nic");    // "Honza"
    String b = empty.orElse("nic");   // "nic", protože Optional je prázdný
    System.out.println(a);
    System.out.println(b);

    // Provede se jen tehdy, když hodnota existuje
    name.ifPresent(n -> System.out.println("Jméno:" + n));

    // Převede hodnotu na velká písmena, jinak vrátí "NIC"
    String upper = name.map(String::toUpperCase).orElse("NIC");
    System.out.println(upper);


    // První jméno delší než 3 znaky (findFirst vrací Optional)
    Optional<String> o3 = names.stream()
            .filter(n -> n.length() > 3)
            .findFirst();

    o3.ifPresent(System.out::println);


    // Nejvýše první 3 jména delší než 3 znaky
    names.stream()
            .filter(n -> n.length() > 3)
            .limit(3)
            .forEach(System.out::println);


    // ===== 6) Řazení =====

    // Seřadí jména podle délky; stejně dlouhá zůstanou v původním pořadí
    names.stream()
            .sorted(Comparator.comparing(String::length))
            .forEach(System.out::println);


    // ===== 7) Práce s vlastními objekty =====

    // Třída Person(jméno, věk) musí být definovaná zvlášť
    List<Person> listik = new ArrayList<>();
    listik.add(new Person("Karel",35));
    listik.add(new Person("Honza",24));
    listik.add(new Person("Jarmila",56));
    listik.add(new Person("Jitka",42));
    listik.add(new Person("Martin",26));
    listik.add(new Person("David",59));
    listik.add(new Person("Dan",36));
    listik.add(new Person("Pavel",15));
    listik.add(new Person("Kryštof",13));
    listik.add(new Person("Prosinec",24));

    // Predicate = podmínka, která vrací true/false
    Predicate<Person> vek = i -> i.getVek() >18;       // starší než 18
    Predicate<Person> vekLess = i -> i.getVek() <=18;  // 18 a mladší

    // Lidé nad 18 let seřazení podle jména
    listik.stream()
            .filter(vek)
            .sorted(Comparator.comparing(Person::getName))
            .forEach(System.out::println);

    // Průměrný věk všech lidí
    double prumVek = listik.stream().mapToInt(Person::getVek).average().orElse(0.0);
    System.out.println(prumVek);

    // Rozdělení do dvou seznamů podle věku
    List<Person> moreThan18 = listik.stream()
            .filter(vek)
            .toList();

    List<Person> atMost18 = listik.stream()
            .filter(vekLess)
            .toList();

    System.out.println(moreThan18);
    System.out.println(atMost18);


    // ===== 8) Funkcionální rozhraní =====

    // Predicate: číslo -> true/false
    Predicate<Integer> sude = i -> i % 2 == 0;
    IntStream.rangeClosed(1,10).filter(sude::test).forEach(System.out::println);

    // Function: vstup Integer -> výstup String
    int cislo = 5;
    Function<Integer,String>neco = s -> "Číslo: " + s;
    System.out.println(neco.apply(cislo));

    // Stejnou funkci lze použít přímo v map()
    List<Integer> listikCisel = List.of(1,2,3,4,5);
    listikCisel.stream()
            .map(neco)
            .forEach(System.out::println);


    // Consumer: hodnotu přijme a zpracuje, nic nevrací
    Consumer<Integer> konzumace = i -> System.out.println("["+i+"]");
    konzumace.accept(10);


    // Consumer použitý pro každý prvek seznamu
    List<Integer> listr = List.of(3,7,10);
    listr.forEach(konzumace::accept);

}