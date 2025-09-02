import java.util.ArrayList;

/**
 *
 * @author Caleb Arias
 */
public interface PetStoreSpecification {
   
    public void adoptionDrive (ArrayList<Pet> pets, double adoptionFee);
    
    public double getInventoryValue();
    
}
