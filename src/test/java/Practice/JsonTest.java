package Practice;

import org.json.JSONObject;

public class JsonTest {
    public static void main(String[] args) {

        JSONObject data = new JSONObject();

        data.put("name", "Scott");
        data.put("location", "France");
        data.put("phone", "123456");

        System.out.println(data.toString(4));
    }
}
