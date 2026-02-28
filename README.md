# Java Core Banking Simulator (OOP & Architecture Practice)

Bu proje, devasa bir uygulama olmak yerine; **Nesne Yönelimli Programlama (OOP) prensiplerini, Katmanlı Mimariyi (Layered Architecture) ve SOLID kurallarını** derinlemesine kavramak ve pratik etmek amacıyla sıfırdan geliştirilmiş bir öğrenme/simülasyon projesidir.

Projenin temel odak noktası kodun büyüklüğü değil, **"Temiz Kod" (Clean Code)** yazımı ve doğru sistem tasarımıdır.

## Projede Neler Öğrenildi ve Uygulandı?

* **Katmanlı Mimari (Layered Architecture):** `entities`, `dataAccess` ve `business` katmanları birbirinden tamamen izole edilerek bağımlılıklar en aza indirildi.
* **Polimorfizm (Çok Biçimlilik):** Alt sınıflar (Havale, EFT) üst arayüzler (Interface) üzerinden yönetildi.
* **Dependency Injection (Bağımlılık Enjeksiyonu):** Yöneticiler (Manager sınıfları) alt katmanlara doğrudan (new anahtar kelimesiyle) bağlanmak yerine, arayüzler üzerinden dışarıdan enjekte edildi.
* **Open/Closed Principle (Açık/Kapalı Prensibi):** `if-else` bloklarıyla spagetti kod yazmak yerine **Strategy Design Pattern (Strateji Tasarım Örüntüsü)** kullanılarak sistem yeni transfer tiplerine (Kripto, SWIFT vb.) açık, değişime kapalı hale getirildi.
* **Guard Clauses (Erken Çıkış):** İş kuralları (Business Rules) iç içe geçmiş karmaşık `else` blokları yerine, "Fedai" mantığıyla metotların en başında denetlenip Exception fırlatılarak sistem güvenliği sağlandı.

## Senaryo
Proje, bir veznedarın (TransferManager) hiçbir işlem tipini bilmeden (Havale/EFT), sadece dışarıdan verilen strateji (TransferStrategy) sözleşmesine uyarak iki müşteri cüzdanı (Account) arasında masraf kesintili para transferi yapmasını simüle eder.

---
*Not: Bu proje, yazılım mühendisliği temellerini sağlamlaştırmak ve kurumsal mimarilere (Spring Boot vb.) hazırlık yapmak amacıyla geliştirilmiş bir laboratuvar çalışmasıdır.*
