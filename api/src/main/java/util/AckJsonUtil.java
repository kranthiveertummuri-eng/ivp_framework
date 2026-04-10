package util;

import com.google.gson.Gson;
import data.models.sfobjects.AckResponseDetailsModel;


public final class AckJsonUtil {

    private final String json;
    Gson g = new Gson();

    public AckJsonUtil(String json) {
        this.json = json;
    }

    public AckResponseDetailsModel getResponse() {
        return g.fromJson(json, AckResponseDetailsModel.class);
    }
}