import java.util.Scanner;

class GymMembership {
    private String memberName;
    private String membershipType;
    private int duration;

    GymMembership() {
        this.memberName = "unknown";
        this.membershipType = "basic";
        this.duration = 0;
    }

    void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    void setDuration(int duration) {
        this.duration = duration;
    }

    String getMembershipType() {
        return membershipType;
    }

    int getDuration() {
        return duration;
    }

    public String toString() {
        return "Name: " + memberName + " | Type: " + membershipType + " | Duration: " + duration;
    }
}

class PremiumMembership extends GymMembership {
    private String trainer;
    private String spa;

    PremiumMembership() {
        super();
        this.trainer = "no";
        this.spa = "no";
    }

    void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    void setSpa(String spa) {
        this.spa = spa;
    }

    int calculateFees() {
        int price;

        if (getMembershipType().equals("premium")) {
            price = 500;
        } else {
            price = 300;
        }

        return price * getDuration();
    }

    boolean hasSpecialOffer() {
        if (getMembershipType().equals("premium") && getDuration() >= 6) {
            return true;
        }
        return false;
    }

    public String toString() {
        return super.toString() + " | Trainer: " + trainer + " | Spa: " + spa + " | Fees: " + calculateFees() + " | Offer: " + hasSpecialOffer();
    }
}

public class ThirdTask {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        PremiumMembership m = new PremiumMembership();

        System.out.println("Enter member name");
        m.setMemberName(input.next());

        System.out.println("Enter membership type");
        m.setMembershipType(input.next());

        System.out.println("Enter duration");
        m.setDuration(input.nextInt());

        System.out.println("Personal trainer (yes/no)");
        m.setTrainer(input.next());

        System.out.println("Spa access (yes/no)");
        m.setSpa(input.next());

        System.out.println(m);
    }
}
