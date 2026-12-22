# 04. UML orqali bron jarayonini tasvirlash

[Mundarija](../../README.md) | [English](../../../notes/04-uml/README.md)

## Muammo va yechim

Joy band qilish dasturini yozishdan oldin uchta savol bering. Bron qanday ma'lumot saqlaydi? Tasdiqlashda qaysi qismlar qanday tartibda ishlaydi? Bekor qilingan bronni yana tasdiqlasa bo'ladimi? UML klass chizmasi tuzilmani, ketma-ketlik chizmasi murojaatlar tartibini, holat chizmasi esa mumkin bo'lgan o'tishlarni ko'rsatadi.
Kichik modelda borish mumkin bo'lgan har bir holatni yozing va har birida amallarni tekshiring. Kattaroq modelda model checking vositasi bu yo'llarni avtomatik tekshirishi mumkin. Holatning nomi qaysi amal bajarilishini o'zi belgilamaydi.

![NEW -> CONFIRMED -> CANCELLED. Tasdiqlash. Bekor qilish](../../../images/04-uml-uz.png)

## Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
enum Booking { NEW, CONFIRMED, CANCELLED }
```

1. `Booking` uchta holatni nomlaydi.
2. `enum` tufayli maydonga faqat shu qiymatlar yoziladi.
3. Qaysi amalda qayerga o'tish mumkinligini esa alohida belgilash kerak.
4. `CANCELLED` holatidan chiqadigan yo'llarni ko'ring.
5. Talabga zid ravishda `CONFIRMED` ga qaytish mumkin bo'lsa, chizmani tuzating.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Bitta joyni band qilish, tasdiqlash va bekor qilish uchun uch turdagi chizma chizing. Muvaffaqiyatli tasdiqni va bekor qilingandan keyingi rad javobini ko'rsating. Ikki kishi oxirgi joyni so'rasa, qaysi tekshiruv va yozuv bo'linmas bitta amal bo'lishini yozing.

[Manbalar](../../SOURCES.md)
