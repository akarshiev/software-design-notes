# 18. Chain of Responsibility

[Bosh sahifa](../../README.md) | [Oldingi](../17-template-method/README.md) | [Keyingi](../19-state/README.md)

## Bullet notes

- So'rov handlerlar zanjiridan o'tadi.
- Har handler ishlash yoki uzatishni hal qiladi.
- Hech kim ishlamagan so'rov natijasi aniq bo'lsin.

## Java orqali bog'lash

```java
record Handler(int limit, Handler next) {
    String handle(int level) {
        if (level <= limit) return "handled:" + limit;
        return next == null ? "unhandled" : next.handle(level);
    }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Yordam

- **Vazifa:** So'rovni operator, mutaxassis va rahbarga murakkabligiga qarab uzating.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Mos handler bir marta ishlaydi; mos handler yo'qligi aniq natija beradi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
