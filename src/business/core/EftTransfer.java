package business.core;

public class EftTransfer implements TransferStrategy{
    @Override
    public double hesapla(double amount) {
        return amount + 5.0;
    }
}
