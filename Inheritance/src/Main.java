public class Main {
    public static void main(String[] args) {
        Animal animal=new Animal("Generic Animal", "Huge",50);
        doAnimalStuff(animal,"slow");

        Dog dog=new Dog();
        doAnimalStuff(dog,"fast");

        Dog dog2=new Dog("Yorkie",15);
        doAnimalStuff(dog2,"fast");
        Dog dog3=new Dog("Labrador Retriever",65,"Floppy","Swimmer");
        doAnimalStuff(dog3,"slow");

        Dog wolf=new Dog("Wolf",15);
        doAnimalStuff(wolf,"fast");

        Fish fish=new Fish("Goldfish",0.25,2,6);
        doAnimalStuff(fish,"fast");
    }

    public static void doAnimalStuff(Animal animal, String speed){
        animal.makeNoise();
        animal.move(speed);
        System.out.println(animal);
        System.out.println("========");
    }
}
