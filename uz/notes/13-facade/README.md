# 13. Facade

[Bosh sahifa](../../README.md) | [Oldingi](../12-adapter/README.md) | [Keyingi](../14-composite/README.md)

## Bullet notes

- Murakkab subsystem uchun sodda kirish nuqtasi.
- Facade mavjud interfeysni soddalashtiradi, Adapter esa moslashtiradi.

## Java orqali bog'lash

```java
record ExportFacade(Exporter exporter, ReceiptStore audit) {
    String run() { String result = exporter.export(); audit.save(result.length()); return result; }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Safar

- **Vazifa:** Chipta, mehmonxona va bildirishni bitta safar xizmatida muvofiqlashtiring.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Mehmonxona xatosida oldingi bronni kompensatsiya qilish siyosati yozilgan.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
