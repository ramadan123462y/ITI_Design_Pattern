public class Manager extends Approver {

    public void approve(int days) {
        if (days <= 14) {
            System.out.println("Approved by Manager");
        } else if (next != null) {
            next.approve(days);
        }
    }
}