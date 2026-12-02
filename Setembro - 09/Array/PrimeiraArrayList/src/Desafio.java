import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Desafio {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);


        List<Integer> valores = new ArrayList<>();

        valores.add(10);
        valores.add(9);
        valores.add(8);
        valores.add(7);
        valores.add(6);
        valores.add(5);
        valores.add(4);
        valores.add(3);
        valores.add(2);
        valores.add(1);


        System.out.println("Informe um valor");
        int verificar = leitor.nextInt();
        int indice = valores.indexOf(verificar);

        if (indice != -1){
            System.out.println(indice);
        }else {
        System.out.println("Não está na lista");
        }
    }
}
