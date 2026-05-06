public class Paciente{

    String nome;
    int idade;

    public Paciente(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public double calcularIMC(double peso, double altura){
        double imc = peso/(altura*altura);

        return imc;
    }

}
    