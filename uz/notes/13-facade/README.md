# 13. Bir nechta xizmat uchun bitta kirish amali

[Mundarija](../../README.md) | [English](../../../notes/13-facade/README.md)

## Muammo va yechim

Eksportdan keyin bajarilgan ishni jurnalga yozish kerak. Har chaqiruvchi ikkala amalni o'zi yozsa, ayrim joyda jurnal unutilishi mumkin. Facade odatdagi ketma-ketlikni bitta amalga yig'adi. Eksportchi va jurnal alohida vazifalarini bajarishda davom etadi.

![Caller -> ExportFacade -> Exporter, Audit. Bitta amalni chaqirish. Eksport qilish. Uzunlikni yozish](../../../images/13-facade-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
record ExportFacade(Exporter exporter, ReceiptStore audit) {
    String run() { String result = exporter.export(); audit.save(result.length()); return result; }
}
```

1. `ExportFacade.run()` eksport natijasini oladi, uzunligini jurnalga yozadi va natijani qaytaradi.
2. `export:text` uzunligi 11.
3. Eksport xato bersa, navbatdagi yozuv bajarilmaydi.
4. Asl dasturda eksport o'tib, jurnal yozilmay qolgan holat uchun ham qoida kerak.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Transport va mehmonxona band qiladigan, hammasi o'tgach xabar yuboradigan bitta amal yozing. Muvaffaqiyatda uchala ish ham bajarilsin. Transportdan keyin mehmonxona xato bersa, transportni bekor qiling va muvaffaqiyat xabari yuborilmaganini tekshiring.

[Manbalar](../../SOURCES.md)
