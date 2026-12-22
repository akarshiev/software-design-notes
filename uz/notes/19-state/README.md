# 19. Holatga qarab amal bajarish

[Mundarija](../../README.md) | [English](../../../notes/19-state/README.md)

## Muammo va yechim

Yangi buyurtmani to'lash mumkin. To'langan buyurtmaga yana to'lov qilsak, mijozdan ikki marta pul yechilishi mumkin. Har holatda qaysi amal bajarilishi va undan keyin qaysi holat kelishini yozib chiqing. Bir nechta oddiy qoida bo'lsa `enum` yetadi. Qoidalar ko'paysa, har holatning ishini alohida obyektga berish mumkin.

![NEW -> PAID. pay()](../../../images/19-state-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
enum OrderState {
    NEW, PAID, SHIPPED;
    OrderState pay() {
        if (this != NEW) throw new IllegalStateException();
        return PAID;
    }
}
```

1. `OrderState.NEW.pay()` ni chaqiring.
2. Metod `NEW` ni qabul qilib, `PAID` qaytaradi.
3. Qaytgan qiymatni joriy holat sifatida saqlash kerak.
4. Endi `PAID` da `pay()` chaqirilsa, holat o'zgarmasdan xato chiqadi.
5. Misol holat almashishini ko'rsatadi, amalda pul yechmaydi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Yangi, to'langan, jo'natilgan va bekor qilingan holatlarni yozing. Yangi buyurtma to'lansin va jo'natilsin. Ikkinchi to'lov yangi yozuv yaratmasin. Jo'natilgandan keyingi bekor qilish rad etilsin va holat jo'natilganicha qolsin.

[Manbalar](../../SOURCES.md)
