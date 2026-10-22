# 09. DIP

[Bosh sahifa](../../README.md) | [Oldingi](../08-isp/README.md) | [Keyingi](../10-singleton/README.md)

## Bullet notes

- Yuqori darajali siyosat past darajali detalga bevosita bog'lanmasin.
- Ikkalasi kontraktga tayansin.
- Dependency injection obyektni tashqaridan uzatish usuli; DIP bilan aynan bir tushuncha emas.

## Java orqali bog'lash

```java
static final class Checkout {
    private final Pricing pricing;
    private final ReceiptStore store;
    Checkout(Pricing pricing, ReceiptStore store) {
        this.pricing = pricing; this.store = store;
    }
    int pay(int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int total = pricing.total(amount);
        store.save(total);
        return total;
    }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Xabar

- **Vazifa:** Ro'yxatdan o'tish xizmatidan email provayderini ajrating.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Fake yuboruvchi bilan tarmoqsiz tekshiriladi; provayder almashtirilganda biznes qoidasi saqlanadi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: Mastering the SOLID Principles; solid-smells mashqlari. Izohlar va vazifa mustaqil qayta yozilgan.
