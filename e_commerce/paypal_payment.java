package e_commerce;

public class paypal_payment implements payment {
    @Override
    public void process_payment() {
        System.out.println("processing payment by paypal ..........................");

    }

    @Override
    public void validate_card() {
        System.out.println("validating card with paypal ...................................");

    }
}
