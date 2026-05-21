public class Adocao {
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getTelefone() {
        return telefone;
    }

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    private String nome ;
    private int idade;

    public Adocao(String nome, int idade, String raca, int telefone, String endereco, Tipo tipo) {
        this.nome = nome;
        this.idade = idade;
        this.raca = raca;
        this.telefone = telefone;
        this.endereco = endereco;
        this.tipo = tipo;
    }

    private String raca;
    private int telefone;
    private String endereco;
    private Tipo tipo;
}
