# 07. Bir tur o'rnida boshqa turni ishlatish

[Mundarija](../../README.md) | [English](../../../notes/07-lsp/README.md)

## Muammo va yechim

Yo'nalish tuzuvchi dastur harakatlana oladigan transportni qabul qiladi. Umumiy tur «ucha oladi» deb ham va'da bersa, velosiped shu va'dani bajara olmaydi. Bir tur o'rniga boshqasini qo'yganda, chaqiruvchi ishongan qoidalar o'z kuchida qolishi kerak.

![Planner -> Movable -> Bicycle. move() ni chaqiradi. Amalni bajaradi](../../../images/07-lsp-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
interface Movable {
    String move();
}

interface Flying extends Movable {
    String fly();
}

record Bicycle() implements Movable {
    public String move() {
        return "ride";
    }
}
```

1. `move()` chaqiruvi `Movable` orqali ketadi.
2. `Bicycle` bu amalni bajarib, `ride` qaytaradi.
3. Uchishni talab qiladigan dastur qismi `Flying` orqali `fly()` ni chaqiradi.
4. Faqat harakat talab qiladigan qism esa velosiped va samolyotni bir xil yo'l bilan qabul qiladi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Velosiped va dronni harakatga keltiradigan bitta rejalagich yozing. Ikkalasi ham umumiy harakat amali orqali ishlasin. Faqat uchadigan transport uchun alohida amal qo'shing. Velosiped shu amalga majburan bog'lanib qolmasin.

[Manbalar](../../SOURCES.md)
