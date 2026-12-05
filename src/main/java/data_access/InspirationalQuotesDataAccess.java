package data_access;

import java.io.IOException;
import java.util.Random;

import entities.InspirationalQuote;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import use_case.inspirational_quote.InspirationalQuoteOutputData;

import javax.swing.*;

public class InspirationalQuotesDataAccess implements InspirationalQuoteDataAcessInterface{

    private static final String API_URL = "https://api.api-ninjas.com/v2/quotes?categories=success%2Cwisdom";
    private static final String API_KEY_HEADER = "X-Api-Key";
    private static final String API_KEY_ENV = "Quote_Key_Env";
    private static final String QUOTE = "quote";
    private static final String AUTHOR = "author";

    private static String getAPIkey(){ //loading the key
            return System.getenv(API_KEY_ENV);
        }

    @Override
    public InspirationalQuote getRandomQuote() {
        final String apiKey = getAPIkey();
        final OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        final Request request = new Request.Builder()
                .url(API_URL)
                .addHeader(API_KEY_HEADER, apiKey)
                .build();

        try {
            Response response = client.newCall(request).execute();
            final JSONArray quotes = new JSONArray(response.body().string());

            if (quotes.isEmpty()) {
                throw new RuntimeException("API couldn't return any quotes at the moment");
            }
            final int index = new Random().nextInt(quotes.length());
            final JSONObject randomQuote = quotes.getJSONObject(index);
            return new InspirationalQuote(
                    randomQuote.getString(QUOTE),
                    randomQuote.optString(AUTHOR));


        } catch (IOException | JSONException event) {
            throw new RuntimeException(event);
        }
    }


public static void main(String[] args) {
    InspirationalQuotesDataAccess quote = new InspirationalQuotesDataAccess();
    InspirationalQuote ranquote = quote.getRandomQuote();
    System.out.println(ranquote.getQuote());
    System.out.println(ranquote.getAuthor());

}

}




