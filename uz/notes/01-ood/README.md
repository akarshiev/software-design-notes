# 01. Obyekt va uning vazifasi

[Mundarija](../../README.md) | [English](../../../notes/01-ood/README.md)

## Muammo va yechim

Kutubxonada bitta kitobdan ikkita nusxa bo'lishi mumkin. Kitob nomiga bitta «berildi» belgisi qo'ysak, birinchi nusxa berilishi bilan ikkinchisi ham band ko'rinadi. Har nusxaga alohida raqam bering. Ijara yozuvida qaysi nusxa kimga berilganini saqlang. CRC kartochkasiga obyektning nomi, vazifasi va qaysi obyektlar bilan ishlashini yozing.
Nusxa A va nusxa B ning kitob nomi bir xil bo'lsa ham, ular alohida nusxa. Bu yerda nusxa raqami muhim. Kitob tavsifi esa nomi va boshqa qiymatlari bo'yicha solishtirilishi mumkin.

![Caller -> Stock -> Quantity. Kirim yoki chiqim. Qoldiqni saqlaydi](../../../images/01-ood-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Stock {
    private int quantity;
    void receive(int n) {
        if (n <= 0) throw new IllegalArgumentException("positive quantity required");
        quantity = Math.addExact(quantity, n);
    }
    void ship(int n) {
        if (n <= 0 || n > quantity) throw new IllegalArgumentException("invalid shipment");
        quantity -= n;
    }
    int quantity() { return quantity; }
}
```

1. Java misoli ombor haqida.
2. Qoldiqni `Stock` saqlaydi.
3. `receive(5)` beshta mahsulot qo'shadi.
4. `ship(2)` avval qoldiq yetarliligini tekshiradi, keyin ikkitasini ayiradi.
5. Uchta mahsulot qoladi.
6. Qoldiqni to'g'ri yuritish shu obyektning vazifasi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Bitta kitob nomi va A hamda B nusxalari uchun ijara hisobini tuzing. A va B ni ikki o'quvchiga bering. A band paytda uni yana berish rad etilsin. A qaytarilgach, uni qayta berib ko'ring.

## Yechimli masala: 27-nusxa kimda?

Kutubxonachi bitta kitobning 27 va 28-raqamli nusxalarini qabul qildi. O'quvchi 27-ni oldi. Katalogda 28-nusxa qanday ko'rinishi kerak? Har tushuncha uchun CRC karta tuzing. *Class* - obyekt turi, *responsibility* - u javob beradigan savol, *collaborator* - javob uchun kerak bo'ladigan boshqa obyekt.

| Class | Vazifasi | Hamkori |
|---|---|---|
| Title | Nashr haqidagi nom va ISBN'ni bir marta saqlaydi | BookCopy |
| BookCopy | Beriladigan aniq nusxani taniydi | Title, Loan |
| Loan | Nusxani kim olgani, muddati va qaytganini saqlaydi | BookCopy |

Bandlikni tekshirish uchun aynan shu nusxaning faol loan yozuvini qidiring. Ikkinchi o'quvchi 28-ni olishi mumkin. 27 qaytsa, uning loan yozuvi yopiladi va tarixda qoladi. Sinovda ikkala nusxani bering, 27-ni qaytaring. 28 hamon ikkinchi o'quvchida qolishi kerak. Ikki kutubxonachi bir vaqtda ishlasa, bitta nusxaga ko'pi bilan bitta faol loan ochilishini umumiy bazada ham tekshiring.

![Bitta nashrning bir necha nusxasi bor. Har bir nusxada ko'pi bilan bitta faol loan bo'ladi.](../../../images/excalidraw/copy-and-loan.png)

[Excalidraw'da tahrirlash uchun fayl](../../../images/excalidraw/copy-and-loan.excalidraw) · Kitob: *Object-Oriented Design*, 17-18-betlar (CRC).

[Manbalar](../../SOURCES.md)
