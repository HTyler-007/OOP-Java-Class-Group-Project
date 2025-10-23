package com.design.gui;

import com.design.user.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

/**
 * The RecipePage class represents a GUI window that displays a collection
 * of cooking recipes. Each recipe can be selected to view its ingredients,
 * image, and provides options to add/remove the ingredients to/from a cart.
 * This class supports allergen filtering and user-based interaction.
 */
public class RecipePage extends JFrame {

    private final Map<String, String> recipes;
    private final Map<String, String> recipeURIs;
    private final Map<String, String> recipeInstructions;
    private final Map<String, String> recipeImages;
    private final Map<String, Integer /*Price*/> recipePrices;
    private JPanel mainPanel;
    private char rfColor = 'b';
    
    private boolean allergenM = false;
    private boolean allergenE = false;
    private boolean allergenP = false;
    private boolean allergenT = false;
    private boolean allergenW = false;
    private boolean allergenSoy = false;
    private boolean allergenShell = false;
    private boolean allergenF = false;
    private boolean allergenSesame = false;

    /**
     * Constructs the recipe page and initializes the GUI with recipe buttons.
     *
     * @param user The current user interacting with the recipe app.
     */
    public RecipePage(User user) {
        super("Cooking Recipes");

        // Set up the layout
        mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(0, 3, 10, 10));

        // Recipe Data
        recipes = new HashMap<>();
        recipes.put("Cucumber Sandwich", "Cream cheese\nMayonnaise\nBlack pepper\nDill leaves (fresh or dried)\nGreen onion (chopped)\nGarlic (Minced, grated or powdered)\nCucumber\nSandwich bread");
        recipes.put("Bahn Mhi", "1 pound white radish\n1 (8-ounce) carrot\n1 teaspoon fine sea salt\n2 teaspoons granulated sugar, plus ½ cup\n1 ¼ cups distilled white vinegar");
        recipes.put("Irish Coffee", "4 oz Hot Coffee\n2 oz Irish Whiskey\n2 oz Heavy Cream\n1 tsp Dark Brown Sugar or Demerara Syrup");
        recipes.put("Candied Jalapeno Bacon", "2 diced jalapenos, seeded and stemmed\n2 tablespoons Worcestershire sauce\n1 lb. bacon\n1 cup light brown sugar\n2 teaspoons onion powder\n2 teaspoons garlic powder\n1 teaspoon cinnamon");
        recipes.put("Chicken Bacon Ranch Calzone", "16oz premade pizza dough\n2 generous cups cooked chicken, chopped\n5 slices bacon, cooked crispy and chopped\n1 cup red onion, finely chopped\n1/2 cup ranch dressing\n6 ounces shredded mozzarella, or as needed\n1 large egg, beaten\nGarlic powder, as needed or desired");
        recipes.put("Honey BBQ chicken and Mac and Cheese", "\"Main Dish:\n1 lb (450g) chicken breast, cooked and shredded\n1 tablespoon olive oil\n8 oz (225g) elbow macaroni or pasta of choice\n2 cups shredded cheddar cheese\n1 cup shredded mozzarella cheese\n1 cup milk (low-fat preferred)\n1/2 cup BBQ sauce (your favorite brand)\n1 teaspoon garlic powder\n1 teaspoon onion powder\n1/2 teaspoon smoked paprika\nSalt and pepper to taste\nFresh parsley, chopped (optional, for garnish)\"");
        recipes.put("Chicken Poke Bowls", "\"Main Dish:\n¼ cup reduced sodium or lite soy sauce (use gluten-free soy sauce if needed)\n2 to 3 tablespoons hoisin sauce\n2 tablespoons lime juice\n1 tablespoon honey\n2 to 3 cloves garlic, finely minced\n1 teaspoon dried ginger or 1 1/2 teaspoons freshly grated ginger\n1 tablespoon olive oil\n1 ½ pounds boneless skinless chicken breasts, diced into bite-sized pieces\n4 cups cooked jasmine rice, divided (I use 2 Uncle Ben's Ready Rice packets which are ready in 90 seconds in your microwave)\n1 cup shelled edamame, cooked; divided\n1 cup cucumber, diced small (peeled or not); divided\n1 cup shredded carrots, divided\n⅓ cup fresh cilantro, finely minced; divided\n⅓ cup pickled red onions, optional; divided\nLime wedges, optional but recommended for serving\nSriracha mayo, optional for serving\nSesame seeds, optional for garnishing\nRed pepper flakes or chili oil, for heat, optional for garnishing\nSalt and pepper, optional and to taste\"" );
        recipes.put("Honey Garlic Salmon Bites", "1 ½ lb salmon, skin removed, cut into 1-inch pieces\n1 tsp paprika\n1 tsp garlic powder\n1 tsp onion powder\n¾ tsp salt\n1 tsp black pepper\n3 tbsp olive oil, divided\n2 tsp minced garlic\n1 tsp grated ginger\n3 tbsp soy sauce\n2 tbsp rice vinegar\n¼ cup honey");
        recipes.put("Shrimp Alfredo Pasta", "1 lb large shrimp, peeled and deveined\n8 oz fettuccine or your preferred pasta\n2 tablespoons unsalted butter\n2 tablespoons olive oil\n3 garlic cloves, minced\n1 cup heavy cream\n1 cup grated Parmesan cheese\n1/4 teaspoon ground black pepper\n1/4 teaspoon salt (or to taste)\n1/4 teaspoon red pepper flakes (optional, for a bit of heat)\nFresh parsley, chopped (for garnish)");
        recipes.put("Korean Spicy Pork Bowls", "1 lb pork loin, thinly sliced\n½ cup gochujang (Korean red chili paste)\n5 cloves garlic, minced\n1 tbsp grated ginger\n1 small onion, grated\n1 pear, grated\n1 Fuji apple, grated\n½ cup soy sauce\n1 tbsp sesame oil\n1 tbsp sugar\n⅓ cup green onions, chopped\n½ tsp black pepper");
        recipes.put("Mojito", "10 fresh mint leaves, plus a sprig for garnish\n1 lime, cut into wedges\n2 tablespoons sugar, or to taste\n1 cup ice cubes\n1 1/2 ounces white rum\n1/2 cup club soda");
        recipes.put("Espresso Martini", "2 ounces vodka\n2 ounces coffee liqueur\n2 ounces espresso");
        recipes.put("Bbq Chicken Grilled Cheese", "2 tablespoons olive oil\n1 small red onion, thinly sliced\n3 cloves garlic, minced\n2 1/2 cups shredded roasted chicken\n1/2 teaspoon smoked paprika\n1 teaspoon Worcestershire sauce\n1 cup BBQ sauce\n12 slices Havarti cheese\n\nGarlic Butter Bread:\n1/4 cup butter\n2 cloves garlic, minced\n2 teaspoons parsley, minced\n12 slices sourdough bread (or sturdy white bread)");
        recipes.put("Fried Rice", "Main Dish:\n4 ½ cups cooked jasmine rice day old, see Notes for amount of uncooked rice\n½ lb skinless boneless chicken thighs thinly sliced\n1 shallot finely chopped\n3 cloves garlic minced\n¾ cup carrot finely diced\n½ cup peas frozen\n3 eggs beaten\n4 teaspoon vegetable oil or any neutral tasting oil\n\nChicken marinade:\n1 teaspoon regular soy sauce\n1 teaspoon Shaoxing Cooking Wine or sub with Dry Sherry Wine\n1 teaspoon cornstarch\n1 teaspoon vegetable oil\n\nSauce:\n2 tablespoon regular soy sauce\n½ tablespoon dark soy sauce\n2 teaspoon sesame oil\n1 teaspoon chicken bouillon powder (aka chicken stock powder)\n⅛ teaspoon white pepper or sub with black pepper");
        
