class Bidder extends User {
    public Bidder(String id, String username, String password) {
        super(id, username, password);
    }
    public void placeBid(Auction auction, double amount) {
        auction.addBid(new Bid(this, amount));// Ra giá sản phẩm
    }
    public void showRole() {
        System.out.println("Bidder");
    }
}