public abstract class MembershipPlan implements Billable {
    private String planCode;
    private String clientName;
    private int months;
    private double baseMonthlyFee;
    private boolean autoRenew;

    public MembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }


    public String getPlanCode() { return planCode; }
    public String getClientName() { return clientName; }
    public int getMonths() { return months; }
    public double getBaseMonthlyFee() { return baseMonthlyFee; }
    public boolean isAutoRenew() { return autoRenew; }

    public abstract String getPlanType();

    @Override
    public abstract double calculateMonthlyNetPrice();

    @Override
    public double calculateMonthlyGrossPrice() {
        return calculateMonthlyNetPrice() * 1.23;
    }

    public double calculateTotalNetPrice() {
        return calculateMonthlyNetPrice() * months;
    }

    public final void printSummary() {
        System.out.println("Plan Type: " + getPlanType());
        System.out.println("Plan Code: " + getPlanCode());
        System.out.println("Client: " + getClientName());
        System.out.println("Monthly Net Price: " + String.format("%.2f", calculateMonthlyNetPrice()) + " PLN");
        System.out.println("Monthly Gross Price: " + String.format("%.2f", calculateMonthlyGrossPrice()) + " PLN");
        System.out.println("Total Contract Net: " + String.format("%.2f", calculateTotalNetPrice()) + " PLN");
    }

    @Override
    public String toString() {
        return "MembershipPlan[code=" + planCode + ", client=" + clientName +
                ", months=" + months + ", baseFee=" + baseMonthlyFee + ", autoRenew=" + autoRenew + "]";
    }
}