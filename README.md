# Software design handbook / Dasturiy ta'minot dizayni

[O'zbekcha o'qish](https://akarshiev.github.io/software-design-notes/) · [Read in English](https://akarshiev.github.io/software-design-notes/en.html)

**UZ** 27-raqamli kitobni ikki o'quvchi bir vaqtda so'radi. Kimga berishni qaysi obyekt hal qiladi? Shu savol bilan obyekt vazifalaridan boshlaymiz. Keyin SOLID, design pattern va architecture qarorlarini kod, chizma va masalalar bilan tekshiramiz.

**EN** Two readers ask for copy 27 at the same time. Which object owns the decision to lend it? Start with responsibilities, then test SOLID principles, design patterns and architecture decisions with Java, diagrams and worked problems.

## Mundarija / Contents

- [01. Obyekt va uning vazifasi (OOD va CRC) / Objects and responsibilities](#01-ood)

- [02. Kerakli amallarni ko'rsatish va ichki holatni himoyalash (Abstraction va encapsulation) / Abstraction and encapsulation](#02-encapsulation)

- [03. Modul vazifalari va modullar orasidagi bog'liqlik (Coupling va cohesion) / Coupling, cohesion, and composition](#03-coupling)

- [04. UML orqali bron jarayonini tasvirlash / UML and checking a model](#04-uml)

- [05. Bitta aniq vazifa tamoyili (SRP) / Single Responsibility Principle](#05-srp)

- [06. Yangi qoidani kengaytma sifatida qo'shish (OCP) / Open/Closed Principle](#06-ocp)

- [07. Bir tur o'rnida boshqa turni ishlatish (LSP) / Liskov Substitution Principle](#07-lsp)

- [08. Interfeysni mijozga kerakli amallar bo'yicha ajratish (ISP) / Interface Segregation Principle](#08-isp)

- [09. Biznes qoidalarini texnik vositadan ajratish (DIP) / Dependency Inversion Principle](#09-dip)

- [10. Bitta nusxadan foydalanish (Singleton) / Singleton](#10-singleton)

- [11. Obyekt yaratish tanlovini vorisga berish (Factory Method) / Factory Method](#11-factory-method)

- [12. Eski interfeysni yangi dasturga moslash (Adapter) / Adapter](#12-adapter)

- [13. Bir nechta xizmat uchun bitta kirish amali (Facade) / Facade](#13-facade)

- [14. Bitta element va guruh bilan bir xil ishlash (Composite) / Composite](#14-composite)

- [15. Obyektga murojaatni vositachi orqali boshqarish (Proxy) / Proxy](#15-proxy)

- [16. Obyektni o'rab, amalini kengaytirish (Decorator) / Decorator](#16-decorator)

- [17. Umumiy ish tartibini asosiy klassda saqlash (Template Method) / Template Method](#17-template-method)

- [18. So'rovni navbatdagi mutaxassisga uzatish (Chain of Responsibility) / Chain of Responsibility](#18-chain)

- [19. Holatga qarab amal bajarish (State) / State](#19-state)

- [20. Amalni saqlash va orqaga qaytarish (Command) / Command](#20-command)

- [21. O'zgarish haqida obunachilarga xabar berish (Observer) / Observer](#21-observer)

- [22. Algoritm tanlash va umumiy ma'lumotni bo'lishish (Strategy va Flyweight) / Strategy and Flyweight](#22-strategy)

- [23. Ma'lumot, ko'rinish va boshqaruvni ajratish (MVC) / Model-View-Controller](#23-mvc)

- [24. Tizimga to'rt tomondan qarash va ularni ssenariyda bog'lash (4+1 views) / Architecture and the 4+1 views](#24-views)

- [25. Muammoga mos arxitektura uslubini tanlash (Architectural styles) / Architectural styles](#25-styles)

- [26. Tizim sifatini o'lchash va qarorlarni solishtirish (ATAM) / Quality attributes and ATAM](#26-quality)

- [27. Bir oiladagi mahsulotlar va arxitektura qarorlari (Product lines va ADR) / Product lines and architecture decisions](#27-product-lines)

- [Kod tuzilishini yaxshilash mashqlari / Code smells and refactoring exercises](#code-smells)

- [Yakuniy loyiha. Kursga yozilish / Capstone project. Course enrollment](#capstone)

- [Manbalar va qamrov / Sources](#sources)

## Amaliyot / Run the examples

JDK 17 yoki yangiroq versiyada repo papkasidan bajaring. Darslardagi qisqa kod parchalari muayyan qoidani ko'rsatadi. Quyidagi fayllar to'liq ishlaydigan misollar.

```sh
javac --release 17 -d .build examples/*.java
java -cp .build DesignExamples
java -cp .build DesignExamplesChecks
java -cp .build EnrollmentLab
```

[DesignExamples.java](examples/DesignExamples.java) · [DesignExamplesChecks.java](examples/DesignExamplesChecks.java) · [EnrollmentLab.java](examples/EnrollmentLab.java)

JDK 17+ · Run from the repository root.

<a id="01-ood"></a>

## 01. Obyekt va uning vazifasi (OOD va CRC) / Objects and responsibilities

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Kutubxonada bitta kitobdan ikkita nusxa bo'lishi mumkin. Kitob nomiga bitta «berildi» belgisi qo'ysak, birinchi nusxa berilishi bilan ikkinchisi ham band ko'rinadi. Har nusxaga alohida raqam bering. Ijara yozuvida qaysi nusxa kimga berilganini saqlang. CRC kartochkasiga obyektning nomi, vazifasi va qaysi obyektlar bilan ishlashini yozing.
Nusxa A va nusxa B ning kitob nomi bir xil bo'lsa ham, ular alohida nusxa. Bu yerda nusxa raqami muhim. Kitob tavsifi esa nomi va boshqa qiymatlari bo'yicha solishtirilishi mumkin.

![Caller -> Stock -> Quantity. Kirim yoki chiqim. Qoldiqni saqlaydi](images/01-ood-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Stock {
    private int quantity;
    void receive(int n) {
        if (n <= 0) throw new IllegalArgumentException("positive quantity required");
        quantity = Math.addExact(quantity, n);
    }
    void ship(int n) {
        if (n <= 0 || n > quantity) throw new IllegalArgumentException("invalid shipment");
        quantity -= n;
    }
    int quantity() { return quantity; }
}
```

1. Java misoli ombor haqida.
2. Qoldiqni `Stock` saqlaydi.
3. `receive(5)` beshta mahsulot qo'shadi.
4. `ship(2)` avval qoldiq yetarliligini tekshiradi, keyin ikkitasini ayiradi.
5. Uchta mahsulot qoladi.
6. Qoldiqni to'g'ri yuritish shu obyektning vazifasi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Bitta kitob nomi va A hamda B nusxalari uchun ijara hisobini tuzing. A va B ni ikki o'quvchiga bering. A band paytda uni yana berish rad etilsin. A qaytarilgach, uni qayta berib ko'ring.

### Yechimli masala: 27-nusxa kimda?

Kutubxonachi bitta kitobning 27 va 28-raqamli nusxalarini qabul qildi. O'quvchi 27-ni oldi. Katalogda 28-nusxa qanday ko'rinishi kerak? Har tushuncha uchun CRC karta tuzing. *Class* - obyekt turi, *responsibility* - u javob beradigan savol, *collaborator* - javob uchun kerak bo'ladigan boshqa obyekt.

| Class | Vazifasi | Hamkori |
|---|---|---|
| Title | Nashr haqidagi nom va ISBN'ni bir marta saqlaydi | BookCopy |
| BookCopy | Beriladigan aniq nusxani taniydi | Title, Loan |
| Loan | Nusxani kim olgani, muddati va qaytganini saqlaydi | BookCopy |

Bandlikni tekshirish uchun aynan shu nusxaning faol loan yozuvini qidiring. Ikkinchi o'quvchi 28-ni olishi mumkin. 27 qaytsa, uning loan yozuvi yopiladi va tarixda qoladi. Sinovda ikkala nusxani bering, 27-ni qaytaring. 28 hamon ikkinchi o'quvchida qolishi kerak. Ikki kutubxonachi bir vaqtda ishlasa, bitta nusxaga ko'pi bilan bitta faol loan ochilishini umumiy bazada ham tekshiring.

![Bitta nashrning bir necha nusxasi bor. Har bir nusxada ko'pi bilan bitta faol loan bo'ladi.](images/excalidraw/copy-and-loan.png)

[Excalidraw'da tahrirlash uchun fayl](images/excalidraw/copy-and-loan.excalidraw) · Kitob: *Object-Oriented Design*, 17-18-betlar (CRC).

</details>

<details><summary>English</summary>

### Problem and design

A library can own two copies of one title. If you store a single borrowed flag on the title, lending the first copy makes the second unavailable as well. Give each physical copy its own identity and let a loan record which copy and reader are involved. On a CRC card, write what the copy is responsible for and name the other objects it needs to work with.
Use the copy example to distinguish identity from value. Copy A and copy B stay distinct even if all title details match. Two descriptions of the same title can be compared by their values.

![Caller -> Stock -> Quantity. Calls receive or ship. Maintains](images/01-ood-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Stock {
    private int quantity;
    void receive(int n) {
        if (n <= 0) throw new IllegalArgumentException("positive quantity required");
        quantity = Math.addExact(quantity, n);
    }
    void ship(int n) {
        if (n <= 0 || n > quantity) throw new IllegalArgumentException("invalid shipment");
        quantity -= n;
    }
    int quantity() { return quantity; }
}
```

1. The Java example moves to a small warehouse.
2. `Stock` owns the quantity.
3. `receive(5)` adds five items.
4. `ship(2)` checks availability, then leaves three.
5. Keeping the check with the quantity gives one object responsibility for valid stock.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a loan register with one title and copies A and B. Lend A to one reader and B to another. Reject a second active loan of A. Return A and show that it can be lent again.

### Worked problem: who owns copy 27?

A librarian scans two copies of the same book, 27 and 28. A reader borrows 27. What should the catalog display for 28? Start with a CRC card (Class, Responsibility, Collaborator) for each concept. Walk through the story by handing the request from one card to the next.

| Class | Responsibility | Collaborator |
|---|---|---|
| Title | Describe an edition once | BookCopy |
| BookCopy | Identify one lendable item | Title, Loan |
| Loan | Track the borrower, due date and return for one checkout | BookCopy |

The availability lookup asks whether this copy has an active loan. A second reader can take 28. Returning 27 closes its loan and keeps the history. To test the design, lend both, return 27, then check that 28 still has its original borrower. If two librarians can lend the same copy concurrently, enforce one active loan per copy in the shared store.

![A title can have several copies. A copy has at most one active loan.](images/excalidraw/copy-and-loan.png)

[Editable Excalidraw drawing](images/excalidraw/copy-and-loan.excalidraw) · Reading: *Object-Oriented Design*, pp. 17-18 (CRC).

</details>

<a id="02-encapsulation"></a>

## 02. Kerakli amallarni ko'rsatish va ichki holatni himoyalash (Abstraction va encapsulation) / Abstraction and encapsulation

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Buyurtma oynasi ombordagi qoldiqqa istalgan sonni yozishi mumkin deylik. Bitta xato tufayli qoldiq -3 bo'lib qoladi. Oynaga ikkita amal yetadi: mahsulotni kirim qilish va ombordan chiqarish. Qoldiq har bir amaldan keyin manfiy bo'lmasligi shart. Doimo bajarilishi kerak bo'lgan bunday qoida invariant deyiladi.

![Caller -> Stock -> Quantity. O'zgarish so'raydi. Tekshiruvdan keyin yangilaydi](images/02-encapsulation-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Stock {
    private int quantity;
    void receive(int n) {
        if (n <= 0) throw new IllegalArgumentException("positive quantity required");
        quantity = Math.addExact(quantity, n);
    }
    void ship(int n) {
        if (n <= 0 || n > quantity) throw new IllegalArgumentException("invalid shipment");
        quantity -= n;
    }
    int quantity() { return quantity; }
}
```

1. `private` boshqa klasslarning `quantity` qiymatini bevosita almashtirishiga yo'l qo'ymaydi.
2. `receive(5)` kirim sonini tekshirib, qoldiqqa qo'shadi.
3. `ship(2)` dan keyin uchta qoladi.
4. Endi `ship(4)` ayirishdan oldin to'xtaydi.
5. `quantity()` qoldiqni ko'rsatadi.
6. Tashqi kodga kerakli amallarni taqdim etish abstraksiya, ma'lumotni tekshiruvlar ortida saqlash inkapsulyatsiya deyiladi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Qoldiq hisoblagichini tuzing. Sakkizta mahsulot kirim qiling va uchtasini chiqaring. Natija 5 bo'lsin. Keyin -2 ta kirim va 6 ta chiqimni sinang. Ikkalasi ham rad etilsin, qoldiq 5 bo'lib qolsin.

</details>

<details><summary>English</summary>

### Problem and design

Suppose an order screen can assign a number directly to the warehouse balance. A typo could leave the balance at -3. The screen only needs to receive and ship items, so expose those operations. The rule that the balance must never be negative is an invariant, meaning a condition that must hold after every operation.

![Caller -> Stock -> Quantity. Requests a change. Updates after checks](images/02-encapsulation-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Stock {
    private int quantity;
    void receive(int n) {
        if (n <= 0) throw new IllegalArgumentException("positive quantity required");
        quantity = Math.addExact(quantity, n);
    }
    void ship(int n) {
        if (n <= 0 || n > quantity) throw new IllegalArgumentException("invalid shipment");
        quantity -= n;
    }
    int quantity() { return quantity; }
}
```

1. `private` prevents other classes from assigning to `quantity`.
2. `receive(5)` checks the incoming amount and adds it.
3. `ship(2)` leaves 3, but `ship(4)` now fails before subtracting.
4. `quantity()` lets callers see the balance without editing it.
5. The public-facing choice of operations is the abstraction.
6. Combining hidden data and checks is encapsulation.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build an inventory counter. Receive 8 items and ship 3. Report 5. Then try receiving -2 and shipping 6. Reject both operations and show that the balance is still 5.

</details>

<a id="03-coupling"></a>

## 03. Modul vazifalari va modullar orasidagi bog'liqlik (Coupling va cohesion) / Coupling, cohesion, and composition

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Manzil yozilishi o'zgarganda chegirma kodini ham tahrirlashga to'g'ri kelsa, ikki ish bir-biriga ortiqcha bog'langan. Modul ichidagi vazifalar bir maqsadga xizmat qiladimi, deb so'rang. Manzilni yozish qoidasi ko'rsatish qismida, chegirma esa narx hisobida tursin.

![Checkout -> Pricing, ReceiptStore. Narxni hisoblaydi. Natijani saqlaydi](images/03-coupling-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Checkout {
    private final Pricing pricing;
    private final ReceiptStore store;
    Checkout(Pricing pricing, ReceiptStore store) {
        this.pricing = pricing; this.store = store;
    }
    int pay(int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int total = pricing.total(amount);
        store.save(total);
        return total;
    }
}
```

1. `Checkout` narx hisoblaydigan `Pricing` va chekni saqlaydigan `ReceiptStore` ni qabul qiladi.
2. Avval yakuniy narxni so'raydi, keyin shu qiymatni saqlashga beradi.
3. 100 birlikdan 10 foiz chegirma ayirilsa, saqlashga 90 boradi.
4. Ishning bir qismini hamkor obyektga topshirish kompozitsiya deyiladi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Mahalliy va viloyatga yetkazish narxini hisoblang. 100 birliklik buyurtma mahalliy yetkazishda 105, viloyatga yetkazishda 112 bo'lsin. Manzilni bir qator o'rniga ikki qatorda chiqaring va ikkala narxni qayta tekshiring.

</details>

<details><summary>English</summary>

### Problem and design

Suppose changing the way an address is printed forces you to edit discount rules. The two concerns are coupled through a shared module. Cohesion asks whether the work inside a module belongs together. Put address formatting with other presentation rules and let the checkout coordinate a price calculation and a receipt save.

![Checkout -> Pricing, ReceiptStore. Calculates total. Saves total](images/03-coupling-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Checkout {
    private final Pricing pricing;
    private final ReceiptStore store;
    Checkout(Pricing pricing, ReceiptStore store) {
        this.pricing = pricing; this.store = store;
    }
    int pay(int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int total = pricing.total(amount);
        store.save(total);
        return total;
    }
}
```

1. `Checkout` receives a `Pricing` object and a `ReceiptStore`.
2. It asks the first for a total, then passes that result to the second.
3. For 100 with a ten percent discount, the store receives 90.
4. Using collaborators this way is composition.
5. The checkout still depends on their contracts.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Create a checkout with local and regional delivery fees. For a 100-unit order, make local delivery total 105 and regional delivery total 112. Change the address display from one line to two and verify both totals stay the same.

</details>

<a id="04-uml"></a>

## 04. UML orqali bron jarayonini tasvirlash / UML and checking a model

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Joy band qilish dasturini yozishdan oldin uchta savol bering. Bron qanday ma'lumot saqlaydi? Tasdiqlashda qaysi qismlar qanday tartibda ishlaydi? Bekor qilingan bronni yana tasdiqlasa bo'ladimi? UML klass chizmasi tuzilmani, ketma-ketlik chizmasi murojaatlar tartibini, holat chizmasi esa mumkin bo'lgan o'tishlarni ko'rsatadi.
Kichik modelda borish mumkin bo'lgan har bir holatni yozing va har birida amallarni tekshiring. Kattaroq modelda model checking vositasi bu yo'llarni avtomatik tekshirishi mumkin. Holatning nomi qaysi amal bajarilishini o'zi belgilamaydi.

![NEW -> CONFIRMED -> CANCELLED. Tasdiqlash. Bekor qilish](images/04-uml-uz.png)

### Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
enum Booking { NEW, CONFIRMED, CANCELLED }
```

1. `Booking` uchta holatni nomlaydi.
2. `enum` tufayli maydonga faqat shu qiymatlar yoziladi.
3. Qaysi amalda qayerga o'tish mumkinligini esa alohida belgilash kerak.
4. `CANCELLED` holatidan chiqadigan yo'llarni ko'ring.
5. Talabga zid ravishda `CONFIRMED` ga qaytish mumkin bo'lsa, chizmani tuzating.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Bitta joyni band qilish, tasdiqlash va bekor qilish uchun uch turdagi chizma chizing. Muvaffaqiyatli tasdiqni va bekor qilingandan keyingi rad javobini ko'rsating. Ikki kishi oxirgi joyni so'rasa, qaysi tekshiruv va yozuv bo'linmas bitta amal bo'lishini yozing.

</details>

<details><summary>English</summary>

### Problem and design

A booking application has several kinds of questions. Which data belongs to a booking? What happens when a user confirms one? Can a cancelled booking be confirmed? A class diagram answers the first question, a sequence diagram shows messages in order, and a state diagram shows permitted changes over a booking's lifetime.
For a tiny state model, list every reachable state and check each possible action in that state. In a larger model, model checking can automate that exploration. A state name alone does not specify an allowed transition.

![NEW -> CONFIRMED -> CANCELLED. Confirm. Cancel](images/04-uml-en.png)

### Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
enum Booking { NEW, CONFIRMED, CANCELLED }
```

1. `Booking` names three states.
2. An `enum` restricts the field to these names.
3. A separate transition rule must still decide when each action is valid.
4. Follow every arrow from `CANCELLED`.
5. If any path leads back to `CONFIRMED` against the requirements, the model has a problem.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Draw class, sequence, and state diagrams for holding, confirming, and cancelling one seat. Show a successful confirmation and a rejected confirmation after cancellation. Document which operation must be atomic when two people try to claim the last seat.

</details>

<a id="05-srp"></a>

## 05. Bitta aniq vazifa tamoyili (SRP) / Single Responsibility Principle

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Savdo hisoboti uch xil sababdan o'zgarishi mumkin. Hisobchilar summani hisoblash qoidasini yangilaydi, faylning turi o'zgaradi yoki ekranda boshqa ko'rinish kerak bo'ladi. Shu uch ish bir klassda aralashsa, ko'rinishni tuzatib turib hisob-kitobni ham buzish mumkin.

![Checkout -> Pricing, ReceiptStore. Narxni hisoblaydi. Chekni saqlaydi](images/05-srp-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Checkout {
    private final Pricing pricing;
    private final ReceiptStore store;
    Checkout(Pricing pricing, ReceiptStore store) {
        this.pricing = pricing; this.store = store;
    }
    int pay(int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int total = pricing.total(amount);
        store.save(total);
        return total;
    }
}
```

1. Misolda `Pricing` summani chiqaradi, `ReceiptStore` uni saqlaydi, `Checkout.pay` esa ularni ketma-ket chaqiradi.
2. Saqlash o'rniga sinovdagi yordamchi obyektga 90 yuborilganini tekshirish mumkin.
3. Narxni alohida tekshirish uchun esa fayl kerak bo'lmaydi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

25 va 75 birliklik savdolar hisobotini tuzing. Oddiy matnda ham, jadvalda ham jami 100 chiqsin. Faylga saqlashda xato yuz bergan holatni sinang va jami summani saqlashdan mustaqil tekshirib bo'lishini ko'rsating.

</details>

<details><summary>English</summary>

### Problem and design

A sales report can change when the finance team adjusts calculations, when a storage format changes, or when the report layout changes. Putting all three in one class makes each edit risk the other two. Give each policy a place where its related rules can change together.

![Checkout -> Pricing, ReceiptStore. Calculates total. Stores receipt](images/05-srp-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Checkout {
    private final Pricing pricing;
    private final ReceiptStore store;
    Checkout(Pricing pricing, ReceiptStore store) {
        this.pricing = pricing; this.store = store;
    }
    int pay(int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int total = pricing.total(amount);
        store.save(total);
        return total;
    }
}
```

1. In the checkout example, `Pricing` calculates the amount and `ReceiptStore` saves it.
2. `Checkout.pay` coordinates the operation.
3. A fake store can record that it received 90, while a pricing test can call the calculation alone.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a report for sales of 25 and 75. Show a total of 100 in plain text and in a table. Simulate a failed save and demonstrate that the same calculation can still be tested independently.

</details>

<a id="06-ocp"></a>

## 06. Yangi qoidani kengaytma sifatida qo'shish (OCP) / Open/Closed Principle

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Har yangi chegirma uchun to'lov kodini ochib, yana bitta shart yozsak, talaba uchun kiritilgan o'zgarish boshqa mijozning hisobini buzishi mumkin. O'zgaradigan ishni, ya'ni chegirmani hisoblashni, alohida qoidaga bering. Bunday ajratish yangi qoidalar haqiqatan qo'shiladigan joyda foydali.

![100 -> Pricing -> 90. Talaba chegirmasini qo'llash. Natijani qaytarish](images/06-ocp-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
interface Pricing { int total(int minorUnits); }
```

1. `Pricing.total` summani pulning eng kichik birligida olib, to'lanadigan miqdorni qaytaradi.
2. `n -> n - n / 10` qoidasi 100 ni 10 ga bo'lib, chiqqan 10 ni ayiradi.
3. Natija 90.
4. Boshqa chegirmani ham shu interfeysga mos yozish mumkin, `Checkout.pay` ning chaqirish tartibi o'sha-o'sha.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

100 birliklik buyurtma uchun oddiy mijozga 100, talabaga 90, hamkorga 85 chiqaring. Keyin 5 foizli aksiya qoidasini alohida qo'shib, 95 oling. Eski hisoblagich kodini tahrirlamasdan yangi qoidani qanday ulaganingizni ko'rsating.

</details>

<details><summary>English</summary>

### Problem and design

When each new discount requires editing the checkout, a change for one customer can break another customer's bill. Make the parts that vary, such as discount calculation, replaceable. Start with a concrete reason to expect variation, since every extra extension point has a maintenance cost.

![100 -> Pricing -> 90. Apply student rule. Return total](images/06-ocp-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
interface Pricing { int total(int minorUnits); }
```

1. `Pricing.total` accepts an amount in small currency units and returns the amount to charge.
2. The runnable example passes `n -> n - n / 10`.
3. For 100, division gives 10 and subtraction gives 90.
4. A different rule can implement the same interface while `Checkout.pay` follows its existing steps.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

For a 100-unit order, return 100 for regular customers, 90 for students, and 85 for partners. Add a 5 percent campaign policy and obtain 95 by registering or supplying a new policy. Show the original calculation code does not need editing.

</details>

<a id="07-lsp"></a>

## 07. Bir tur o'rnida boshqa turni ishlatish (LSP) / Liskov Substitution Principle

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Yo'nalish tuzuvchi dastur harakatlana oladigan transportni qabul qiladi. Umumiy tur «ucha oladi» deb ham va'da bersa, velosiped shu va'dani bajara olmaydi. Bir tur o'rniga boshqasini qo'yganda, chaqiruvchi ishongan qoidalar o'z kuchida qolishi kerak.

![Planner -> Movable -> Bicycle. move() ni chaqiradi. Amalni bajaradi](images/07-lsp-uz.png)

### Java misoli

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

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Velosiped va dronni harakatga keltiradigan bitta rejalagich yozing. Ikkalasi ham umumiy harakat amali orqali ishlasin. Faqat uchadigan transport uchun alohida amal qo'shing. Velosiped shu amalga majburan bog'lanib qolmasin.

</details>

<details><summary>English</summary>

### Problem and design

A route planner accepts anything that can move. If the base type also promises flight, a bicycle cannot fulfill that promise. A subtype must honor the guarantees callers rely on, including the inputs it accepts and what it returns or changes.

![Planner -> Movable -> Bicycle. Calls move(). Implemented by](images/07-lsp-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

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

1. Call `move()` through `Movable`.
2. A `Bicycle` can implement that operation and return `ride`.
3. `Flying` adds `fly()` for clients with a stronger requirement.
4. A movement-only client can use a bicycle or a flying vehicle through the same contract.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Write one route planner that starts movement for a bicycle and a drone. Both calls must succeed through the same movement API. Add a flight-only operation that can use the drone without inventing a flight operation for the bicycle.

</details>

<a id="08-isp"></a>

## 08. Interfeysni mijozga kerakli amallar bo'yicha ajratish (ISP) / Interface Segregation Principle

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Hujjat chop etadigan dasturga faqat chop etish amali kerak. Qurilma interfeysi skanerlashni ham talab qilsa, oddiy printer qo'llamaydigan amalni yozishga majbur bo'ladi. Turli dastur qismlariga turli amallar kerak bo'lsa, interfeyslarni shu ehtiyojga qarab ajrating.

![Client -> Movable, Flying. Harakat uchun. Uchish uchun](images/08-isp-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
interface Movable {
    String move();
}

interface Flying extends Movable {
    String fly();
}
```

1. Yo'nalish tuzuvchi qism `Movable` ni so'raydi va `move()` ni chaqiradi.
2. Parvoz rejalagichi esa `Flying` ni so'raydi.
3. Velosiped faqat harakatni ta'minlaydi.
4. Printer misolida ko'p vazifali qurilma chop etish va skanerlash interfeyslarining ikkalasini ham bajarishi mumkin.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Printer, skaner va ikkala ishni bajaradigan qurilmani modellashtiring. Chop etish oynasi printer va ko'p vazifali qurilma bilan ishlasin. Skanerlash oynasi skaner va ko'p vazifali qurilma bilan ishlasin. Har oyna faqat o'ziga kerakli amalni so'rasin.

</details>

<details><summary>English</summary>

### Problem and design

A printing application needs a print operation. If its device interface also requires scanning, a print-only device has to implement an operation it cannot support. Separate capabilities when different callers need different sets of operations.

![Client -> Movable, Flying. Movement client. Flight client](images/08-isp-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
interface Movable {
    String move();
}

interface Flying extends Movable {
    String fly();
}
```

1. The route planner can request `Movable` and call `move()`.
2. The flight planner can request `Flying` and call `fly()`.
3. A bicycle implements the first capability only.
4. In a printer example, a multifunction device would implement both the printing and scanning interfaces.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Model a printer, a scanner, and a multifunction device. The print screen uses the printer and multifunction device. The scan screen uses the scanner and multifunction device. Show how the two screens request only the capability they use.

</details>

<a id="09-dip"></a>

## 09. Biznes qoidalarini texnik vositadan ajratish (DIP) / Dependency Inversion Principle

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Ro'yxatdan o'tish kodi email xizmatiga o'zi ulansa, hatto noto'g'ri ismni sinash uchun ham xizmatni sozlash kerak bo'lib qolishi mumkin. Ro'yxat qoidasi yuboruvchidan qaysi amalni kutishini belgilasin. Haqiqiy va sinovdagi yuboruvchi bir xil kelishuvga amal qilsin.

![Checkout -> ReceiptStore -> Saved list. Kelishuvga tayanadi. Sinovda ro'yxatga yozadi](images/09-dip-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Checkout {
    private final Pricing pricing;
    private final ReceiptStore store;
    Checkout(Pricing pricing, ReceiptStore store) {
        this.pricing = pricing; this.store = store;
    }
    int pay(int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int total = pricing.total(amount);
        store.save(total);
        return total;
    }
}
```

1. `Checkout` tuzilayotganda unga `ReceiptStore` uzatiladi.
2. Ishlaydigan misolda `saved::add` qiymatni ro'yxatga yozib, saqlash kelishuvini bajaradi.
3. Talaba chegirmasi bilan `pay(100)` chaqirilsa, ro'yxatga 90 tushadi.
4. Hamkorni tashqaridan berish dependency injection deyiladi.
5. Biznes qoidaning fayl turiga emas, saqlash kelishuviga tayanishi dependency inversion deyiladi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Sinovdagi yuboruvchi murojaatlarni yozib boradigan ro'yxatdan o'tish xizmatini yozing. Yangi, to'g'ri ariza bitta xabar yozsin. Noto'g'ri yoki takroriy ariza xabar yozmasin. Xizmat qoidalariga tegmasdan yuboruvchini konsolga chiqaradigan turga almashtiring.

### Yechimli masala: saqlashda xato

Checkout muvaffaqiyat qaytarishidan oldin chek saqlanishi kerak. Saqlash uchun kichik interface bering. Sinovda uning o'rniga `save` chaqirilganda xato qaytaradigan *fake*, ya'ni sinov uchun sodda obyekt qo'ying. Oddiy tarifda 27 birlik to'lang. 27 ni saqlashga bir marta urinish bo'lishi va xato chaqiruvchiga yetishi kerak. Keyin ishlaydigan fake bilan ayni sinovni bajaring: natija 27. Ertaga fayl yoki SQL adapter yozsangiz, shu ikkala sinov uning shartnomasini tekshiradi. Haqiqiy pul o'tkazishda qayta urinishni tanish uchun amal ID'si ham kerak.

</details>

<details><summary>English</summary>

### Problem and design

If registration opens an email connection directly, even a test for an invalid username may need provider configuration. Let the business rule describe what it needs from a sender. A real sender and a fake sender can both satisfy that agreement.

![Checkout -> ReceiptStore -> Saved list. Uses contract. Test implementation](images/09-dip-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Checkout {
    private final Pricing pricing;
    private final ReceiptStore store;
    Checkout(Pricing pricing, ReceiptStore store) {
        this.pricing = pricing; this.store = store;
    }
    int pay(int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int total = pricing.total(amount);
        store.save(total);
        return total;
    }
}
```

1. `Checkout` takes a `ReceiptStore` through its constructor.
2. In the runnable demo, `saved::add` fulfills that interface by adding to a list.
3. Calling `pay(100)` with the student pricing rule records 90.
4. Passing the store in is dependency injection.
5. Relying on the save contract instead of a file or database type is dependency inversion.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build signup with a fake sender that records calls. A valid new signup records one message. Invalid input and duplicate signup record none. Replace the fake with a console sender without changing the signup rules.

### Worked problem: testing a failed save

A new receipt must be saved before checkout reports success. Give checkout a small storage interface and inject a fake that raises an error in `save`. Pay 27 units at the regular price. The test expects one attempted save of 27 and an error reported to the caller. Replace that fake with a recorder and expect a total of 27. The two tests describe the contract a future file or SQL adapter must honor. A real payment integration also needs an operation ID so retries can recover a previous outcome.

</details>

<a id="10-singleton"></a>

## 10. Bitta nusxadan foydalanish (Singleton) / Singleton

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Dastur ishlayotganida barcha qismlar bir xil sozlamani o'qishi kerak bo'lishi mumkin. Har qism sozlamani o'zi yuklab, keyin o'zgartirsa, biri sinov rejimida, boshqasi boshqa rejimda ishlab qoladi. Avval bitta nusxa qayerda yetarli ekanini belgilang. Bu misolda bitta Java dasturi doirasidagi sozlama ko'rsatilgan.

![Callers -> Config.INSTANCE -> demo. Bitta nusxani oladi. Rejimni o'qiydi](images/10-singleton-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
enum Config { INSTANCE; public String mode() { return "demo"; } }
```

1. `Config` ichida bitta qiymat bor: `INSTANCE`.
2. Ikki joydan `Config.INSTANCE` ni olsak, ikkalasi bitta obyektga murojaat qiladi.
3. `mode()` metodi `demo` qaytaradi.
4. Rejimni o'zgartirish amali yo'q, shuning uchun bir chaqiruvchi boshqasining natijasini o'zgartira olmaydi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Rejimi `demo` bo'lgan o'zgarmas sozlama yozing. Dasturdagi ikki joydan uni olib, ikkalasi bitta nusxaga murojaat qilishini tekshiring. Sozlamasi boshqa bo'lgan sinovni qanday yozishingizni tushuntiring.

</details>

<details><summary>English</summary>

### Problem and design

A program may need one shared configuration for its entire run. If different objects load separate copies and can change them, they can disagree about the active mode. Decide the scope first. A Java enum constant gives this example a shared object within the loaded class.

![Callers -> Config.INSTANCE -> demo. Share one instance. Read mode](images/10-singleton-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
enum Config { INSTANCE; public String mode() { return "demo"; } }
```

1. `Config` declares `INSTANCE` as its only enum constant.
2. Two callers accessing `Config.INSTANCE` receive the same object.
3. `mode()` returns `demo`.
4. Since there is no operation to edit it, a caller cannot change what the next caller reads.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Provide immutable settings with mode `demo`. Read them from two parts of the program and verify both references point to the same instance. Explain how you would test a client with a different configuration.

</details>

<a id="11-factory-method"></a>

## 11. Obyekt yaratish tanlovini vorisga berish (Factory Method) / Factory Method

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Matn va jadval eksporti bir xil tartibda ishlashi mumkin, ammo natijada turli hujjat yaratiladi. Formatni tekshirish shartlarini jarayon bo'ylab sochib yuborsak, har yangi format umumiy kodga tegadi. Factory Method umumiy jarayonga bitta yaratish metodini beradi, qaysi hujjat yaratilishini voris klass hal qiladi.

![Exporter.export() -> create() -> Document.render(). Vorisdan hujjat so'rash. Hujjatni matnga aylantirish](images/11-factory-method-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
interface Document {
    String render();
}

static abstract class Exporter {
    abstract Document create();

    final String export() {
        Document document = create();
        return "export:" + document.render();
    }
}

static final class TextExporter extends Exporter {
    Document create() {
        return () -> "text";
    }
}
```

1. `export()` avval `create()` ni chaqiradi.
2. Obyekt `TextExporter` bo'lsa, shu klassning metodi `Document` qaytaradi.
3. Hujjatning `render()` metodi `text` beradi.
4. Umumiy metod boshiga `export:` ni qo'shadi va `export:text` hosil bo'ladi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Matn va jadval eksportini yozing. Umumiy amal orqali `export:text` va `export:table` oling. Uchinchi tur qo'shing, ikkita eski natijani qayta tekshiring va umumiy eksport tartibini saqlang.

</details>

<details><summary>English</summary>

### Problem and design

Text and table exports may follow the same workflow while producing different document objects. Putting format tests throughout the workflow makes every new format an edit to shared code. Factory Method gives the workflow a method to call and lets a subclass decide which product to create.

![Exporter.export() -> create() -> Document.render(). Ask subclass. Render product](images/11-factory-method-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
interface Document {
    String render();
}

static abstract class Exporter {
    abstract Document create();

    final String export() {
        Document document = create();
        return "export:" + document.render();
    }
}

static final class TextExporter extends Exporter {
    Document create() {
        return () -> "text";
    }
}
```

1. `export()` calls `create()` first.
2. When the object is `TextExporter`, its implementation returns a `Document` whose `render()` produces `text`.
3. The common workflow adds the prefix, producing `export:text`.
4. A table exporter can change the product without changing that workflow.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Implement text and table exporters. Show `export:text` and `export:table` through the common API. Add a third document type and verify the original two outputs while keeping the shared export workflow intact.

</details>

<a id="12-adapter"></a>

## 12. Eski interfeysni yangi dasturga moslash (Adapter) / Adapter

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Ekranda harorat Celsiusda ko'rsatiladi, eski datchik esa Fahrenheitda o'lchaydi. Datchik qiymatini bevosita chiqarsak, suv muzlaydigan harorat Celsiusda 32 bo'lib ko'rinadi. Oraga bitta moslovchi qo'yamiz. Ekran undan Celsius so'raydi, moslovchi eski datchik bilan gaplashadi.

![Celsius.read() -> SensorAdapter -> LegacySensor. Mos interfeysni chaqirish. Fahrenheitni o'qish](images/12-adapter-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
record SensorAdapter(LegacySensor sensor) implements Celsius {
    public double read() { return (sensor.fahrenheit() - 32) * 5 / 9; }
}
```

1. Dastur `Celsius` orqali `read()` ni chaqiradi.
2. `SensorAdapter` eski qiymatni olib, 32 ni ayiradi va 5/9 ga ko'paytiradi.
3. 212 kiritilganda 100 chiqadi.
4. Haqiqiy datchik xato qaytarsa, moslovchi yangi kelishuvga muvofiq xabar berishi kerak.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Fahrenheit o'qiydigan datchikni Celsiusga moslang. 32 dan 0, 212 dan 100 va -40 dan -40 chiqishini tekshiring. Datchik javob bermasa, aniq xato qaytaring.

</details>

<details><summary>English</summary>

### Problem and design

A dashboard displays Celsius, but an old sensor reports Fahrenheit. Passing its number straight to the dashboard would display freezing water as 32 degrees Celsius. Place the conversion at the boundary so the dashboard can keep asking for Celsius.

![Celsius.read() -> SensorAdapter -> LegacySensor. Call target interface. Read Fahrenheit](images/12-adapter-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record SensorAdapter(LegacySensor sensor) implements Celsius {
    public double read() { return (sensor.fahrenheit() - 32) * 5 / 9; }
}
```

1. The client calls `read()` through `Celsius`.
2. `SensorAdapter` reads the old Fahrenheit value, subtracts 32, and multiplies by 5/9.
3. With 212, the result is 100.
4. For a sensor that can fail, design the adapter to report the failure according to the new contract.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Adapt a Fahrenheit reader. Check 32 F -> 0 C, 212 F -> 100 C, and -40 F -> -40 C. Simulate unavailable input and surface an explicit error.

</details>

<a id="13-facade"></a>

## 13. Bir nechta xizmat uchun bitta kirish amali (Facade) / Facade

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Eksportdan keyin bajarilgan ishni jurnalga yozish kerak. Har chaqiruvchi ikkala amalni o'zi yozsa, ayrim joyda jurnal unutilishi mumkin. Facade odatdagi ketma-ketlikni bitta amalga yig'adi. Eksportchi va jurnal alohida vazifalarini bajarishda davom etadi.

![Caller -> ExportFacade -> Exporter, Audit. Bitta amalni chaqirish. Eksport qilish. Uzunlikni yozish](images/13-facade-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
record ExportFacade(Exporter exporter, ReceiptStore audit) {
    String run() { String result = exporter.export(); audit.save(result.length()); return result; }
}
```

1. `ExportFacade.run()` eksport natijasini oladi, uzunligini jurnalga yozadi va natijani qaytaradi.
2. `export:text` uzunligi 11.
3. Eksport xato bersa, navbatdagi yozuv bajarilmaydi.
4. Asl dasturda eksport o'tib, jurnal yozilmay qolgan holat uchun ham qoida kerak.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Transport va mehmonxona band qiladigan, hammasi o'tgach xabar yuboradigan bitta amal yozing. Muvaffaqiyatda uchala ish ham bajarilsin. Transportdan keyin mehmonxona xato bersa, transportni bekor qiling va muvaffaqiyat xabari yuborilmaganini tekshiring.

</details>

<details><summary>English</summary>

### Problem and design

A caller may need to run an export and then save an audit entry. If every caller repeats both calls, one can forget the audit. A facade offers one operation around the usual sequence. The underlying services remain separate and can have their own failure rules.

![Caller -> ExportFacade -> Exporter, Audit. Run one operation. Export. Record length](images/13-facade-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record ExportFacade(Exporter exporter, ReceiptStore audit) {
    String run() { String result = exporter.export(); audit.save(result.length()); return result; }
}
```

1. `ExportFacade.run()` gets the export result, records its length, and returns the result.
2. For `export:text`, the audit records 11.
3. If export throws, the next line has no result to record.
4. A real workflow must also decide what to do if the audit step fails after exporting.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Provide one travel booking operation that reserves transport and lodging and sends a notice on success. Verify all three calls on success. If lodging fails after transport is reserved, cancel transport and verify no success notice is sent.

</details>

<a id="14-composite"></a>

## 14. Bitta element va guruh bilan bir xil ishlash (Composite) / Composite

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Faylning hajmi bor. Papkaning hajmi esa ichidagi fayl va papkalar hajmiga bog'liq. Fayl ham, papka ham «hajming qancha?» degan savolga javob bersa, dastur faqat eng yuqoridagi papkadan so'rashi kifoya.

![Folder (30) -> Leaf (10), Folder (20). Bevosita element. Ichki papka](images/14-composite-uz.png)

### Java misoli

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

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Bo'sh papka hamda ichki papkada 10 va 20 baytlik fayllari bor daraxt tuzing. Hajmlar 0 va 30 chiqsin. Papkalar tahrirlansa, yuqoridagi papkani o'z avlodiga qo'shishni rad eting. O'zgarmas daraxt tuzsangiz, aylana qanday oldi olinishini yozing.

</details>

<details><summary>English</summary>

### Problem and design

A file has a size. A directory has a size derived from its children, some of which may be directories themselves. If files and folders both answer `size`, callers can ask the root directly and let each node calculate its own part.

![Folder (30) -> Leaf (10), Folder (20). Direct child. Nested child](images/14-composite-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record Folder(List<Node> children) implements Node {
    Folder { children = List.copyOf(children); }
    public int size() { return children.stream().mapToInt(Node::size).reduce(0, Math::addExact); }
}
```

1. `Folder` copies its child list when constructed.
2. `size()` asks each `Node` for its size.
3. The leaf returns its stored value.
4. A nested folder repeats the calculation.
5. A 10-byte file and a nested directory of 20 bytes total 30.
6. `Math.addExact` reports a sum that exceeds the integer range.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a folder tree with an empty directory and nested files of 10 and 20 bytes. Verify totals of 0 and 30. If folders are editable, reject adding an ancestor as a child. If they are immutable, explain how your construction prevents a cycle.

</details>

<a id="15-proxy"></a>

## 15. Obyektga murojaatni vositachi orqali boshqarish (Proxy) / Proxy

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Galereyada yuzlab rasm bor, lekin foydalanuvchi bittasini ochishi mumkin. Hammasini boshida yuklasak, vaqt va xotira sarflanadi. Proxy asl obyekt bilan bir xil amalni taklif qiladi va og'ir ishni birinchi murojaatgacha kechiktiradi.

![Caller -> LazyText -> Plain. value() ni chaqiradi. Birinchi o'qishda yaratiladi](images/15-proxy-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class LazyText implements Text {
    private Text real;
    int loads;
    public String value() {
        if (real == null) { real = new Plain("loaded"); loads++; }
        return real.value();
    }
}
```

1. `LazyText` ham `Text` interfeysiga mos.
2. Birinchi `value()` chaqiruvida `real` hali bo'sh, shuning uchun `Plain` yaratiladi va `loads` bittaga oshadi.
3. Ikkinchi safar mavjud obyekt ishlatiladi.
4. O'qishdan avval hisob 0, ikki o'qishdan keyin 1.
5. Misol ketma-ket murojaatlar uchun yozilgan.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Rasmni birinchi ko'rsatishda yuklaydigan galereya elementi yozing. Yaratilganda hisob 0, ikki namoyishdan keyin 1 bo'lsin. Birinchi yuklash muvaffaqiyatsiz bo'lsa, keyingi namoyishda qayta urinish bo'ladimi, yozing va tekshiring.

</details>

<details><summary>English</summary>

### Problem and design

Opening a gallery might create hundreds of image objects even though the visitor only opens one. A proxy can look like the object the caller expects while delaying expensive work until the first request. Decide how long the loaded value may be reused.

![Caller -> LazyText -> Plain. Calls value(). Create on first read](images/15-proxy-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class LazyText implements Text {
    private Text real;
    int loads;
    public String value() {
        if (real == null) { real = new Plain("loaded"); loads++; }
        return real.value();
    }
}
```

1. `LazyText` implements `Text`.
2. On the first `value()` call, `real` is empty, so it creates `Plain` and increments `loads`.
3. On the second call it reuses `real`.
4. The demo counts 0 loads before any read and 1 after two reads.
5. This implementation assumes one thread.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a gallery image that loads on first display. Count 0 loads at construction and 1 after two displays. Simulate a failed initial load and document whether the next display retries.

</details>

<a id="16-decorator"></a>

## 16. Obyektni o'rab, amalini kengaytirish (Decorator) / Decorator

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Xabar qalin, qiya yoki ikkalasi birga bo'lishi mumkin. Har bir kombinatsiyaga alohida klass yozsak, formatlar ko'payishi bilan klasslar ham ko'payadi. Decorator mavjud obyektni o'raydi va uning natijasiga bitta qo'shimcha ish bajaradi.

![Plain -> Bold -> Wrapped text. Ichki matnni o'qish. Teglarni qo'shish](images/16-decorator-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
record Bold(Text inner) implements Text {
    public String value() { return "<b>" + inner.value() + "</b>"; }
}
```

1. `Plain("hi")` `hi` ni qaytaradi.
2. `Bold` ichidagi `Text` ning `value()` metodini chaqiradi.
3. Chiqqan matnni `<b>` va `</b>` bilan o'raydi.
4. `Bold` ham `Text` bo'lgani uchun uni keyin qiya yozuvga o'zgartiradigan obyekt bilan o'rash mumkin.
5. O'rash tartibi tashqi tegni belgilaydi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Oddiy, qalin va qiya matn amallarini yozing. `hi` uchun asl matnni, `<b>hi</b>` va `<i><b>hi</b></i>` natijalarini tekshiring. O'rash tartibini almashtirib, teglar o'rni qanday o'zgarishini ko'rsating.

</details>

<details><summary>English</summary>

### Problem and design

A message can be bold, italic, or both. Creating a subclass for every combination quickly becomes cumbersome. A decorator accepts an object with the original interface, calls it, and adds one piece of behavior around the result.

![Plain -> Bold -> Wrapped text. Read inner text. Add markup](images/16-decorator-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record Bold(Text inner) implements Text {
    public String value() { return "<b>" + inner.value() + "</b>"; }
}
```

1. `Plain("hi")` returns `hi`.
2. `Bold` receives a `Text` and calls `inner.value()` to obtain that text.
3. It surrounds the result with `<b>` and `</b>`.
4. Because `Bold` also implements `Text`, an italic wrapper can wrap it again.
5. Reversing the wrapping order changes which markup is outside.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build plain, bold, and italic text. For `hi`, verify plain output, bold output `<b>hi</b>`, and nested output `<i><b>hi</b></i>`. Reverse the wrappers and show the different ordering.

</details>

<a id="17-template-method"></a>

## 17. Umumiy ish tartibini asosiy klassda saqlash (Template Method) / Template Method

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Importda fayl turi o'zgarsa ham, avval o'qish, keyin tekshirish, so'ng saqlash zarur. Har formatga butun jarayonni ko'chirsak, birida tekshirmasdan saqlab yuborish mumkin. Template Method umumiy tartibni bitta joyda yozadi va o'zgaradigan qadamlarni vorisga topshiradi.

![export() -> create() -> render(). Hujjatni tanlash. Matn olish](images/17-template-method-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static abstract class Exporter {
    abstract Document create();
    final String export() { return "export:" + create().render(); }
}
```

1. Misolda eksport ko'rsatilgan.
2. `final export()` tartibni belgilaydi.
3. Avval vorisning `create()` metodidan hujjat olinadi.
4. Keyin hujjat matnga aylantiriladi va natija yig'iladi.
5. Bu mavzuda qadamlarning tartibiga e'tibor bering.
6. Hujjat yaratishning o'zi Factory Method bo'limida tushuntiriladi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

CSV va qatorli matn importini yozing. Tartib o'qish, tekshirish va saqlash bo'lsin. To'g'ri faylda uchala qadamni qayd qiling. Xato faylda faqat o'qish va tekshirish bajarilsin, ma'lumot saqlanmasin.

</details>

<details><summary>English</summary>

### Problem and design

An import workflow may always read, validate, then save, even when file formats differ. Copying the entire workflow into each format risks someone accidentally saving before validation. Template Method keeps the order in one place and leaves selected steps to subclasses.

![export() -> create() -> render(). Choose document. Produce text](images/17-template-method-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static abstract class Exporter {
    abstract Document create();
    final String export() { return "export:" + create().render(); }
}
```

1. This demonstration uses an export pipeline.
2. `final export()` fixes the order.
3. First it asks the subclass to `create()` a document.
4. Then it renders the document and builds the result.
5. Focus here on the order of the workflow.
6. The creation step itself also illustrates Factory Method.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Implement imports for CSV and line-based text using read, validate, and save in that order. Record the steps for a valid input. With invalid data, record read and validate only and verify that no data is saved.

</details>

<a id="18-chain"></a>

## 18. So'rovni navbatdagi mutaxassisga uzatish (Chain of Responsibility) / Chain of Responsibility

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Yordam so'rovi oddiy bo'lsa, operator hal qiladi. Murakkab bo'lsa, mutaxassisga o'tadi. So'rov yuboruvchi kimga borishini oldindan bilishi shart emas. Har bo'g'in o'ziga mosligini tekshiradi, mos kelmasa keyingisiga uzatadi.

![Level 2 -> Handler 1 -> Handler 3. Birinchi urinish. Keyingisiga uzatish](images/18-chain-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
record Handler(int limit, Handler next) {
    String handle(int level) {
        if (level <= limit) return "handled:" + limit;
        return next == null ? "unhandled" : next.handle(level);
    }
}
```

1. `Handler.handle` so'rov darajasini o'z chegarasi bilan solishtiradi.
2. 2 darajali so'rov 1 chegarasidan katta, shuning uchun keyingi bo'g'inga o'tadi.
3. Chegarasi 3 bo'lgan bo'g'in uni olib, `handled:3` qaytaradi.
4. Mos bo'g'in topilmasa, `unhandled` chiqadi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Chegaralari 1, 3 va 5 bo'lgan zanjir tuzing. Darajasi 1, 2 va 6 bo'lgan so'rovlarni yuboring. Birinchisini birinchi bo'g'in, ikkinchisini ikkinchi bo'g'in qabul qilsin. Uchinchi so'rovga aniq rad javobi chiqsin.

</details>

<details><summary>English</summary>

### Problem and design

A support request may be simple enough for an operator or need a specialist. Instead of making the caller select a person, let each handler decide if it can help or should pass the request on. Define a result for the end of the chain.

![Level 2 -> Handler 1 -> Handler 3. First attempt. Pass on](images/18-chain-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record Handler(int limit, Handler next) {
    String handle(int level) {
        if (level <= limit) return "handled:" + limit;
        return next == null ? "unhandled" : next.handle(level);
    }
}
```

1. `Handler.handle` compares the request level with its limit.
2. A level-2 request exceeds limit 1, so the first handler calls `next`.
3. Limit 3 accepts it, returning `handled:3`.
4. If no handler can help and `next` is absent, the result is `unhandled`.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Chain handlers with limits 1, 3, and 5. Send requests of level 1, 2, and 6. Verify that the first handler processes the first request, the second processes the second request, and the last request is rejected explicitly.

</details>

<a id="19-state"></a>

## 19. Holatga qarab amal bajarish (State) / State

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Yangi buyurtmani to'lash mumkin. To'langan buyurtmaga yana to'lov qilsak, mijozdan ikki marta pul yechilishi mumkin. Har holatda qaysi amal bajarilishi va undan keyin qaysi holat kelishini yozib chiqing. Bir nechta oddiy qoida bo'lsa `enum` yetadi. Qoidalar ko'paysa, har holatning ishini alohida obyektga berish mumkin.

![NEW -> PAID. pay()](images/19-state-uz.png)

### Java misoli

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

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Yangi, to'langan, jo'natilgan va bekor qilingan holatlarni yozing. Yangi buyurtma to'lansin va jo'natilsin. Ikkinchi to'lov yangi yozuv yaratmasin. Jo'natilgandan keyingi bekor qilish rad etilsin va holat jo'natilganicha qolsin.

### Yechimli masala: Pay tugmasi ikki marta bosildi

27-buyurtma NEW holatida to'lanadi yoki bekor qilinadi. PAID holatida uni jo'natish mumkin. Mashqda SHIPPED va CANCELLED yakuniy holatlar. Avval ruxsat etilgan o'tishlarni chizing. Keyin taqiqlangan amal kelganda chaqiruvchi nima ko'rishini belgilang.

![27-buyurtma uchun ruxsat etilgan o'tishlar](images/excalidraw/order-state.png)

| Amallar | Kutiladigan natija |
|---|---|
| pay, pay | Birinchisida holat PAID bo'ladi. Ikkinchisida yangi to'lov yozilmaydi. |
| pay, ship, cancel | Holat SHIPPED bo'lib qoladi. Bekor qilish rad etiladi. |
| cancel, pay | Holat CANCELLED bo'lib qoladi. Pul yechishga urinish bo'lmaydi. |

Chizma tashqaridan ko'rinadigan qoidani belgilaydi. Amallar oddiy bo'lsa, enum va o'tishlar jadvali yetadi. Har bir holatga boshqa xizmatlar yoki katta hajmdagi mantiq kerak bo'la boshlasa, ularni alohida class'larga ajrating. Yuqoridagi uchta sinov o'tishda davom etishi kerak. Haqiqiy to'lov xizmatiga ulanganda, takroriy urinishni tanish uchun to'lov kalitini ham saqlang.

[Excalidraw fayli](images/excalidraw/order-state.excalidraw) · Kitob: *Design Patterns*, 50-51-betlar.

</details>

<details><summary>English</summary>

### Problem and design

An order can be paid when it is new, but charging an already paid order can cause a duplicate payment. Write down which events each state accepts and what state follows. A small state machine can store these rules in an enum. When behavior grows across many operations, separate state objects can hold it.

![NEW -> PAID. pay()](images/19-state-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
enum OrderState {
    NEW, PAID, SHIPPED;
    OrderState pay() {
        if (this != NEW) throw new IllegalStateException();
        return PAID;
    }
}
```

1. Call `OrderState.NEW.pay()`.
2. The check accepts `NEW` and returns `PAID`.
3. Save that returned value as the current state.
4. Calling `pay()` on `PAID` throws before any change.
5. The snippet models one transition and performs no financial transaction.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Model new, paid, shipped, and cancelled orders. Verify new -> paid -> shipped. A second pay on a paid order must not record a second charge. Reject cancellation after shipping and confirm the order stays shipped.

### Worked problem: two clicks on Pay

Order 27 accepts payment in NEW, shipment in PAID and cancellation in NEW. SHIPPED and CANCELLED are terminal in this exercise. Draw the legal transitions first. Then choose how a caller observes rejection.

![Permitted transitions for order 27](images/excalidraw/order-state.png)

| Trace | Expected result |
|---|---|
| pay, pay | First payment moves to PAID. Reject the second with no new payment. |
| pay, ship, cancel | Finish in SHIPPED. Reject cancellation. |
| cancel, pay | Remain in CANCELLED. No charge is attempted. |

The state diagram specifies behavior. Use a small enum and a transition table while the actions stay simple. When each transition starts owning different dependencies or substantial logic, give the states their own implementations and run the same traces. Persist an idempotent payment reference when integrating a real provider.

[Editable Excalidraw drawing](images/excalidraw/order-state.excalidraw) · Reading: *Design Patterns*, pp. 50-51.

</details>

<a id="20-command"></a>

## 20. Amalni saqlash va orqaga qaytarish (Command) / Command

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Matn muharririda foydalanuvchi oxirgi amalni bekor qilishi kerak. Matnga so'z qo'shib, eski holatni unutib yuborsak, keyin aynan nimani olib tashlash kerakligini bilmaymiz. Command amali va uni qaytarish uchun kerak bo'lgan ma'lumotni bitta obyektga joylaydi.

![Before: hi -> After: hi! -> Restored: hi. Bajarish. Bekor qilish](images/20-command-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Append {
    final StringBuilder target; final String text;
    String before; boolean executed;
    Append(StringBuilder target, String text) { this.target = target; this.text = text; }
    void execute() {
        if (executed) throw new IllegalStateException();
        before = target.toString(); target.append(text); executed = true;
    }
    void undo() {
        if (!executed || !target.toString().equals(before + text))
            throw new IllegalStateException("undo requires reverse order");
        target.setLength(0); target.append(before); executed = false;
    }
}
```

1. `Append` matn va qo'shiladigan belgilarni qabul qiladi.
2. `execute()` eski matnni eslab qoladi va belgilarni qo'shadi.
3. `undo()` joriy matn aynan shu amal chiqargan natijaga tengligini tekshiradi.
4. Mos bo'lsa, eski nusxani qaytaradi.
5. Bir nechta amal bo'lsa, tarixda eng oxirgisini avval qaytaring.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

`hi` dan boshlang. Avval `!`, keyin `?` qo'shing va `hi!?` oling. Ikki marta bekor qilib, avval `hi!`, keyin `hi` ga qayting. Uchinchi urinishda matn o'zgarmasin va tarix bo'shligi aytilsin.

</details>

<details><summary>English</summary>

### Problem and design

An editor needs to remember what the user did so Undo can reverse it later. Calling a method directly changes the document but leaves no record of how to reverse that change. A command object can keep the parameters and earlier state together.

![Before: hi -> After: hi! -> Restored: hi. Execute. Undo](images/20-command-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Append {
    final StringBuilder target; final String text;
    String before; boolean executed;
    Append(StringBuilder target, String text) { this.target = target; this.text = text; }
    void execute() {
        if (executed) throw new IllegalStateException();
        before = target.toString(); target.append(text); executed = true;
    }
    void undo() {
        if (!executed || !target.toString().equals(before + text))
            throw new IllegalStateException("undo requires reverse order");
        target.setLength(0); target.append(before); executed = false;
    }
}
```

1. `Append` receives the target text and characters to add.
2. `execute()` remembers the old text and appends the new characters.
3. `undo()` checks whether the buffer still matches the result of its own action, then restores the old snapshot.
4. With multiple commands, keep a history and undo the newest entry first.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Start with `hi`. Append `!` and then `?`. Verify `hi!?`, then undo twice to get `hi!` and `hi`. A third undo on empty history must leave `hi` unchanged and report that there is no command to undo.

</details>

<a id="21-observer"></a>

## 21. O'zgarish haqida obunachilarga xabar berish (Observer) / Observer

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Harorat o'zgarganda ekran ham, jurnal ham yangilanishi kerak. Datchik ichiga ularning nomini yozib qo'ysak, yangi qabul qiluvchi uchun datchik kodini ham tahrirlaymiz. Qabul qiluvchilar oldindan obuna bo'lsin. Datchik bilan ishlaydigan nashr qiluvchi qism xabarni obunadagi ro'yxatga tarqatadi.

![News -> Display, Log. Xabar tarqatish. Xabar tarqatish](images/21-observer-uz.png)

### Java misoli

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

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Ekran va jurnalni obuna qiling. 20 yuboring, ikkalasi ham olsin. Ekran obunasini bekor qilib, 21 yuboring. Ekranda 20 qolsin, jurnal esa ikkala qiymatni yozsin. Obunachi xato qaytarganda nima qilish kerakligini yozing.

### Ikkinchi chizmani o'qish

![Observer pattern rollari ko'rsatilgan UML chizmasi](images/commons/Observer.svg)

Chizmada o'zgarishni e'lon qiluvchi *subject*ni toping. Tinglovchi qayerda ro'yxatga olinadi? Xabar qaysi chaqiruv orqali unga yetadi? Java misolida xabar ketayotgan paytda tinglovchi obunadan chiqishi mumkin. Ro'yxatning nusxasi shu gal kim xabar olishini belgilab turadi. Keyingi xabarda yangilangan ro'yxat ishlaydi. Process qayta ishga tushsa, xabarni qayta yetkazish uchun alohida saqlash mexanizmi kerak.

Rasm: WikiSolved, public domain. [Wikimedia Commons'dagi asl rasm](https://commons.wikimedia.org/wiki/File:Observer.svg) · Kitob: *Design Patterns*, 59-62-betlar.

</details>

<details><summary>English</summary>

### Problem and design

A temperature update may need to reach a display and an activity log. Hardcoding both calls into the sensor makes every new destination a sensor change. Let consumers register as observers. The publisher sends an update to its current list.

![News -> Display, Log. Publish update. Publish update](images/21-observer-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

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

1. `subscribe` adds a listener.
2. `publish("a")` takes a snapshot of the list and calls each listener.
3. After `unsubscribe`, that listener is missing from the next snapshot and does not receive `b`.
4. In this synchronous demo a listener exception reaches the caller and interrupts delivery.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Subscribe a screen and a log. Publish 20 and verify both see it. Unsubscribe the screen, publish 21, and verify the screen still has 20 while the log has both updates. Describe what should happen if a subscriber raises an error.

### Read a second diagram

![UML roles in the Observer pattern](images/commons/Observer.svg)

Start from the subject. Find the operation that registers an observer, then trace a change through the notification call. Consider a listener that removes itself while the Java example is publishing. The snapshot fixes the recipient list for this delivery. The next publication uses the new list. This in-process pattern gives no durable delivery guarantee across a restart.

Image: WikiSolved, public domain. [Original on Wikimedia Commons](https://commons.wikimedia.org/wiki/File:Observer.svg) · Reading: *Design Patterns*, pp. 59-62.

</details>

<a id="22-strategy"></a>

## 22. Algoritm tanlash va umumiy ma'lumotni bo'lishish (Strategy va Flyweight) / Strategy and Flyweight

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Ikki holatni tasavvur qiling. Buyurtmada chegirma qoidasi mijozga qarab almashadi. Xaritada esa mingta belgi bir xil ikonka ishlatishi mumkin. Strategy kerakli hisoblash usulini tanlashga yordam beradi. Flyweight takrorlanadigan o'zgarmas ma'lumotni bo'lishadi, har belgining koordinatasi esa alohida turadi.

![Markers -> Icons -> Shared pin. Tur bo'yicha so'rash. Bitta ikonkani ishlatish](images/22-strategy-uz.png)

### Java misoli

Koddan asosiy parcha quyida keltirilgan. Umumiy misolni repository ildizidan `java examples/DesignExamples.java` bilan ishga tushiring.

```java
static final class Icons {
    final Map<String, Icon> cache = new HashMap<>();
    Icon get(String kind) { return cache.computeIfAbsent(kind, Icon::new); }
}

static int studentTotal() {
    Pricing student = amount -> amount - amount / 10;
    return new Checkout(student, total -> {}).pay(100);
}
```

1. Strategy misolida `Checkout` unga berilgan `Pricing` ni chaqiradi.
2. Boshqa funksiya bersangiz, summa boshqa qoida bilan chiqadi.
3. Flyweight misolida `Icons.get("pin")` xaritadan qiymat qidiradi.
4. `computeIfAbsent` birinchi safar ikonka yaratadi, ikkinchisida shu obyektni beradi.
5. Koordinatani ikonka ichida saqlamang.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

100 birliklik buyurtmaga oddiy va talaba narxini qo'llab, 100 va 90 oling. Xaritada koordinatasi turlicha ikkita `pin` belgi yarating. Ular bitta ikonkaga murojaat qilsin. Birini ko'chirganda ikkinchisi o'rnida qolsin.

</details>

<details><summary>English</summary>

### Problem and design

Consider two different problems. A checkout needs interchangeable discount calculations. A map needs thousands of markers that reuse the same icon data. Strategy lets a caller select a behavior. Flyweight cuts duplication by sharing immutable data while keeping each marker's coordinates separate.

![Markers -> Icons -> Shared pin. Request by kind. Reuse value](images/22-strategy-en.png)

### Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Icons {
    final Map<String, Icon> cache = new HashMap<>();
    Icon get(String kind) { return cache.computeIfAbsent(kind, Icon::new); }
}

static int studentTotal() {
    Pricing student = amount -> amount - amount / 10;
    return new Checkout(student, total -> {}).pay(100);
}
```

1. For Strategy, `Checkout` calls its supplied `Pricing` implementation.
2. Swap the function to change the total.
3. For Flyweight, `Icons.get("pin")` checks a map through `computeIfAbsent`.
4. The first call makes an icon, the second returns that same icon.
5. Keep each marker's coordinates outside the icon.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Use regular and student pricing on the same 100-unit order and verify 100 and 90. On a map, show two `pin` markers at different coordinates. Check that both refer to one icon and moving one marker leaves the other in place.

</details>

<a id="23-mvc"></a>

## 23. Ma'lumot, ko'rinish va boshqaruvni ajratish (MVC) / Model-View-Controller

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Vazifalar ro'yxatini veb-sahifada ham, terminalda ham ko'rsatish mumkin. Vazifa nomini tekshirish qoidasi oynaning ichida bo'lsa, boshqa oyna shu qoidani qayta yozadi. Qoidalarni modelga, chiqarishni ko'rinishga, foydalanuvchi amalini qabul qilishni boshqaruvchiga bering.

![User -> Controller -> View. Kursni ochish. Kursni ko'rinishga uzatish](images/23-mvc-uz.png)

### Java misoli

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

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Vazifa qo'shadigan va bajarilganini belgilaydigan model yozing. Faqat bo'sh joydan iborat nom rad etilsin. Oynani ochmasdan qo'shish va bajarishni sinang. Keyin bitta bajarilgan vazifani konsolda va boshqa matn ko'rinishida chiqaring.

### Bitta tugma bosilganda

![Model, view va controller o'rtasidagi aloqalar](images/commons/ModelViewControllerDiagram.svg)

Talaba Enroll tugmasini bosdi. *Controller* kelgan so'rovdan kurs ID'sini oladi va yozilish amalini chaqiradi. *Model* joy qolganini tekshiradi. *View* javobni ekranda ko'rsatadi. Joy qolmaganda ham ekranga tushunarli javob chiqishi kerak. Brauzer o'rniga terminaldan 27-kursga yozilib ko'ring. Ikkala interfeys ham bir xil qarorni olishi kerak.

Rasm: Gfbares, SVG nusxasi Stannered, public domain. [Wikimedia Commons'dagi asl rasm](https://commons.wikimedia.org/wiki/File:ModelViewControllerDiagram.svg)

</details>

<details><summary>English</summary>

### Problem and design

A task list might be displayed as a web page and as terminal output. If the rules for task names live inside one screen, the other screen has to repeat them. Keep the data and rules in the model, display in the view, and input handling in the controller.

![User -> Controller -> View. Open course. Pass course to view](images/23-mvc-en.png)

### Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
record Course(String title) {}
interface CourseView { void show(Course course); }
record CourseController(CourseView view) {
    void open(Course course) { view.show(course); }
}
```

1. The sketch stores a title in `Course`.
2. The controller's `open(course)` receives a request to display it and calls `view.show(course)`.
3. Supply a different view to change the output.
4. A fuller model would validate its title and expose domain operations independently of the view.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a model that adds and completes tasks. Reject a name containing only spaces. Verify add and complete without opening a UI. Then display the same completed task through a console view and a second text format.

### Trace one click

![Model, view and controller relationships](images/commons/ModelViewControllerDiagram.svg)

A student clicks Enroll. The controller parses the course ID and calls the enrollment operation. The model decides whether a seat remains. The view displays the result, including the sold-out case. To check the boundary, replace the browser view with a console view. Both must get the same decision for course 27.

Image: Gfbares, SVG tracing by Stannered, public domain. [Original on Wikimedia Commons](https://commons.wikimedia.org/wiki/File:ModelViewControllerDiagram.svg)

</details>

<a id="24-views"></a>

## 24. Tizimga to'rt tomondan qarash va ularni ssenariyda bog'lash (4+1 views) / Architecture and the 4+1 views

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Dasturchi kursga yozilish qoidasi qaysi modulda ekanini bilishi kerak. Tizimni ishga tushiradigan mutaxassis qaysi serverda ishlashini so'raydi. Ikki talaba bir paytning o'zida yozilsa, ularning so'rovlari qanday bajarilishi ham alohida savol. 4+1 usuli tuzilish, ishlash jarayoni, kod tuzilishi va joylashtirishni alohida ko'rsatadi. Ssenariy shu to'rttasini birga ishlatib ko'radi.

![Enrollment -> Logical, Process, Development, Physical. Domen. Jarayon. Kod. Joylashtirish](images/24-views-uz.png)

### Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
interface EnrollmentPort { void enroll(String student, String course); }
```

1. `EnrollmentPort.enroll` yozilish amalining kirish nuqtasini ko'rsatadi.
2. Mantiqiy ko'rinishda u talaba va kursni qabul qiladi.
3. Kod tuzilishida amalga oshirilishi yozilish modulida turishi mumkin.
4. Ishlash vaqtida ikki so'rov unga bir paytda kelishi mumkin.
5. Joylashtirish chizmasida API dasturi va baza qaysi serverlarda ishlashi ko'rsatiladi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Kursga yozilish uchun to'rtta ko'rinish chizing. Bitta muvaffaqiyatli so'rovni va oxirgi joy uchun ikki so'rovni ko'rinishlar bo'ylab kuzating. Mas'ul modul, parallel jarayon yoki oqimlar va serverlarni nomlang. Joy chegarasi qayerda tekshirilishini yozing.

</details>

<details><summary>English</summary>

### Problem and design

A developer needs to find the enrollment rule in the code. An operator needs to know where that code runs. A concurrency review asks what happens when two requests reach it together. The logical, process, development, and physical views address these different concerns. The plus one is a set of scenarios that connect them.

![Enrollment -> Logical, Process, Development, Physical. Domain. Runtime. Code. Deployment](images/24-views-en.png)

### Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
interface EnrollmentPort { void enroll(String student, String course); }
```

1. `EnrollmentPort.enroll` marks an application boundary.
2. Logically it accepts a student and course.
3. In development, place its implementation in an enrollment module.
4. At runtime, two requests can call it concurrently.
5. Physically, its implementation might run in an API process that talks to a database on another host.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Draw a panel for each view for enrollment. Trace one successful request and two requests for the last seat. Label the owning module, concurrent processes or threads, and deployment nodes. Explain where the seat limit is enforced.

</details>

<a id="25-styles"></a>

## 25. Muammoga mos arxitektura uslubini tanlash (Architectural styles) / Architectural styles

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Import dasturi qatorni o'qiydi, bo'sh joylarni tozalaydi, maydonlarni tekshiradi va to'g'ri qatorni saqlaydi. Oqim va filtrlar uslubida har qadam oldingi qadam natijasini oladi. Qatlamli uslubda esa kirish, biznes qoidasi va saqlash alohida vazifa sifatida ajratiladi. Qatlam kod tuzilishiga, tier esa joylashtirishga tegishli.
Boshqa uslublar ishni boshqacha tashkil qiladi. Umumiy omborga tayangan uslubda qismlar bitta saqlash joyidan foydalanadi. Hodisaga tayangan uslubda `EnrollmentAccepted` kabi xabarni qiziqqan qismlar oladi. Interpretator kirish tilida yozilgan qoidani bajaradi. Teskari aloqa usulida tizim o'lchangan qiymatni maqsad bilan solishtirib, chiqishini sozlaydi.

![Raw row -> Clean -> Validate -> Save. O'qish. Tozalash. To'g'ri qatorni qabul qilish](images/25-styles-uz.png)

### Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
interface Filter { String apply(String input); }
```

1. `Filter.apply` bitta satr olib, o'zgartirilgan satrni qaytaradi.
2. Masalan, tozalovchi filtr `  Ada  ` ni `Ada` ga aylantiradi.
3. Keyingi tekshiruvchi filtr shu natijani oladi.
4. Interfeys bitta qadamning shaklini ko'rsatadi.
5. Rad etilgan qator yoki yozishdagi xato uchun butun oqim darajasida qoida yozish kerak.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

`  Ada  `, bo'sh qator va `Ali` ni import qiladigan qatlamli hamda filtrli yechim eskizini tuzing. Bittasini yozib, ikki qator saqlanganini va bitta qator rad etilganini tekshiring. Saqlashda xato bo'lsa, qayta urinish qanday ishlashini ayting. Yangi tekshiruv qoidasini ikkala usulda qayerga qo'shishingizni taqqoslang.

</details>

<details><summary>English</summary>

### Problem and design

An import program may read a row, trim spaces, check fields, and save valid rows. Pipes and filters represent this as a series of transformations. A layered design instead groups responsibilities such as input, application policy, and persistence. Layers are code boundaries. Tiers describe where those parts are deployed.
Other styles organize work differently. A repository style gives components a shared data store. An event-based style publishes facts such as `EnrollmentAccepted` for interested consumers. An interpreter runs rules expressed in an input language. A feedback control system compares a measurement with a target and adjusts its output.

![Raw row -> Clean -> Validate -> Save. Read. Trim. Accept valid row](images/25-styles-en.png)

### Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
interface Filter { String apply(String input); }
```

1. `Filter.apply` receives one string and returns its transformation.
2. For example, a trim filter turns `  Ada  ` into `Ada`.
3. A downstream validator receives that result.
4. The tiny interface models the shape of a stage.
5. The complete pipeline also needs a decision for rejected rows and write failures.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Sketch layered and filter designs for importing `  Ada  `, a blank row, and `Ali`. Implement one design. Verify two saved rows and one rejected row. Explain what happens on retry after a failed save, and compare how each design would add a new validation rule.

</details>

<a id="26-quality"></a>

## 26. Tizim sifatini o'lchash va qarorlarni solishtirish (ATAM) / Quality attributes and ATAM

<details><summary>O'zbekcha</summary>

### Muammo va yechim

«Dastur tez bo'lsin» degan talabni tekshirib bo'lmaydi. Qanday hodisa yuz berishi, qanday sharoitda, tizimning qaysi qismi javob berishi va natija qanday o'lchanishini yozing. ATAM usuli shunday ssenariylar yordamida arxitektura tanlovining foydasi va xavfini ko'rib chiqadi. Masalan, kesh tezlikni oshirishi mumkin, ammo eski ma'lumot qaytishi xavfi bor.

![100 users -> Booking API -> p95 <= 200 ms. Parallel so'rovlar. Maqsad](images/26-quality-uz.png)

### Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
record LatencyScenario(int concurrentUsers, int p95Millis) {}
```

1. `LatencyScenario(100, 200)` bir paytda 100 foydalanuvchi ishlaganda p95 ko'pi bilan 200 millisoniya bo'lishini ifodalaydi. p95 taxminan 95 foiz so'rov ulguradigan vaqt chegarasi.
2. Yozuv faqat maqsadni saqlaydi.
3. Uni tekshirish uchun yuklama berib, javob vaqtlarini o'lchash kerak.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Bo'sh joylarni bazadan o'qish va keshdan o'qish usullarini solishtiring. Yuklama sonini, p95 chegarasini va keshdagi ma'lumot qancha vaqt eskirishi mumkinligini belgilang. Baza ishlamay qoladigan ssenariy qo'shing. Ikkala usulda nimadan muammo chiqishi va qanday o'lchashingizni yozing.

### Yechimli masala: joy band qilindi, xat xizmati esa ishlamayapti

27-kursda bitta joy qoldi. Ikki talaba bir vaqtda ariza yubordi. Shu payt xat yuborish xizmati o'n daqiqaga uzildi. Endi ikkita savol bor: nechta talaba qabul qilinadi va xat qachon yetib borishi kerak? Jadvaldagi sonlar mashq uchun tanlangan maqsadlar.

| Sifat ssenariysining qismi | Kursga yozilish misoli |
|---|---|
| Manba va turtki | Ikki talaba ariza beradi. Xat xizmati javob bermay qoladi. |
| Muhit va tekshiriladigan qism | Qabul ochiq. Yozilish xizmati va uning bazasi ishlayapti. |
| Javob va o'lchov | Bitta joy tasdiqlanadi. Navbatda 27 xat bo'lsa va yangisi kelmasa, xizmat qaytgach hammasi 60 soniyada yuboriladi. |

![Bitta transaction joy va outbox yozuvini saqlaydi. Xat keyin yuboriladi.](images/excalidraw/enrollment-outbox.png)

**Qaror.** Joy va yuboriladigan hodisa bitta database transaction ichida saqlanadi. Yuborishni kutayotgan yozuvlar jadvali *outbox* deyiladi. Alohida worker xatni event ID bilan yuboradi. Xat ketib, yuborilgani bazaga yozilmay qolsa, qayta urinish mumkin. Bitta xat kafolati uchun qabul qiluvchi xizmat ham shu ID'ni tanib, takrorni o'tkazib yuborishi kerak. Band qilish vaqti va navbatdagi eng eski xat yoshini alohida o'lchang.

**Chegarani sinang.** Ikki parallel arizadan bittasi joy oladi. G'olib qayta so'rasa, yana joy sarflanmaydi. Bekor qilish bitta joy bo'shatadi. Java mashqi buni bitta process ichida tekshiradi. Xizmat bir nechta nusxada ishlasa, bazada joyni atomar band qilish va bir talabaning faol arizasi takrorlanishini to'sish ham kerak.

[Java mashqi](examples/EnrollmentLab.java) · [Excalidraw fayli](images/excalidraw/enrollment-outbox.excalidraw) · Kitob: *Software Architecture*, 62-71-betlar (sifat ssenariylari va ATAM).

</details>

<details><summary>English</summary>

### Problem and design

“Fast” gives a team little guidance. A measurable scenario describes the trigger, the operating conditions, the affected part, the expected response, and how to measure it. ATAM is an architecture evaluation method that uses scenarios to uncover risks and trade-offs. For example, caching may reduce response time while making fresh data harder to guarantee.

![100 users -> Booking API -> p95 <= 200 ms. Concurrent requests. Target](images/26-quality-en.png)

### Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
record LatencyScenario(int concurrentUsers, int p95Millis) {}
```

1. `LatencyScenario(100, 200)` records a target of 200 ms for the 95th percentile with 100 concurrent users.
2. This percentile describes the time within which about 95 percent of requests finish.
3. Run a load test, collect response times, and compare the measured percentile with the target.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Compare direct database reads with cached reads for booking availability. Set a load and a p95 target, plus a maximum tolerated age for cached data. Add a database-outage scenario. Explain the likely failure of each design and how you would measure both results.

### Worked problem: a seat is confirmed but mail is down

Suppose two students request the last seat in course 27. The mail service then goes offline for ten minutes. Split the requirement into a correctness rule and a measurable recovery goal. The numbers below are exercise targets.

| Part of a quality scenario | Enrollment example |
|---|---|
| Source and stimulus | Two students submit requests while the mail provider stops responding. |
| Environment and artifact | Admissions are open. The enrollment service and its database are running. |
| Response and measure | Confirm one seat. For a backlog of 27 notices and no new arrivals, deliver all within 60 seconds of mail recovery. |

![The transaction commits the seat and outbox event together. The relay delivers later.](images/excalidraw/enrollment-outbox.png)

**Decision.** Commit the seat and an outbox row in one database transaction. A relay retries delivery using the event ID. If sending succeeds but recording success fails, a second attempt is possible. The downstream sender must support deduplication for a one-message guarantee. The delay trades prompt mail for a shorter booking transaction. Measure both confirmation latency and the age of the oldest unsent notification.

**Test the boundary.** Two simultaneous enrollments must produce one winner. A retry by that student must consume zero extra seats. Cancellation releases exactly one seat. The Java lab exercises these rules in one process. A multi-instance deployment also needs a shared atomic capacity check and a uniqueness rule for active registrations.

[Java lab](examples/EnrollmentLab.java) · [Editable Excalidraw drawing](images/excalidraw/enrollment-outbox.excalidraw) · Reading: *Software Architecture*, pp. 62-71 (quality scenarios and ATAM).

</details>

<a id="27-product-lines"></a>

## 27. Bir oiladagi mahsulotlar va arxitektura qarorlari (Product lines va ADR) / Product lines and architecture decisions

<details><summary>O'zbekcha</summary>

### Muammo va yechim

Maktab va universitetda kursga yozilish bir xil bo'lishi mumkin, lekin semestr va stipendiya faqat universitetga kerak. Dasturdan ikki nusxa olib rivojlantirsak, bitta xatoni ikki joyda tuzatishga to'g'ri keladi. Mahsulot oilasida umumiy qism va variantga xos imkoniyatlar ajratiladi. ADR esa qaror nima uchun tanlanganini, boshqa variantlarni va oqibatini yozib qoldiradi.

![Shared enrollment -> School, University. Umumiy imkoniyatlar. Semestr qo'shiladi](images/27-product-lines-uz.png)

### Java misoli

Bu Java eskizi quyidagi fikrni kod shaklida ko'rsatadi. Chizma va mashq uni tizim darajasida davom ettiradi.

```java
record Features(boolean scholarships, boolean semesters) {}
```

1. `Features` stipendiya va semestr yoqilganini saqlaydi.
2. `new Features(false, false)` maktabni, `new Features(true, true)` universitetni ifodalashi mumkin.
3. Stipendiya uchun semestr shart bo'lsa, konfiguratsiyani qabul qilish paytida shu shartni tekshiring.
4. Bu qisqa yozuv hozircha faqat ikkita belgini saqlaydi.

### Mustaqil mashq

Dasturlash tilini o'zingiz tanlang. Quyidagi holatlarni dasturingiz bilan tekshiring yoki chizmada ko'rsating.

Maktab va universitet uchun ikki umumiy va ikki farqli imkoniyatni jadvalga yozing. Ikkala to'g'ri variant qabul qilinsin. Semestrsiz stipendiya varianti rad etilsin. Umumiy dastur va ikkita alohida dastur tanlovini bitta ADRda taqqoslang.

### Yechimli masala: ikki nashr, bitta yozilish qoidasi

Universitetda oddiy va grantli kurslar bor. Ikkalasida ham joy chegarasi bir xil. Narx qoidasi va chek oxiridagi yozuv farq qiladi. Sozlamada tarif va chek matnini tanlang. Joyni tekshiradigan kod umumiy yozilish modulida tursin. *Architecture decision record* (ADR) - jamoa nima sababdan qaror qabul qilganini yozadigan qisqa hujjat. Unda muammo, tanlangan yo'l, ko'rilgan variantlar va oqibatlarini ko'rsating.

**Tekshiruv.** 27 birliklik kurs oddiy tarifda 27, to'liq grantda 0 turadi. Band joyga ikkinchi talabani olish ikkala nashrda ham rad etilsin. Noma'lum tarif bilan dastur ishga tushishda xato bersin. Keyin kutish ro'yxati kerak bo'lsa, yangi sozlama qo'shishdan avval yozilish modulining shartnomasini qayta ko'ring.

Kitob: *Software Architecture*, 73-77-betlar (product lines va reference architecture).

</details>

<details><summary>English</summary>

### Problem and design

A school and university may share enrollment, yet only the university offers semesters and scholarships. Copying the entire application makes fixes expensive across variants. A product line identifies shared capabilities and which options vary. An architecture decision record (ADR) explains a decision, the alternatives, and its consequences.

![Shared enrollment -> School, University. Core options. Adds semesters](images/27-product-lines-en.png)

### Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
record Features(boolean scholarships, boolean semesters) {}
```

1. `Features` records whether scholarships and semesters are on.
2. `new Features(false, false)` can describe school and `new Features(true, true)` university.
3. If scholarships require semesters under the product rules, add validation at the configuration boundary.
4. The record here only stores the flags.

### Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Create a feature table for school and university with two shared and two varying capabilities. Accept both valid variants and reject scholarships without semesters. Write one ADR comparing a shared implementation with two separate applications.

### Worked problem: two editions, one enrollment rule

A campus sells standard and sponsored editions. Both enforce the same seat limit. Only pricing and the receipt footer vary. Make an explicit configuration with a pricing policy and a footer formatter. Keep capacity checks in the shared enrollment module. Write an architecture decision record (ADR) with context, decision, alternatives and consequences.

**Acceptance check.** For a price of 27 units the standard edition charges 27 and a full scholarship charges 0. Both must reject the second claim on an occupied seat. An unsupported policy name must fail at startup. If a later edition introduces a waiting list, revisit the shared enrollment contract before adding another configuration switch.

Reading: *Software Architecture*, pp. 73-77 (product lines and reference architecture).

</details>

<a id="code-smells"></a>

## Kod tuzilishini yaxshilash mashqlari / Code smells and refactoring exercises

<details><summary>O'zbekcha</summary>

Koddagi muammo belgisi har safar qayta yozish kerakligini bildirmaydi. Quyidagi mashqlarda avval natijani yozib oling, keyin ichki tuzilishni yaxshilang va natija saqlanganini tekshiring. Tilni o'zingiz tanlang. Har mashqda muammo belgisi va o'zgargan joyni ikki jumlada tushuntiring.

### 1. Takrorlangan kod

Ikki yetkazish usuli bir xil sug'urta haqini hisoblaydi. Hisobni bitta joyga yig'ing. Narx o'zgarsa, ikkala usul ham yangi narxni qo'llasin.

### 2. Haddan tashqari uzun metod

Bitta metod buyurtmani tekshiradi, summani hisoblaydi va chiqaradi. Qadamlarni ajrating. Buyurtma xato bo'lsa, natija chiqarilmasin.

### 3. Vazifasi ko'p klass

Hisob klassi parolni o'zgartiradi, profilni chiqaradi va xabar yuboradi. Xabar yuborishni ajrating. Profil chiqishi avvalgidek qolsin.

### 4. Bitta modulning turli sabablar bilan o'zgarishi

Bitta hisobot moduli soliq va fayl ko'rinishi uchun qayta-qayta o'zgaradi. Ularni ajrating. Ustunlar o'rnini almashtirganda soliq o'zgarmasin.

### 5. Bitta sabab bilan ko'p joyni tahrirlash

Valyuta belgisi ro'yxat, chek va emailda alohida yozilgan. Uchalasiga bitta formatlash amali bering. Belgini faqat bir joydan o'zgartiring.

### 6. Uzun parametrlar ro'yxati

Ko'cha, shahar, viloyat, indeks va davlat alohida uzatiladi. Ularni manzil sifatida birlashtiring. Chiqarilgan manzil avvalgi natijaga teng bo'lsin.

### 7. Boshqa obyekt ma'lumotiga ortiqcha tayanish

Hisob-faktura obunaning boshlanish va tugash sanalarini olib, amal qilishini tekshiradi. Shu qoidani obunaga ko'chiring. Ikki chegara sanasini sinang.

### 8. Faqat ma'lumot saqlaydigan klass

Har qanday kod hamyon qoldig'ini yozishi mumkin. Pul qo'shish va olish qoidalarini hamyonga bering. Yetarli mablag' bo'lmasa, chiqimni rad eting.

### 9. Doim birga yuradigan qiymatlar

Bir nechta amal kenglik va uzunlikni birga oladi. Koordinata turini yarating va mavjud nuqta xaritada o'sha joyda qolishini tekshiring.

### 10. Domen tushunchasini oddiy tur bilan ifodalash

Pul bitta butun son sifatida saqlansa, har xil valyutani qo'shib yuborish mumkin. Miqdor va valyutani birga saqlang, turli valyutalarni qo'shishni rad eting.

### 11. Tur bo'yicha takroriy tanlov

Narx va mijoz yorlig'i bir xil tur tanlash shartlarini takrorlaydi. Har toifa qoidasini bir joyga yig'ing va yangi toifani bitta joydan ulang.

### 12. Hozir kerak bo'lmagan kengaytma

Bitta formatli eksportda ishlatilmaydigan uchta kengaytma nuqtasi bor. Kim ishlatishini tekshiring, keyin ularni olib tashlang. Eksport natijasini baytma-bayt solishtiring.

### Ochiq manbadagi uchta masala

- **Grade School.** Sinf ro'yxatini modellashtiring. Masala shartlarini bajargach, ismlarni alifboga teskari tartibda kiriting va sinf ro'yxati qaysi tartibda qaytishini tekshiring. Saralash qoidasi qaysi obyektga tegishli? [Exercism masalasi va sinovlari](https://github.com/exercism/problem-specifications/tree/main/exercises/grade-school)
- **Robot Simulator.** Robot holatini uning koordinatasi va yo'nalishi orqali ifodalang. O'tishlar jadvali va alohida Command obyektlari bilan yechimlarni solishtiring. Qo'shimcha sinov: robot to'rt marta o'ngga burilgach, dastlabki joyi va yo'nalishida qolishi kerak. [Exercism masalasi va sinovlari](https://github.com/exercism/problem-specifications/tree/main/exercises/robot-simulator)
- **Book Store.** Kitoblarni chegirmali to'plamlarga ajratib, eng past narxni toping. To'plam tuzish amalini narx hisoblash qoidasidan ajrating. Besh xil kitobning uchtasidan yana bittadan nusxa olinsa, 5+3 va 4+4 guruhlash qancha turishini solishtiring. [Exercism masalasi va sinovlari](https://github.com/exercism/problem-specifications/tree/main/exercises/book-store)

</details>

<details><summary>English</summary>

A code smell is a reason to inspect a design. For each case, capture the current behavior, improve the internal design, and repeat the original checks. Choose any language and describe what you noticed and what changed in two sentences.

### 1. Duplicate Code

Two delivery methods calculate the same insurance fee. Use one rule and verify that a fee change affects both correctly.

### 2. Long Method

One method validates, totals, and renders an order. Extract steps and verify an invalid order stops before rendering.

### 3. Large Class

An account class changes passwords, formats profiles, and sends alerts. Move alert delivery out and show profile output stays the same.

### 4. Divergent Change

The same report module changes for tax rules and export layout. Put those rules in separate places. Show that changing column order does not affect tax.

### 5. Shotgun Surgery

A currency symbol change currently edits the list, receipt, and email. Route all three through one formatting rule and change the symbol once.

### 6. Long Parameter List

Shipping takes street, city, region, postal code, and country separately. Give them an address type. Verify the formatted destination is identical.

### 7. Feature Envy

An invoice reads a subscription start and end date repeatedly to check eligibility. Move that rule to the subscription and check both endpoints.

### 8. Data Class

Any caller can set a wallet balance. Put deposit and withdrawal rules in the wallet and reject an overdraft without changing the balance.

### 9. Data Clumps

Several APIs pass latitude and longitude together. Introduce a coordinate type and verify that an existing location still plots at the same point.

### 10. Primitive Obsession

Money is stored as an integer and callers can add amounts in different currencies. Introduce money with a currency and reject mixed-currency addition.

### 11. Repeated Switch

Pricing and labels repeat the same customer-tier cases. Give each tier one definition and add a tier with one registration step.

### 12. Speculative Generality

A one-format export ships with three unused hooks. Remove them after checking callers and verify the current export byte for byte.

### Three open practice problems

- **Grade School.** Model a school roster. After solving the specification, add two students in reverse alphabetical order and check the order returned for their grade. Which object owns the sorting rule? [Exercism problem and test cases](https://github.com/exercism/problem-specifications/tree/main/exercises/grade-school)
- **Robot Simulator.** Treat position and bearing as the robot's state. Compare a table of transitions with separate command objects. As an extra check, turn right four times and verify both the starting position and bearing. [Exercism problem and test cases](https://github.com/exercism/problem-specifications/tree/main/exercises/robot-simulator)
- **Book Store.** Calculate the lowest total across valid discount bundles. Separate bundle selection from the pricing policy. Compare two groupings when five different titles and three duplicates can form bundles of sizes 5+3 or 4+4. [Exercism problem and test cases](https://github.com/exercism/problem-specifications/tree/main/exercises/book-store)

</details>

<a id="capstone"></a>

## Yakuniy loyiha. Kursga yozilish / Capstone project. Course enrollment

<details><summary>O'zbekcha</summary>

O'quv markazida har bir kursning o'rinlar soni cheklangan. Talaba kurs tanlashi, yozilishi va keyin yozuvni bekor qilishi mumkin. Istalgan dasturlash tilida shu jarayonni ishlaydigan dasturga aylantiring. Avval ikki o'rinli bitta kurs bilan boshlang.

### Dastur qanday ishlashi kerak

1. Ali kursga yozilsa, bitta joy qoladi. U yana yozilishga urinsa, yangi yozuv yaratilmaydi va joy soni o'zgarmaydi.
2. Oxirgi joyga Dilorom va Madina bir vaqtda so'rov yuborsa, faqat bittasi qabul qilinadi. Saqlashdagi qaysi qoida ikkala so'rovning ham o'tib ketishiga yo'l qo'ymasligini tushuntiring.
3. Qabul qilingan talaba yozuvni bekor qilsa, joy bo'shaydi. Bekor qilishni qaytarish yoki qayta yozilish mumkinmi, qoidani yozing va sinang.
4. Xabar yuborish xato bersa ham, muvaffaqiyatli yozilish saqlanadi. Qachon qayta urinish va bir xabar ikki marta ketishining oldini olish tartibini belgilang.
5. Oddiy va stipendiyali narx belgilang. Pulingizni eng kichik birlikda butun son sifatida saqlang. Ikkala narx va bekor qilishda qaytariladigan pulni misolda tekshiring.

### Topshiriladigan ish

- Kod, ishga tushirish yo'riqnomasi va yuqoridagi holatlarning testlari.
- Obyektlarning vazifalari yozilgan CRC kartochkalari, klass chizmasi, yozilish ketma-ketligi va 4+1 ko'rinishlarining eskizi.
- Ikkita arxitektura qarori yozuvi (ADR) va uchta o'lchanadigan sifat ssenariysi. Masalan, bir paytda 100 ta so'rov kelganda javob vaqti qanday o'lchanishini yozing.
- Ikki dizayn andozasini qaysi muammoni hal qilishiga qarab asoslang. Bitta andozani nega ishlatmaganingizni tushuntiring.
- Kodni qayta ko'rib chiqib, o'nta topilmani xavf darajasi bo'yicha tartiblang.

</details>

<details><summary>English</summary>

A training center offers courses with limited seats. Students can choose a course, enroll, and cancel later. Build the workflow in a language of your choice. Use one course with two seats as your first test case.

### Expected behavior

1. Ali enrolls and one seat remains. A second attempt by Ali leaves the seat count unchanged and creates no additional active enrollment.
2. Dilorom and Madina request the last seat concurrently. Only one succeeds. Explain which persistence operation prevents both requests from claiming it.
3. A confirmed student cancels and a seat becomes available. Define whether and how that student can re-enroll, then check your rule.
4. A notification failure leaves a confirmed enrollment in place. Define when to retry and how to avoid sending the same message twice.
5. Support regular and scholarship pricing with integer minor currency units. Demonstrate both prices and your cancellation refund policy with concrete amounts.

### Deliverables

- Code, execution instructions, and tests covering the cases above.
- CRC cards, a class diagram, an enrollment sequence diagram, and a 4+1 sketch.
- Two architecture decision records and three measurable quality scenarios. For example, specify how to measure latency with 100 concurrent requests.
- Justify two design patterns through the problems they solve. Explain one pattern you chose to omit.
- Review the design and record ten findings ordered by risk.

</details>

<a id="sources"></a>

## Manbalar va qamrov / Sources

<details><summary>O'zbekcha</summary>

- University of Alberta, Object-Oriented Design Course Notes (2017), Modules 1-3: OOD, CRC, Java/UML, coupling, cohesion va model checking.
- University of Alberta, Design Patterns Course Notes (2018), Modules 1-3: creational, structural, behavioural patternlar, MVC va design principles.
- University of Alberta, Software Architecture Course Notes (2017), Modules 1-3: 4+1, uslublar, sifat, ATAM va product lines.
- Mastering the SOLID Principles slaydlari: SOLID izohlari.
- solid-smells-exercises va solid-smells-python: refactoring va review mavzulari.
- design-patterns-practice-students, pattern-exercises wo, practice-04/05/06-student va files arxivlari; Exercise DOCX materiallari: pattern mashqlari yo'nalishlari.

Bu repository manbalarning tarjimasi yoki to'liq qayta nashri emas. Mustaqil qisqa konspekt va yangi vazifalar to'plami. Strategy va Flyweight amaliy arxivlardan qo'shimcha mavzu sifatida kiritilgan. Takroriy nusxalar alohida mavzu hisoblanmagan. Original PDF, DOCX, PPTX, arxiv, rasmlar va yechim kalitlari kiritilmagan. Manbalardagi mualliflik huquqlari egalarida qoladi.

### Yechimli masalalar uchun o'qish yo'li

| Dars | University of Alberta kitobidan | O'qishda e'tibor bering |
|---|---|---|
| 01 | Object-Oriented Design (2017), 17-18-betlar | Vazifani qaysi obyekt bajaradi va buning uchun kim bilan ishlaydi? |
| 19 va 21 | Design Patterns (2018), 50-51 va 59-62-betlar | Qaysi o'tishga ruxsat bor? Xabar tinglovchiga qanday yetadi? |
| 26 va 27 | Software Architecture (2017), 62-71 va 73-77-betlar | Talabni qanday o'lchaysiz? Mahsulot nashrlari orasida qaysi qoidalar umumiy? |

Kitob nusxasi, buyurtma va kursga yozilish chizmalari shu qo'llanma uchun tayyorlandi. Qo'shimcha ikki UML rasmi public domain sifatida e'lon qilingan: [Observer, WikiSolved](https://commons.wikimedia.org/wiki/File:Observer.svg) va [MVC, Gfbares, SVG nusxasi Stannered](https://commons.wikimedia.org/wiki/File:ModelViewControllerDiagram.svg).

</details>

<details><summary>English</summary>

- University of Alberta, Object-Oriented Design Course Notes (2017), Modules 1-3: OOD, CRC, UML, design principles, and model checking.
- University of Alberta, Design Patterns Course Notes (2018), Modules 1-3: patterns, MVC, principles, and smells.
- University of Alberta, Software Architecture Course Notes (2017), Modules 1-3: views, styles, quality attributes, ATAM, and product lines.
- Mastering the SOLID Principles slides: SOLID concepts.
- Supplied SOLID, smells, and pattern practice archives and exercise documents: practice topics, including Strategy and Flyweight.

These are independently written study notes and exercises, not a complete translation or republication. Original source files and solution keys are excluded. Source rights remain with their owners.

### Reading guide for the worked problems

| Lesson | Reading in the University of Alberta course notes | What to look for |
|---|---|---|
| 01 | Object-Oriented Design (2017), pp. 17-18 | Assign a responsibility and name the collaborator that supplies missing information. |
| 19 and 21 | Design Patterns (2018), pp. 50-51 and 59-62 | Compare legal transitions with state-specific behavior. Trace a notification to a subscriber. |
| 26 and 27 | Software Architecture (2017), pp. 62-71 and 73-77 | Specify a measurable scenario, evaluate a trade-off, and distinguish shared features from variation points. |

The copy, order and enrollment drawings and worked problems were created for this handbook. The two additional UML images are public-domain works: [Observer by WikiSolved](https://commons.wikimedia.org/wiki/File:Observer.svg) and [MVC by Gfbares, traced by Stannered](https://commons.wikimedia.org/wiki/File:ModelViewControllerDiagram.svg).

</details>

To update the handbook, edit the Uzbek and English blocks in `README.md`, install `markdown-it-py` and run `python3 tools/build_handbook.py` to rebuild both reading pages.
