package Generics;

import java.util.ArrayList;
import java.util.List;

public class SortableRepository<T extends Comparable<T>> {

    private final List<T> elements = new ArrayList<>();

    public void add(T element){
        elements.add(element);
    }

    public <T extends Comparable<T>> T minimun(List<T> elements){
        if (elements.isEmpty()) return null;
        T minor = elements.getFirst();
        for (T e : elements)
            if (e.compareTo(minor) < 0) minor = e;
        
        return minor;

    }


}
