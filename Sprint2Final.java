import java.util.Stack;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;



// standard stacks can only hold 1 thing at a time 
//Create your own object class for the rate stack
/*class KeyValuePair<S, F> {
       
    }*/


// Main class for the project
public class Sprint2Final{

    // find the rate alculate result
   /*  public static float calculateResult(Stack <KeyValuePair<String, Float>> rateStack, String newCurrency, float money) {
        float answer;

        for(int i=0; i<=rateStack.size(); i++){
            KeyValuePair <String, Float> checkForMatch = rateStack.pop();
            
           
            if(){
                
                return answer;
            }
        }
        return 0;
    } */

    // Connect to the API and retrieve the initial data
   /* @SuppressWarnings("deprecation")
    public static JSONObject connect(String apiAddress) {
        try {
            // Create URL object with the API address
            

            // Open a connection to the URL
           

            // Set the request method to GET
            

            // Set the timeout for the connection
           
            // Check if the request was successful (HTTP status 200)
            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                // Read the response
                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String line;
                StringBuilder response = new StringBuilder();

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                // Parse the JSON response
                JSONObject jsonResponseObject = new JSONObject(response.toString());
                return jsonResponseObject;
            } else {
                // Handle error response
                System.out.println("Error: " + connection.getResponseCode() + " " + connection.getResponseMessage());
            }
            // Close the connection
            connection.disconnect();

        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }*/

    // Main method to run the project
    /**
     * @param args
     */
    public static void main(String[] args) {

        //get user input
       
    
        // API Address
        /*String apiAddress = "";

        JSONObject jsonResponseObject = connect(apiAddress);

        // Extract information to a JSON, currency and rate
        JSONObject ratesJson = jsonResponseObject.getJSONObject("conversion_rates");
        
        //creating stack 
        Stack <KeyValuePair<String, Float>> rateStack = new Stack<>();

        for (String currCode: ratesJson.keySet()) {
            KeyValuePair <String, Float> valtoPush = new KeyValuePair(currCode, ratesJson.getFloat(currCode)); 
            rateStack.push(valtoPush);
        }*/
        
    
    }
}