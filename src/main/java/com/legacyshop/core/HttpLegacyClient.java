package com.legacyshop.core;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.util.EntityUtils;

public class HttpLegacyClient {
    public String fetchExampleDotCom() throws Exception {
        DefaultHttpClient client = new DefaultHttpClient();
        CloseableHttpResponse resp = null;
        try {
            HttpGet get = new HttpGet("http://example.com");
            resp = (CloseableHttpResponse) client.execute(get);
            return resp.getStatusLine().getStatusCode() + ":" + EntityUtils.toString(resp.getEntity());
        } finally {
            if (resp != null) resp.close();
            client.getConnectionManager().shutdown();
        }
    }
}
