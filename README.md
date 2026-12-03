# Note to Self 🧴✨

**Because no one should smell exactly like you.**

A Java fragrance shop built around the idea that fragrance is personal! I wanted to create an application where customers could do more than select a perfume off a shelf. They can choose an existing fragrance, create their own scent, personalize their bottle, and find complementary products to build an entire fragrance routine.

The project has both a console application and a graphical user interface (GUI) built using Java Swing. Both versions use the same underlying product classes, pricing logic, order management, and receipt generation.

## What you can do

- **Create a custom perfume.** Choose a floral, woody, gourmand, or fresh fragrance family, select a bottle size, and build your own combination of fragrance notes.
- **Shop the Signature Collection.** Choose from Over My Dead Body, All Love, Mob Ties, or Dreams and Nightmares. Each perfume comes with its own combination of fragrance notes.
- **Customize fragrance notes.** Add regular or premium notes, choose how prominent each note should be, and remove unwanted notes when building a fragrance.
- **Change your mind while customizing.** Select `9` during fragrance-note customization in the console to abandon the perfume and return to the order menu without adding it.
- **Choose your fragrance strength.** Select Eau de Cologne, Eau de Toilette, Eau de Parfum, or Parfum. Eau de Parfum is the recommended option.
- **Personalize your perfume bottle.** Add a name, initials, meaningful date, or personal message for an additional $5. In the graphical interface, the engraving appears on the perfume bottle as the customer types.
- **Shop body care.** Choose a body oil, body lotion, or body wash, then select a size and scent to complement your fragrance.
- **Shop scented candles.** Choose from four candle scents to bring the fragrance experience into your home.
- **Review your order and check out.** View selected products, customization details, individual prices, and the order total. Confirm or cancel the order and receive a text-file receipt when checkout is completed.
- **Explore the graphical storefront.** I wanted the application to have a personal touch, so I created a boutique-style storefront with warm neutral colors, illustrated perfume bottles, body-care products, candles, and a live engraving preview. Instead of using image files, the product illustrations are drawn directly in Java.

The order total updates based on the products and customization options selected. In the console version, the order summary only appears after a product has been added.

### The Signature Collection

| Perfume | Fragrance Family | Signature Notes | Starting Price (30 mL) |
| --- | --- | --- | --- |
| Over My Dead Body | Woody | Oud, Saffron, Sandalwood | $45.00 |
| All Love | Gourmand | Vanilla, Coconut, Sandalwood | $35.00 |
| Mob Ties | Floral | Rose, Jasmine Absolute, Pear | $35.00 |
| Dreams and Nightmares | Fresh | Bergamot, Lavender, Pear | $30.00 |

### Product pricing

| Product | Sizes and Base Prices |
| --- | --- |
| Perfume | 30 mL — $30; 50 mL — $50; 100 mL — $80 |
| Body Oil | 30 mL — $12; 60 mL — $20; 100 mL — $28 |
| Body Lotion | 50 mL — $10; 100 mL — $18; 200 mL — $30 |
| Body Wash | 100 mL — $12; 200 mL — $20; 300 mL — $28 |
| Scented Candle | $25 |

Regular fragrance notes are included at no additional cost. Each premium note costs **$5** for its first portion and **$2.50** for each additional portion. Engraving costs an additional **$5**. Signature perfumes include the cost of their preset premium notes in their starting price.

Fragrance strength does not currently affect the price.

## Running it in IntelliJ

1. Open the `NoteToSelf-FragranceShop` folder in IntelliJ IDEA.
2. Set the project JDK to match the Java version configured in `pom.xml` (currently **Java 27**).
3. To run the console application, open `src/main/java/com/pluralsight/FragranceShop.java`.
4. Run the `main()` method in `FragranceShop` — **not** the default `org.example.Main` file.
5. To run the graphical storefront instead, open `src/main/java/com/pluralsight/gui/Interface.java` and run its `main()` method.

The two versions run independently, so there is no need to change `FragranceShop.java` to launch the graphical interface.

Make sure the **working directory** in your Run Configuration is the project's root folder (`NoteToSelf-FragranceShop`). The app uses a relative path when saving receipts.

### Menus at a glance

