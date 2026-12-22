# 14. Bitta element va guruh bilan bir xil ishlash

[Mundarija](../../README.md) | [English](../../../notes/14-composite/README.md)

## Muammo va yechim

Faylning hajmi bor. Papkaning hajmi esa ichidagi fayl va papkalar hajmiga bog'liq. Fayl ham, papka ham «hajming qancha?» degan savolga javob bersa, dastur faqat eng yuqoridagi papkadan so'rashi kifoya.

![Folder (30) -> Leaf (10), Folder (20). Bevosita element. Ichki papka](../../../images/14-composite-uz.png)

## Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
record Folder(List<Node> children) implements Node {
    Folder { children = List.copyOf(children); }
    public int size() { return children.stream().mapToInt(Node::size).reduce(0, Math::addExact); }
}
```

1. `Folder` yaratilganda bolalar ro'yxatidan nusxa oladi.
2. `size()` har bir `Node` dan hajmini so'raydi.
3. Fayl o'z qiymatini beradi, ichki papka esa o'z tarkibiga yana shu savolni beradi.
4. 10 va 20 bayt qo'shilsa 30 bo'ladi.
5. Yig'indi `int` chegarasiga sig'masa, `Math.addExact` xato chiqaradi.

## Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Bo'sh papka hamda ichki papkada 10 va 20 baytlik fayllari bor daraxt tuzing. Hajmlar 0 va 30 chiqsin. Papkalar tahrirlansa, yuqoridagi papkani o'z avlodiga qo'shishni rad eting. O'zgarmas daraxt tuzsangiz, aylana qanday oldi olinishini yozing.

[Manbalar](../../SOURCES.md)
