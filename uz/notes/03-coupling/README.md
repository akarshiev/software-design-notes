# 03. Coupling, cohesion va composition

[Bosh sahifa](../../README.md) | [Oldingi](../02-encapsulation/README.md) | [Keyingi](../04-uml/README.md)

## Bullet notes

- Cohesion bitta modul vazifalarining bog'liqligi.
- Coupling modullar o'rtasidagi qaramlik.
- Composition xatti-harakatni hamkor obyektga topshiradi.
- Inheritance ichki tafsilotlarga bog'lab qo'yishi mumkin.
- Law of Demeter uzoq obyekt zanjirlarini kamaytiradi.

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

## Task: Yetkazish

- **Vazifa:** Buyurtma hisoblashidan manzil formatlash va yetkazish siyosatini ajrating.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Format o'zgarishi narx hisobini o'zgartirmaydi; yangi tarif alohida qo'shiladi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: OOD Course-Notes, Modules 1-3. Izohlar va vazifa mustaqil qayta yozilgan.
