# 07. LSP

[Bosh sahifa](../../README.md) | [Oldingi](../06-ocp/README.md) | [Keyingi](../08-isp/README.md)

## Bullet notes

- Subtype asosiy tur kontraktini saqlashi kerak.
- Precondition kuchaymasin, postcondition zaiflashmasin.
- Qo'llab-quvvatlanmaydigan meros metodlari yomon ierarxiya belgisi.

## Java orqali bog'lash

```java
interface Movable { String move(); }
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Transport

- **Vazifa:** Harakatlana oladigan va ucha oladigan transport imkoniyatlarini ajrating.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Velosiped uchish metodini majburan amalga oshirmaydi; umumiy harakat mijozida barcha turlar ishlaydi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: Mastering the SOLID Principles; solid-smells mashqlari. Izohlar va vazifa mustaqil qayta yozilgan.
