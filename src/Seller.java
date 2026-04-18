class Seller extends User {
    public Seller(String id, String username, String password) {
        super(id, username, password);
    }
    // Tạo phiên đấu giá cho sản phẩm với người bán hiện tại
    public Auction createAuction(Product product) {
        return new Auction(product, this);
    }
    public void showRole() {
        System.out.println("Seller");
    }
}