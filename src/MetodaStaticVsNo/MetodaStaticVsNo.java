package MetodaStaticVsNo;

public class MetodaStaticVsNo {
    public static void main(String[] args) {
        Person person1 = new Person(5,"Władek");
        Person person2 = new Person(6,"Władek");
        Person person3 = new Person(2,"Władek");

        //Uzycie metody statycznej
        Person.getPersonList().forEach(System.out::println);
        // Metoda statyczna używana jest na klasie a nie na pojedynczym obiekcie klasy

        //Uzycie metody nie statycznej
        System.out.println(person1.getAge());
        //Metoda nie statyczna używana jest na konkretnym obiekcie klasy

        //Metoda statyczna służy gdy chcemy sie odwołac do całej klasy np wypisac wszyskie obiekty danej klasy
        //Metoda niestatyczna słuzy gdy chcemy się odwołać do konkretnego obiektu danej klasy np aby wypisac wiek danej osoby


    }
}