        //Recipe Instructions --HT
        recipeInstructions = new HashMap<>();
        recipeInstructions.put("Cucumber Sandwich", "To Prepare the Cream Cheese Mixture: \n \n In a bowl, mix all the ingredients together until well combined. \n \n To Assemble the Sandwich: \n \n Slice the cucumber as thinly as possible, aiming for less than ⅛ inch thick. If desired, remove the crusts from the sandwich bread. Spread the cream cheese mixture evenly over one slice of bread. Layer the cucumber slices on top, then season lightly with salt and pepper. Spread more of the cream cheese mixture on the second slice of bread. Press the slices together to form a sandwich. Cut into your preferred shape, or leave it whole. Enjoy!");
        recipeInstructions.put("Irish Coffee", "Heat treat the glass with hot water. \n\nThis is simply adding hot water to the cocktail glass so that it does not leach heat from the cocktail. \n\nPrepare your hot coffee. \n\nWhip some heavy cream so that it begins to thicken - to the point where it can stay as a drop on your finger. \n\nWe don't want whipped cream, but we also don't want straight cream - we want somewhere in between. \n\nEmpty the hot water from the glass. \n\nAdd the sugar or syrup to the glass and add about an ounce of hot coffee. \n\nThen, using a bar spoon, stir until the sugar has dissolved into the coffee. \n\nAdd the whiskey. \n\nContinue to add coffee until you have a gap about an 1/2.5 cm from the top, stirring as you go. \n\nAdd the cream to the top by means of a squeeze bottle, or by pouring it over the back of a spoon so that it slowly pours into the top of the cocktail. \n\nServe and enjoy!");
        recipeInstructions.put("Bahn Mhi", "To Make the Viet Pickle: \n \n" + "Peel and cut the daikon into sticks about 3 inches long and ¼-inch thick (the width of an average chopstick). Peel and cut the carrot into sticks a little skinnier than the daikon. Put both vegetables in a bowl and toss with the salt and 2 teaspoons sugar. Massage and knead for 3 minutes, or set aside for 20 minutes, until you can bend a piece of daikon so the tips touch without breaking. They will have lost about a quarter of their original volume. Rinse the vegetables with water, drain in a mesh strainer or colander, and press or shake to expel excess water. Transfer to a 4-cup|946-ml jar. In a medium bowl, stir together the remaining ½ cup|120 ml sugar with the vinegar and 1 cup water until dissolved. Pour enough of the liquid into the jar to cover the vegetables, discard any excess, and let sit for 1 hour. Use immediately, or refrigerate for up to 1 month. " +
"\n \nTo Prepare the Char Siu Chicken: \n \n" + "Pat the chicken thighs with paper towels to remove excess moisture, then trim and discard any big fat pads. If the thighs are large or super uneven in thickness, butterfly each one. Lay the thigh, smooth-side down, on your cutting board. Wielding your knife horizontally, slash the big mound of flesh to create a flap of meat, stopping just shy of cutting all the way through. Fold back the meat flap that you just created. The thigh should now be about 50% longer and relatively even in thickness. If the result seems awkwardly large, cut it crosswise into two smaller, square-ish pieces. Set aside. In a large bowl, stir together the garlic, five-spice powder, honey, hoisin, soy sauce, ketchup, and sesame oil. Remove 3 tablespoons and set aside for glazing the chicken. Add the chicken to the bowl, coating the pieces well. Cover with plastic wrap and marinate at room temperature for 30 minutes, or refrigerate up to 24 hours (return to room temperature before cooking). Lightly oil a cast-iron stove-top grill pan and set over medium-high heat. Add the chicken and cook for 6 to 10 minutes, turning several times. To test for doneness, pierce the flesh with the tip of a knife; the chicken is cooked when clear juices flow out. During the last 2 minutes, when the chicken feels firmish, baste with the reserved marinade to freshen flavor and add sheen. Transfer to a platter and let rest for 5 to 10 minutes before serving. " +
"\n \nTo Make the Sandwich: \n \n" + "If the bread is soft, rub the crust with wet hands to moisten and then crisp in a 350°F oven for about 7 minutes. Otherwise, bake it at 325°F for 3–6 minutes. Let it cool a few minutes, then use a serrated bread knife to slit the bread open horizontally, maintaining a hinge, if possible. Hollow out some of the inside to make room for the filling. Spread your chosen fat on the two cut sides of bread, covering all the way to the edges. If using avocado, lay down thin slices and mash them so they adhere to the bread. Season as you like, layer the chicken on the bottom half of the bread, and top with the vegetables and pickles. Close and cut crosswise or keep whole to eat.");
        recipeInstructions.put("Candied Jalapeno Bacon", "To Marinate: \n \n In a large casserole dish, add the jalapeños and Worcestershire sauce and mix well. Place the bacon in the dish and coat well on both sides. Cover and set aside for at least 30 minutes. \n \n To Prepare Seasoning: \n \n In a small bowl, combine the brown sugar, onion powder, garlic powder, and cinnamon. \n \n To Season the Bacon: \n \n Remove the bacon from the dish and shake off some of the jalapeños. Note: the more peppers left on, the spicier the bacon. Place the bacon on a wire rack. Sprinkle the bacon generously with the brown sugar mixture, then sprinkle with black pepper to taste. Pat the mixture into the bacon. Turn over and repeat on the opposite side. Let rest for 15 to 20 minutes. \n \n To Cook on Grill: \n \n Preheat the grill to 350°F. Clean and oil the grill, then move all the coals to one side. Close the lid and cook the bacon for at least 15 minutes, flip, and cook for another 10 to 15 minutes, or until browned. Cook longer if desired for crispier bacon. Remove from grill and place on a wire rack to cool for 30 to 45 minutes. \n \n To Bake: \n \n Preheat a conventional oven to 375°F. Bake for about 25 minutes or until your desired doneness. \n \n To Serve: \n \n The bacon will set as it cools. Serve as a salad topping, in wraps or sandwiches. When completely cooled and dry, it can be stored in an airtight container for up to 5 days in the refrigerator.");
        recipeInstructions.put("Chicken Bacon Ranch Calzone", "To Prepare the Oven and Dough: \n \nPreheat oven to 425°F. Remove pizza dough from the refrigerator and let it sit at room temperature for 15 minutes to soften, unless it’s already workable cold. Line a large baking sheet with parchment paper and set aside. \n \nTo Make the Filling: \n \nIn a large bowl, stir together the chicken, bacon, red onion, and ranch dressing. Add more dressing if desired. \n \nTo Assemble the Calzones: \n \nCut the pizza dough into 8 equal sections. Roll each section into a ball and press or roll into a 6-inch circle. Sprinkle mozzarella over one half of each circle, leaving a border around the edge. Add a portion of the chicken mixture, then top with another layer of cheese. Fold the dough over and pinch the edges to seal. Transfer the calzones to the prepared baking sheet. \n \nTo Bake: \n \nBrush each calzone with beaten egg and sprinkle lightly with garlic powder. Bake for 15–20 minutes, or until golden and crispy. Watch closely to prevent over-browning. Serve warm.");
        recipeInstructions.put("Honey BBQ chicken and Mac and Cheese", "To Cook the Pasta: \n \nCook the pasta according to package instructions. Drain and set aside. \n \nTo Prepare the BBQ Chicken: \n \nHeat olive oil in a large skillet over medium heat. Add the shredded chicken and cook for 2–3 minutes to warm through. Stir in the BBQ sauce, garlic powder, onion powder, smoked paprika, salt, and pepper. Mix well to coat the chicken evenly. \n \nTo Make the Cheese Sauce and Combine: \n \nIn a separate saucepan, heat the milk over medium heat. Stir in the cheddar and mozzarella cheese, continuing to stir until melted and smooth. Add the cooked pasta to the cheese sauce and stir to combine. Fold in the BBQ chicken mixture and mix until everything is well combined. Taste and adjust seasoning with salt and pepper if needed. \n \nTo Serve: \n \nServe hot, garnished with fresh parsley if desired.");
        recipeInstructions.put("Chicken Poke Bowls", "To Make the Sauce: \n \nTo a medium bowl, add the soy sauce, hoisin sauce, lime juice, honey, garlic, and ginger, then whisk to combine; set aside. \n \nTo Cook the Chicken: \n \nIn a large skillet over medium-high heat, add olive oil and chicken, cooking for about 5 minutes or until cooked through, stirring and flipping frequently. Reduce heat to medium or medium-low, add the sauce (it will bubble), and cook for 2 to 3 minutes, tossing the chicken to coat evenly. Remove from heat and let rest briefly while preparing the bowls. \n \nTo Assemble the Bowls: \n \nDivide the cooked rice among 4 bowls and top with the chicken. Add remaining ingredients evenly: edamame, cucumber, carrots, cilantro, and optional toppings such as pickled red onions, lime wedges, sriracha mayo (1/4 cup mayo + 1 tsp sriracha), sesame seeds, or red pepper flakes. Season with additional salt and pepper if desired. \n \nTo Serve: \n \nServe immediately while the chicken and rice are warm and the other ingredients are cool and crisp.");
        recipeInstructions.put("Honey Garlic Salmon Bites", "To Prepare the Salmon: \n \nDry the salmon pieces with a paper towel. Mix paprika, garlic powder, onion powder, salt, and pepper, then add 1 tbsp olive oil and coat the salmon evenly. \n \nTo Cook the Salmon: \n \nHeat 1 tbsp oil in a skillet, arrange salmon in a single layer, and cook for 4-5 minutes, flipping to brown all sides. Remove and repeat until all salmon is cooked. \n \nTo Make the Sauce: \n \nIn the same skillet, add the remaining oil and sauté garlic and ginger for about a minute. Stir in soy sauce, rice vinegar, and honey, letting it simmer for 3-5 minutes until slightly thickened. \n \nTo Finish: \n \nReturn the cooked salmon to the skillet and toss gently to coat in the sauce. Taste and adjust seasoning if needed. \n \nTo Serve: \n \nSprinkle sesame seeds and chopped chives on top before serving.");
        recipeInstructions.put("Shrimp Alfredo Pasta", "To Cook the Pasta: \n \nBring a large pot of salted water to a boil. Add the fettuccine and cook according to the package instructions until al dente. Drain and set aside, reserving 1/2 cup of pasta water for the sauce. \n \nTo Cook the Shrimp: \n \nWhile the pasta is cooking, heat the olive oil and butter in a large skillet over medium-high heat. Once the butter has melted, add the shrimp to the pan. \n \nTo Sauté the Shrimp: \n \nCook the shrimp for 2-3 minutes on each side, or until they turn pink and opaque. Season with salt, pepper, and red pepper flakes (if using). Remove the shrimp from the skillet and set aside. \n \nTo Prepare the Alfredo Sauce: \n \nIn the same skillet, add the minced garlic and sauté for 30 seconds until fragrant. Be careful not to burn the garlic. \n \nTo Make the Sauce: \n \nPour in the heavy cream and bring to a simmer. Let it cook for 2-3 minutes, stirring occasionally, until the cream begins to thicken. \n \nTo Add the Cheese: \n \nStir in the grated Parmesan cheese and continue stirring until the sauce becomes smooth and creamy. Add a bit of the reserved pasta water if the sauce becomes too thick. \n \nTo Season the Sauce: \n \nTaste the sauce and adjust the seasoning with additional salt and pepper if needed. \n \nTo Combine and Serve: \n \nAdd the cooked pasta to the Alfredo sauce, tossing to coat the pasta evenly. Add the shrimp back into the skillet and toss everything together gently. \n \nTo Garnish: \n \nSprinkle with chopped fresh parsley for color and added flavor.");
        recipeInstructions.put("Korean Spicy Pork Bowls", "To Marinate the Pork: \n \nPlace the thinly sliced pork in a large zip-top bag or bowl. In a separate bowl, mix gochujang, garlic, ginger, onion, pear, apple, soy sauce, sesame oil, sugar, green onions, and black pepper. Pour the marinade over the pork, ensuring it’s fully coated. Cover and refrigerate for at least 6-8 hours, preferably overnight. \n \nTo Cook the Pork: \n \nHeat a large skillet over medium-high heat. Add the pork along with the marinade and cook for 10-12 minutes, stirring occasionally until fully cooked and caramelized. \n \nTo Assemble the Bowls: \n \nAdd cooked white rice to a serving bowl. Layer with rice noodles. Top with the spicy pork. Drizzle with sriracha mayo and teriyaki sauce. Garnish with sesame seeds and sliced green onions. Serve hot and enjoy!");
        recipeInstructions.put("Mojito", "To Muddle the Mint: \n \nIn a sturdy glass, add mint leaves and lime wedges. Use a muddler or the back of a spoon to gently crush them together, releasing the mint oils and lime juice. \n \nTo Add Sugar: \n \nSprinkle the sugar over the muddled mint and lime, then stir well to dissolve the sugar. \n \nTo Add Rum and Ice: \n \nFill the glass with ice cubes, then pour the white rum over the top. \n \nTo Finish with Soda: \n \nTop off the mixture with club soda, giving it a gentle stir to combine all the ingredients. \n \nTo Garnish and Serve: \n \nAdd a sprig of mint for garnish and a lime wedge on the rim. Serve immediately with a straw, and enjoy!");
        recipeInstructions.put("Espresso Martini", "To Make Espresso: \n \nMake some espresso. You can also use freshly brewed coffee for a slightly less strong coffee flavor. \n \nTo Add Ice: \n \nAdd ice cubes to a shaker. Then add in the vodka, coffee liqueur, and espresso. \n \nTo Shake: \n \nShake vigorously for 10 to 20 seconds. The longer you shake, the more frothy the top of the martini will be. \n \nTo Strain: \n \nStrain into a martini glass quickly to ensure the foam comes out and into your drink.");
        recipeInstructions.put("Bbq Chicken Grilled Cheese", "To Preheat the Oven: \n \nPreheat your oven to 375°F (190°C). \n \nTo Cook the BBQ Chicken: \n \nHeat the olive oil in a large skillet over medium heat. Add the sliced onions and cook until softened, about 2 minutes. Stir in the minced garlic and cook for another 30 seconds until fragrant. \n \nTo Add Chicken and Sauce: \n \nAdd the shredded chicken, smoked paprika, Worcestershire sauce, and BBQ sauce to the skillet. Stir to combine and cook for 2-3 minutes until everything is heated through. \n \nTo Make the Garlic Butter: \n \nIn a small bowl, combine the butter, minced garlic, and parsley. Microwave until the butter is melted and everything is well mixed. \n \nTo Assemble the Sandwiches: \n \nLay the 12 slices of bread on your work surface. Spread the garlic butter mixture evenly over one side of each slice of bread. On the unbuttered side of 6 slices, layer 1 slice of Havarti cheese, followed by the BBQ chicken mixture, and another slice of Havarti. Top with the remaining 6 slices of bread, ensuring the buttered side is on the outside. \n \nTo Grill the Sandwiches: \n \nHeat a large non-stick skillet over medium heat. Place the assembled sandwiches in the skillet, cooking for 3-5 minutes until the bread is golden brown. Flip the sandwiches and reduce the heat to medium-low. Continue cooking for another 3-5 minutes until the other side is golden and the cheese has melted. \n \nTo Serve and Enjoy: \n \nRemove the sandwiches from the skillet, let cool slightly, then slice and serve warm.");
        recipeInstructions.put("Fried Rice", "To Marinate the Chicken: \n \nMarinate your sliced chicken with Chicken Marinate ingredients as listed above for 5 minutes. Set aside. \n \nTo Prepare the Sauce: \n \nIn a small bowl, pre-mix Sauce ingredients as listed above. Set aside. \n \nTo Cook the Chicken: \n \nIn a hot wok set on medium high heat, add 1 teaspoon of oil. Once oil is hot, fry chicken until fully cooked. Remove and set aside. \n \nTo Cook the Vegetables: \n \nAdd 1 teaspoon of oil and fry garlic and shallots for 10 seconds or until softened. Quickly add peas and carrots and fry for another 10 seconds or until softened. Push everything to the side of the wok. \n \nTo Scramble the Eggs: \n \nAdd 1 teaspoon of oil into the empty space of wok. Pour in eggs and scramble before mixing with ingredients in wok. \n \nTo Add the Rice: \n \nAdd remaining oil along with rice and toss with ingredients. Toss back in chicken. \n \nTo Add the Sauce: \n \nPour sauce around your rice along the edges of the wok (the heat + sauce creates more flavour vs. pouring on top of rice). Mix until all rice granules are coloured brown. Remove off heat. \n \nTo Serve and Enjoy: \n \nServe and enjoy!");

