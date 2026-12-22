# 25. Muammoga mos arxitektura uslubini tanlash

[Mundarija](../../README.md) | [English](../../../notes/25-styles/README.md)

## Muammo va yechim

Import dasturi qatorni o'qiydi, bo'sh joylarni tozalaydi, maydonlarni tekshiradi va to'g'ri qatorni saqlaydi. Oqim va filtrlar uslubida har qadam oldingi qadam natijasini oladi. Qatlamli uslubda esa kirish, biznes qoidasi va saqlash alohida vazifa sifatida ajratiladi. Qatlam kod tuzilishiga, tier esa joylashtirishga tegishli.
Boshqa uslublar ishni boshqacha tashkil qiladi. Umumiy omborga tayangan uslubda qismlar bitta saqlash joyidan foydalanadi. Hodisaga tayangan uslubda `EnrollmentAccepted` kabi xabarni qiziqqan qismlar oladi. Interpretator kirish tilida yozilgan qoidani bajaradi. Teskari aloqa usulida tizim o'lchangan qiymatni maqsad bilan solishtirib, chiqishini sozlaydi.

![Raw row -> Clean -> Validate -> Save. O'qish. Tozalash. To'g'ri qatorni qabul qilish](../../../images/25-styles-uz.png)

## Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
interface Filter { String apply(String input); }
```

1. `Filter.apply` bitta satr olib, o'zgartirilgan satrni qaytaradi.
2. Masalan, tozalovchi filtr `  Ada  ` ni `Ada` ga aylantiradi.
3. Keyingi tekshiruvchi filtr shu natijani oladi.
4. Interfeys bitta qadamning shaklini ko'rsatadi.
5. Rad etilgan qator yoki yozishdagi xato uchun butun oqim darajasida qoida yozish kerak.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

`  Ada  `, bo'sh qator va `Ali` ni import qiladigan qatlamli hamda filtrli yechim eskizini tuzing. Bittasini yozib, ikki qator saqlanganini va bitta qator rad etilganini tekshiring. Saqlashda xato bo'lsa, qayta urinish qanday ishlashini ayting. Yangi tekshiruv qoidasini ikkala usulda qayerga qo'shishingizni taqqoslang.

[Manbalar](../../SOURCES.md)
