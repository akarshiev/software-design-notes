# 23. Ma'lumot, ko'rinish va boshqaruvni ajratish

[Mundarija](../../README.md) | [English](../../../notes/23-mvc/README.md)

## Muammo va yechim

Vazifalar ro'yxatini veb-sahifada ham, terminalda ham ko'rsatish mumkin. Vazifa nomini tekshirish qoidasi oynaning ichida bo'lsa, boshqa oyna shu qoidani qayta yozadi. Qoidalarni modelga, chiqarishni ko'rinishga, foydalanuvchi amalini qabul qilishni boshqaruvchiga bering.

![User -> Controller -> View. Kursni ochish. Kursni ko'rinishga uzatish](../../../images/23-mvc-uz.png)

## Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
record Course(String title) {}
interface CourseView { void show(Course course); }
record CourseController(CourseView view) {
    void open(Course course) { view.show(course); }
}
```

1. Eskizda `Course` kurs nomini saqlaydi.
2. Boshqaruvchining `open(course)` metodi kursni ko'rsatish so'rovini qabul qilib, `view.show(course)` ni chaqiradi.
3. Ko'rinish obyektini almashtirsak, chiqarish shakli o'zgaradi.
4. Kengroq misolda nomni tekshirish va boshqa qoidalarni model bajaradi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Vazifa qo'shadigan va bajarilganini belgilaydigan model yozing. Faqat bo'sh joydan iborat nom rad etilsin. Oynani ochmasdan qo'shish va bajarishni sinang. Keyin bitta bajarilgan vazifani konsolda va boshqa matn ko'rinishida chiqaring.

[Manbalar](../../SOURCES.md)
