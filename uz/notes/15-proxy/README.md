# 15. Obyektga murojaatni vositachi orqali boshqarish

[Mundarija](../../README.md) | [English](../../../notes/15-proxy/README.md)

## Muammo va yechim

Galereyada yuzlab rasm bor, lekin foydalanuvchi bittasini ochishi mumkin. Hammasini boshida yuklasak, vaqt va xotira sarflanadi. Proxy asl obyekt bilan bir xil amalni taklif qiladi va og'ir ishni birinchi murojaatgacha kechiktiradi.

![Caller -> LazyText -> Plain. value() ni chaqiradi. Birinchi o'qishda yaratiladi](../../../images/15-proxy-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class LazyText implements Text {
    private Text real;
    int loads;
    public String value() {
        if (real == null) { real = new Plain("loaded"); loads++; }
        return real.value();
    }
}
```

1. `LazyText` ham `Text` interfeysiga mos.
2. Birinchi `value()` chaqiruvida `real` hali bo'sh, shuning uchun `Plain` yaratiladi va `loads` bittaga oshadi.
3. Ikkinchi safar mavjud obyekt ishlatiladi.
4. O'qishdan avval hisob 0, ikki o'qishdan keyin 1.
5. Misol ketma-ket murojaatlar uchun yozilgan.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Rasmni birinchi ko'rsatishda yuklaydigan galereya elementi yozing. Yaratilganda hisob 0, ikki namoyishdan keyin 1 bo'lsin. Birinchi yuklash muvaffaqiyatsiz bo'lsa, keyingi namoyishda qayta urinish bo'ladimi, yozing va tekshiring.

[Manbalar](../../SOURCES.md)
