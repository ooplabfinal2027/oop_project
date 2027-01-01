class Vendor extends Account {
    private String shopName;

    public Vendor(String name, int id, String shopName) {
        super(name, id);
        this.shopName = shopName;
    }

    @Override
    void showDetails() {
        System.out.println("Vendor Name: " + getName());
        System.out.println("Vendor ID: " + getId());
        System.out.println("Shop Name: " + shopName);
    }
}