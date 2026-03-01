package entities;

public class Imc {

    private double peso;
    private double altura;

    public Imc() {

    }

    public Imc(double peso, double altura) {
        this.peso = peso;
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double calcularImc() {
        return getPeso() / (getAltura() * getAltura());
    }

    public String classificacaoImc() {
        double imc = calcularImc();

        if (imc <= 18.5) {
            return "Abaixo do peso";
        } else if (imc > 18.5 && imc <= 24.9) {
            return "Peso ideal";
        } else if (imc >= 25.0 && imc < 30.0) {
            return "Atenção! Você está acima do peso";
        } else if (imc >= 30.0 && imc < 35.0) {
            return "Obesidade grau I";
        } else if (imc >= 35.0 && imc < 40.0) {
            return "Obesidade grau II(severa)";
        } else {
            return "Obesidade grau III(mórbida)";
        }
    }

    @Override
    public String toString() {
        return "O IMC é: " + String.format("%.2f", calcularImc()) + "\nClassificação: " + classificacaoImc();

    }
}
