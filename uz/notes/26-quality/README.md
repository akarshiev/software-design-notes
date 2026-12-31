# 26. Tizim sifatini o'lchash va qarorlarni solishtirish

[Mundarija](../../README.md) | [English](../../../notes/26-quality/README.md)

## Muammo va yechim

«Dastur tez bo'lsin» degan talabni tekshirib bo'lmaydi. Qanday hodisa yuz berishi, qanday sharoitda, tizimning qaysi qismi javob berishi va natija qanday o'lchanishini yozing. ATAM usuli shunday ssenariylar yordamida arxitektura tanlovining foydasi va xavfini ko'rib chiqadi. Masalan, kesh tezlikni oshirishi mumkin, ammo eski ma'lumot qaytishi xavfi bor.

![100 users -> Booking API -> p95 <= 200 ms. Parallel so'rovlar. Maqsad](../../../images/26-quality-uz.png)

## Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
record LatencyScenario(int concurrentUsers, int p95Millis) {}
```

1. `LatencyScenario(100, 200)` bir paytda 100 foydalanuvchi ishlaganda p95 ko'pi bilan 200 millisoniya bo'lishini ifodalaydi. p95 taxminan 95 foiz so'rov ulguradigan vaqt chegarasi.
2. Yozuv faqat maqsadni saqlaydi.
3. Uni tekshirish uchun yuklama berib, javob vaqtlarini o'lchash kerak.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Bo'sh joylarni bazadan o'qish va keshdan o'qish usullarini solishtiring. Yuklama sonini, p95 chegarasini va keshdagi ma'lumot qancha vaqt eskirishi mumkinligini belgilang. Baza ishlamay qoladigan ssenariy qo'shing. Ikkala usulda nimadan muammo chiqishi va qanday o'lchashingizni yozing.

## Yechimli masala: joy band qilindi, xat xizmati esa ishlamayapti

27-kursda bitta joy qoldi. Ikki talaba bir vaqtda ariza yubordi. Shu payt xat yuborish xizmati o'n daqiqaga uzildi. Endi ikkita savol bor: nechta talaba qabul qilinadi va xat qachon yetib borishi kerak? Jadvaldagi sonlar mashq uchun tanlangan maqsadlar.

| Sifat ssenariysining qismi | Kursga yozilish misoli |
|---|---|
| Manba va turtki | Ikki talaba ariza beradi. Xat xizmati javob bermay qoladi. |
| Muhit va tekshiriladigan qism | Qabul ochiq. Yozilish xizmati va uning bazasi ishlayapti. |
| Javob va o'lchov | Bitta joy tasdiqlanadi. Navbatda 27 xat bo'lsa va yangisi kelmasa, xizmat qaytgach hammasi 60 soniyada yuboriladi. |

![Bitta transaction joy va outbox yozuvini saqlaydi. Xat keyin yuboriladi.](../../../images/excalidraw/enrollment-outbox.png)

**Qaror.** Joy va yuboriladigan hodisa bitta database transaction ichida saqlanadi. Yuborishni kutayotgan yozuvlar jadvali *outbox* deyiladi. Alohida worker xatni event ID bilan yuboradi. Xat ketib, yuborilgani bazaga yozilmay qolsa, qayta urinish mumkin. Bitta xat kafolati uchun qabul qiluvchi xizmat ham shu ID'ni tanib, takrorni o'tkazib yuborishi kerak. Band qilish vaqti va navbatdagi eng eski xat yoshini alohida o'lchang.

**Chegarani sinang.** Ikki parallel arizadan bittasi joy oladi. G'olib qayta so'rasa, yana joy sarflanmaydi. Bekor qilish bitta joy bo'shatadi. Java mashqi buni bitta process ichida tekshiradi. Xizmat bir nechta nusxada ishlasa, bazada joyni atomar band qilish va bir talabaning faol arizasi takrorlanishini to'sish ham kerak.

[Java mashqi](../../../examples/EnrollmentLab.java) · [Excalidraw fayli](../../../images/excalidraw/enrollment-outbox.excalidraw) · Kitob: *Software Architecture*, 62-71-betlar (sifat ssenariylari va ATAM).

[Manbalar](../../SOURCES.md)
