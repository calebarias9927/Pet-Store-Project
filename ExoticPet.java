/**
 *
 * @author Caleb Arias
 */
public class ExoticPet extends Pet {
    private String species;
    
    public ExoticPet(String name, String sex, String species, int age, double weight, int ID, double price) {
        super(name, sex, age, weight, ID, price);
        this.species = species;
    }

     //Getters and Setters

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    
    
    
}
