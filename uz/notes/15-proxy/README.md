# 15. Proxy

[Bosh sahifa](../../README.md) | [Oldingi](../14-composite/README.md) | [Keyingi](../16-decorator/README.md)

## Bullet notes

- Asl obyektga kirishni nazorat qiladi.
- Lazy loading, ruxsat va cache turli proxy vazifalari.
- Cache eskirishi uchun aniq siyosat kerak.

## Java orqali bog'lash

```java
static final class LazyText implements Text {
    private Text real;
    int loads;
    public String value() {
        if (real == null) { real = new Plain("loaded"); loads++; }
        return real.value();
    }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Rasm

- **Vazifa:** Rasmni faqat birinchi ko'rsatishda yuklang.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Yaratishda yuklash 0 marta; ikki ko'rsatishda yuklash 1 marta.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
