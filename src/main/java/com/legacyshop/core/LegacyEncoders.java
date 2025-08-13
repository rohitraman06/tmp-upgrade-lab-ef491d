package com.legacyshop.core;

import java.net.URLEncoder;

public class LegacyEncoders {
    public String encodeLatin1(String s) {
        return URLEncoder.encode(s);
    }
}
