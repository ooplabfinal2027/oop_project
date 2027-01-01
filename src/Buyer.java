class Buyer extends Account {
    private String address;
    private boolean active;

    public Buyer(String name, int id, String address) {
        super(name, id);
        this.address = address;
        this.active = true;
    }

    public boolean isActive() {
        return active;
    }

    public void deleteBuyer() {
        active = false;
        System.out.println("Customer deleted successfully.");
    }

    @Override
    void showDetails() {
        if (active) {
            System.out.println("Customer Name: " + getName());
            System.out.println("Customer ID: " + getId());
            System.out.println("Address: " + address);
        } else {
            System.out.println("Customer has been deleted.");
        }
    }
}