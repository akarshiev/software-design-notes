# 08. Interfeysni mijozga kerakli amallar bo'yicha ajratish

[Mundarija](../../README.md) | [English](../../../notes/08-isp/README.md)

## Muammo va yechim

Hujjat chop etadigan dasturga faqat chop etish amali kerak. Qurilma interfeysi skanerlashni ham talab qilsa, oddiy printer qo'llamaydigan amalni yozishga majbur bo'ladi. Turli dastur qismlariga turli amallar kerak bo'lsa, interfeyslarni shu ehtiyojga qarab ajrating.

![Client -> Movable, Flying. Harakat uchun. Uchish uchun](../../../images/08-isp-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
interface Movable {
    String move();
}

interface Flying extends Movable {
    String fly();
}
```

1. Yo'nalish tuzuvchi qism `Movable` ni so'raydi va `move()` ni chaqiradi.
2. Parvoz rejalagichi esa `Flying` ni so'raydi.
3. Velosiped faqat harakatni ta'minlaydi.
4. Printer misolida ko'p vazifali qurilma chop etish va skanerlash interfeyslarining ikkalasini ham bajarishi mumkin.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Printer, skaner va ikkala ishni bajaradigan qurilmani modellashtiring. Chop etish oynasi printer va ko'p vazifali qurilma bilan ishlasin. Skanerlash oynasi skaner va ko'p vazifali qurilma bilan ishlasin. Har oyna faqat o'ziga kerakli amalni so'rasin.

[Manbalar](../../SOURCES.md)
