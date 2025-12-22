public class Flower {
    private String name;
    private int numberOfPetals;
    private float price;

    // Constructor
    public Flower(String name, int numberOfPetals, float price) {
        this.name = name;
        this.numberOfPetals = numberOfPetals;
        this.price = price;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setNumberOfPetals(int numberOfPetals) {
        this.numberOfPetals = numberOfPetals;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getNumberOfPetals() {
        return numberOfPetals;
    }

    public float getPrice() {
        return price;
    }

    // Example usage
    public static void main(String[] args) {
        Flower f = new Flower("Rose", 32, 15.5f);
        System.out.println("Name: " + f.getName());
        System.out.println("Petals: " + f.getNumberOfPetals());
        System.out.println("Price: " + f.getPrice());

        f.setName("Lily");
        f.setNumberOfPetals(6);
        f.setPrice(10.0f);

        System.out.println("Updated Name: " + f.getName());
        System.out.println("Updated Petals: " + f.getNumberOfPetals());
        System.out.println("Updated Price: " +f.getPrice());
    }
}