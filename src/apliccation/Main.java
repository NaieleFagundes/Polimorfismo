package apliccation;
import apliccation.*;
import model.Aluno;
import model.Funcionario;
import model.Pessoa;
import model.Professor;

public class Main {
    public static void main() {
        //variáveis do tipo pessoa podem armazenar objetos das classes filhas
        //porém, por ser abstrata, não pode instanciar diretamnete do tipo Pesssoa p = new Pessoa()
        Pessoa p1 = new Aluno("João",23, "Sistemas de Informação",202500311);
        p1.apresentar();
        p1.exibirDados();
        Pessoa p2 = new Aluno("Maria Joaquina",18,"Ciência da Computação",202630045);
        p2.apresentar();
        p2.exibirDados();
        Pessoa p3 = new Professor("Josefino",52,"Programação Orientada a Objetos",15000);
        p3.apresentar();
        p3.exibirDados();
        Pessoa p4 = new Professor("Mário",32,"Estatística e Probabilidade",8000);
        p4.apresentar();
        p4.exibirDados();
        Pessoa p5 = new Funcionario("Serafino",48,"Gestor de RH","Administrativo");
        p5.apresentar();
        p5.exibirDados();
        Pessoa p6 = new Funcionario("Lucas",22,"Desenvolvedor","TI");
        p6.apresentar();
        p6.exibirDados();

    }
}
