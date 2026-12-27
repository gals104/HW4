package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String>{
	
    private String[] strings;
    private int k;
    private int index;

    public B4(String[] strings, int k){
        this.strings = strings;
        this.k = k;
    }

    @Override
    public boolean hasNext(){
        return index < strings.length * k;
    }

    @Override
    public String next(){
        if (!hasNext()){
            throw new NoSuchElementException();
        }
        String next = strings[index % strings.length];
        index += 1;
        return next;
    }



}