```
HOME
1  New Order
0  Exit

ORDER
1  Add Perfume
2  Add Body Care
3  Add Scented Candle
4  Checkout
0  Cancel

THE FRAGRANCE BAR
1  Create Custom Perfume
2  Shop Signature Perfumes
0  Return to Order

FRAGRANCE NOTES
1  Add Regular Fragrance Note
2  Add Premium Fragrance Note
3  Remove Fragrance Note (when notes exist)
0  Finish Customizing Notes
9  Return to Main Menu (cancels perfume selection and returns to Order)

BODY CARE COLLECTION
1  Body Oil
2  Body Lotion
3  Body Wash
0  Return to Order

CHECKOUT
1  Confirm Order
0  Cancel Order
```

In the console, customers can modify the preset notes of signature perfumes. In the graphical storefront, signature perfumes retain their preset blends while custom perfumes have editable notes.

The graphical version organizes these options into the following navigation sections:

```
Home
Signature Perfumes
Create Your Own
Body & Home
Your Bag
```

## Where the receipts go

Once an order is confirmed, the application saves a receipt in the project's `receipts` folder.

Each receipt is named using the current date and time:

```
receipts/yyyyMMdd-HHmmss.txt
```

For example, an order containing a 30 mL All Love perfume without engraving could include the following details:

```
1) All Love
Size: 30 mL
Fragrance family: Gourmand
Concentration: Eau de Parfum
Base price: $30.00

Fragrance notes:
  - Vanilla (Regular) x1 - $0.00
  - Coconut (Regular) x1 - $0.00
  - Sandalwood (Premium) x1 - $5.00

Engraving: No

Total items: 1
ORDER TOTAL: $35.00
```

The `Receipt` class uses `FileWriter` and `BufferedWriter` to create and write each receipt. If the receipts folder doesn't exist, the application creates it automatically.

The application also checks whether the order is empty before allowing the customer to check out. This prevents receipts from being generated for orders that don't contain any products.

Unlike my accounting ledger project, this application does not store individual transactions in a CSV file. Instead, each completed order has its own text receipt, and the current shopping bag is stored in memory while the application is running.

## How the code is organized

All of the main application classes are in `src/main/java/com/pluralsight/`.

I separated the products, helper classes, and graphical interface into their own packages to make the project easier to navigate and maintain.

| Class or Interface | Responsibility |
| --- | --- |
| FragranceShop | Starts the original console application. |
| UserInterface | Displays the console menus, manages the ordering process, and handles checkout. |
| Order | Stores selected products in an ArrayList, calculates totals, and creates an order summary. |
| Receipt | Creates and saves a timestamped text receipt for a completed order. |
| Price | Defines the getPrice() method that products must implement. |
| Product | Abstract parent class that defines shared product information and behavior. |
| BodyCareProduct | Abstract parent class for body-care products that share a size and scent. |
| BodyOil | Stores body oil information and calculates its price based on size. |
| BodyOil.BodyWash | Represents body wash and calculates its price based on size. |
| Perfume | Stores perfume size, fragrance family, concentration, notes, and engraving, and calculates the total price. |
| BodyLotion | Represents body lotion and calculates its price based on size. |
| SignaturePerfume | Extends Perfume and automatically adds the preset notes for each signature fragrance. |
| FragranceNote | Stores a fragrance note's name, type, and quantity, and calculates its additional cost. |
| ScentedCandle | Stores the candle scent and returns its fixed price. |
| InputHelper | Validates customer input and provides reusable methods for reading menu choices and text. |
| PerfumeMenu | Handles perfume selection, fragrance customization, concentration, and engraving in the console. |
| BodyCareMenu | Handles body-care and scented candle selections in the console. |
| Interface | Creates the graphical storefront, product illustrations, live pricing, engraving preview, shopping bag, and checkout experience. |

The graphical `Interface` class also contains smaller components, including `BottleArt` and `BodyHomeArt`, which are responsible for drawing the different products displayed throughout the storefront.

## A few decisions behind the project

I used an abstract `Product` class and a `Price` interface because all of the products have a price, but they don't all calculate their prices in the same way. A scented candle has a fixed price, while a perfume's price depends on its size, fragrance notes, and whether the customer wants an engraving.

Inheritance allows the products to share common behavior while overriding the methods that are specific to them. For example, body oil, body lotion, and body wash share characteristics such as size and scent, which is why I created a separate abstract `BodyCareProduct` class.

