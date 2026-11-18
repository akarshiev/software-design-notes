# 16. Decorator

[Bosh sahifa](../../README.md) | [Oldingi](../15-proxy/README.md) | [Keyingi](../17-template-method/README.md)

## Bullet notes

- Umumiy kontraktni saqlab obyektni o'raydi.
- Qo'shimcha xatti-harakatlar ketma-ket ulanadi.
- O'rash tartibi natijani o'zgartirishi mumkin.

## Java orqali bog'lash

```java
record Bold(Text inner) implements Text {
    public String value() { return "<b>" + inner.value() + "</b>"; }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Matn

- **Vazifa:** Qalin, kursiv va katta harf formatlarini birlashtiring.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Oddiy matn ishlaydi; ikki format birga ishlaydi; tartib ta'siri tushuntiriladi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
