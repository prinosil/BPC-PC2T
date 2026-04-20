package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import code.Ctverec;

class CtverecTest {

	@Test
    void testSetAndGetHrana() {
        Ctverec ctverec = new Ctverec(0);
        ctverec.setHrana(5.0f);
        assertEquals(5.0f, ctverec.getHrana(), 0.001);
    }
	
	 @Test
    void testKonstruktor() {
        Ctverec ctverec = new Ctverec(6.0f);
        assertEquals(6.0f, ctverec.getHrana(), 0.001);
    }
	

}
