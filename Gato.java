class Gato extends Animal{
    public Gato(String nome, int idade) {
        super(nome, idade);
    }

    public void nome(){
        System.out.println("Nome do gato: " + nome);
    }

    public void idade() {
        System.out.println("Idade: " + idade  + " anos.");
    }

    public void fazerSom() {
        System.out.println("Miar");
    }
}
