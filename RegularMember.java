import java.io.Serializable;

public class RegularMember extends GymMember implements Serializable {
    private String referralSource;
    private String plan; // Basic, Standard, or Deluxe
    private double regularPlanPrice;
    private double discountAmount;
    
    public RegularMember(String id, String name, String location, String phone, String email, String gender, String dateOfBirth, String membershipStartDate, String referralSource, String plan) {
        super(id, name, location, phone, email, gender, dateOfBirth, membershipStartDate);
        this.referralSource = referralSource;
        this.plan = plan;
        
        // Set plan price based on the selected plan
        setPlanPrice();
        
        // Calculate discount amount (for example, 10% discount)
        this.discountAmount = regularPlanPrice * 0.1;
    }
    
    private void setPlanPrice() {
        switch (plan.toLowerCase()) {
            case "basic":
                regularPlanPrice = 1000.0;
                break;
            case "standard":
                regularPlanPrice = 1500.0;
                break;
            case "deluxe":
                regularPlanPrice = 2000.0;
                break;
            default:
                regularPlanPrice = 1000.0; // Default to Basic plan price
        }
    }
    
    public String getReferralSource() {
        return referralSource;
    }
    
    public String getPlan() {
        return plan;
    }
    
    public double getRegularPlanPrice() {
        return regularPlanPrice;
    }
    
    public double getDiscountAmount() {
        return discountAmount;
    }
    
    public void upgradePlan(String newPlan) {
        this.plan = newPlan;
        setPlanPrice();
        this.discountAmount = regularPlanPrice * 0.1;
    }
    
    public void revertMember(String reason) {
        // Logic to revert (remove) a regular member
        System.out.println("Regular Member " + getName() + " (ID: " + getId() + ") has been reverted.");
        System.out.println("Reason: " + reason);
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("Member Type: Regular Member\n");
        sb.append("Referral Source: ").append(referralSource).append("\n");
        sb.append("Plan: ").append(plan).append("\n");
        sb.append("Regular Plan Price: $").append(String.format("%.2f", regularPlanPrice)).append("\n");
        sb.append("Discount Amount: $").append(String.format("%.2f", discountAmount)).append("\n");
        return sb.toString();
}
}