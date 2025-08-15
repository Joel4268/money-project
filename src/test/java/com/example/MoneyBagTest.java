import org.junit.*;
import static org.junit.Assert.*;

public class MoneyBagTest {
    private Money m12CHF;
    private Money m14CHF;
    private Money m7USD;
    private Money m21USD;

    @Before
    public void setUp() {
        m12CHF = new Money(12, "CHF");
        m14CHF = new Money(14, "CHF");
        m7USD = new Money(7, "USD");
        m21USD = new Money(21, "USD");
    }

    @Test
    public void testBagEquals() {
        MoneyBag bag1 = new MoneyBag(m12CHF, m7USD);
        MoneyBag bag2 = new MoneyBag(m12CHF, m7USD);
        assertEquals(bag1, bag2);
    }

    @Test
    public void testBagSimpleAdd() {
        MoneyBag bag = new MoneyBag(m12CHF, m7USD);
        IMoney expected = new MoneyBag(new Money(26, "CHF"), m7USD);
        IMoney result = bag.add(m14CHF);
        assertEquals(expected, result);
    }

    @Test
    public void testSimplify() {
        MoneyBag bag = new MoneyBag(m12CHF, new Money(-12, "CHF"));
        IMoney result = bag.simplify();
        assertTrue(result instanceof Money);
        assertEquals(0, ((Money)result).getAmount());
        assertEquals("CHF", ((Money)result).getCurrency());
    }
}