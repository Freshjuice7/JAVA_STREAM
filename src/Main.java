//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    List<Integer> cisla = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

    cisla.stream()
            .filter(x -> x % 2 == 0)
            .forEach(System.out::println);
}
