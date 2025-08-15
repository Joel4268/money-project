import org.junit.*;
import static org.junit.Assert.*;

public class MoneyTest {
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
    public void testSimpleAdd() {
        IMoney expected = new Money(26, "CHF");
        IMoney result = m12CHF.add(m14CHF);
        assertEquals(expected, result);
    }

    @Test
    public void testEquals() {
        assertTrue(!m12CHF.equals(null));
        assertEquals(m12CHF, m12CHF);
        assertEquals(m12CHF, new Money(12, "CHF"));
        assertTrue(!m12CHF.equals(m14CHF));
    }

    @Test
    public void testMixedSimpleAdd() {
        IMoney expected = new MoneyBag(new Money(12, "CHF"), new Money(7, "USD"));
        IMoney result = m12CHF.add(m7USD);
        assertEquals(expected, result);
    }
}