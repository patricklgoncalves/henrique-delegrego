public class Exerc8 {

        public static void main(String[] args) {


            ImpostoDeRenda[] contribuintes = new ImpostoDeRenda[5];

            contribuintes[0] = new ImpostoDeRenda();
            contribuintes[0].nome = "João da Silva";
            contribuintes[0].cpf = "123.456.789-00";
            contribuintes[0].uf = "PR";
            contribuintes[0].rendaAnual = 40000;

            contribuintes[1] = new ImpostoDeRenda();
            contribuintes[1].nome = "Maria Souza";
            contribuintes[1].cpf = "111.222.333-44";
            contribuintes[1].uf = "SC";
            contribuintes[1].rendaAnual = 20000;

            contribuintes[2] = new ImpostoDeRenda();
            contribuintes[2].nome = "Pedro Santos";
            contribuintes[2].cpf = "222.333.444-55";
            contribuintes[2].uf = "RS";
            contribuintes[2].rendaAnual = 30000;

            contribuintes[3] = new ImpostoDeRenda();
            contribuintes[3].nome = "Ana Oliveira";
            contribuintes[3].cpf = "333.444.555-66";
            contribuintes[3].uf = "PR";
            contribuintes[3].rendaAnual = 8000;

            contribuintes[4] = new ImpostoDeRenda();
            contribuintes[4].nome = "Carlos Pereira";
            contribuintes[4].cpf = "444.555.666-77";
            contribuintes[4].uf = "SC";
            contribuintes[4].rendaAnual = 50000;



            double maiorImposto = 0;
            String nomeMaior = "";


            double totalImposto = 0;

            for (int i = 0; i < 5; i++) {

                double imposto = contribuintes[i].calcularImposto();

                totalImposto = totalImposto + imposto;

                if (imposto > maiorImposto) {
                    maiorImposto = imposto;
                    nomeMaior = contribuintes[i].nome;
                }
            }


            System.out.println("Quem mais paga imposto: " + nomeMaior);
            System.out.println("Imposto pago: R$ " + maiorImposto);

            System.out.println("Total de imposto pago: R$ " + totalImposto);
        }
    }


