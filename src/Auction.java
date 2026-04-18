import java.util.ArrayList;
import java.util.List;

class Auction {
    private List<Bid> bids = new ArrayList<>();

    public void addBid(Bid bid) {
        bids.add(bid);
        System.out.println("New bid: " + bid.getAmount());
    }
}