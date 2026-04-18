class Product{
    private String name;
    private String description;
    private double startPrice;
    public Product(String name, String description, double startPrice) {
        this.name = name;
        this.description = description;
        this.startPrice = startPrice;
    }
    // Đặt giá khởi điểm
    public double getStartPrice() {
        return startPrice;
    }
}