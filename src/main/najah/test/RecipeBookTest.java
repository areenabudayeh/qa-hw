package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import main.najah.code.RecipeException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RecipeBook Tests")
public class RecipeBookTest {

    RecipeBook book;
    Recipe recipe;

    @BeforeAll
    static void initAll() {
        System.out.println("BeforeAll: RecipeBook test suite starting ");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("AfterAll: RecipeBook test suite finished ");
    }

    @BeforeEach
    void setUp() throws RecipeException {
        book = new RecipeBook();
        recipe = new Recipe();
        recipe.setName("Latte");
        recipe.setPrice("5");
        recipe.setAmtCoffee("3");
        recipe.setAmtMilk("2");
        recipe.setAmtSugar("1");
        recipe.setAmtChocolate("0");
        System.out.println("BeforeEach: setup complete");
    }

    @AfterEach
    void tearDown() {
        System.out.println("AfterEach: cleanup done ");
    }

    @Test
    @DisplayName("Add a valid recipe to the book")
    void testAddRecipe() {
        assertTrue(book.addRecipe(recipe));
        assertEquals("Latte", book.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("Adding duplicate recipe should return false")
    void testAddDuplicateRecipe() {
        book.addRecipe(recipe);
        assertFalse(book.addRecipe(recipe));
    }

    @Test
    @DisplayName("Delete existing recipe should return name")
    void testDeleteRecipe() {
        book.addRecipe(recipe);
        String deleted = book.deleteRecipe(0);
        assertEquals("Latte", deleted);
    }

    @Test
    @DisplayName("Delete non-existing recipe should return null")
    void testDeleteNonExisting() {
        assertNull(book.deleteRecipe(0));
    }

    @Test
    @DisplayName("Edit existing recipe should return old name")
    void testEditRecipe() throws RecipeException {
        book.addRecipe(recipe);
        Recipe newRecipe = new Recipe();
        newRecipe.setName("Mocha");
        newRecipe.setPrice("7");
        String oldName = book.editRecipe(0, newRecipe);
        assertEquals("Latte", oldName);
    }

    @Test
    @DisplayName("Edit non-existing recipe should return null")
    void testEditNonExisting() throws RecipeException {
        Recipe newRecipe = new Recipe();
        newRecipe.setName("Mocha");
        assertNull(book.editRecipe(0, newRecipe));
    }

    @Test
    @DisplayName("Invalid chocolate amount should throw RecipeException")
    void testInvalidChocolate() {
        assertThrows(RecipeException.class, () -> recipe.setAmtChocolate("abc"));
    }

    @ParameterizedTest
    @DisplayName("Parameterized: valid prices for recipe")
    @ValueSource(strings = {"1", "5", "10", "100"})
    void testSetPriceParameterized(String price) throws RecipeException {
        recipe.setPrice(price);
        assertTrue(recipe.getPrice() >= 0);
    }

    @Test
    @DisplayName("Recipe book operation completes within time limit")
    @Timeout(1)
    void testRecipeBookTimeout() {
        for (int i = 0; i < 4; i++) {
            Recipe r = new Recipe();
            r.setName("Recipe" + i);
            book.addRecipe(r);
        }
        assertEquals(4, book.getRecipes().length);
    }

    @Test
    @Disabled("Intentionally failing: fix by changing expected name to empty string after edit")
    @DisplayName("DISABLED: Wrong recipe name check after edit")
    void testWrongEditExpectation() throws RecipeException {
        book.addRecipe(recipe);
        Recipe newRecipe = new Recipe();
        newRecipe.setName("Mocha");
        book.editRecipe(0, newRecipe);
        assertEquals("Mocha", book.getRecipes()[0].getName());
    }
}