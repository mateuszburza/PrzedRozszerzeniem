package KlasaMutableIImmutable;

public class main {
    public static void main(String[] args) {
        //klasa mutable jest to klasa którą można modyfikować która nie jest final np. StringBuilder, int
        //klasa immutable jest to klasa którą nie można modyfikować w tym przypadku np pola klasy są typu final
        //np. Integer, String

        int a = 5;
        a++; // to ten sam obiekt tylko go modyfikuje
        System.out.println(a);

        Integer b = 5;
        b++; // tworzy nowy obiekt rownowazne z Integer.parse(6)
        System.out.println(b);


    }
}
