
/**
 *
 * @author Caleb Arias
 */
public class Dog extends Pet {
    private String breed;

    public Dog(String name, String sex, String breed, int age, double weight, int ID, double price) {
        super(name, sex, age, weight, ID, price);
        this.breed = breed;

        //Getters and Setters
    }
    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }


    
    
}
