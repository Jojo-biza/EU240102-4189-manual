abstract class AbstractAnimal {
    public abstract void makeSound();
}

class DogImplementation extends AbstractAnimal {
    @Override
    public void makeSound() {
        System.out.println("Barks!");
    }
}