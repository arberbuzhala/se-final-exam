package tests;

import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Cat;
import animals.petstore.pet.types.Dog;
import animals.petstore.pet.types.Snake;
import animals.petstore.store.DuplicatePetStoreRecordException;
import animals.petstore.store.PetNotFoundSaleException;
import animals.petstore.store.PetStore;
import number.Numbers;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.DynamicContainer.dynamicContainer;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

/**
 * Unit tests for the {@link PetStore} class: inventory, selling dogs, cats and
 * snakes, and the duplicate record and pet not found exceptions.
 */
public class PetStoreTest
{
    /** Pet store used by the tests, reloaded before each test */
    private static PetStore petStore;

    /**
     * Create a new pet store and load the default inventory before each test
     */
    @BeforeEach
    public void loadThePetStoreInventory()
    {
        petStore = new PetStore();
        petStore.init();
    }

    /**
     * Verify the default inventory contains the expected number of pets
     */
    @Test
    @DisplayName("Inventory Count Test")
    public void validateInventory()
    {
        assertEquals(6, petStore.getPetsForSale().size(),"Inventory counts are off!");
    }

    /**
     * Verify the inventory can be printed without errors
     */
    @Test
    @DisplayName("Print Inventory Test")
    public void printInventoryTest()
    {
        petStore.printInventory();
    }

