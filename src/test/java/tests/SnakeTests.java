package tests;

import animals.AnimalType;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Snake;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Snake} class. Tests with {@code @Order(1)} use the
 * shared domestic snake created in {@link #createAnimals()}; tests with
 * {@code @Order(2)} replace it with a new snake for their own scenario.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SnakeTests {

    /** Snake shared by the tests in this class */
    private static Snake actualSnake;

    /**
     * Create the default domestic snake once before all tests run
     */
    @BeforeAll
    public static void createAnimals()
    {
        actualSnake = new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.UNKNOWN, Breed.UNKNOWN);
    }

    /**
     * Verify the snake's animal type is domestic
     */
    @Test
    @Order(1)
    @DisplayName("Animal Test Type Tests Domestic")
    public void animalTypeTests()
    {
        assertEquals(AnimalType.DOMESTIC, actualSnake.getAnimalType(), "Animal Type Expected[" + AnimalType.DOMESTIC
                + "] Actual[" + actualSnake.getAnimalType() + "]");
    }

    /**
     * Verify a domestic snake says hiss
     */
    @Test
    @Order(1)
    @DisplayName("Snake Speak Hiss Tests")
    public void snakeGoesHissTest()
    {
        assertEquals("The snake goes hiss! hiss!", actualSnake.speak(), "I was expecting hiss");
    }

    /**
     * Verify the hypoallergenic message for a snake with scales
     */
    @Test
    @Order(1)
    @DisplayName("Snake Scales is it Hyperallergetic")
    public void snakeHyperAllergeticTests()
    {
        assertEquals("The snake is hyperallergetic!", actualSnake.snakeHypoallergenic(),
                "The snake is hyperallergetic!");
    }

    /**
     * Verify a snake has no legs
     */
    @Test
    @Order(1)
    @DisplayName("Snake has no legs Test")
    public void legTests()
    {
        assertFalse(actualSnake.hasLegs(), "Snakes should not have legs");
    }

    /**
     * Verify the gender of a female snake
     */
    @Test
    @Order(2)
    @DisplayName("Snake Gender Test Female")
    public void genderTestFeMale()
    {
        actualSnake = new Snake(AnimalType.WILD, Skin.UNKNOWN, Gender.FEMALE, Breed.UNKNOWN);
        assertEquals(Gender.FEMALE, actualSnake.getGender(), "Expecting Female Gender!");
    }

    /**
     * Verify the breed of a ball python snake
     */
    @Test
    @Order(2)
    @DisplayName("Snake Breed Test BALL_PYTHON")
    public void genderSnakeBreed()
    {
        actualSnake = new Snake(AnimalType.WILD, Skin.UNKNOWN, Gender.FEMALE, Breed.BALL_PYTHON);
        assertEquals(Breed.BALL_PYTHON, actualSnake.getBreed(), "Expecting Ball Python breed!");
    }

    /**
     * Verify a wild snake says rattle
     */
    @Test
    @Order(2)
    @DisplayName("Snake Speak Rattle Tests")
    public void snakeGoesRattleTest()
    {
        actualSnake = new Snake(AnimalType.WILD, Skin.UNKNOWN, Gender.UNKNOWN, Breed.UNKNOWN);
        assertEquals("The snake goes rattle! rattle!", actualSnake.speak(), "I was expecting rattle");
    }

    /**
     * Verify a snake with an unknown animal type says Psss
     */
    @Test
    @Order(2)
    @DisplayName("Snake Speak Psss Tests")
    public void snakeGoesPsssTest()
    {
        actualSnake = new Snake(AnimalType.UNKNOWN, Skin.UNKNOWN, Gender.UNKNOWN, Breed.UNKNOWN);
        assertEquals("The snake goes Psss! Psss!", actualSnake.speak(), "I was expecting Psss");
    }

    /**
     * Verify toString includes the snake's breed
     */
    @Test
    @Order(2)
    @DisplayName("Snake toString Test")
    public void toStringTest()
    {
        actualSnake = new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.MALE, Breed.CORN,
                new BigDecimal("45.00"), 7);
        assertTrue(actualSnake.toString().contains("The snake breed is CORN!"),
                "toString should include the snake's breed");
    }
}