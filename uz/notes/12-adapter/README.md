# 12. Adapter

[Bosh sahifa](../../README.md) | [Oldingi](../11-factory-method/README.md) | [Keyingi](../13-facade/README.md)

## Bullet notes

- Mos kelmaydigan interfeysni mijoz kutgan kontraktga moslaydi.
- Birliklar va xatolar semantikasini ham moslash kerak.

## Java orqali bog'lash

```java
record SensorAdapter(LegacySensor sensor) implements Celsius {
    public double read() { return (sensor.fahrenheit() - 32) * 5 / 9; }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Harorat

- **Vazifa:** Fahrenheit qaytaradigan eski sensorni Celsius kontraktiga ulang.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** 32 F -> 0 C; 212 F -> 100 C; sensor xatosi yashirilmaydi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
