# 12. Eski interfeysni yangi dasturga moslash

[Mundarija](../../README.md) | [English](../../../notes/12-adapter/README.md)

## Muammo va yechim

Ekranda harorat Celsiusda ko'rsatiladi, eski datchik esa Fahrenheitda o'lchaydi. Datchik qiymatini bevosita chiqarsak, suv muzlaydigan harorat Celsiusda 32 bo'lib ko'rinadi. Oraga bitta moslovchi qo'yamiz. Ekran undan Celsius so'raydi, moslovchi eski datchik bilan gaplashadi.

![Celsius.read() -> SensorAdapter -> LegacySensor. Mos interfeysni chaqirish. Fahrenheitni o'qish](../../../images/12-adapter-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
record SensorAdapter(LegacySensor sensor) implements Celsius {
    public double read() { return (sensor.fahrenheit() - 32) * 5 / 9; }
}
```

1. Dastur `Celsius` orqali `read()` ni chaqiradi.
2. `SensorAdapter` eski qiymatni olib, 32 ni ayiradi va 5/9 ga ko'paytiradi.
3. 212 kiritilganda 100 chiqadi.
4. Haqiqiy datchik xato qaytarsa, moslovchi yangi kelishuvga muvofiq xabar berishi kerak.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Fahrenheit o'qiydigan datchikni Celsiusga moslang. 32 dan 0, 212 dan 100 va -40 dan -40 chiqishini tekshiring. Datchik javob bermasa, aniq xato qaytaring.

[Manbalar](../../SOURCES.md)
