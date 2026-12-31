# 21. O'zgarish haqida obunachilarga xabar berish

[Mundarija](../../README.md) | [English](../../../notes/21-observer/README.md)

## Muammo va yechim

Harorat o'zgarganda ekran ham, jurnal ham yangilanishi kerak. Datchik ichiga ularning nomini yozib qo'ysak, yangi qabul qiluvchi uchun datchik kodini ham tahrirlaymiz. Qabul qiluvchilar oldindan obuna bo'lsin. Datchik bilan ishlaydigan nashr qiluvchi qism xabarni obunadagi ro'yxatga tarqatadi.

![News -> Display, Log. Xabar tarqatish. Xabar tarqatish](../../../images/21-observer-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class News {
    final List<Consumer<String>> listeners = new ArrayList<>();
    void subscribe(Consumer<String> listener) { listeners.add(listener); }
    void unsubscribe(Consumer<String> listener) { listeners.remove(listener); }
    void publish(String text) {
        for (var listener : List.copyOf(listeners)) listener.accept(text);
    }
}
```

1. `subscribe` obunachini ro'yxatga qo'shadi.
2. `publish("a")` ro'yxatdan nusxa olib, barcha obunachilarni chaqiradi.
3. `unsubscribe` dan keyin o'sha obunachi keyingi nusxada bo'lmaydi va `b` ni olmaydi.
4. Bu misolda obunachi xato bersa, xato chaqiruvchiga boradi va tarqatish to'xtaydi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Ekran va jurnalni obuna qiling. 20 yuboring, ikkalasi ham olsin. Ekran obunasini bekor qilib, 21 yuboring. Ekranda 20 qolsin, jurnal esa ikkala qiymatni yozsin. Obunachi xato qaytarganda nima qilish kerakligini yozing.

## Ikkinchi chizmani o'qish

![Observer pattern rollari ko'rsatilgan UML chizmasi](../../../images/commons/Observer.svg)

Chizmada o'zgarishni e'lon qiluvchi *subject*ni toping. Tinglovchi qayerda ro'yxatga olinadi? Xabar qaysi chaqiruv orqali unga yetadi? Java misolida xabar ketayotgan paytda tinglovchi obunadan chiqishi mumkin. Ro'yxatning nusxasi shu gal kim xabar olishini belgilab turadi. Keyingi xabarda yangilangan ro'yxat ishlaydi. Process qayta ishga tushsa, xabarni qayta yetkazish uchun alohida saqlash mexanizmi kerak.

Rasm: WikiSolved, public domain. [Wikimedia Commons'dagi asl rasm](https://commons.wikimedia.org/wiki/File:Observer.svg) · Kitob: *Design Patterns*, 59-62-betlar.

[Manbalar](../../SOURCES.md)
