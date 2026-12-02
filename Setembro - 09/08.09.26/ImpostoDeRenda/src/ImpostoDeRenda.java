import java.security.PublicKey;

public class ImpostoDeRenda {

    private String Nome;
    private String Cpf;
    private String Uf;
    private double RendaAnual;

    
    public String getNome(){
        return Nome;
    }
    public void setNome(String nome) {
        if(nome == null || nome.isBlank()){
            System.out.println("Erro, nome invalido.");
        }else {
            this.Nome = nome
        }
        
    }
    public String getCpf(){
        return Cpf;
    }
    public void setCpf(String cpf) {
        if(cpf == null || cpf.isBlank() || cpf.length() != 11) {
            System.out.println("Erro, CPF invalido");
        }else {
            this.Cpf = cpf;
        }
    }
    public String getUf(){
        return Uf;
    }
    public void setUf (String Uf){
        if (Uf == null || Uf.isBlank() || Uf.length() !=2){
            System.out.println("Erro, UF invalido");
        }else{
            this.Uf = Uf
        }
    }
}


