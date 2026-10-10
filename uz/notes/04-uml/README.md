# 04. UML va model tekshirish

[Bosh sahifa](../../README.md) | [Oldingi](../03-coupling/README.md) | [Keyingi](../05-srp/README.md)

## Bullet notes

- Class diagram statik tuzilishni ko'rsatadi.
- Association aloqa, composition esa kuchli butun-qism munosabati.
- Sequence diagram xabarlar tartibini ko'rsatadi.
- State diagram holat, hodisa va guardni belgilaydi.
- Model checking mumkin bo'lgan o'tishlarda invariantni tekshiradi; oddiy test bilan teng emas.

## Java orqali bog'lash

```java
enum Booking { NEW, CONFIRMED, CANCELLED }
// State diagramdagi har o'tishga guard va domen amali kerak.
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Bron

- **Vazifa:** Bron yaratish, tasdiqlash, bekor qilish uchun class, sequence va state diagram chizing.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Bekor qilingan bron tasdiqlanmaydi; ikki parallel so'rov bitta joyni egallay olmaydi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: OOD Course-Notes, Modules 1-3. Izohlar va vazifa mustaqil qayta yozilgan.
