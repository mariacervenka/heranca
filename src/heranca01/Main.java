package heranca01;

public class Main {

    public static void main(String[] args) {

        Empregado[] empregado = new Empregado[4];


        //vetor mokado lembrar como que faz isso
        empregado[0] = new EmpregadoComissionario(1, "maria", 350000, 20);
        empregado[1] = new EmpregadoHorista(2, "davi", 160, 300);
        empregado[2] = new EmpregadoComissionario(3, "laura", 70000, 20);
        empregado[3] = new EmpregadoHorista(4, "luana", 200, 900);


        //for normal
        for (int i = 0; i < empregado.length; i++) {

            System.out.println(empregado[i].matricula);
            System.out.println(empregado[i].nome);
            System.out.println();
        }


        //for estranho
        //voce nao controla as posicoes e nem o vetor, vc acessa os objetos dentro do vetor
        for(Empregado e : empregado){

            System.out.println(e.matricula);
            System.out.println(e.nome);

            System.out.println();
        }

    }

}
