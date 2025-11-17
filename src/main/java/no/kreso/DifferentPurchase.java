package no.kreso;

import no.kreso.api.NullSafeInterval;
import no.kreso.api.NullAsMaximum;

import java.util.Comparator;
import java.util.Date;

public class DifferentPurchase implements NullSafeInterval<Date> {

    int id;
    int productId;
    Date purchaseStartDate;
    Date purchaseEndDate;

    public DifferentPurchase(int id, int productId, Date purchaseStartDate, Date purchaseEndDate) {
        this.id = id;
        this.productId = productId;
        this.purchaseStartDate = purchaseStartDate;
        this.purchaseEndDate = purchaseEndDate;
    }

    public int getId() {
        return id;
    }

    public int getProductId() {
        return productId;
    }

    public Date getPurchaseStartDate() {
        return purchaseStartDate;
    }

    public Date getPurchaseEndDate() {
        return purchaseEndDate;
    }

    private static final NullAsMaximum<Date> comparator = new NullAsMaximum<>(Comparator.<Date>naturalOrder());

    @Override
    public NullAsMaximum<Date> comparator() {
        return comparator;
    }

    @Override
    public Date start() {
        return purchaseStartDate;
    }

    @Override
    public Date end() {
        return purchaseEndDate;
    }
}
