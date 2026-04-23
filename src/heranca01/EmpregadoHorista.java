package heranca01;

public class EmpregadoHorista extends Empregado {

    int totalHorasTrabalhadas;
    double valorHoraTrabalhada;


    public EmpregadoHorista(long matricula, String nome, int totalHorasTrabalhadas, double valorHoraTrabalhada) {

        super(matricula, nome);
        this.totalHorasTrabalhadas = totalHorasTrabalhadas;
        this.valorHoraTrabalhada = valorHoraTrabalhada;
    }


    public double calcularSalario(){

        return totalHorasTrabalhadas * valorHoraTrabalhada;
    }


}
