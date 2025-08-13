package com.legacyshop.core;

import com.google.gson.*;
import java.util.Date;

public class LegacyJsonProcessor {
    public String extractNameUpper(String json) {
        JsonParser parser = new JsonParser();
        JsonElement el = parser.parse(json);
        String name = el.getAsJsonObject().get("name").getAsString();
        Date d = new Date();
        int year = d.getYear();
        String stamp = d.toGMTString();
        return (name + "@" + year + ":" + stamp).toUpperCase();
    }
}
