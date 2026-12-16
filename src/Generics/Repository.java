package Generics;

import java.util.ArrayList;

public class Repository<T> {

    private final ArrayList<T> genericsElements = new ArrayList<>();

    public void add(T element) {
        this.genericsElements.add(element);
    }

    public T getGenericInArray(int index) {
        return this.genericsElements.get(index);
    }

    public int quantity(){
        return this.genericsElements.size();
    }

    public T last(){
        if(!this.genericsElements.isEmpty()){
            return this.genericsElements.getLast();
        }

        return null;

    }
}






