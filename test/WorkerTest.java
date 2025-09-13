import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class WorkerTest {

    Worker w1;

    @BeforeEach
    void setUp() {
        w1 = new Worker("Lesley", "Andoh", "574893", "Mr.", 2004, 20.0);
    }

    @Test
    void calculateWeeklyRegularHours() {
        assertEquals(800.00, w1.calculateWeeklyPay(40));
    }

    @Test
    void calculateWeeklyPayOvertimeHours() {
        assertEquals(1100.00, w1.calculateWeeklyPay(50));
    }

    @Test
    void calculateWeeklyPayEdgeCase() {
        assertEquals(0.00, w1.calculateWeeklyPay(0));
    }

    @Test
    void toCSV() {
        String expectedCSV = "Lesley,Andoh,574893,Mr.,2004, 20.0";
        assertEquals(expectedCSV, w1.toCSV());
    }

}
