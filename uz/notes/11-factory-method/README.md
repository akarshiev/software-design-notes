# 11. Factory Method

[Bosh sahifa](../../README.md) | [Oldingi](../10-singleton/README.md) | [Keyingi](../12-adapter/README.md)

## Bullet notes

- Creator ishlab chiqarish nuqtasini belgilaydi, subclass mahsulot turini tanlaydi.
- Simple factory bitta tanlov funksiyasi; Factory Method meros orqali yaratishni o'zgartiradi.

## Java orqali bog'lash

```java
static abstract class Exporter {
    abstract Document create();
    final String export() { return "export:" + create().render(); }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Eksport

- **Vazifa:** Umumiy eksport jarayonini saqlab, matn va jadval mahsulotini turli creator orqali yarating.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Yangi creator umumiy eksport algoritmini o'zgartirmaydi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
