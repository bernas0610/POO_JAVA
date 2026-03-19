public class Tamagoshi {
    private String nome;
    private double fome;
    private int saude;
    private int idade;


    public Tamagoshi(String nome, int idade, int saude, double fome) {
        this.nome = nome;
        this.idade = idade;
        this.saude = saude;
        this.fome = fome;
    }

    public int getIdade() {
        return idade;
    }

    public int getSaude() {
        return saude;
    }

    public double getFome() {
        return fome;
    }

    public String getNome() {
        return nome;
    }




    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setSaude(int saude) {
        this.saude = saude;
    }

    public void setFome(double fome) {
        this.fome = fome;
    }

}
