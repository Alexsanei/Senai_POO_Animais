public class mainAnimal {
    public static void main(String[] args) {     
    Papagaio bird = new Papagaio("Raio", 37);
    Cachorro dog = new Cachorro("Trovão", 5);
    Gato cat = new Gato("Tempestade", 3);

    System.out.println("-----------------------------");
    bird.nome();
    bird.idade();
    bird.fazerSom();
    
    System.out.println("-----------------------------");
    dog.nome();
    dog.idade();
    dog.fazerSom();
    
    System.out.println("-----------------------------");
    cat.nome();
    cat.idade();
    cat.fazerSom();
    
    System.out.println("-----------------------------");
    }
}