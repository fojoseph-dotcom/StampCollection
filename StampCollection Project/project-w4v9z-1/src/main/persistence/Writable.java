package persistence;

// Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

import org.json.JSONObject;

public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
