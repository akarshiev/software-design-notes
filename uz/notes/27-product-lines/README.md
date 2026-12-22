# 27. Bir oiladagi mahsulotlar va arxitektura qarorlari

[Mundarija](../../README.md) | [English](../../../notes/27-product-lines/README.md)

## Muammo va yechim

Maktab va universitetda kursga yozilish bir xil bo'lishi mumkin, lekin semestr va stipendiya faqat universitetga kerak. Dasturdan ikki nusxa olib rivojlantirsak, bitta xatoni ikki joyda tuzatishga to'g'ri keladi. Mahsulot oilasida umumiy qism va variantga xos imkoniyatlar ajratiladi. ADR esa qaror nima uchun tanlanganini, boshqa variantlarni va oqibatini yozib qoldiradi.

![Shared enrollment -> School, University. Umumiy imkoniyatlar. Semestr qo'shiladi](../../../images/27-product-lines-uz.png)

## Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
record Features(boolean scholarships, boolean semesters) {}
```

1. `Features` stipendiya va semestr yoqilganini saqlaydi.
2. `new Features(false, false)` maktabni, `new Features(true, true)` universitetni ifodalashi mumkin.
3. Stipendiya uchun semestr shart bo'lsa, konfiguratsiyani qabul qilish paytida shu shartni tekshiring.
4. Bu qisqa yozuv hozircha faqat ikkita belgini saqlaydi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Maktab va universitet uchun ikki umumiy va ikki farqli imkoniyatni jadvalga yozing. Ikkala to'g'ri variant qabul qilinsin. Semestrsiz stipendiya varianti rad etilsin. Umumiy dastur va ikkita alohida dastur tanlovini bitta ADRda taqqoslang.

[Manbalar](../../SOURCES.md)
