# 26. Quality attributes va ATAM

[Bosh sahifa](../../README.md) | [Oldingi](../25-styles/README.md) | [Keyingi](../27-product-lines/README.md)

## Bullet notes

- Sifat talabi o'lchanadigan ssenariy bo'lsin.
- Stimulus, muhit, ta'sirlangan qism, javob va mezon yoziladi.
- ATAM risklar, sensitivity va trade-off nuqtalarini ochadi; avtomatik ball kalkulyatori emas.
- Availability, performance va modifiability o'zaro murosani talab qiladi.

## Java orqali bog'lash

```java
record LatencyScenario(int concurrentUsers, int p95Millis) {}
// Mezonga erishilganini kod turi emas, yuklama o'lchovi isbotlaydi.
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Bron platformasi

- **Vazifa:** Yuklama va servis uzilishi uchun sifat ssenariylari va ikki arxitektura variantini baholang.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Javob vaqti uchun percentil hamda yuklama berilgan; har variantning riski va tekshirish usuli yozilgan.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: SA course-notes, Modules 1-3. Izohlar va vazifa mustaqil qayta yozilgan.
