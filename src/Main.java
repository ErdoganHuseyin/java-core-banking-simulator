import business.CustomerManager;
import business.TransferManager;
import business.core.EftTransfer;
import business.core.HavaleTransfer;
import business.core.TransferStrategy;
import dataAccess.CustomerDao;
import dataAccess.HibernateCustomerDao;
import entities.Account;
import entities.Customer;
import entities.IndividualCustomer;

public class Main {
    public static void main(String[] args){
System.out.println("--- DENEME 1 ---");
        CustomerDao dao = new HibernateCustomerDao();
        CustomerManager customerManager = new CustomerManager(dao);
        Customer ahmet = new IndividualCustomer("Ahmet", "Yılmaz", "11122233344", 99, "12345");
        Customer mehmet = new IndividualCustomer("Mehmet","Kerim","111333445",88,"123321");
        try{
            customerManager.add(ahmet);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
System.out.println("\n\n--- DENEME 2 ---");
        double gonderilecekPara = 1000.0;
        TransferStrategy strategy = new EftTransfer();
        double kesilecekToplam = strategy.hesapla(gonderilecekPara);
        System.out.println("Hesaptan cıkacak toplam para: " + kesilecekToplam);
System.out.println("\n\n--- DENEME 3 ---");
        Account ahmetCuzdan = new Account(1,1000.0,99);
        Account mehmetCuzdan = new Account(2,500.0,88);

        TransferManager manager = new TransferManager();

        try{
            System.out.println("İlk islem havale ile 100 tl gonderim");
            manager.transfer(ahmetCuzdan,mehmetCuzdan,100, new HavaleTransfer());

            System.out.println("Ahmet'in Kalan Bakiyesi: " + ahmetCuzdan.getBalance());
            System.out.println("Mehmet'in Yeni Bakiyesi: " + mehmetCuzdan.getBalance());

            System.out.println("\n--- İKİNCİ İŞLEM: EFT İLE 200 TL GÖNDERİM ---");
            manager.transfer(ahmetCuzdan, mehmetCuzdan, 200.0, new EftTransfer());

            System.out.println("Ahmet'in Kalan Bakiyesi: " + ahmetCuzdan.getBalance());
            System.out.println("Mehmet'in Yeni Bakiyesi: " + mehmetCuzdan.getBalance());

        } catch (Exception e) {
            System.out.println("HATA olustu: " + e.getMessage());
        }
    }
}
