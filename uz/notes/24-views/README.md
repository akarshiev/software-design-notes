# 24. Arxitektura va 4+1

[Bosh sahifa](../../README.md) | [Oldingi](../23-mvc/README.md) | [Keyingi](../25-styles/README.md)

## Bullet notes

- Logical: domen tuzilishi; process: parallel ish va aloqa.
- Development: kod modullari; physical: joylashtirish.
- +1 ssenariy qolgan ko'rinishlarni tekshiradi.
- Component, package, deployment va activity diagram turli savollarga javob beradi.

## Java orqali bog'lash

```java
interface EnrollmentPort { void enroll(String student, String course); }
// Port logical chegarani ifodalaydi; deployment alohida qaror.
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Onlayn ta'lim

- **Vazifa:** Kursga yozilish uchun 4+1 ko'rinish va deployment diagram tayyorlang.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Har ko'rinish bir ssenariyga bog'langan; jarayon va server tushunchalari farqlangan.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: SA course-notes, Modules 1-3. Izohlar va vazifa mustaqil qayta yozilgan.
