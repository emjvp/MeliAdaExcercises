package Generics;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(){
        Repository<String> stringRepository = new Repository<>();
        stringRepository.add("Ana");

        Repository<Integer> integerRepository = new Repository<>();
        integerRepository.add(1);

        String last = stringRepository.last();

        System.out.printf(last);

        SortableRepository<String> stringSortableRepository = new SortableRepository<>();

        SortableRepository<Integer> integerSortableRepository = new SortableRepository<>();

        integerSortableRepository.add(1);

        stringSortableRepository.add("1");

        List<Integer> source = List.of(1, 2, 3, 4, 5);

        List<Number> destination = new ArrayList<>();

        copy(source, destination);

        System.out.println(destination);

        List<Dog> Dogs = List.of(
                new Dog("Firulais"),
                new Dog("Max"),
                new Dog("Rocky")
        );

        List<Animal> animals = new ArrayList<>();

        copy(Dogs, animals);

        System.out.println(animals);

//        final ArrayList foo = new ArrayList<>();
//        foo.add("Test");
//        stringSortableRepository.minimun(foo);
//
//        new SortableRepository<Scanner>();

    }

    static <T> void copy(List<? extends T> source, List<? super T> destination){
        destination.addAll(source);
    }
}
