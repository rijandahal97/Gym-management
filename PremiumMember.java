import java.io.Serializable;

public class PremiumMember extends GymMember implements Serializable {
    private String trainerName;
    private double premiumPlanCharge;
    
    public PremiumMember(String id, String name, String location, String phone, String email, String gender, String dateOfBirth, String membershipStartDate, String trainerName) {
        super(id, name, location, phone, email, gender, dateOfBirth, membershipStartDate);
        this.trainerName = trainerName;
        this.premiumPlanCharge = 3000.0; // Default premium plan charge
    }
    
    public String getTrainerName() {
        return trainerName;
    }
    
    public double getPremiumPlanCharge() {
        return premiumPlanCharge;
    }
    
    public void revertMember(String reason) {
        // Logic to revert (remove) a premium member
        System.out.println("Premium Member " + getName() + " (ID: " + getId() + ") has been reverted.");
        System.out.println("Reason: " + reason);
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("Member Type: Premium Member\n");
        sb.append("Trainer Name: ").append(trainerName).append("\n");
        sb.append("Premium Plan Charge: $").append(String.format("%.2f", premiumPlanCharge)).append("\n");
        return sb.toString();
}
}