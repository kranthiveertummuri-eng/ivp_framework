package util;

import com.google.gson.Gson;
import data.models.CreateSalesforceResponseModel;
import data.models.CreatedRecords;
import data.models.docprocessing.DocProcessingResults;
import data.models.dvr.DVRResults;


public final class JsonUtil {
    private final CreateSalesforceResponseModel json;
    Gson g = new Gson();

    public JsonUtil(CreateSalesforceResponseModel json) {
        this.json = json;
    }

    public CreatedRecords getInboxItems() {
        return g.fromJson(json.getResponse(), CreatedRecords.class);
    }

    public DocProcessingResults getDocProcessingResponse() {
        return g.fromJson(json.getResponse(), DocProcessingResults.class);
    }

    public DVRResults getDVR() {
        return g.fromJson(json.getResponse(), DVRResults.class);
    }
}