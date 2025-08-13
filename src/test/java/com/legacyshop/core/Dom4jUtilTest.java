package com.legacyshop.core;

import org.junit.Test;
import static org.junit.Assert.*;

public class Dom4jUtilTest {
    @Test
    public void firstTag() throws Exception {
        assertEquals("root", new Dom4jUtil().firstTagName("<root/>"));
    }
}
