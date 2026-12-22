# 05. Bitta aniq vazifa tamoyili

[Mundarija](../../README.md) | [English](../../../notes/05-srp/README.md)

## Muammo va yechim

Savdo hisoboti uch xil sababdan o'zgarishi mumkin. Hisobchilar summani hisoblash qoidasini yangilaydi, faylning turi o'zgaradi yoki ekranda boshqa ko'rinish kerak bo'ladi. Shu uch ish bir klassda aralashsa, ko'rinishni tuzatib turib hisob-kitobni ham buzish mumkin.

![Checkout -> Pricing, ReceiptStore. Narxni hisoblaydi. Chekni saqlaydi](../../../images/05-srp-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Checkout {
    private final Pricing pricing;
    private final ReceiptStore store;
    Checkout(Pricing pricing, ReceiptStore store) {
        this.pricing = pricing; this.store = store;
    }
    int pay(int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int total = pricing.total(amount);
        store.save(total);
        return total;
    }
}
```

1. Misolda `Pricing` summani chiqaradi, `ReceiptStore` uni saqlaydi, `Checkout.pay` esa ularni ketma-ket chaqiradi.
2. Saqlash o'rniga sinovdagi yordamchi obyektga 90 yuborilganini tekshirish mumkin.
3. Narxni alohida tekshirish uchun esa fayl kerak bo'lmaydi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

25 va 75 birliklik savdolar hisobotini tuzing. Oddiy matnda ham, jadvalda ham jami 100 chiqsin. Faylga saqlashda xato yuz bergan holatni sinang va jami summani saqlashdan mustaqil tekshirib bo'lishini ko'rsating.

[Manbalar](../../SOURCES.md)
