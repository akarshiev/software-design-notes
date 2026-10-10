# 01. Obyektlar va mas'uliyat

[Bosh sahifa](../../README.md) | [Keyingi](../02-encapsulation/README.md)

## Bullet notes

- Talabdagi otlarni klassga aylantirishdan oldin ularning vazifasi va hamkorini toping.
- CRC kartasi: klass, mas'uliyat, hamkorlar.
- Entity identifikatorga, value object qiymatga asoslanadi.
- Bir xil ma'lumotni saqlash bir xil mas'uliyat degani emas.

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

## Task: Kutubxona

- **Vazifa:** Kitob nusxasi, kitob tavsifi va ijara jarayonini ajrating. Bir tavsifning ikki nusxasi alohida ijaraga berilsin.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Bir nusxa bir vaqtda ikki kishiga berilmaydi; qaytarilgan nusxa yana olinadi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: OOD Course-Notes, Modules 1-3. Izohlar va vazifa mustaqil qayta yozilgan.