        // Recipe images
        recipeImages = new HashMap<>();
        recipeImages.put("Bahn Mhi", "\\images\\BahnMhi.jpg");
        recipeImages.put("Candied Jalapeno Bacon", "\\images\\BaconCandy.jpg");
        recipeImages.put("Irish Coffee", "\\images\\IrishCoffee.jpg");
        recipeImages.put("Cucumber Sandwich", "\\images\\CucumberSandwich.jpg");
        recipeImages.put("Chicken Bacon Ranch Calzone", "\\images\\ChickenBaconRanchCalzone.jpg");
        recipeImages.put("Honey BBQ chicken and Mac and Cheese", "\\images\\HBBQCMC.jpg");
        recipeImages.put("Chicken Poke Bowls", "\\images\\CPB.jpg");
        recipeImages.put("Honey Garlic Salmon Bites", "\\images\\HoneyGarlicSalmonBites.png");
        recipeImages.put("Shrimp Alfredo Pasta", "\\images\\ShrimpAlfredoSauce.jpg");
        recipeImages.put("Korean Spicy Pork Bowls", "\\images\\KoreanSpicyPorkBowl.jpg");
        recipeImages.put("Mojito", "\\images\\Mojito.jpg");
        recipeImages.put("Espresso Martini", "\\images\\Espresso.jpg");
        recipeImages.put("Bbq Chicken Grilled Cheese", "\\images\\BbqGrilledChickenCheese.jpg");
        recipeImages.put("Fried Rice", "\\images\\FriedRice.jpg");
        
