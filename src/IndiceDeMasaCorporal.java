
public class IndiceDeMasaCorporal {
    double peso, altura;

    public double calcular(double p, double a) {
        peso = p;
        altura = a;
        return peso / (altura * altura);
    }

    public String interpretar(double imc) {

        if(imc < 18.5)
            return "Bajo peso";
        else if(imc < 25)
            return "Peso normal";
        else if(imc < 30)
            return "Sobrepeso";
        else
            return "Obesidad";
    }
    
}
