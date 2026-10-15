# 05. SRP

[Bosh sahifa](../../README.md) | [Oldingi](../04-uml/README.md) | [Keyingi](../06-ocp/README.md)

## Bullet notes

- Single Responsibility: modulning o'zgarish sabablari bir mas'uliyat atrofida bo'lsin.
- Hisoblash, saqlash va chiqarish turli sabablar bilan o'zgaradi.
- Juda mayda klasslar ham o'qishni qiyinlashtirishi mumkin.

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

## Task: Hisobot

- **Vazifa:** Sotuv hisoboti hisoblash, faylga saqlash va chop etishni bitta modulda bajarmasin.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Format almashtirilganda summa o'zgarmaydi; saqlash xatosi hisoblash testiga ta'sir qilmaydi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: Mastering the SOLID Principles; solid-smells mashqlari. Izohlar va vazifa mustaqil qayta yozilgan.
