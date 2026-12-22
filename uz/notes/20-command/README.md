# 20. Amalni saqlash va orqaga qaytarish

[Mundarija](../../README.md) | [English](../../../notes/20-command/README.md)

## Muammo va yechim

Matn muharririda foydalanuvchi oxirgi amalni bekor qilishi kerak. Matnga so'z qo'shib, eski holatni unutib yuborsak, keyin aynan nimani olib tashlash kerakligini bilmaymiz. Command amali va uni qaytarish uchun kerak bo'lgan ma'lumotni bitta obyektga joylaydi.

![Before: hi -> After: hi! -> Restored: hi. Bajarish. Bekor qilish](../../../images/20-command-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Append {
    final StringBuilder target; final String text;
    String before; boolean executed;
    Append(StringBuilder target, String text) { this.target = target; this.text = text; }
    void execute() {
        if (executed) throw new IllegalStateException();
        before = target.toString(); target.append(text); executed = true;
    }
    void undo() {
        if (!executed || !target.toString().equals(before + text))
            throw new IllegalStateException("undo requires reverse order");
        target.setLength(0); target.append(before); executed = false;
    }
}
```

1. `Append` matn va qo'shiladigan belgilarni qabul qiladi.
2. `execute()` eski matnni eslab qoladi va belgilarni qo'shadi.
3. `undo()` joriy matn aynan shu amal chiqargan natijaga tengligini tekshiradi.
4. Mos bo'lsa, eski nusxani qaytaradi.
5. Bir nechta amal bo'lsa, tarixda eng oxirgisini avval qaytaring.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

`hi` dan boshlang. Avval `!`, keyin `?` qo'shing va `hi!?` oling. Ikki marta bekor qilib, avval `hi!`, keyin `hi` ga qayting. Uchinchi urinishda matn o'zgarmasin va tarix bo'shligi aytilsin.

[Manbalar](../../SOURCES.md)
