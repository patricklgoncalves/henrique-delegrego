public class Livro {

    private String titulo;
    private boolean emprestado;

    // Construtor
    public Livro(String titulo) {
        this.titulo = titulo;
        this.emprestado = false;
    }

    // Método para emprestar o livro
    public void emprestar() throws Exception {
        if (emprestado) {
            throw new Exception("O livro já está emprestado!");
        }

        emprestado = true;
        System.out.println("Livro emprestado com sucesso!");
    }

    // Método para devolver o livro
    public void devolver() throws Exception {
        if (!emprestado) {
            throw new Exception("O livro não está emprestado!");
        }

        emprestado = false;
        System.out.println("Livro devolvido com sucesso!");
    }

    // Método toString
    @Override
    public String toString() {
        if (emprestado) {
            return "Livro: " + titulo + " | Status: Emprestado";
        } else {
            return "Livro: " + titulo + " | Status: Disponível";
        }
    }
}