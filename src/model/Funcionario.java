package model;

public class Funcionario extends Pessoa{
    private String cargo;
    private String setor;

    public Funcionario (String nome, int idade, String cargoFun, String setorFun){//repete as informações
        //da superclasse
        super (nome, idade);
        this.cargo = cargoFun;
        this.setor = setorFun;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public void apresentar (){
        System.out.println("Olá, meu nome é " + getNome());
        System.out.println("trabalho no setor de " + setor +" e exerço o cargo de " + cargo);
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + this.getNome());
        System.out.println("Idade: " + this.getIdade());
        System.out.println("Cargo: " + this.getCargo());
        System.out.println("Setor: " + this.getSetor());// Erro: Tentei chamar um método getSetor() que não existe.
        // Como estou dentro da classe Funcionario, devo acessar o atributo privado direto usando 'this.setor'.
        // Erro de compilação: O método getSetor() não foi declarado. Atributos da própria classe podem
        //  ser acessados diretamente; métodos 'get' são necessários apenas para classes externas ou atributos da
        //  superclasse (como nome e idade).
        System.out.println("----------------------------------------");

    }

}
