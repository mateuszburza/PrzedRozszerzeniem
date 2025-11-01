package Kolekcje;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class main {
    public static void main(String[] args) {
        //Kolekcje w javie są to magazyny danych które przechowują jedną zmienną lub wiecej
        //Podstawowym magazym jest tablica lecz nie jest ona kolekcją tak się ją tworzy:
        String[] tab = new String[3];
        //Dodawanie
        tab[0] = "siema";
        tab[1] = "kot";
        tab[2] = "pies";
        //Monza dodac odrazu przy tworzeniu tablicy
        String[] tab2 = {"pies","mysz","kot"};
        //Wypisanie konkretnego obiektu szukamy po indexie
        System.out.println(tab2[1]);

        //Lista jest modyfikowana dynamicznie nie trzeba odrazu okreslac jaką ma wielkość
        List<String> list = new ArrayList<>();
        //dodwanie
        list.add("kot");
        //Monza dodac odrazu przy tworzeniu tablicy
        List<String> list2 = Arrays.asList("kot","pies");
        //Wypisanie konkretnego obiektu szukamy po indexie
        System.out.println(list2.get(1));
        //usuwanie (podajemy index lub konkretny obiekt)
        list.remove(0);
        //list2.remove("kot");
        //list2.add("elo");

        //List.of() vs Arrays.asList()
        //List.of() nie przyjmuje null i nie mozna zamieniac elementow
        //Arrays.asLIst() przyjmuje nulle i można zamieniac elementy
        //Żadna z nich nie obsługuje dodwania i usuwania elementów oraz mają stały rozmiar


    }
}
