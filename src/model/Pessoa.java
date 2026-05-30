package model;

public abstract class Pessoa {
    private String nome;
    private int idade;

    public Pessoa (String nome, int idade){
        this.nome =nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void apresentar (){//o método não deve ter parâmetros
        // Erro de Assinatura: Eu defini o método em Pessoa esperando (String, int), mas no Main chamei sem passar nada.
        //  O erro sumiu porque agora a definição (sem parâmetros) e a chamada no Main estão iguais.
        // Incompatibilidade de assinatura: O método abstrato na classe pai exigia parâmetros que não estavam sendo
        //  fornecidos na chamada no Main. Ao remover os parâmetros da classe Pessoa,
        //  a chamada p1.apresentar() passou a ser válida perante o contrato da superclasse.
        System.out.println("Olá, meu nome é " + nome +" e tenho " + idade + " anos.");
    }

    public abstract void exibirDados ();
}