        //THIS IS FOR SYSTEMS WHICH WONT RUN THE ABOVE.
//        recipeImages.put("Bahn Mhi", System.getProperty("user.dir") + "\\images\\BahnMhi.jpg");
//        recipeImages.put("Candied Jalepeno Bacon", System.getProperty("user.dir") + "\\recipefinder\\images\\BaconCandy.jpg");
//        recipeImages.put("Irish Coffee", System.getProperty("user.dir") + "\\recipefinder\\images\\IrishCoffee.jpg");
//        recipeImages.put("Cucumber Sandwich", System.getProperty("user.dir") + "\\recipefinder\\images\\CucumberSandwich.jpg");
//        recipeImages.put("Chicken Bacon Ranch Calzone", System.getProperty("user.dir") + "\\recipefinder\\images\\ChickenBaconRanchCalzone.jpg");
//        recipeImages.put("Honey BBQ chicken and Mac and Cheese", System.getProperty("user.dir") + "\\recipefinder\\images\\HBBQCMC.jpg");
//        recipeImages.put("Chicken Poke Bowls", System.getProperty("user.dir") + "\\recipefinder\\images\\CPB.jpg" );
//        recipeImages.put("Honey Garlic Salmon Bites", System.getProperty("user.dir") + "\\recipefinder\\images\\HoneyGarlicSalmonBites.png");
//        recipeImages.put("Shrimp Alfredo Pasta", System.getProperty("user.dir") + "\\recipefinder\\images\\ShrimpAlfredoSauce.jpg");
//        recipeImages.put("Korean Spicy Pork Bowls", System.getProperty("user.dir") + "\\recipefinder\\images\\KoreanSpicyPorkBowl.jpg");
//        recipeImages.put("Mojito", System.getProperty("user.dir") + "\\recipefinder\\images\\Mojito.jpg");
//        recipeImages.put("Espresso Martini", System.getProperty("user.dir") + "\\recipefinder\\images\\Espresso.jpg");
//        recipeImages.put("Bbq Chicken Grilled Cheese", System.getProperty("user.dir") + "\\recipefinder\\images\\BbqGrilledChickenCheese.jpg");
//        recipeImages.put("Fried Rice", System.getProperty("user.dir") + "\\recipefinder\\images\\FriedRice.jpg");
        
