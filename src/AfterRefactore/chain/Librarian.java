public class Librarian extends Approver {

    public void approve(int days) {
        if (days <= 7) {
            System.out.println("Approved by Librarian");
        } else if (next != null) {
            next.approve(days);
        }
    }
}