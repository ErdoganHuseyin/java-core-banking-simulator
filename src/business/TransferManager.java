package business;

import business.core.TransferStrategy;
import entities.Account;

public class TransferManager {
    public void transfer(Account sender,Account buyer,double amount,TransferStrategy strategy) throws Exception{
        double kesilecekToplamPara = strategy.hesapla(amount);
    if(amount <= 0){
        throw new Exception("Transfer tutari 0'dan buyuk olamlidir.");
    }
    if(sender.getBalance() < kesilecekToplamPara){
        throw new Exception("Yetersiz bakiye! islem masrafi dahil gereken tutar: " + kesilecekToplamPara);
    }
    sender.setBalance(sender.getBalance()-kesilecekToplamPara);
    buyer.setBalance(buyer.getBalance()+amount);

    System.out.println("Transfer Basarili Gonderilen: " + amount + " Kesilen Toplam(Masraf Dahil): " + kesilecekToplamPara);
    }
}
