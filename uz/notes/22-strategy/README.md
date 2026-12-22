# 22. Algoritm tanlash va umumiy ma'lumotni bo'lishish

[Mundarija](../../README.md) | [English](../../../notes/22-strategy/README.md)

## Muammo va yechim

Ikki holatni tasavvur qiling. Buyurtmada chegirma qoidasi mijozga qarab almashadi. Xaritada esa mingta belgi bir xil ikonka ishlatishi mumkin. Strategy kerakli hisoblash usulini tanlashga yordam beradi. Flyweight takrorlanadigan o'zgarmas ma'lumotni bo'lishadi, har belgining koordinatasi esa alohida turadi.

![Markers -> Icons -> Shared pin. Tur bo'yicha so'rash. Bitta ikonkani ishlatish](../../../images/22-strategy-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Icons {
    final Map<String, Icon> cache = new HashMap<>();
    Icon get(String kind) { return cache.computeIfAbsent(kind, Icon::new); }
}

static int studentTotal() {
    Pricing student = amount -> amount - amount / 10;
    return new Checkout(student, total -> {}).pay(100);
}
```

1. Strategy misolida `Checkout` unga berilgan `Pricing` ni chaqiradi.
2. Boshqa funksiya bersangiz, summa boshqa qoida bilan chiqadi.
3. Flyweight misolida `Icons.get("pin")` xaritadan qiymat qidiradi.
4. `computeIfAbsent` birinchi safar ikonka yaratadi, ikkinchisida shu obyektni beradi.
5. Koordinatani ikonka ichida saqlamang.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

100 birliklik buyurtmaga oddiy va talaba narxini qo'llab, 100 va 90 oling. Xaritada koordinatasi turlicha ikkita `pin` belgi yarating. Ular bitta ikonkaga murojaat qilsin. Birini ko'chirganda ikkinchisi o'rnida qolsin.

[Manbalar](../../SOURCES.md)