        // Recipe prices
        recipePrices = new HashMap<>();
        recipePrices.put("Candied Jalapeno Bacon", 5);
        recipePrices.put("Bahn Mhi", 10);
        recipePrices.put("Irish Coffee", 15);
        recipePrices.put("Cucumber Sandwich", 20);
        recipePrices.put("Chicken Bacon Ranch Calzone", 30);
        recipePrices.put("Honey BBQ chicken and Mac and Cheese", 40);
        recipePrices.put("Honey Garlic Salmon Bites", 40);
        recipePrices.put("Shrimp Alfredo Pasta", 40);
        recipePrices.put("Korean Spicy Pork Bowls", 50);
        recipePrices.put("Chicken Poke Bowls", 50);
        recipePrices.put("Mojito", 20);
        recipePrices.put("Espresso Martini", 30);
        recipePrices.put("Bbq Chicken Grilled Cheese", 50);
        recipePrices.put("Fried Rice", 50);

        recipeURIs = new HashMap<>();
        recipeURIs.put("Bahn Mhi", "https://www.youtube.com/watch?v=k4HA1ejw_hA");
        recipeURIs.put("Candied Jalapeno Bacon", "https://www.youtube.com/watch?v=E8b7PwchlIg");
        recipeURIs.put("Irish Coffee", "https://www.youtube.com/watch?v=9xwtCHELxMA");
        recipeURIs.put("Cucumber Sandwich", "https://www.youtube.com/watch?v=MIMvwZM_0mY");
        recipeURIs.put("Chicken Bacon Ranch Calzone", "https://www.youtube.com/watch?v=9Ry101wow_E");
        recipeURIs.put("Honey BBQ chicken and Mac and Cheese", "https://www.youtube.com/shorts/R__5zfG96RQ");
        recipeURIs.put("Honey Garlic Salmon Bites", "https://www.youtube.com/watch?v=OyyxG4ikLSU");
        recipeURIs.put("Shrimp Alfredo Pasta", "https://www.youtube.com/watch?v=5vy9HeL8mOc");
        recipeURIs.put("Korean Spicy Pork Bowls", "https://www.youtube.com/shorts/6X_93NfyyHA");
        recipeURIs.put("Chicken Poke Bowls", "https://www.youtube.com/shorts/49NW9so1bxs");
        recipeURIs.put("Mojito", "https://www.youtube.com/watch?v=sIvYdLHwv8A");
        recipeURIs.put("Espresso Martini", "https://www.youtube.com/watch?v=U4WJ7Ljy4K0");
        recipeURIs.put("Bbq Chicken Grilled Cheese", "https://www.youtube.com/shorts/FHBpcjQcwzM");
        recipeURIs.put("Fried Rice", "https://www.youtube.com/shorts/CJauy8hpANQ");
        
        
        // Set light blue background color
        Color lightBlue = new Color(173, 216, 230); // Light blue
        

        // Panel styling
        mainPanel.setBackground(lightBlue);
        mainPanel.setLayout(new GridLayout(0, 3, 10, 10)); // 4 columns, spacing
                
        //User Button for color palette and allergies.
        JButton userButton = new JButton(user.getUser());
        userButton.setBackground(Color.WHITE);
        userButton.setForeground(new Color(30, 30, 30));
        userButton.setFocusPainted(false);
        userButton.setFont(new Font("Arial", Font.BOLD, 14));
        userButton.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        userButton.addActionListener(new UserButtonListener(user));
        mainPanel.add(userButton);

        // Cart button styling
        JButton cartButton = new JButton("Current Cart");
        cartButton.setBackground(Color.WHITE);
        cartButton.setForeground(new Color(30, 30, 30));
        cartButton.setFocusPainted(false);
        cartButton.setFont(new Font("Arial", Font.BOLD, 14));
        cartButton.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        cartButton.addActionListener(new CartButtonListener(user));
        JButton logoutButton = new JButton("Logout User");
        logoutButton.setBackground(Color.WHITE);
        logoutButton.setForeground(new Color(30, 30, 30));
        logoutButton.setFocusPainted(false);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        mainPanel.add(cartButton);
        mainPanel.add(logoutButton);
        //panel.add(new JLabel("")); // Fills the 4th slot for proper alignment //Do not need this anymore.

