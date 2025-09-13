import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class SalaryWorkerTest {

    SalaryWorker sw1;

    @BeforeEach
    void setUp() {
        sw1 = new SalaryWorker("Lebron", "James", "232323", "Mr.", 1984, 52000);
    }

    @Test
    void calculateWeeklyPay() {
        assertEquals(1000.00, sw1.calculateWeeklyPay(40));
    }

    @Test
    void calculateWeeklyPayWithOvertime() {
        assertEquals(1000.00, sw1.calculateWeeklyPay(60));
    }

    @Test
    void toCSV() {
        String expectedCSV ="Lebron,James,232323,Mr.,1984, 0.0, 52000.0";
        assertEquals(expectedCSV, sw1.toCSV());
    }
}
