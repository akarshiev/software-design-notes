# 11. Obyekt yaratish tanlovini vorisga berish

[Mundarija](../../README.md) | [English](../../../notes/11-factory-method/README.md)

## Muammo va yechim

Matn va jadval eksporti bir xil tartibda ishlashi mumkin, ammo natijada turli hujjat yaratiladi. Formatni tekshirish shartlarini jarayon bo'ylab sochib yuborsak, har yangi format umumiy kodga tegadi. Factory Method umumiy jarayonga bitta yaratish metodini beradi, qaysi hujjat yaratilishini voris klass hal qiladi.

![Exporter.export() -> create() -> Document.render(). Vorisdan hujjat so'rash. Hujjatni matnga aylantirish](../../../images/11-factory-method-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
interface Document {
    String render();
}

static abstract class Exporter {
    abstract Document create();

    final String export() {
        Document document = create();
        return "export:" + document.render();
    }
}

static final class TextExporter extends Exporter {
    Document create() {
        return () -> "text";
    }
}
```

1. `export()` avval `create()` ni chaqiradi.
2. Obyekt `TextExporter` bo'lsa, shu klassning metodi `Document` qaytaradi.
3. Hujjatning `render()` metodi `text` beradi.
4. Umumiy metod boshiga `export:` ni qo'shadi va `export:text` hosil bo'ladi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Matn va jadval eksportini yozing. Umumiy amal orqali `export:text` va `export:table` oling. Uchinchi tur qo'shing, ikkita eski natijani qayta tekshiring va umumiy eksport tartibini saqlang.

[Manbalar](../../SOURCES.md)
