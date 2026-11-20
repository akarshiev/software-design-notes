# 17. Template Method

[Bosh sahifa](../../README.md) | [Oldingi](../16-decorator/README.md) | [Keyingi](../18-chain/README.md)

## Bullet notes

- Asosiy algoritm skeletonini base class belgilaydi.
- Subclass ayrim bosqichlarni amalga oshiradi.
- Strategy composition orqali algoritmni almashtiradi.

## Java orqali bog'lash

```java
static abstract class Exporter {
    abstract Document create();
    final String export() { return "export:" + create().render(); }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Import

- **Vazifa:** O'qish, tekshirish, saqlash bosqichlari bilan ikki format import qiling.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Tekshiruv yiqilsa saqlash bajarilmaydi; bosqichlar tartibi saqlanadi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
