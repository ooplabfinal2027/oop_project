abstract class Account {
    private String name;
    private int id;

    public Account(String name, int id) {
        if (name == null) {
            throw new NullPointerException("Name cannot be null.");
        }

        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    abstract void showDetails();
}