# 24. Tizimga to'rt tomondan qarash va ularni ssenariyda bog'lash

[Mundarija](../../README.md) | [English](../../../notes/24-views/README.md)

## Muammo va yechim

Dasturchi kursga yozilish qoidasi qaysi modulda ekanini bilishi kerak. Tizimni ishga tushiradigan mutaxassis qaysi serverda ishlashini so'raydi. Ikki talaba bir paytning o'zida yozilsa, ularning so'rovlari qanday bajarilishi ham alohida savol. 4+1 usuli tuzilish, ishlash jarayoni, kod tuzilishi va joylashtirishni alohida ko'rsatadi. Ssenariy shu to'rttasini birga ishlatib ko'radi.

![Enrollment -> Logical, Process, Development, Physical. Domen. Jarayon. Kod. Joylashtirish](../../../images/24-views-uz.png)

## Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
interface EnrollmentPort { void enroll(String student, String course); }
```

1. `EnrollmentPort.enroll` yozilish amalining kirish nuqtasini ko'rsatadi.
2. Mantiqiy ko'rinishda u talaba va kursni qabul qiladi.
3. Kod tuzilishida amalga oshirilishi yozilish modulida turishi mumkin.
4. Ishlash vaqtida ikki so'rov unga bir paytda kelishi mumkin.
5. Joylashtirish chizmasida API dasturi va baza qaysi serverlarda ishlashi ko'rsatiladi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Kursga yozilish uchun to'rtta ko'rinish chizing. Bitta muvaffaqiyatli so'rovni va oxirgi joy uchun ikki so'rovni ko'rinishlar bo'ylab kuzating. Mas'ul modul, parallel jarayon yoki oqimlar va serverlarni nomlang. Joy chegarasi qayerda tekshirilishini yozing.

[Manbalar](../../SOURCES.md)
