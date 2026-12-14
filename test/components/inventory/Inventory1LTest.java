package components.inventory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

import org.junit.Test;

import components.map.Map;

/**
 * Tests for the kernel and Standard methods of Inventory1L.
 *
 * @author Tejas Naik
 */
public class Inventory1LTest {

    /*
     * Test support methods ------------------------------------------------
     */

    /**
     * Creates an inventory from alternating item names and quantities.
     *
     * @param args
     *            alternating String item names and Integer quantities
     * @return the newly created inventory
     */
    private static Inventory create(Object... args) {
        assert args.length % 2 == 0 : "Violation of: even number of arguments";

        Inventory result = new Inventory1L();

        for (int i = 0; i < args.length; i += 2) {
            String name = (String) args[i];
            int amount = (Integer) args[i + 1];
            result.add(name, amount);
        }

        return result;
    }

    /*
     * Constructor tests ---------------------------------------------------
     */

    /**
     * Tests the no-argument constructor.
     */
    @Test
    public void testConstructor() {
        Inventory inv = new Inventory1L();
        Inventory expected = create();

        assertEquals(expected, inv);
    }

    /*
     * add tests -----------------------------------------------------------
     */

    /**
     * Tests adding one item to an empty inventory.
     */
    @Test
    public void testAddToEmptyInventoryWithOneUnit() {
        Inventory inv = create();
        Inventory expected = create("apples", 1);

        inv.add("apples", 1);

        assertEquals(expected, inv);
    }

    /**
     * Tests adding multiple units to an empty inventory.
     */
    @Test
    public void testAddToEmptyInventoryWithMultipleUnits() {
        Inventory inv = create();
        Inventory expected = create("apples", 8);

        inv.add("apples", 8);

        assertEquals(expected, inv);
    }

    /**
     * Tests adding to an existing item in an inventory with one item.
     */
    @Test
    public void testAddToOneItemInventoryExistingItem() {
        Inventory inv = create("apples", 5);
        Inventory expected = create("apples", 8);

        inv.add("apples", 3);

        assertEquals(expected, inv);
    }

    /**
     * Tests adding a differently capitalized item to an inventory
     * containing one item.
     */
    @Test
    public void testAddToOneItemInventoryNewItem() {
        Inventory inv = create("Apple", 5);
        Inventory expected = create("Apple", 5, "apple", 3);

        inv.add("apple", 3);

        assertEquals(expected, inv);
    }

    /**
     * Tests adding to an existing item in an inventory with many items.
     */
    @Test
    public void testAddToManyItemsInventoryExistingItem() {
        Inventory inv = create("apples", 5, "oranges", 4, "bananas", 2);
        Inventory expected = create("apples", 8, "oranges", 4, "bananas", 2);

        inv.add("apples", 3);

        assertEquals(expected, inv);
    }

    /**
     * Tests adding a new item to an inventory with many items.
     */
    @Test
    public void testAddToManyItemsInventoryNewItem() {
        Inventory inv = create("apples", 5, "oranges", 4, "bananas", 2);
        Inventory expected = create("apples", 5, "oranges", 4,
                "bananas", 2, "grapes", 6);

        inv.add("grapes", 6);

        assertEquals(expected, inv);
    }

    /*
     * remove tests --------------------------------------------------------
     */

    /**
     * Tests removing part of an item's quantity.
     */
    @Test
    public void testRemovePartialQuantity() {
        Inventory inv = create("apples", 8);
        Inventory expected = create("apples", 5);

        inv.remove("apples", 3);

        assertEquals(expected, inv);
    }

    /**
     * Tests removing an item's entire quantity.
     */
    @Test
    public void testRemoveEntireQuantity() {
        Inventory inv = create("apples", 8, "oranges", 4);
        Inventory expected = create("oranges", 4);

        inv.remove("apples", 8);

        assertEquals(expected, inv);
    }

    /*
     * removeAny tests -----------------------------------------------------
     */

    /**
     * Tests removeAny when exactly one item type exists.
     */
    @Test
    public void testRemoveAnyOneItem() {
        Inventory inv = create("apples", 8);
        Inventory expected = create();

        Map.Pair<String, Integer> removed = inv.removeAny();

        assertEquals("apples", removed.key());
        assertEquals(8, removed.value().intValue());
        assertEquals(expected, inv);
    }

    /**
     * Tests removeAny when multiple item types exist.
     */
    @Test
    public void testRemoveAnyMultipleItems() {
        Inventory inv = create("apples", 8, "oranges", 4);
        Inventory expected;

        Map.Pair<String, Integer> removed = inv.removeAny();

        if (removed.key().equals("apples")) {
            assertEquals(8, removed.value().intValue());
            expected = create("oranges", 4);
        } else {
            assertEquals("oranges", removed.key());
            assertEquals(4, removed.value().intValue());
            expected = create("apples", 8);
        }

        assertEquals(expected, inv);
    }

    /*
     * quantityOf tests ----------------------------------------------------
     */