        // Add recipe components
        for (String recipeName : recipes.keySet()) {
            JLabel label = new JLabel(recipeName, SwingConstants.CENTER);
            label.setFont(new Font("SansSerif", Font.BOLD, 14));
            mainPanel.add(label);

            JButton button = new JButton("Ingredients");
            styleButton(button);
            button.addActionListener(new IngredientButtonListener(user, recipeName));
            mainPanel.add(button);

            JButton ibutton = new JButton("Instructions");
            styleButton(ibutton);
            ibutton.addActionListener(new InstructionButtonListener(user, recipeName));
            mainPanel.add(ibutton);

            
        }

        // Scroll pane and frame settings
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Smooth scroll
        add(scrollPane);

        setSize(1000, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Styles a JButton with consistent formatting and appearance.
     *
     * @param button The button to be styled.
     */
    private void styleButton(JButton button) {
        button.setBackground(new Color(240, 248, 255)); // AliceBlue
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.PLAIN, 13));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 149, 237), 1),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
    }

    /**
     * An inner class for handling clicks on recipe buttons.
     * When a recipe is selected, it displays its ingredients and image,
     * and shows buttons for adding or removing ingredients from the user's cart.
     */
    // Inner class for handling button clicks
    private class IngredientButtonListener implements ActionListener {
        private String recipeName;
        private User user;

        /**
         * Constructs a listener for a specific recipe.
         *
         * @param user The user interacting with the recipe.
         * @param recipeName The name of the selected recipe.
         */
        public IngredientButtonListener(User user, String recipeName) {
            this.recipeName = recipeName;
            this.user = user;
        }

        /**
         * Triggered when the recipe button is clicked.
         * Displays the ingredients, shows the recipe image, and presents
         * options to add or remove the ingredients from the user's cart.
         *
         * @param e The ActionEvent triggered by the button click.
         */
        @Override
        public void actionPerformed(ActionEvent e) {

            String ingredients = recipes.get(recipeName);
            String imagePath = System.getProperty("user.dir")  + recipeImages.get(recipeName);

            // debug
            System.out.println("Image path for " + recipeName + ": " + imagePath);

            // Create an ImageIcon from the image path
            ImageIcon imageIcon = new ImageIcon(imagePath);

            // Check if the image was loaded correctly
            if (imageIcon.getIconWidth() == -1) {
                JOptionPane.showMessageDialog(RecipePage.this,
                        "Image not found: " + imagePath,
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Button for adding to cart
            JButton addButton = new JButton("Add Ingredients to Cart");
            JButton removeButton = new JButton("Remove Ingredients from Cart");
            addButton.addActionListener(new AddButtonListener(user, recipeName));
            removeButton.addActionListener(new RemoveButtonListener(user, recipeName));

            // Resize the image (e.g., to 200x200 pixels)
            Image image = imageIcon.getImage(); // Get the original image
            Image resizedImage = image.getScaledInstance(200, 200, Image.SCALE_SMOOTH); // Resize the image
            ImageIcon resizedIcon = new ImageIcon(resizedImage); // Create a new ImageIcon with the resized image

            // Create a label for the resized image
            JLabel imageLabel = new JLabel(resizedIcon);

            // Create a text area to display ingredients (to support multiline text)
            JTextArea textArea = new JTextArea(ingredients);
            textArea.setEditable(false);
            textArea.setWrapStyleWord(true);
            textArea.setLineWrap(true);

            // Add both the image and the ingredients to a panel
            JPanel panel = new JPanel();
            JPanel bPanel = new JPanel();
            panel.setLayout(new BorderLayout());
            panel.add(imageLabel, BorderLayout.NORTH);
            panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
            bPanel.add(addButton);
            bPanel.add(removeButton);
            panel.add(bPanel, BorderLayout.SOUTH);
            
            
            //colors
            Color lightBlue = new Color(173, 216, 230); // Light blue
            Color red = new Color(255, 200, 200); // Light blue
            Color green = new Color(200, 255, 200); // Light blue
            /*if(rfColor == 'b'){
                panel.setBackground(lightBlue);
                bPanel.setBackground(lightBlue);
                textArea.setBackground(lightBlue);
            }else if(rfColor == 'r'){
                panel.setBackground(red);
                bPanel.setBackground(red);
                textArea.setBackground(red); 
            }else if(rfColor == 'g'){
                panel.setBackground(green);
                bPanel.setBackground(green);
                textArea.setBackground(green);
            }*/
            
            // Show the dialog with both the image and ingredients
            JOptionPane.showMessageDialog(RecipePage.this, panel, "Recipe: " + recipeName, JOptionPane.INFORMATION_MESSAGE);
        }

        /**
         * Handles adding a selected recipe to the user's shopping cart.
         */
        private class AddButtonListener implements ActionListener {

            User user;
            String recipeName;

            AddButtonListener(User user, String recipeName) { this.user = user; this.recipeName = recipeName; }

            /**
             * Adds the recipe to the user's cart when the button is clicked.
             *
             * @param e The ActionEvent triggered by the button click.
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                // Debug statement to see if this works
                System.out.println("Adding " + recipeName + " to " + user.getUser());
                user.cart.add(recipeName);
            }
        }

        /**
         * Handles removing a selected recipe from the user's shopping cart.
         */
        private class RemoveButtonListener implements ActionListener {

            User user;
            String recipeName;

            /**
             * Constructs the RemoveButtonListener.
             *
             * @param user       The user performing the action.
             * @param recipeName The name of the recipe to remove from the cart.
             */
            RemoveButtonListener(User user, String recipeName) {
                this.user = user;
                this.recipeName = recipeName;
            }

            /**
             * Removes the recipe from the user's cart when the button is clicked.
             *
             * @param e The ActionEvent triggered by the button click.
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                // Debug statement to confirm removal
                System.out.println("Removing " + recipeName + " from " + user.getUser());
                user.cart.remove(recipeName);
            }
        }
    }

    /**
     * Handles displaying recipe instructions and associated image
     * when a recipe's instruction button is clicked.
     */
    private class InstructionButtonListener implements ActionListener {
        private String recipeName;
        private User user;

        /**
         * Constructs the InstructionButtonListener.
         *
         * @param user       The user requesting the recipe instructions.
         * @param recipeName The name of the recipe to show instructions for.
         */
        public InstructionButtonListener(User user, String recipeName) {
            this.recipeName = recipeName;
            this.user = user;
        }

        /**
         * Displays recipe instructions and image in a dialog box.
         * Handles missing image errors gracefully.
         *
         * @param e The ActionEvent triggered by the button click.
         */
        @Override
        public void actionPerformed(ActionEvent e) {

            String instructions = recipeInstructions.get(recipeName);
            String imagePath = System.getProperty("user.dir") +recipeImages.get(recipeName);

            // debug
            System.out.println("Image path for " + recipeName + ": " + imagePath);

            // Create an ImageIcon from the image path
            ImageIcon imageIcon = new ImageIcon(imagePath);

            // Check if the image was loaded correctly
            if (imageIcon.getIconWidth() == -1) {
                JOptionPane.showMessageDialog(RecipePage.this,
                        "Image not found: " + imagePath,
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Button for adding to cart
            JButton addButton = new JButton("Add Recipe to Cart");
            JButton removeButton = new JButton("Remove Recipe from Cart");
            addButton.addActionListener(new AddButtonListener(user, recipeName));
            removeButton.addActionListener(new RemoveButtonListener(user, recipeName));

            // Resize the image (e.g., to 200x200 pixels)
            Image image = imageIcon.getImage(); // Get the original image
            Image resizedImage = image.getScaledInstance(200, 200, Image.SCALE_SMOOTH); // Resize the image
            ImageIcon resizedIcon = new ImageIcon(resizedImage); // Create a new ImageIcon with the resized image

            // Create a label for the resized image
            JLabel imageLabel = new JLabel(resizedIcon);

            // Create a text area to display ingredients (to support multiline text)
            JTextArea textArea = new JTextArea(instructions);
            textArea.setEditable(false);
            textArea.setWrapStyleWord(true);
            textArea.setLineWrap(true);

            // Add both the image and the ingredients to a panel
            JPanel panel = new JPanel();
            JPanel bPanel = new JPanel();
            panel.setLayout(new BorderLayout());
            panel.add(imageLabel, BorderLayout.NORTH);
            panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
            bPanel.add(addButton);
            bPanel.add(removeButton);
            JButton watchVideoButton = new JButton("Watch Video");
            watchVideoButton.addActionListener(e2 -> {
                try {
                    Desktop.getDesktop().browse(new URI(recipeURIs.get(recipeName)));
                } catch (Exception ex) {
                    System.out.println(ex.getMessage());
                }
            });
            bPanel.add(watchVideoButton);  // Add to the same button panel
            panel.add(bPanel, BorderLayout.SOUTH);
            
                        //colors
            Color lightBlue = new Color(173, 216, 230); // Light blue
            Color red = new Color(255, 200, 200); // Light blue
            Color green = new Color(200, 255, 200); // Light blue
            /*if(rfColor == 'b'){
                panel.setBackground(lightBlue);
                bPanel.setBackground(lightBlue);
                textArea.setBackground(lightBlue);
            }else if(rfColor == 'r'){
                panel.setBackground(red);
                bPanel.setBackground(red);
                textArea.setBackground(red); 
            }else if(rfColor == 'g'){
                panel.setBackground(green);
                bPanel.setBackground(green);
                textArea.setBackground(green);
            }*/
            
            // Show the dialog with both the image and ingredients
            JOptionPane.showMessageDialog(RecipePage.this, panel, "Recipe: " + recipeName, JOptionPane.INFORMATION_MESSAGE);
        }

        // java doc is the same for this one
        private class AddButtonListener implements ActionListener {

            User user;
            String recipeName;

            AddButtonListener(User user, String recipeName) { this.user = user; this.recipeName = recipeName; }

            @Override
            public void actionPerformed(ActionEvent e) {
                // Debug statement to see if this works
                System.out.println("Adding " + recipeName + " to " + user.getUser());
                user.cart.add(recipeName);
            }
        }
        // java doc is the same for this one too
        private class RemoveButtonListener implements ActionListener {

            User user;
            String recipeName;

            RemoveButtonListener(User user, String recipeName) {
                this.user = user;
                this.recipeName = recipeName;
            }

            @Override
            public void actionPerformed(ActionEvent e) {
                // Debug statement to confirm removal
                System.out.println("Removing " + recipeName + " from " + user.getUser());
                user.cart.remove(recipeName);
            }
        }

    }

    /**
     * Handles displaying the user's shopping cart with items and total price.
     */
    // Class the retrieves all the items that the user wanted to shop for
    private class CartButtonListener implements ActionListener {

        User user;

        /**
         * Constructs the CartButtonListener.
         *
         * @param user The user whose cart is to be displayed.
         */
        CartButtonListener(User user) { this.user = user; }

        /**
         * Builds a string of cart items and calculates total cost, then displays it in a dialog.
         *
         * @param e The ActionEvent triggered by the button click.
         */
        @Override
        public void actionPerformed(ActionEvent e) {

            // Label that will contain all the items
            JLabel label = new JLabel();
            JLabel label2 = new JLabel();

            StringBuilder items = new StringBuilder();

            // Build the string of all the items that are added to the user cart
            for (String item : user.cart) {
                items.append(item + " | ");
            }

            // Build the price according to all the items that are in the cart
            int total = 0;
            for (String item : user.cart) {
                total += recipePrices.get(item).intValue();
            }
            user.setTotal(total);

            // Create a label showing the price
            label.setText(items.toString());
            label2.setText("Total: $" + total + "");

            // Now add the items to the panel
            JPanel panel = new JPanel();
            panel.setLayout(new BorderLayout());
            panel.add(label, BorderLayout.NORTH);
            panel.add(label2, BorderLayout.SOUTH);

            // Displaying this panel
            JOptionPane.showMessageDialog(RecipePage.this, panel, "Your Cart", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Opens a panel with user settings options such as changing color palette or selecting allergies.
     */
    private class UserButtonListener implements ActionListener {
        private User user;

        /**
         * Constructs the UserButtonListener.
         *
         * @param user The user accessing their settings.
         */
        public UserButtonListener(User user) {
            this.user = user;
        }

        /**
         * Displays user options such as color customization and allergy selection.
         *
         * @param e The ActionEvent triggered by the button click.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            
            //Making the panel
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(2,1,5,5));
            
            //Buttons for changing color palette and adding in allergies.
            JButton colorButton = new JButton("Change Color Palette");
            JButton allergyButton = new JButton("Select Allergies Here");
            colorButton.addActionListener(new ColorButtonListener(user));
            allergyButton.addActionListener(new AllergyButtonListener(user));
            JButton clearCartButton = new JButton("Clear Cart");
            clearCartButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                    user.cart.clear();  // or use the loop if needed
                    JOptionPane.showMessageDialog(null, "Cart cleared!");
                }
            });
            //Adding those buttons to the panel
            panel.add(colorButton);
            panel.add(allergyButton);
            panel.add(clearCartButton);
            
            //Displaying the Pane
            JOptionPane.showMessageDialog(null, panel, "User Options", JOptionPane.PLAIN_MESSAGE);
    
        }

        /**
         * Inner class for managing the color palette selection by the user.
         */
        private class ColorButtonListener implements ActionListener {

            User user;

            ColorButtonListener(User user){
                this.user = user; 
            }

            @Override
            public void actionPerformed(ActionEvent e) {
//              // Debug statement to see if this works
                System.out.println("A World of Colors.");
                
                
                //Buttons for the Colors
                
                //red
                JButton redColor = new JButton("Red");
                redColor.addActionListener(new redButtonListener(user));
                
                //blue
                JButton blueColor = new JButton("Blue; Default Setting");
                blueColor.addActionListener(new blueButtonListener(user));
                
                //green
                JButton greenColor = new JButton("Green");
                greenColor.addActionListener(new greenButtonListener(user));
                
                //Making the Color Panel within the User Panel.
                JPanel cPanel = new JPanel();
                cPanel.setLayout(new GridLayout(0,1));
                //Putting in the Buttons for Colors.
                cPanel.add(redColor);
                cPanel.add(blueColor);
                cPanel.add(greenColor);
                //Displaying it
                JOptionPane.showMessageDialog(null, cPanel, "User Options", JOptionPane.PLAIN_MESSAGE);
                
            }

            /**
             * Listener for setting the background color to light red.
             */
            private class redButtonListener implements ActionListener {

                User user;

                redButtonListener(User user){
                    this.user = user; 
                }

                @Override
                public void actionPerformed(ActionEvent e) {
    //              // Debug statement to see if this workss
                    System.out.println("Red");
                    
                    // Set red background color
                    Color red = new Color(255, 200, 200); // Light Red
                    rfColor = 'r';
                    mainPanel.setBackground(red);
                    mainPanel.revalidate();
                    mainPanel.repaint();
                    
                }
            }

            /**
             * Listener for setting the background color to light blue (default).
             */
            private class blueButtonListener implements ActionListener {

                User user;

                blueButtonListener(User user){
                    this.user = user; 
                }

                @Override
                public void actionPerformed(ActionEvent e) {
    //              // Debug statement to see if this works
                    System.out.println("Light Blue");
                    
                    // Set light blue background color
                    Color lightBlue = new Color(173, 216, 230); 
                    rfColor = 'b';
                    mainPanel.setBackground(lightBlue);
                    mainPanel.revalidate();
                    mainPanel.repaint();
                }
            }

            /**
             * Listener for setting the background color to light green.
             */
            private class greenButtonListener implements ActionListener {

                User user;

                greenButtonListener(User user){
                    this.user = user; 

                }

                @Override
                public void actionPerformed(ActionEvent e) {
    //              // Debug statement to see if this works
                    System.out.println("Green");
                    
                    // Set green background color
                    Color green = new Color(200, 255, 200);
                    rfColor = 'g';
                    mainPanel.setBackground(green);
                    mainPanel.revalidate();
                    mainPanel.repaint();
                    
                    
                }
            }
        }

        /**
         * Listener class that displays a list of common allergens in a checkbox format,
         * allowing the user to select or deselect their known allergens.
         */
        private class AllergyButtonListener implements ActionListener { //I had done this function to use individual checkboxes, but I used chatgpt to combine it into one. I was tired. It was midnight.
            User user;

            /**
             * Constructs an AllergyButtonListener with the specified user.
             *
             * @param user The user whose allergy settings will be modified.
             */
            AllergyButtonListener(User user) {
                this.user = user;
            }

            /**
             * Invoked when the allergy button is clicked.
             * Displays a dialog with checkboxes for the top 9 allergens, preselected based on current settings.
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("The Top 9 Allergens");

                JPanel panel = new JPanel();
                panel.setLayout(new GridLayout(9, 1, 5, 5));

                String[] allergens = {
                    "Milk", "Eggs", "Peanuts", "Tree nuts", "Wheat(Gluten)",
                    "Soybeans", "Shellfish", "Fish", "Sesame"
                };

                for (String allergen : allergens) {
                    boolean selected = switch (allergen) {
                        case "Milk" -> allergenM;
                        case "Eggs" -> allergenE;
                        case "Peanuts" -> allergenP;
                        case "Tree nuts" -> allergenT;
                        case "Wheat(Gluten)" -> allergenW;
                        case "Soybeans" -> allergenSoy;
                        case "Shellfish" -> allergenShell;
                        case "Fish" -> allergenF;
                        case "Sesame" -> allergenSesame;
                        default -> false;
                    };

                    JCheckBox checkbox = new JCheckBox(allergen, selected);
                    checkbox.addItemListener(new AllergenItemListener(user));
                    panel.add(checkbox);
                }

                JOptionPane.showMessageDialog(null, panel, "The Top 9 Allergens", JOptionPane.PLAIN_MESSAGE);
            }
        }

        /**
         * Listener for changes in allergen checkbox selections.
         * Updates the corresponding allergen flag when the checkbox is selected or deselected.
         */
        // Shared ItemListener for all checkboxes
        private class AllergenItemListener implements ItemListener {
            private User user;

            /**
             * Constructs an AllergenItemListener for the specified user.
             *
             * @param user The user whose allergy settings are being modified.
             */
            public AllergenItemListener(User user) {
                this.user = user;
            }

            /**
             * Called when a checkbox is selected or deselected.
             * Updates the internal boolean flags accordingly and optionally logs or persists the change.
             *
             * @param e The item event containing the change.
             */
            @Override
            public void itemStateChanged(ItemEvent e) {
                JCheckBox source = (JCheckBox) e.getItemSelectable();
                String allergen = source.getText();

                if (e.getStateChange() == ItemEvent.SELECTED) {
                    switch(source.getText()){
                        case "Milk":
                            allergenM = true;
                            break;
                        case "Eggs":
                            allergenE = true;
                            break;
                        case "Peanuts":
                            allergenP = true;
                            break;
                        case "Tree nuts":
                            allergenT = true;
                            break;
                        case "Wheat(Gluten)":
                            allergenW= true;
                            break;
                        case "Soybeans":
                            allergenSoy = true;
                            break;
                        case "Shellfish":
                            allergenShell = true;
                            break;
                        case "Fish":
                            allergenF= true;
                            break;
                        case "Sesame":
                            allergenSesame = true;
                            break;
                    }
                    
                
                }
            }
        }
    }




}
