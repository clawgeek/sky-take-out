package com.sky.utils;

import com.alibaba.fastjson.JSONObject;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * HttpClient 工具类，支持 GET 与 POST(JSON) 请求
 */
public class HttpClientUtil {

    public static String doGet(String url, Map<String, String> param) {
        CloseableHttpClient httpclient = HttpClients.createDefault();
        try {
            URIBuilder builder = new URIBuilder(url);
            if (param != null) {
                for (String key : param.keySet()) {
                    builder.addParameter(key, param.get(key));
                }
            }
            URI uri = builder.build();
            HttpGet httpGet = new HttpGet(uri);
            httpGet.setConfig(requestConfig());
            CloseableHttpResponse response = httpclient.execute(httpGet);
            return result(response);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            release(httpclient);
        }
    }

    public static String doPost(String url, Map<String, String> param) {
        CloseableHttpClient httpclient = HttpClients.createDefault();
        try {
            List<NameValuePair> paramList = new ArrayList<>();
            if (param != null) {
                for (String key : param.keySet()) {
                    paramList.add(new BasicNameValuePair(key, param.get(key)));
                }
            }
            HttpPost httpPost = new HttpPost(url);
            httpPost.setConfig(requestConfig());
            httpPost.setEntity(new org.apache.http.client.entity.UrlEncodedFormEntity(paramList, "UTF-8"));
            CloseableHttpResponse response = httpclient.execute(httpPost);
            return result(response);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            release(httpclient);
        }
    }

    public static String doPost(String url, String json) {
        CloseableHttpClient httpclient = HttpClients.createDefault();
        try {
            HttpPost httpPost = new HttpPost(url);
            httpPost.setConfig(requestConfig());
            httpPost.setEntity(new StringEntity(json, ContentType.APPLICATION_JSON));
            CloseableHttpResponse response = httpclient.execute(httpPost);
            return result(response);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            release(httpclient);
        }
    }

    private static RequestConfig requestConfig() {
        return RequestConfig.custom()
                .setConnectTimeout(5000)
                .setConnectionRequestTimeout(5000)
                .setSocketTimeout(10000)
                .build();
    }

    private static String result(CloseableHttpResponse response) throws IOException {
        try {
            if (response.getStatusLine().getStatusCode() == 200) {
                return EntityUtils.toString(response.getEntity(), "UTF-8");
            }
            return null;
        } finally {
            if (response != null) {
                response.close();
            }
        }
    }

    private static void release(CloseableHttpClient httpclient) {
        try {
            if (httpclient != null) {
                httpclient.close();
            }
        } catch (IOException ignored) {
        }
    }
}