    /**
     * Tests quantityOf for an existing item.
     */
    @Test
    public void testQuantityOfPresentItem() {
        Inventory inv = create("apples", 8, "oranges", 4);
        Inventory expected = create("apples", 8, "oranges", 4);

        assertEquals(8, inv.quantityOf("apples"));
        assertEquals(4, inv.quantityOf("oranges"));
        assertEquals(expected, inv);
    }

    /**
     * Tests quantityOf for an item that is absent.
     */
    @Test
    public void testQuantityOfAbsentItem() {
        Inventory inv = create("apples", 8);
        Inventory expected = create("apples", 8);

        assertEquals(0, inv.quantityOf("oranges"));
        assertEquals(expected, inv);
    }

    /**
     * Tests quantityOf with different capitalization.
     */
    @Test
    public void testQuantityOfCaseSensitive() {
        Inventory inv = create("apples", 8);
        Inventory expected = create("apples", 8);

        assertEquals(8, inv.quantityOf("apples"));
        assertEquals(0, inv.quantityOf("Apples"));
        assertEquals(expected, inv);
    }

    /*
     * size tests ----------------------------------------------------------
     */

    /**
     * Tests size on an empty inventory.
     */
    @Test
    public void testSizeEmpty() {
        Inventory inv = create();
        Inventory expected = create();

        assertEquals(0, inv.size());
        assertEquals(expected, inv);
    }

    /**
     * Tests size with multiple distinct item types and adding to an
     * existing item.
     */
    @Test
    public void testSizeDistinctItems() {
        Inventory inv = create("apples", 8, "oranges", 4, "bananas", 2);
        Inventory expected = create("apples", 8, "oranges", 4, "bananas", 2);

        assertEquals(3, inv.size());
        assertEquals(expected, inv);

        inv.add("apples", 5);

        expected = create("apples", 13, "oranges", 4, "bananas", 2);

        assertEquals(3, inv.size());
        assertEquals(expected, inv);
    }

    /*
     * newInstance tests ---------------------------------------------------
     */

    /**
     * Tests that newInstance creates a distinct empty inventory.
     */
    @Test
    public void testNewInstance() {
        Inventory inv = create("apples", 8, "oranges", 4);
        Inventory expectedCopy = create();
        Inventory expectedOriginal = create("apples", 8, "oranges", 4);

        Inventory copy = inv.newInstance();

        assertNotSame(inv, copy);
        assertEquals(inv.getClass(), copy.getClass());
        assertEquals(expectedCopy, copy);
        assertEquals(expectedOriginal, inv);
    }

    /*
     * clear tests ---------------------------------------------------------
     */

    /**
     * Tests clearing a nonempty inventory.
     */
    @Test
    public void testClearNonEmpty() {
        Inventory inv = create("apples", 8, "oranges", 4);
        Inventory expected = create();

        inv.clear();

        assertEquals(expected, inv);
    }

    /**
     * Tests clearing an already empty inventory.
     */
    @Test
    public void testClearEmpty() {
        Inventory inv = create();
        Inventory expected = create();

        inv.clear();

        assertEquals(expected, inv);
    }

    /*
     * transferFrom tests --------------------------------------------------
     */

    /**
     * Tests transferring the contents of one inventory into another.
     */
    @Test
    public void testTransferFrom() {
        Inventory destination = create("apples", 2);
        Inventory source = create("oranges", 8, "bananas", 2);
        Inventory expectedDestination = create("oranges", 8, "bananas", 2);
        Inventory expectedSource = create();

        destination.transferFrom(source);

        assertEquals(expectedDestination, destination);
        assertEquals(expectedSource, source);
    }

    /**
     * Tests transferFrom with an empty source.
     */
    @Test
    public void testTransferFromEmptySource() {
        Inventory destination = create("apples", 8);
        Inventory source = create();
        Inventory expectedDestination = create();
        Inventory expectedSource = create();

        destination.transferFrom(source);

        assertEquals(expectedDestination, destination);
        assertEquals(expectedSource, source);
    }

    /**
     * Tests transferFrom with an empty destination.
     */
    @Test
    public void testTransferFromEmptyDestination() {
        Inventory destination = create();
        Inventory source = create("apples", 8, "oranges", 4);
        Inventory expectedDestination = create("apples", 8, "oranges", 4);
        Inventory expectedSource = create();

        destination.transferFrom(source);

        assertEquals(expectedDestination, destination);
        assertEquals(expectedSource, source);
    }

    /**
     * Tests that transferred inventories are independent afterward.
     */
    @Test
    public void testTransferFromIndependentAfterTransfer() {
        Inventory destination = create("apples", 8);
        Inventory source = create("oranges", 4);
        Inventory expectedDestination = create("oranges", 4);
        Inventory expectedSource = create("bananas", 3);

        destination.transferFrom(source);

        source.add("bananas", 3);

        assertEquals(expectedDestination, destination);
        assertEquals(expectedSource, source);
    }

}
