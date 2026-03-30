abstract class Plan {
    private String patientName;
    private double baseFee;

    public Plan(String patientName, double baseFee) {
        this.patientName = patientName;
        this.baseFee = baseFee;
    }

    public String getPatientName() {
        return patientName;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public abstract double calculateBill();
}

class SilverPlan extends Plan {
    public SilverPlan(String name, double fee) {
        super(name, fee);
    }

    public double calculateBill() {
        return getBaseFee() + 15;
    }
}

class GoldPlan extends Plan {
    public GoldPlan(String name, double fee) {
        super(name, fee);
    }

    public double calculateBill() {
        double surcharge = getBaseFee() * 0.10;
        return getBaseFee() + surcharge - 20;
    }
}

public class Main1 {
    public static void printInvoice(Plan p) {
        System.out.println(p.getPatientName() + " Bill: " + p.calculateBill());
    }

    public static void main(String[] args) {
        printInvoice(new SilverPlan("John", 100.0));
        printInvoice(new GoldPlan("Sophia", 200.0));
        printInvoice(new GoldPlan("Max", 50.0));
    }
}