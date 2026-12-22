# 26. Tizim sifatini o'lchash va qarorlarni solishtirish

[Mundarija](../../README.md) | [English](../../../notes/26-quality/README.md)

## Muammo va yechim

«Dastur tez bo'lsin» degan talabni tekshirib bo'lmaydi. Qanday hodisa yuz berishi, qanday sharoitda, tizimning qaysi qismi javob berishi va natija qanday o'lchanishini yozing. ATAM usuli shunday ssenariylar yordamida arxitektura tanlovining foydasi va xavfini ko'rib chiqadi. Masalan, kesh tezlikni oshirishi mumkin, ammo eski ma'lumot qaytishi xavfi bor.

![100 users -> Booking API -> p95 <= 200 ms. Parallel so'rovlar. Maqsad](../../../images/26-quality-uz.png)

## Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
record LatencyScenario(int concurrentUsers, int p95Millis) {}
```

1. `LatencyScenario(100, 200)` bir paytda 100 foydalanuvchi ishlaganda p95 ko'pi bilan 200 millisoniya bo'lishini ifodalaydi. p95 taxminan 95 foiz so'rov ulguradigan vaqt chegarasi.
2. Yozuv faqat maqsadni saqlaydi.
3. Uni tekshirish uchun yuklama berib, javob vaqtlarini o'lchash kerak.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Bo'sh joylarni bazadan o'qish va keshdan o'qish usullarini solishtiring. Yuklama sonini, p95 chegarasini va keshdagi ma'lumot qancha vaqt eskirishi mumkinligini belgilang. Baza ishlamay qoladigan ssenariy qo'shing. Ikkala usulda nimadan muammo chiqishi va qanday o'lchashingizni yozing.

[Manbalar](../../SOURCES.md)
