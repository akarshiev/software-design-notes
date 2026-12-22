# 09. Biznes qoidalarini texnik vositadan ajratish

[Mundarija](../../README.md) | [English](../../../notes/09-dip/README.md)

## Muammo va yechim

Ro'yxatdan o'tish kodi email xizmatiga o'zi ulansa, hatto noto'g'ri ismni sinash uchun ham xizmatni sozlash kerak bo'lib qolishi mumkin. Ro'yxat qoidasi yuboruvchidan qaysi amalni kutishini belgilasin. Haqiqiy va sinovdagi yuboruvchi bir xil kelishuvga amal qilsin.

![Checkout -> ReceiptStore -> Saved list. Kelishuvga tayanadi. Sinovda ro'yxatga yozadi](../../../images/09-dip-uz.png)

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

1. `Checkout` tuzilayotganda unga `ReceiptStore` uzatiladi.
2. Ishlaydigan misolda `saved::add` qiymatni ro'yxatga yozib, saqlash kelishuvini bajaradi.
3. Talaba chegirmasi bilan `pay(100)` chaqirilsa, ro'yxatga 90 tushadi.
4. Hamkorni tashqaridan berish dependency injection deyiladi.
5. Biznes qoidaning fayl turiga emas, saqlash kelishuviga tayanishi dependency inversion deyiladi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Sinovdagi yuboruvchi murojaatlarni yozib boradigan ro'yxatdan o'tish xizmatini yozing. Yangi, to'g'ri ariza bitta xabar yozsin. Noto'g'ri yoki takroriy ariza xabar yozmasin. Xizmat qoidalariga tegmasdan yuboruvchini konsolga chiqaradigan turga almashtiring.

[Manbalar](../../SOURCES.md)
