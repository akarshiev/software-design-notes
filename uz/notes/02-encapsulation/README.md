# 02. Kerakli amallarni ko'rsatish va ichki holatni himoyalash

[Mundarija](../../README.md) | [English](../../../notes/02-encapsulation/README.md)

## Muammo va yechim

Buyurtma oynasi ombordagi qoldiqqa istalgan sonni yozishi mumkin deylik. Bitta xato tufayli qoldiq -3 bo'lib qoladi. Oynaga ikkita amal yetadi: mahsulotni kirim qilish va ombordan chiqarish. Qoldiq har bir amaldan keyin manfiy bo'lmasligi shart. Doimo bajarilishi kerak bo'lgan bunday qoida invariant deyiladi.

![Caller -> Stock -> Quantity. O'zgarish so'raydi. Tekshiruvdan keyin yangilaydi](../../../images/02-encapsulation-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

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

1. `private` boshqa klasslarning `quantity` qiymatini bevosita almashtirishiga yo'l qo'ymaydi.
2. `receive(5)` kirim sonini tekshirib, qoldiqqa qo'shadi.
3. `ship(2)` dan keyin uchta qoladi.
4. Endi `ship(4)` ayirishdan oldin to'xtaydi.
5. `quantity()` qoldiqni ko'rsatadi.
6. Tashqi kodga kerakli amallarni taqdim etish abstraksiya, ma'lumotni tekshiruvlar ortida saqlash inkapsulyatsiya deyiladi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Qoldiq hisoblagichini tuzing. Sakkizta mahsulot kirim qiling va uchtasini chiqaring. Natija 5 bo'lsin. Keyin -2 ta kirim va 6 ta chiqimni sinang. Ikkalasi ham rad etilsin, qoldiq 5 bo'lib qolsin.

[Manbalar](../../SOURCES.md)
