public class Exerc2 {
    public static void main(String[] args) {

        Mercado unidadeBlumenau = new Mercado();
        unidadeBlumenau.nomeMercado = "Fritzke";
        unidadeBlumenau.numeroMaca = 1200;
        unidadeBlumenau.precoMaca = 0.75;
        unidadeBlumenau.numeroLaranja = 1800;
        unidadeBlumenau.precoLaranja = 0.54;

        Mercado unidadeJoinville = new Mercado();
        unidadeJoinville.nomeMercado = "Komprao";
        unidadeJoinville.numeroMaca = 1750;
        unidadeJoinville.precoMaca = 0.66;
        unidadeJoinville.numeroLaranja = 1100;
        unidadeJoinville.precoLaranja = 0.74;


        Mercado unidadeFlorianopolis = new Mercado();
        unidadeFlorianopolis.nomeMercado = "Angeloni";
        unidadeFlorianopolis.numeroMaca = 3500;
        unidadeFlorianopolis.precoMaca = 0.50;
        unidadeFlorianopolis.numeroLaranja = 2150;
        unidadeFlorianopolis.precoLaranja = 0.45;

        System.out.println(unidadeBlumenau.nomeMercado + " vendeu " + unidadeBlumenau.numeroMaca + " com o preço de R$" + unidadeBlumenau.precoMaca + " cada.");

    }
}
