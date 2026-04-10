package utils.wsc;

import component.GenerateSessionID;
import data.SystemProperties;
import data.enums.AppUser;
import data.sobjectfields.CSRReactionFields;
import data.sobjectfields.CSRReactionHospitalizationFields;
import domain.web.pageobjects.pages.APIPageFactory;
import lombok.extern.java.Log;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import utils.TestContext;

import java.util.List;

@Log
public class RestAPIUpdate implements IRestAPIUpdate {

    GenerateSessionID generateSessionID = new GenerateSessionID();

    @Override
    public IRestAPIUpdate deleteCaseReports(List<String> reportsRecordID, AppUser user) {
        String sessionID = generateSessionID.generateSessionId(user.getUsername(), user.getPassword());
        for (String recordID : reportsRecordID) {
            deleteReport(recordID, sessionID);
        }
        return this;
    }

    @Override
    public IRestAPIUpdate deleteReport(String caseReportsID, String sessionID) {
        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, "{\n" +
                "      \"" + SystemProperties.CS_PACKAGE + "__Is_Deleted__c\": true,\n" +
                "        \"" + SystemProperties.CS_PACKAGE + "__Deleted_Date__c\": \"2023-09-08T00:00:00.000+0000\"\n" +
                "      }");
        Request request = new Request.Builder()
                .url(SystemProperties.getValue("sf_url") + "services/data/v57.0/sobjects/" + SystemProperties.CS_PACKAGE + "__CSR_Report__c/" + caseReportsID)
                .method("PATCH", body)
                .addHeader("Content-Type", "application/json")
                .addHeader("Authorization", "Bearer " + sessionID)
                .addHeader("Cookie", "BrowserId=xhWlF-mrEe2Cqy_o0vFPSA; CookieConsentPolicy=0:1; LSKey-c$CookieConsentPolicy=0:1")
                .build();
        try {
            client.newCall(request).execute();
        } catch (Exception e) {
            log.info(e.getMessage());
        }
        return this;
    }

    @Override
    public IRestAPIUpdate updateEventStartEndDate(String eventId, String startDate, String endDate) {
        String sessionID = generateSessionID.generateSessionId(TestContext.getAppUser().getUsername(), TestContext.getAppUser().getPassword());
        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, "{\n" +
                "        \"" + CSRReactionFields.START_DATE.getName() + "\": \"" + startDate + "\",\n" +
                "        \"" + CSRReactionFields.END_DATE.getName() + "\": \"" + endDate + "\"\n" +
                "      }");
        Request request = new Request.Builder()
                .url(SystemProperties.getValue("sf_url") + "services/data/v57.0/sobjects/" + CSRReactionFields.CSR_REACTION_SOBJECT_NAME + "/" + eventId)
                .method("PATCH", body)
                .addHeader("Content-Type", "application/json")
                .addHeader("Authorization", "Bearer " + sessionID)
                .addHeader("Cookie", "BrowserId=xhWlF-mrEe2Cqy_o0vFPSA; CookieConsentPolicy=0:1; LSKey-c$CookieConsentPolicy=0:1")
                .build();
        try {
            client.newCall(request).execute();
        } catch (Exception e) {
            log.info(e.getMessage());
        }
        return APIPageFactory.getRestAPIUpdateQuery();

    }
    @Override
    public IRestAPIUpdate updateEventHospitalizationStartEndDate(String eventHospitalizationId, String startDate, String endDate) {
        String sessionID = generateSessionID.generateSessionId(TestContext.getAppUser().getUsername(), TestContext.getAppUser().getPassword());
        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, "{\n" +
                "        \"" + CSRReactionHospitalizationFields.START_DATE.getName() + "\": \"" + startDate + "\",\n" +
                "        \"" + CSRReactionHospitalizationFields.END_DATE.getName() + "\": \"" + endDate + "\"\n" +
                "      }");
        Request request = new Request.Builder()
                .url(SystemProperties.getValue("sf_url") + "services/data/v57.0/sobjects/" + CSRReactionHospitalizationFields.CSR_REACTION_HOSPITALIZATION_SOBJECT_NAME + "/" + eventHospitalizationId)
                .method("PATCH", body)
                .addHeader("Content-Type", "application/json")
                .addHeader("Authorization", "Bearer " + sessionID)
                .addHeader("Cookie", "BrowserId=xhWlF-mrEe2Cqy_o0vFPSA; CookieConsentPolicy=0:1; LSKey-c$CookieConsentPolicy=0:1")
                .build();
        try {
            client.newCall(request).execute();
        } catch (Exception e) {
            log.info(e.getMessage());
        }
        return APIPageFactory.getRestAPIUpdateQuery();

    }
}