package model;

public class Aluno extends Pessoa{
    private String curso;
    private int matricula;

    public Aluno (String nome, int idade, String cursoAluno, int matriculaAluno){//repete as informações
        //da superclasse
        super (nome, idade);
        this.curso = cursoAluno;
        this.matricula = matriculaAluno;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void apresentar (){//problema: mostra nulle. não ta mostrando o nome e idade
        System.out.println("Olá, meu nome é " + getNome() +" tenho " + getIdade() + " anos, ");
        System.out.println("curso " + curso +" e minha matrícula é " + matricula);
    }

    @Override
    public void exibirDados() {//erro aqui. Mesmo erro de cima, mostra nule
        System.out.println("Nome: " + this.getNome());
        System.out.println ("Idade: " + this.getIdade());
        System.out.println ("Curso: " +this.getCurso());
        System.out.println("Matrícula: " + this.getMatricula());
        System.out.println("----------------------------------------");
    }


}
