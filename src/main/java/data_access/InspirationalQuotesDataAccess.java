package data_access;

import java.io.IOException;

import entities.InspirationalQuote;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import okhttp3.OkHttpClient; //send external http request to external api
import okhttp3.Request; // represents the http request were sending
import okhttp3.Response; // represents the responds

//notes
//OkHttp is a Java library that allows your application to communicate with servers using HTTP.
//

public class InspirationalQuotesDataAccess implements InspirationalQuoteDataAcessInterface{


    private static final String API_URL = "https://api.api-ninjas.com/v2/randomquotes";
    private static final String API_KEY_HEADER = "X-Api-Key";
    private static final String API_KEY_ENV = "Quote_Key_Env"; // retrieve the value contained in this variable
    private static final String QUOTE = "quote";
    private static final String AUTHOR = "author";

    private static String getAPIkey(){ //loading the key
        return System.getenv(API_KEY_ENV);
    }

    @Override
    public InspirationalQuote getRandomQuote() {
        final String apiKey = getAPIkey();

        if (apiKey == null || apiKey.isBlank()){
            throw new IllegalStateException("API key is missing");
        }

        final OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        final Request request = new Request.Builder()
                .url(API_URL)
                .addHeader(API_KEY_HEADER, apiKey)
                .build();

        try (Response response = client.newCall(request).execute()){

            if (response.body() == null){
                throw new IOException("Returned quote is empty");
            }
            // call the client, make the requests
            final JSONArray quotes = new JSONArray(response.body().string());
            final JSONObject quote = quotes.getJSONObject(0);
            return new InspirationalQuote(
                    quote.getString(QUOTE),
                    quote.optString(AUTHOR));

        }
        catch (IOException | JSONException event) {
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




