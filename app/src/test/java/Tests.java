

import model.Club;
import model.Contract;
import model.Item;
import model.Member;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Tests {

  
  
  @Test
  public void testAtLeastThreeMembers() {
    Club club = new Club();
    int numMembers = club.getMemberAmount();
    assertTrue(numMembers >= 3);
  }
}
    
/*

    @Test
    public void testMemberM1() {
        // Check that member M1 has 500 credits and two items for lending
        Member m1 = Member.getMemberById("M1");
        assertNotNull(m1);
        assertEquals(500, m1.getCredits());
        assertEquals(2, m1.getItemsForLending().size());
        Item i1 = m1.getItemsForLending().get(0);
        Item i2 = m1.getItemsForLending().get(1);
        assertEquals("I1", i1.getId());
        assertEquals(50, i1.getCost());
        assertEquals("I2", i2.getId());
        assertEquals(10, i2.getCost());
    }

    @Test
    public void testMemberM2() {
        // Check that member M2 has 100 credits and no items for lending
        Member m2 = Member.getMemberById("M2");
        assertNotNull(m2);
        assertEquals(100, m2.getCredits());
        assertTrue(m2.getItemsForLending().isEmpty());
    }

    @Test
    public void testMemberM3() {
        // Check that member M3 has an active lending contract for I2
        Member m3 = Member.getMemberById("M3");
        assertNotNull(m3);
        assertEquals(100, m3.getCredits());
        assertEquals(1, m3.getActiveContracts().size());
        Contract contract = m3.getActiveContracts().get(0);
        assertEquals("I2", contract.getItemId());
        assertEquals(5, contract.getStartDate());
        assertEquals(7, contract.getEndDate());
    }
}
*/
