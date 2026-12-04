# 22. Strategy va Flyweight

[Bosh sahifa](../../README.md) | [Oldingi](../21-observer/README.md) | [Keyingi](../23-mvc/README.md)

## Bullet notes

- Strategy almashtiriladigan algoritmni composition bilan beradi.
- Flyweight ko'p obyekt orasida o'zgarmas ichki holatni ulashadi.
- Tashqi holat chaqiruvda uzatiladi; foydalanuvchiga xos mutable ma'lumot ulashilmasin.

## Java orqali bog'lash

```java
static final class Icons {
    final Map<String, Icon> cache = new HashMap<>();
    Icon get(String kind) { return cache.computeIfAbsent(kind, Icon::new); }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Xarita

- **Vazifa:** Belgilar ikonkasini turi bo'yicha ulashing, koordinatani tashqarida saqlang.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Bir turdagi ikonka bir obyekt; ikki belgi koordinatasi mustaqil.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
