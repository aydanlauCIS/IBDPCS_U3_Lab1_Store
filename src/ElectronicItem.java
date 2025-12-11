public class ElectronicItem extends CISItem {
    private int storageCapacity;
    private String model;
    private String maker;
    private String operatingSystem;

    public ElectronicItem(String name, String location, int price, String description, int storageCapacity, String model, String maker, String operatingSystem) {
        super(name, location, price, description);
        this.storageCapacity = storageCapacity;
        this.maker = maker;
        this.model = model;
        this.operatingSystem = operatingSystem;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    public void setStorageCapacity(int storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMaker() {
        return maker;
    }

    public void setMaker(String maker) {
        this.maker = maker;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public void getInfo() {
        super.getInfo();
        System.out.println("Storage capacity: " + storageCapacity);
        System.out.println("Model: " + model);
        System.out.println("Maker: " + maker);
        System.out.println("Operating System: " + operatingSystem);
    }
}
