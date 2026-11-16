# 14. Composite

[Bosh sahifa](../../README.md) | [Oldingi](../13-facade/README.md) | [Keyingi](../15-proxy/README.md)

## Bullet notes

- Leaf va composite umumiy kontraktga ega.
- Daraxt ustida rekursiv amal bajariladi.
- Siklga ruxsat berish rekursiyani buzadi.

## Java orqali bog'lash

```java
record Folder(List<Node> children) implements Node {
    Folder { children = List.copyOf(children); }
    public int size() { return children.stream().mapToInt(Node::size).sum(); }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Papkalar

- **Vazifa:** Fayl va ichma-ich papkalarning umumiy hajmini hisoblang.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** 10 va 20 baytli fayllar jami 30; bo'sh papka 0; sikl rad etiladi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
