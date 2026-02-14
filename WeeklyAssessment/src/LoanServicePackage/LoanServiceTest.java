package LoanServicePackage;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;



class LoanServiceTest {

	 LoanService service = new LoanService();

	    @Test
	    void testValidEligibility() {
	        assertTrue(service.isEligible(30, 30000));
	    } 
	     
	    @Test
	    void testInvalidAge() {
	        assertFalse(service.isEligible(18, 30000));
	    }

	    @Test
	    void testInvalidSalary() {
	        assertFalse(service.isEligible(30, 20000));
	    }
	    @Test
	    void testValidEMI() 
	    {
	        double emi = service.calculateEMI(120000, 2);
	        assertEquals(5000, emi);
	    }

	    @Test
	    void testInvalidLoanAmount() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            service.calculateEMI(0, 2);
	        });
	    }

	    @Test
	    void testInvalidTenure() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            service.calculateEMI(100000, 0);
	        });
	    }
	    @Test
	    void testPremiumCategory() {
	        assertEquals("Premium", service.getLoanCategory(800));
	    }

	    @Test
	    void testStandardCategory() {
	        assertEquals("Standard", service.getLoanCategory(650));
	    }

	    @Test
	    void testHighRiskCategory() {
	        assertEquals("High Risk", service.getLoanCategory(500));
	    } 

	    @Test
	    void testGroupedAssertions() {
	        assertAll(
	            () -> assertTrue(service.isEligible(25, 40000)),
	            () -> assertEquals("Standard", service.getLoanCategory(700)),
	            () -> assertNotNull(service.calculateEMI(60000, 1))
	        );
	    }
	    

}
