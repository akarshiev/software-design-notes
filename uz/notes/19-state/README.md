# 19. State

[Bosh sahifa](../../README.md) | [Oldingi](../18-chain/README.md) | [Keyingi](../20-command/README.md)

## Bullet notes

- Obyekt xatti-harakati joriy holatga bog'liq.
- O'tishlar ruxsat etilgan hodisalar bilan boshqariladi.
- State holat bilan, Strategy algoritm tanlovi bilan bog'liq.

## Java orqali bog'lash

```java
enum OrderState {
    NEW, PAID, SHIPPED;
    OrderState pay() {
        if (this != NEW) throw new IllegalStateException();
        return PAID;
    }
}
```

[Umumiy ishlaydigan misollar](../../../examples/DesignExamples.java) ichidan shu konseptga mos qismni toping. Misolni ishga tushirgach, qaysi mas'uliyat qaysi turda ekanini tushuntiring. Arxitektura mavzularida bu kod faqat modul chegarasini ko'rsatadi, to'liq tizimni emas.

## Task: Buyurtma

- **Vazifa:** Yangi, to'langan, jo'natilgan va bekor holatlarni loyihalang.
- **Til:** o'zingiz tanlang; tayyor starter kod talab qilinmaydi.
- **Qabul mezonlari:** Jo'natilganni bekor qilish rad etiladi; qayta to'lash ikkinchi to'lov yaratmaydi.
- **Topshirish:** kod, ishga tushirish yo'riqnomasi, kamida uchta tekshiruv holati va tanlovingiz haqida 5-8 jumla. Diagramma talab qilingan joyda diagrammani ham qo'shing.
- **Qo'shimcha:** yangi talab o'ylab toping va o'zgaradigan modullarni oldindan sanang.

## O'zini tekshirish

- Bu yechim qaysi o'zgarishni arzonlashtiradi?
- Qaysi murakkablikni qo'shadi va qachon sodda yechim yetarli?
- Xato holatida invariant saqlanadimi?

Manba yo'nalishi: DPs Course-Notes, Modules 1-3; pattern practice arxivlari. Izohlar va vazifa mustaqil qayta yozilgan.
