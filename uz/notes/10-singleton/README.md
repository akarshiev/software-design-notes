# 10. Bitta nusxadan foydalanish

[Mundarija](../../README.md) | [English](../../../notes/10-singleton/README.md)

## Muammo va yechim

Dastur ishlayotganida barcha qismlar bir xil sozlamani o'qishi kerak bo'lishi mumkin. Har qism sozlamani o'zi yuklab, keyin o'zgartirsa, biri sinov rejimida, boshqasi boshqa rejimda ishlab qoladi. Avval bitta nusxa qayerda yetarli ekanini belgilang. Bu misolda bitta Java dasturi doirasidagi sozlama ko'rsatilgan.

![Callers -> Config.INSTANCE -> demo. Bitta nusxani oladi. Rejimni o'qiydi](../../../images/10-singleton-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
enum Config { INSTANCE; public String mode() { return "demo"; } }
```

1. `Config` ichida bitta qiymat bor: `INSTANCE`.
2. Ikki joydan `Config.INSTANCE` ni olsak, ikkalasi bitta obyektga murojaat qiladi.
3. `mode()` metodi `demo` qaytaradi.
4. Rejimni o'zgartirish amali yo'q, shuning uchun bir chaqiruvchi boshqasining natijasini o'zgartira olmaydi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Rejimi `demo` bo'lgan o'zgarmas sozlama yozing. Dasturdagi ikki joydan uni olib, ikkalasi bitta nusxaga murojaat qilishini tekshiring. Sozlamasi boshqa bo'lgan sinovni qanday yozishingizni tushuntiring.

[Manbalar](../../SOURCES.md)
