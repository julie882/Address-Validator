package beldex;

import beldex.address;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AddressTest {

    @Test
    public void testValidAddress() {
        String addr = "bxcNz3AzvUmeL5S5D9GDey66zo2f1LvVXdYouGCoR5m5E7e5EN4AUNUUX6YFnhyKhbPK3FVFcuUTp3VZC33FdEyJ38RwFY93k";
        address address = new address();
        assertTrue(address.validateAddress(addr));
        assertEquals("main", address.getNetworkType(addr));
    }
    
    @Test
    public void testInvalidAddress() {
        String addr = "bxcNz3AzvUmeL5S5D9GDey66zo2f1LvVXdYouGCoR5m5E7e5EN4AUNUUX6YFnhyKhbPK3ZC33FdEyJ38RwFY93k";
        address address = new address();
        assertFalse(address.validateAddress(addr));
    }

    @Test
    public void testNetworktype() {
        String addr = "bxcNz3AzvUmeL5S5D9GDey66zo2f1LvVXdYouGCoR5m5E7e5EN4AUNUUX6YFnhyKhbPK3FVFcuUTp3VZC33FdEyJ38RwFY93k";
        address address = new address();
        assertTrue(address.validateAddress(addr));
    }

    public void testDevtype() {
        String addr = "bxcNz3AzvUmeL5S5D9GDey66zo2f1LvVXdYouGCoR5m5E7e5EN4AUNUUX6YFnhyKhbPK3FVFcuUTp3VZC33FdEyJ38RwFY93k";
        address address = new address();
        assertTrue(address.validateAddress(addr));
    }
} 
