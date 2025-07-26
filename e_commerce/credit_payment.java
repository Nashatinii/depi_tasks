package e_commerce;

public class credit_payment implements payment{
    @Override
    public void process_payment() {
        System.out.println("processing payment by credit card ..........................");
    }

    @Override
    public void validate_card() {
        System.out.println("validating credit card  ...................................");
    }
}
