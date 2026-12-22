# 17. Umumiy ish tartibini asosiy klassda saqlash

[Mundarija](../../README.md) | [English](../../../notes/17-template-method/README.md)

## Muammo va yechim

Importda fayl turi o'zgarsa ham, avval o'qish, keyin tekshirish, so'ng saqlash zarur. Har formatga butun jarayonni ko'chirsak, birida tekshirmasdan saqlab yuborish mumkin. Template Method umumiy tartibni bitta joyda yozadi va o'zgaradigan qadamlarni vorisga topshiradi.

![export() -> create() -> render(). Hujjatni tanlash. Matn olish](../../../images/17-template-method-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static abstract class Exporter {
    abstract Document create();
    final String export() { return "export:" + create().render(); }
}
```

1. Misolda eksport ko'rsatilgan.
2. `final export()` tartibni belgilaydi.
3. Avval vorisning `create()` metodidan hujjat olinadi.
4. Keyin hujjat matnga aylantiriladi va natija yig'iladi.
5. Bu mavzuda qadamlarning tartibiga e'tibor bering.
6. Hujjat yaratishning o'zi Factory Method bo'limida tushuntiriladi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

CSV va qatorli matn importini yozing. Tartib o'qish, tekshirish va saqlash bo'lsin. To'g'ri faylda uchala qadamni qayd qiling. Xato faylda faqat o'qish va tekshirish bajarilsin, ma'lumot saqlanmasin.

[Manbalar](../../SOURCES.md)
