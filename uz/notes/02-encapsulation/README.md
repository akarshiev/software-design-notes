# 02. Abstraction va encapsulation

[Bosh sahifa](../../README.md) | [Oldingi](../01-ood/README.md) | [Keyingi](../03-coupling/README.md)

## Bullet notes

- Abstraction mijozga kerakli amallarni ko'rsatadi.
- Encapsulation invariantni himoya qiladi; private maydonning o'zi yetarli emas.
- Decomposition vazifani qismlarga bo'ladi.
- Generalization faqat haqiqiy almashtirish munosabati bo'lganda foydali.

## Java orqali bog'lash

```java
static final class Stock {
    private int quantity;
    void receive(int n) {
        if (n <= 0) throw new IllegalArgumentException("positive quantity required");
        quantity = Math.addExact(quantity, n);
    }
    void ship(int n) {
        if (n <= 0 || n > quantity) throw new IllegalArgumentException("invalid shipment");
        quantity -= n;
    }
    int quantity() { return quantity; }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Ombor

- **Vazifa:** Mahsulot qoldig'ini boshqaring; tashqi kod qoldiqni bevosita almashtira olmasin.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Manfiy kirim rad etiladi; yetarli bo'lmagan qoldiqdan chiqim holatni o'zgartirmaydi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: OOD Course-Notes, Modules 1-3. Izohlar va vazifa mustaqil qayta yozilgan.
