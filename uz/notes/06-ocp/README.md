# 06. OCP

[Bosh sahifa](../../README.md) | [Oldingi](../05-srp/README.md) | [Keyingi](../07-lsp/README.md)

## Bullet notes

- Open/Closed: tanlangan o'zgarish yo'nalishida kengaytirish oson bo'lsin.
- Har bir if xato emas; takroriy tur bo'yicha tanlov signal bo'lishi mumkin.
- Abstractionni real o'zgarish asosida tanlang.

## Java orqali bog'lash

```java
interface Pricing { int total(int minorUnits); }
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Chegirma

- **Vazifa:** Oddiy, talaba va hamkor chegirmalarini alohida siyosatlar bilan hisoblang.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** 100 birlikdan talaba 10 foiz chegirma oladi; yangi siyosat mavjud hisoblagichni tahrirlashni talab qilmaydi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: Mastering the SOLID Principles; solid-smells mashqlari. Izohlar va vazifa mustaqil qayta yozilgan.