    /**
     * Verify selling the poodle removes one item from the inventory
     * @throws DuplicatePetStoreRecordException if duplicate pet record is found
     * @throws PetNotFoundSaleException if pet is not found
     */
    @Test
    @DisplayName("Sale of Poodle Remove Item Test")
    public void poodleSoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;
        Dog poodle = new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE, Breed.POODLE,
                new BigDecimal("650.00"), 1);

        // Validation
        petStore.soldPetItem(poodle);
        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
    }

    /**
     * Verify selling a poodle that was added twice throws a
     * {@link DuplicatePetStoreRecordException} with the expected message
     */
    @Test
    @DisplayName("Poodle Duplicate Record Exception Test")
    public void poodleDupRecordExceptionTest() {
        petStore.addPetInventoryItem(new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE, Breed.POODLE,
                new BigDecimal("650.00"), 1));
        Dog poodle = new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE, Breed.POODLE,
                new BigDecimal("650.00"), 1);

        // Validation
        String expectedMessage = "Duplicate Dog record store id [1]";
        Exception exception = assertThrows(DuplicatePetStoreRecordException.class, () ->{
            petStore.soldPetItem(poodle);});
        assertEquals(expectedMessage, exception.getMessage(), "DuplicateRecordExceptionTest was NOT encountered!");

    }

    /**
     * Verify selling the sphynx removes one item from the inventory
     * and returns the matching cat
     * @throws DuplicatePetStoreRecordException if duplicate pet record is found
     * @throws PetNotFoundSaleException if pet is not found
     */
    @Test
    @DisplayName("Sale of Sphynx Remove Item Test")
    public void sphynxSoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;

        Cat sphynx = new Cat(AnimalType.DOMESTIC, Skin.UNKNOWN, Gender.FEMALE, Breed.SPHYNX,
                new BigDecimal("100.00"),2);
        Cat removedItem = (Cat) petStore.soldPetItem(sphynx);

        // Validation
        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
        assertEquals(sphynx.getPetStoreId(), removedItem.getPetStoreId(), "The cat items are identical");
    }

    /**
     * Limitations to test factory as it does not instantiate before all
     * @return list of {@link DynamicNode} that contains the test results
     * @throws DuplicatePetStoreRecordException if duplicate pet record is found
     * @throws PetNotFoundSaleException if pet is not found
     */
    @TestFactory
    @DisplayName("Sale of Sphynx Remove Item Test2")
    public Stream<DynamicNode> sphynxSoldTest2() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;

        Cat sphynx = new Cat(AnimalType.DOMESTIC, Skin.UNKNOWN, Gender.FEMALE, Breed.SPHYNX,
                new BigDecimal("100.00"),2);
        Cat removedItem = (Cat) petStore.soldPetItem(sphynx);

        // Validation
        List<DynamicNode> nodes = new ArrayList<>();
        List<DynamicTest> dynamicTests = Arrays.asList(
                dynamicTest("Inventory Check Size Test ", () -> assertEquals(inventorySize,
                        petStore.getPetsForSale().size())),
                dynamicTest("The cat objects match ", () -> assertEquals(sphynx.toString(),
                        removedItem.toString()))
        );
        nodes.add(dynamicContainer("Cat Item 2 Test", dynamicTests));//dynamicNode("", dynamicContainers);

        return nodes.stream();
    }

    /**
     * Verify selling a cat that was added twice throws a
     * {@link DuplicatePetStoreRecordException} with the expected message
     */
    @Test
    @DisplayName("Sale of Cat Duplicate Record Exception Test")
    public void catDupRecordExceptionTest() {
        petStore.addPetInventoryItem(new Cat(AnimalType.DOMESTIC, Skin.UNKNOWN, Gender.FEMALE, Breed.SPHYNX,
                new BigDecimal("100.00"), 2));
        Cat sphynx = new Cat(AnimalType.DOMESTIC, Skin.UNKNOWN, Gender.FEMALE, Breed.SPHYNX,
                new BigDecimal("100.00"), 2);

        // Validation
        String expectedMessage = "Duplicate Cat record store id [2]";
        Exception exception = assertThrows(DuplicatePetStoreRecordException.class, () -> {
            petStore.soldPetItem(sphynx);});
        assertEquals(expectedMessage, exception.getMessage(), "DuplicateRecordExceptionTest was NOT encountered!");
    }

    /**
     * Verify selling a snake removes one item from the inventory and returns
     * the matching snake. A second snake with a different id is added so the
     * id filter is tested against a snake that matches and one that does not.
     * @throws DuplicatePetStoreRecordException if duplicate pet record is found
     * @throws PetNotFoundSaleException if pet is not found
     */
    @Test
    @DisplayName("Sale of Snake Remove Item Test")
    public void snakeSoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        // A second, distinct snake in the inventory ensures the id-match filter is
        // exercised for both a Snake that matches and one that does not.
        petStore.addPetInventoryItem(new Snake(AnimalType.WILD, Skin.SCALES, Gender.MALE, Breed.BALL_PYTHON,
                new BigDecimal("80.00"), 5));
        int inventorySize = petStore.getPetsForSale().size() - 1;
        Snake corn = new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.FEMALE, Breed.CORN,
                new BigDecimal("150.00"), 4);
        Snake removedItem = (Snake) petStore.soldPetItem(corn);

        // Validation
        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
        assertEquals(corn.getPetStoreId(), removedItem.getPetStoreId(), "The snake items are identical");
    }

    /**
     * Verify selling a snake that was added twice throws a
     * {@link DuplicatePetStoreRecordException} with the expected message
     */
    @Test
    @DisplayName("Sale of Snake Duplicate Record Exception Test")
    public void snakeDupRecordExceptionTest() {
        petStore.addPetInventoryItem(new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.FEMALE, Breed.CORN,
                new BigDecimal("150.00"), 4));
        Snake corn = new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.FEMALE, Breed.CORN,
                new BigDecimal("150.00"), 4);

        // Validation
        String expectedMessage = "Duplicate Snake record store id [4]";
        Exception exception = assertThrows(DuplicatePetStoreRecordException.class, () -> {
            petStore.soldPetItem(corn);});
        assertEquals(expectedMessage, exception.getMessage(), "DuplicateRecordExceptionTest was NOT encountered!");
    }

    /**
     * Verify selling a pet with no pet store id (0) throws a
     * {@link PetNotFoundSaleException} with the expected message
     */
    @Test
    @DisplayName("Sale of Pet Not In Store Exception Test")
    public void petNotFoundSaleExceptionTest() {
        Dog strayDog = new Dog(AnimalType.WILD, Skin.FUR, Gender.MALE, Breed.GREY_HOUND);

        // Validation
        String expectedMessage = "The Pet is not part of the pet store!!";
        Exception exception = assertThrows(PetNotFoundSaleException.class, () -> {
            petStore.soldPetItem(strayDog);});
        assertEquals(expectedMessage, exception.getMessage(), "PetNotFoundSaleException was NOT encountered!");
    }

    /**
     * Verify selling a pet type the store does not carry (a bird) throws a
     * {@link PetNotFoundSaleException} with the expected message
     */
    @Test
    @DisplayName("Sale of Unsupported Pet Type Exception Test")
    public void unsupportedPetTypeSaleExceptionTest() {
        Pet exoticPet = new Pet(PetType.BIRD, new BigDecimal("20.00"), Gender.UNKNOWN, 99);

        // Validation
        String expectedMessage = "The Pet type is not sold in this pet store!!";
        Exception exception = assertThrows(PetNotFoundSaleException.class, () -> {
            petStore.soldPetItem(exoticPet);});
        assertEquals(expectedMessage, exception.getMessage(), "PetNotFoundSaleException was NOT encountered!");
    }

    /**
     * Verify that initAddDuplicateItem loads the default inventory
     * and then adds the extra pet to it
     */
    @Test
    @DisplayName("Init Add Duplicate Item Test")
    public void initAddDuplicateItemTest() {
        PetStore freshStore = new PetStore();
        Dog extraDog = new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE, Breed.GOLDEN_DOODLE,
                new BigDecimal("500.00"), 9);

        freshStore.initAddDuplicateItem(extraDog);

        // Validation: default init() inventory (6) plus the explicitly added duplicate dog
        assertEquals(7, freshStore.getPetsForSale().size(),
                "Expected inventory does not match actual after initAddDuplicateItem");
    }

    /**
     * Example of parameterized test
     * @param number to be tested
     */
    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, -10, 128, Integer.MIN_VALUE}) // six numbers
    void isNumberEven(int number)
    {
        assertTrue(Numbers.isEven(number));
    }

}