public class Animal {
    String nome;
    int idade;

    public Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void idade(){
        System.out.println("Idade do animal");
    }
    public void nome(){
        System.out.println("Nome do animal");
    }
    public void fazerSom(){
        System.out.println("Som do animal");
  }
}