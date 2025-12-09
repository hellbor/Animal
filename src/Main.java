import java.util.ArrayList;
import java.util.List;

public class Main {

        public static void main(String[] args) {
            List<ZooAnimal> Animals = new ArrayList<>();
            Animals.add(new Elephant());
            Animals.add(new Monkey());
            for (ZooAnimal Animal : Animals)
            {
                Animal.makeSound();
            }
        }
    }