# 20. Command

[Bosh sahifa](../../README.md) | [Oldingi](../19-state/README.md) | [Keyingi](../21-observer/README.md)

## Bullet notes

- So'rovni obyekt sifatida saqlaydi.
- Invoker va receiver ajratiladi.
- Undo uchun oldingi holat yoki teskari amal kerak; har amal qaytarilmaydi.

## Java orqali bog'lash

```java
static final class Append {
    final StringBuilder target; final String text;
    int start; boolean executed;
    Append(StringBuilder target, String text) { this.target = target; this.text = text; }
    void execute() {
        if (executed) throw new IllegalStateException();
        start = target.length(); target.append(text); executed = true;
    }
    void undo() {
        if (!executed || !target.toString().equals(target.substring(0, start) + text))
            throw new IllegalStateException("undo requires reverse order");
        target.setLength(start); executed = false;
    }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Muharrir

- **Vazifa:** Matn qo'shish va oxirgi amalni bekor qilishni yarating.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Ikki qo'shishdan keyin undo faqat oxirgisini qaytaradi; bo'sh tarix xavfsiz.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
