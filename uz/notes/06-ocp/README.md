# 06. Yangi qoidani kengaytma sifatida qo'shish

[Mundarija](../../README.md) | [English](../../../notes/06-ocp/README.md)

## Muammo va yechim

Har yangi chegirma uchun to'lov kodini ochib, yana bitta shart yozsak, talaba uchun kiritilgan o'zgarish boshqa mijozning hisobini buzishi mumkin. O'zgaradigan ishni, ya'ni chegirmani hisoblashni, alohida qoidaga bering. Bunday ajratish yangi qoidalar haqiqatan qo'shiladigan joyda foydali.

![100 -> Pricing -> 90. Talaba chegirmasini qo'llash. Natijani qaytarish](../../../images/06-ocp-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
interface Pricing { int total(int minorUnits); }
```

1. `Pricing.total` summani pulning eng kichik birligida olib, to'lanadigan miqdorni qaytaradi.
2. `n -> n - n / 10` qoidasi 100 ni 10 ga bo'lib, chiqqan 10 ni ayiradi.
3. Natija 90.
4. Boshqa chegirmani ham shu interfeysga mos yozish mumkin, `Checkout.pay` ning chaqirish tartibi o'sha-o'sha.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

100 birliklik buyurtma uchun oddiy mijozga 100, talabaga 90, hamkorga 85 chiqaring. Keyin 5 foizli aksiya qoidasini alohida qo'shib, 95 oling. Eski hisoblagich kodini tahrirlamasdan yangi qoidani qanday ulaganingizni ko'rsating.

[Manbalar](../../SOURCES.md)
