package model;

public class Professor extends Pessoa {
    private String disciplina;
    double salario;

    public Professor (String nome, int idade, String disciplinaProf, int salarioProf){//repete as informações
        //da superclasse
        super (nome, idade);
        this.disciplina = disciplinaProf;
        this.salario = salarioProf;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void apresentar (){//s tira o parâmetros e declara nome n dá certo, pq nome é private
        //precisa de get para pegar
        System.out.println("Olá, meu nome é " + getNome() +", tenho " + getIdade() + " anos,");
        System.out.println("ministro " + disciplina +" e recebo R$ " + salario);
    }
    public void exibirDados() {
        System.out.println("Nome: " + this.getNome());
        System.out.println("Idade: " + this.getIdade());
        System.out.println("Disciplina: " + this.getDisciplina());
        System.out.println("Salário: " + this.getSalario());
        System.out.println("----------------------------------------");
    }
}
