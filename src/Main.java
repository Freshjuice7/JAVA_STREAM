//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    List<Integer> cisla = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

    cisla.stream()
            .filter(x -> x % 2 == 0)
            .forEach(System.out::println);


    IntStream.rangeClosed(10, 20).filter(x -> x % 3== 0).forEach(System.out::println);

 /*   OptionalDouble cisla2 = IntStream.range(10, 20).filter(x -> x % 3== 0).average();
    cisla2.ifPresent(System.out::println);     //druhé řešení */

    double avg = IntStream.rangeClosed(10, 20).average().orElse(0.0);
    System.out.println(avg);




    List<String> names = Arrays.asList("Anna", "Petr", "Karel");
    names.stream()
            .map(String::length)
            .forEach(System.out::println);



    List<String> names2 = names.stream().filter(x -> x.length() >= 4).map(String::toUpperCase).toList();
    System.out.println(names2);

    List<String> aNames = names.stream().filter(name -> name.startsWith("A")).toList();

    List<String> FirstLetters = names.stream().map(name -> name.substring(0, 1)).collect(Collectors.toList());
    System.out.println(FirstLetters);




    /*

    List<String> collectJoin = Collections.singletonList(String.join(", ", names));
    System.out.println(collectJoin);*/

    long count =  names.stream().filter(name -> name.length()>3).count();
    System.out.println(count);

    long count2 = names.stream().filter(name -> name.startsWith("A")).count();
    System.out.println(count2);

    long count3 = names.stream().filter(name -> name.contains("e")).count();
    boolean result = names.stream().anyMatch(name -> name.contains("e"));
    System.out.println(result);


    String collectJoin = names.stream().collect(Collectors.joining(", "));
    System.out.println(collectJoin);

    Optional<String> o1 = Optional.of("Ahoj");
    Optional<String> empty = Optional.empty();

    Optional<String> name = Optional.of("Honza");
    Optional<String> o2 = Optional.empty();


    String a = name.orElse("nic");
    String b = empty.orElse("nic");

    name.ifPresent(n -> System.out.println("Jméno:" + n));

    String uppper = name.map(String::toUpperCase).orElse("NIC");
    System.out.println(uppper);


        Optional<String> o3 = names.stream()
                .filter(n -> n.length() > 3)
                .findFirst();

        o3.ifPresent(System.out::println);


        names.stream()
                .filter(n -> n.length() > 3)
                .limit(3)
                .forEach(System.out::println);


    names.stream()
            .sorted(Comparator.comparing(String::length))
            .forEach(System.out::println);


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

    Predicate<Person> vek = i -> i.getVek() >18;
    Predicate<Person> vekLess = i -> i.getVek() <=18;
    listik.stream()
            .filter(vek)
            .sorted(Comparator.comparing(Person::getName))
            .forEach(System.out::println);

    double prumVek = listik.stream().mapToInt(Person::getVek).average().orElse(0.0);
    System.out.println(prumVek);

    List<Person> moreThen18 = listik.stream()
            .filter(vek)
            .toList();

    List<Person> lessThen18 = listik.stream()
            .filter(vekLess)
            .toList();

    System.out.println(moreThen18);
    System.out.println(lessThen18);


    //Predicate
    Predicate<Integer> sude = i -> i % 2 == 0;
    IntStream.rangeClosed(1,10).filter(sude::test).forEach(System.out::println);

    int cislo = 5;
    Function<Integer,String>neco = s -> "Číslo: " + s;
    System.out.println(neco.apply(cislo));

    List<Integer> listikCisel = List.of(1,2,3,4,5);
    listikCisel.stream()
            .map(neco)
            .forEach(System.out::println);


    Consumer<Integer> konzumace = i -> System.out.println("["+i+"]");
    konzumace.accept(10);


    List<Integer> listr = List.of(3,7,10);
    listr.forEach(konzumace::accept);




}
