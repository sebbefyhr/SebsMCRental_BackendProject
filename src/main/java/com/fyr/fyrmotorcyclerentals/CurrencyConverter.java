package com.fyr.fyrmotorcyclerentals;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.bouncycastle.oer.its.etsi102941.Url;

import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

public class CurrencyConverter {

    public CurrencyConverter() {
    }

    public static double convertCurrency(int sek, String requestedCurrency) throws IOException {

        String  currencyConverterURI = "https://open.er-api.com/v6/latest/SEK";

        URL url = new URL(currencyConverterURI);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.connect();

        JsonParser jp = new JsonParser();
        JsonElement root = jp.parse(new InputStreamReader((InputStream) connection.getContent()));
        JsonObject jo = root.getAsJsonObject();

        Map map = new Gson().fromJson(jo.get("rates"), Map.class);
        double currency = (double) map.get(requestedCurrency);
        double totalInRequestedCurrency = sek * currency;

        return totalInRequestedCurrency;
    }
}
