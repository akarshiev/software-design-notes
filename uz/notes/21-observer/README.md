# 21. Observer

[Bosh sahifa](../../README.md) | [Oldingi](../20-command/README.md) | [Keyingi](../22-strategy/README.md)

## Bullet notes

- Publisher o'zgarishni subscriberlarga bildiradi.
- Obunani bekor qilish va listener umri muhim.
- Bitta listener xatosi qolganlarga qanday ta'sir qilishi aniq bo'lsin.

## Java orqali bog'lash

```java
static final class News {
    final List<Consumer<String>> listeners = new ArrayList<>();
    void subscribe(Consumer<String> listener) { listeners.add(listener); }
    void unsubscribe(Consumer<String> listener) { listeners.remove(listener); }
    void publish(String text) {
        for (var listener : List.copyOf(listeners)) listener.accept(text);
    }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Ob-havo

- **Vazifa:** Harorat yangiliklarini ekran va jurnalga tarqating.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Ikki obunachi xabar oladi; bekor qilgan obunachi keyingi xabarni olmaydi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
