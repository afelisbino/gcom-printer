package interfaces;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public interface RetornaDadosJson {
    public static JSONObject retornarJsonObject(String response){
        if(response.isBlank()){
            return null;
        }

        return new JSONObject(response);
    }

    public static ArrayList<JSONObject> retornarArrayJsonObject(String response){
        if(response.isBlank()){
            return null;
        }

        JSONArray arrayResponse = new JSONArray(response);
        ArrayList<JSONObject> jsonObjectArray = new ArrayList<JSONObject>();

        for (int i = 0; i < arrayResponse.length(); i++){
            JSONObject item = arrayResponse.getJSONObject(i);

            jsonObjectArray.add(item);
        }

        return jsonObjectArray;
    }
}
