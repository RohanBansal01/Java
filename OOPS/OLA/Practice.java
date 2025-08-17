import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Practice {
    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(2);
        values.add(3);
        values.add(4);

        //using Iterator
        System.out.println("Iterating the valye using the iterator method");
        Iterator<Integer> valuesIterator= values.iterator();
        while (valuesIterator.hasNext()) {
            int val = valuesIterator.next();
            System.out.println(val);
            if(val ==3){
                valuesIterator.remove(); 
            }            
        } 
                    for(int val :values){
                System.out.println(val);

            }

    }
    
}
