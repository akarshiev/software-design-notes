# 16. Obyektni o'rab, amalini kengaytirish

[Mundarija](../../README.md) | [English](../../../notes/16-decorator/README.md)

## Muammo va yechim

Xabar qalin, qiya yoki ikkalasi birga bo'lishi mumkin. Har bir kombinatsiyaga alohida klass yozsak, formatlar ko'payishi bilan klasslar ham ko'payadi. Decorator mavjud obyektni o'raydi va uning natijasiga bitta qo'shimcha ish bajaradi.

![Plain -> Bold -> Wrapped text. Ichki matnni o'qish. Teglarni qo'shish](../../../images/16-decorator-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
record Bold(Text inner) implements Text {
    public String value() { return "<b>" + inner.value() + "</b>"; }
}
```

1. `Plain("hi")` `hi` ni qaytaradi.
2. `Bold` ichidagi `Text` ning `value()` metodini chaqiradi.
3. Chiqqan matnni `<b>` va `</b>` bilan o'raydi.
4. `Bold` ham `Text` bo'lgani uchun uni keyin qiya yozuvga o'zgartiradigan obyekt bilan o'rash mumkin.
5. O'rash tartibi tashqi tegni belgilaydi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Oddiy, qalin va qiya matn amallarini yozing. `hi` uchun asl matnni, `<b>hi</b>` va `<i><b>hi</b></i>` natijalarini tekshiring. O'rash tartibini almashtirib, teglar o'rni qanday o'zgarishini ko'rsating.

[Manbalar](../../SOURCES.md)
