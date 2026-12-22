# 18. So'rovni navbatdagi mutaxassisga uzatish

[Mundarija](../../README.md) | [English](../../../notes/18-chain/README.md)

## Muammo va yechim

Yordam so'rovi oddiy bo'lsa, operator hal qiladi. Murakkab bo'lsa, mutaxassisga o'tadi. So'rov yuboruvchi kimga borishini oldindan bilishi shart emas. Har bo'g'in o'ziga mosligini tekshiradi, mos kelmasa keyingisiga uzatadi.

![Level 2 -> Handler 1 -> Handler 3. Birinchi urinish. Keyingisiga uzatish](../../../images/18-chain-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
record Handler(int limit, Handler next) {
    String handle(int level) {
        if (level <= limit) return "handled:" + limit;
        return next == null ? "unhandled" : next.handle(level);
    }
}
```

1. `Handler.handle` so'rov darajasini o'z chegarasi bilan solishtiradi.
2. 2 darajali so'rov 1 chegarasidan katta, shuning uchun keyingi bo'g'inga o'tadi.
3. Chegarasi 3 bo'lgan bo'g'in uni olib, `handled:3` qaytaradi.
4. Mos bo'g'in topilmasa, `unhandled` chiqadi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Chegaralari 1, 3 va 5 bo'lgan zanjir tuzing. Darajasi 1, 2 va 6 bo'lgan so'rovlarni yuboring. Birinchisini birinchi bo'g'in, ikkinchisini ikkinchi bo'g'in qabul qilsin. Uchinchi so'rovga aniq rad javobi chiqsin.

[Manbalar](../../SOURCES.md)
