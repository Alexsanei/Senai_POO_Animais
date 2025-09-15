class Cachorro extends Animal{
    public Cachorro(String nome, int idade) {
        super(nome, idade);
    }

    public void nome(){
        System.out.println("Nome do cachorro: " + nome);
    }

    public void idade() {
        System.out.println("Idade: " + idade  + " anos.");
    }

    public void fazerSom() {
        System.out.println("Latir");
    }
}
