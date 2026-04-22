import java.util.Random;

abstract class Animal {
    public abstract char getSymbol();
}

class Bear extends Animal {
    @Override
    public char getSymbol() {
        return 'B';
    }
}

class Fish extends Animal {
    @Override
    public char getSymbol() {
        return 'F';
    }
}

public class RiverEcosystem {
    private Animal[] river;
    private Random random = new Random();

    public RiverEcosystem(int size) {
        river = new Animal[size];
        initializeRiver();
    }
    private void initializeRiver() {
        for (int i = 0; i < river.length; i++) {
            int r = random.nextInt(3);
            if (r == 0)
                river[i] = new Bear();
            else if (r == 1)
                river[i] = new Fish();
            else
                river[i] = null;
        }
    }
    public void simulateStep() {
        for (int i = 0; i < river.length; i++) {
            if (river[i] == null)
                continue;

            int move = random.nextInt(3) - 1; 
            int newPos = i + move;

            if (newPos < 0 || newPos >= river.length || newPos == i)
                continue;

            if (river[newPos] == null) {
                river[newPos] = river[i];
                river[i] = null;
            } else {
                handleCollision(i, newPos);
            }
        }
    }

    private void handleCollision(int from, int to) {
        Animal a1 = river[from];
        Animal a2 = river[to];

        if (a1.getClass() == a2.getClass()) {
            createNewAnimal(a1);
        } else {
            
            if (a1 instanceof Bear && a2 instanceof Fish) {
                river[to] = a1;
                river[from] = null;
            } else if (a1 instanceof Fish && a2 instanceof Bear) {
                river[from] = null;
            }
        }
    }

    private void createNewAnimal(Animal parent) {
        for (int i = 0; i < river.length; i++) {
            int index = random.nextInt(river.length);
            if (river[index] == null) {
                if (parent instanceof Bear)
                    river[index] = new Bear();
                else
                    river[index] = new Fish();
                break;
            }
        }
    }

    public void displayRiver() {
        for (Animal a : river) {
            if (a == null)
                System.out.print("-");
            else
                System.out.print(a.getSymbol());
        }
        System.out.println();
    }
    
    public static void main(String[] args) throws InterruptedException {
        RiverEcosystem ecosystem = new RiverEcosystem(20);

        for (int step = 1; step <= 10; step++) {
            System.out.println("Step " + step + ":");
            ecosystem.displayRiver();
            ecosystem.simulateStep();
            Thread.sleep(500);
        }
    }
}
