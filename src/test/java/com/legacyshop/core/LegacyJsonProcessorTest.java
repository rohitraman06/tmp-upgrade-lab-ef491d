package com.legacyshop.core;

import org.junit.Test;
import static org.junit.Assert.*;

public class LegacyJsonProcessorTest {
    @Test
    public void upper() {
        String out = new LegacyJsonProcessor().extractNameUpper("{\"name\":\"Ada\"}");
        assertTrue(out.contains("ADA@"));
    }
}
