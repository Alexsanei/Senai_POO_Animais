class Papagaio extends Animal{
    public Papagaio(String nome, int idade) {
        super(nome, idade);
    }

    public void nome(){
        System.out.println("Nome do papagaio: " + nome);
    }

    public void idade() {
        System.out.println("Idade: " + idade  + " anos.");
    }

    public void fazerSom() {
        System.out.println("Conversar");
    }
}
