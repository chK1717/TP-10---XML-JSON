package com.banking.manager.network;

import org.simpleframework.xml.convert.AnnotationStrategy;
import org.simpleframework.xml.core.Persister;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

public class ApiClient {
    private static final String BASE_URL = "http://10.0.2.2:8082/";
    private static Retrofit retrofitJson = null;
    private static Retrofit retrofitXml = null;

    public static Retrofit getJsonClient() {
        if (retrofitJson == null) {
            retrofitJson = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(new OkHttpClient())
                    .build();
        }
        return retrofitJson;
    }

    public static Retrofit getXmlClient() {
        if (retrofitXml == null) {
            retrofitXml = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(SimpleXmlConverterFactory.createNonStrict(
                            new Persister(new AnnotationStrategy())))
                    .client(new OkHttpClient())
                    .build();
        }
        return retrofitXml;
    }
}
