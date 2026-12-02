import java.time.LocalDate;
import java.time.Period;

public class ExemploDatas {

    public static void main (String[] args){
        LocalDate hoje = LocalDate.now();

        System.out.println(hoje);

        LocalDate dataNascimentoPatrick = LocalDate.of(1996, 02, 22);
        LocalDate dataNascimentoDiogo = LocalDate.of(2003, 04, 02);

        if(dataNascimentoPatrick.isBefore(dataNascimentoDiogo)) {
            System.out.println("Diogo é mais novo.");
        }else {
            System.out.println("Patrick é mais novo.");
        }

        int idadeDiogo = Period.between(dataNascimentoDiogo, hoje).getYears();

        System.out.println("O Diogo tem " + idadeDiogo + " anos.");
    }
}