I used `ArrayList<Product>` in the `Order` class so that a single order can contain different types of products. Instead of creating separate lists for perfumes, body oils, lotions, body washes, and candles, I can store them together and call `getPrice()` on each product.

Java uses the appropriate implementation of `getPrice()` depending on the type of product. This helped me understand polymorphism in a more practical way.

I also used `BigDecimal` for prices rather than `double` because the application deals with money. This allows me to work with decimal prices without the floating-point rounding issues that can come with using `double`.

Another decision I made was to increase the quantity of an existing fragrance note rather than create a duplicate entry every time the customer selects the same note. This keeps the perfume's fragrance profile organized and allows the application to calculate the additional cost of premium notes.

I also created helper classes for the console menus and input validation. Separating these responsibilities into `PerfumeMenu`, `BodyCareMenu`, and `InputHelper` made it easier to understand which part of the application was responsible for each task.

## Lessons Learned

### Menu navigation and changing your mind

One thing I did not initially account for was a customer changing their mind halfway through creating a perfume. I had spent so much time thinking about the order in which the customer would choose a fragrance family, bottle size, notes, strength, and engraving that I forgot to consider what would happen if they no longer wanted the perfume. They could get partway through the process and feel like they had to finish it just to get back to the other products.

I added a `9) Return to Main Menu` option in the fragrance notes menu. The `customizeFragranceNotes()` method returns `false` when the customer cancels, which tells `selectPerfume()` to return `null` instead of a perfume. In `UserInterface`, the `confirmProduct()` method checks for `null` before asking the customer to add anything to the order. This takes the customer back to the order menu without adding the unfinished perfume or removing products they had already selected.

That was a good lesson in how methods communicate with each other. Adding a menu option by itself was not enough; the cancellation also had to be communicated back through the methods that called it. I would still like to give customers a consistent back or cancel option at every stage, including bottle size, strength, and engraving, instead of only certain screens.

### Thinking from the customer's perspective

Another small detail I initially overlooked was when to display the order summary. Showing an empty order before a customer had even selected a product felt unnecessary. I changed the order menu to check whether the order is empty before displaying the summary. I also made product selection separate from confirmation so customers can review a product before committing to it.

I also realized that the word quantity could be confusing when a customer was selecting fragrance notes. Someone might think they were buying several bottles rather than choosing how prominent a note should be within one bottle. I used descriptions such as Subtle, Mild, Balanced, Pronounced, and Dominant and clarified that the selection applies to a single perfume bottle.

Similarly, I included explanations of fragrance strengths and a recommendation for customers who are not familiar with perfume terminology. These changes taught me that the wording of a prompt is just as important as whether the code accepts the correct input.

I realized that because I had built the application, I already knew what every menu option meant and what would happen next. A first-time customer would not have that same understanding. Moving forward, I want to be more intentional about testing my applications from the perspective of someone who has never seen them before.

### Object-oriented programming and code organization

One of the biggest challenges was figuring out how the different classes should relate to one another. At first, it was tempting to put everything related to a product in one place. However, perfumes and body-care products have different customization options, and I wanted the code to reflect those differences without repeating the same logic unnecessarily.

Using abstract classes, inheritance, interfaces, and method overriding helped me understand how to build on existing code instead of starting from scratch for every product.

In the updated project, `Perfume` has its own Java file. `BodyWash` is still a nested class inside `BodyOil`, even though a body wash is not conceptually a type of body oil. In the future, I would move it into its own file to make the product structure more consistent.

After receiving feedback about the size of my console interface, I separated perfume selection, body care selection, and input validation into helper classes. I also organized the project into packages so it would be easier to locate related classes.

This helped me understand that code organization is not just about making a project look cleaner. Giving each class a specific responsibility makes it easier to locate problems, make changes, and introduce new features without affecting unrelated parts of the application.

I would also break the graphical `Interface` class into smaller classes that are responsible for individual screens and product illustrations. Although keeping everything together works for this version of the application, it could become more difficult to maintain as additional features are introduced.

### User experience and visual design

Another challenge was moving beyond a functional console application and thinking about what a real customer would experience.

Not everyone who shops for perfume understands the difference between fragrance families, fragrance notes, and concentration levels. I wanted the application to provide enough information for customers to make decisions without feeling overwhelmed.

Creating the graphical interface pushed me to think more carefully about the application's layout, navigation, and overall appearance.

