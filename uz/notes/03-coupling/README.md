# 03. Modul vazifalari va modullar orasidagi bog'liqlik

[Mundarija](../../README.md) | [English](../../../notes/03-coupling/README.md)

## Muammo va yechim

Manzil yozilishi o'zgarganda chegirma kodini ham tahrirlashga to'g'ri kelsa, ikki ish bir-biriga ortiqcha bog'langan. Modul ichidagi vazifalar bir maqsadga xizmat qiladimi, deb so'rang. Manzilni yozish qoidasi ko'rsatish qismida, chegirma esa narx hisobida tursin.

![Checkout -> Pricing, ReceiptStore. Narxni hisoblaydi. Natijani saqlaydi](../../../images/03-coupling-uz.png)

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

1. `Checkout` narx hisoblaydigan `Pricing` va chekni saqlaydigan `ReceiptStore` ni qabul qiladi.
2. Avval yakuniy narxni so'raydi, keyin shu qiymatni saqlashga beradi.
3. 100 birlikdan 10 foiz chegirma ayirilsa, saqlashga 90 boradi.
4. Ishning bir qismini hamkor obyektga topshirish kompozitsiya deyiladi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Mahalliy va viloyatga yetkazish narxini hisoblang. 100 birliklik buyurtma mahalliy yetkazishda 105, viloyatga yetkazishda 112 bo'lsin. Manzilni bir qator o'rniga ikki qatorda chiqaring va ikkala narxni qayta tekshiring.

[Manbalar](../../SOURCES.md)
