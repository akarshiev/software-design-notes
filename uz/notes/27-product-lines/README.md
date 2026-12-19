# 27. Product lines va arxitektura qarorlari

[Bosh sahifa](../../README.md) | [Oldingi](../26-quality/README.md)

## Bullet notes

- Product line umumiy yadro va rejalangan variatsiyalarni ajratadi.
- Reference architecture mahsulotlar oilasiga yo'l-yo'riq beradi.
- Tashkilotdagi jamoa chegaralari modul aloqalariga ta'sir qiladi.
- ADR kontekst, tanlov, alternativalar va oqibatlarni saqlaydi.

## Java orqali bog'lash

```java
record Features(boolean scholarships, boolean semesters) {}
// Ruxsat etilgan kombinatsiyalar domen qoidasi bilan tekshiriladi.
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Ta'lim mahsulotlari

- **Vazifa:** Maktab va universitet variantlari uchun umumiy yadro va feature jadvali tuzing.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Ikki umumiy va ikki o'zgaruvchan imkoniyat bor; noqonuniy kombinatsiya va bitta ADR yozilgan.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: SA course-notes, Modules 1-3. Izohlar va vazifa mustaqil qayta yozilgan.