One creative part of this project was designing the product illustrations directly in Java. I originally used the same perfume bottle illustration for multiple products, but I realized that a body lotion, body oil, body wash, and scented candle should each have their own appearance. It did not make sense for a customer to select a scented candle and see an illustration of a perfume bottle.

I also wanted the Body & Home collection to display all four products together rather than represent the entire collection with a single bottle. This made the storefront more representative of what customers could actually purchase.

I had to adjust the size of the product cards and illustrations because some of the products initially extended beyond the application window. Customers had to scroll horizontally to see the entire collection, which was not the experience I wanted.

This reminded me that an interface can look visually appealing while still being inconvenient to use if the layout is not designed carefully. Visual design is not just about making an application look pretty. It is also about making information accessible and helping customers understand what they can do.

### Live perfume engraving

One feature I particularly enjoyed creating was the live perfume engraving preview. I wanted customers to see what their personalized bottle would look like before adding it to their order.

Initially, engraving was simply a text-based customization option. Although the application could store the engraving and calculate its additional cost, the customer could not actually see what their personalized bottle would look like.

The graphical interface uses a `DocumentListener` to detect changes in the engraving text field. Whenever the customer types or removes a character, the application updates the perfume's engraving information and repaints the bottle illustration.

This allows the customer to see their name appear directly on the perfume bottle while also seeing the updated price.

It helped me understand event-driven programming and how a graphical application can respond immediately to user actions instead of waiting for the customer to complete an entire menu selection.

### Runtime and efficiency

The `Order` class calculates the total price by going through every product in its ArrayList and adding up its price. This operation has a time complexity of O(n), where n represents the number of products in the order.

Adding a fragrance note also involves searching through the existing notes to determine whether the customer has already selected that note. If the note already exists, the program increases its quantity instead of adding a duplicate entry.

This search has a time complexity of O(n), where n represents the number of fragrance notes in the perfume. Adding multiple notes can become less efficient as the fragrance profile grows because the application may repeatedly search through the same list.

For a small fragrance shop, this approach works well because customers are unlikely to have hundreds of fragrance notes or products in a single order. However, if the application eventually supported a much larger fragrance catalog, I could explore using a HashMap to look up existing fragrance notes more efficiently.

This project helped me understand that choosing a data structure is not just about finding the fastest option, but also considering the size and needs of the application.

### Risks and future improvements

Because the current order is stored in memory, closing the application before checkout means the customer loses their selections.

Receipts are also stored locally as text files, which could be accidentally edited or deleted. Since receipt names use timestamps accurate to the second, two receipts generated in the same second could potentially have the same name. The current code detects this and asks the customer to retry rather than overwriting an existing receipt.

If I continued developing this application, I would explore using a database to store products, customer information, and completed orders more reliably. I would also introduce unique order IDs and allow customers to remove individual products from their shopping bag without having to cancel their entire order.

Another improvement would be allowing customers to return to previous customization steps without losing everything they had already selected. For example, a customer might want to change their bottle size after choosing their fragrance notes. They should not necessarily have to start over just to make one adjustment.

I would also like to create more automated tests for product pricing, fragrance note quantities, engraving, cancellation, and receipt generation. This would help ensure that adding new products or customization options does not unintentionally affect existing functionality.

The application currently simulates the shopping and checkout experience. It does not process real payments or manufacture fragrances.

### What I learned

My biggest takeaway is that building an application is not just about getting the code to work. It is also about accounting for how people might interact with it, especially when they do something I did not originally anticipate.

When I first started this project, I focused heavily on the happy path: a customer selects a perfume, customizes it, adds it to their order, and checks out. However, customers might change their minds, misunderstand a question, enter an unexpected value, or want to return to a previous step. These situations are just as important to consider as the intended workflow.

This project helped me become more comfortable working with inheritance, abstract classes, interfaces, polymorphism, method overriding, ArrayLists, input validation, file handling, and graphical user interfaces.

It also helped me understand that object-oriented programming is not just about creating a certain number of classes. It is about understanding what each class is responsible for, how the classes work together, and how the application can grow without becoming difficult to maintain.

One of my favorite parts of this project was finding a way to connect technical concepts to something creative and personal. From developing the signature fragrances to creating the live engraving preview, I enjoyed having the opportunity to make decisions that influenced both how the application worked and how it felt to use.

To me, that is what makes Note to Self more than just a shopping application. It gives customers an opportunity to create something that feels like their own.
