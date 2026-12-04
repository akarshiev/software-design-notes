# 23. MVC

[Bosh sahifa](../../README.md) | [Oldingi](../22-strategy/README.md) | [Keyingi](../24-views/README.md)

## Bullet notes

- Model domen holati va qoidalarini saqlaydi.
- View ko'rsatadi, Controller kiritishni boshqaradi.
- Model UI kutubxonasiga bog'lanmasin.

## Java orqali bog'lash

```java
record Course(String title) {}
interface CourseView { void show(Course course); }
record CourseController(CourseView view) {
    void open(Course course) { view.show(course); }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Vazifalar

- **Vazifa:** Vazifa qo'shish va tugallash uchun model, view va controllerni ajrating.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Model interfeyssiz tekshiriladi; bo'sh nom rad etiladi; ikki view bir modeldan foydalana oladi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
