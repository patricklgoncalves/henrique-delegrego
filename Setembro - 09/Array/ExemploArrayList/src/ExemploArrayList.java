import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ExemploArrayList {

    public static void main(String[] args) {

        List<Integer> idades = new ArrayList<>();

        idades.add(22);
        idades.add(12);
        idades.add(10);
        idades.add(60);
        idades.add(18);
        idades.add(5);
        idades.add(69);
        idades.add(77);

        System.out.println(idades);

        System.out.println(idades.contains(25));

        System.out.println(idades.indexOf(77));

        System.out.println(idades.size());

        System.out.println(idades.getLast());

        Collections.sort(idades);
        System.out.println(idades);
    }
}
