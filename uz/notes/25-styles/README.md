# 25. Arxitektura uslublari

[Bosh sahifa](../../README.md) | [Oldingi](../24-views/README.md) | [Keyingi](../26-quality/README.md)

## Bullet notes

- Layered tizim mas'uliyatni qatlamlarga ajratadi; layer va tier bir xil emas.
- Repository-based umumiy ma'lumot omboriga tayanadi.
- Pipes and filters oqimni bosqichlarda o'zgartiradi.
- Event-based tizim publisher va consumerni ajratadi, yetkazish semantikasini talab qiladi.
- Interpreter kirish tilini qoidalarga ko'ra bajaradi.
- Process control qayta aloqa orqali o'lchov va maqsadni solishtiradi.

## Java orqali bog'lash

```java
interface Filter { String apply(String input); }
// Pipes-and-filters: keyingi filter oldingi natijani oladi.
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Ma'lumot importi

- **Vazifa:** Import uchun layered va pipes-and-filters variantlarini solishtiring.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Noto'g'ri yozuv, qayta urinish va qisman xato siyosati bor; tanlov ikki sifat talabi bilan asoslangan.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: SA course-notes, Modules 1-3. Izohlar va vazifa mustaqil qayta yozilgan.
