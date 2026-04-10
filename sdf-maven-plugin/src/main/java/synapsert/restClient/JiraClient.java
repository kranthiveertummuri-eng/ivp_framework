package synapsert.restClient;

import data.SystemProperties;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.specification.RequestSpecification;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import static data.Constants.*;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static java.util.Objects.isNull;

public class JiraClient {

    private static ThreadLocal<RequestSpecification> request = new ThreadLocal<>();
    private static ThreadLocal<RequestSpecification> requestAttachment = new ThreadLocal<>();
    private static String authToken = "Basic " + SystemProperties.SYNAPSERT_TOKEN;

    public static RequestSpecification getBasicAuth() {
        if (isNull(request.get())) {
            request.set(given().contentType(JSON).auth().preemptive()
                    .basic(JIRA_USERNAME, JIRA_PASS).baseUri(JIRA_BASE_URL));
        }
        return request.get();
    }

    public static RequestSpecification getmultiPartBasicAuth() {
        requestAttachment.set(given().header("Content-Type", "multipart/form-data").auth().preemptive()
                .basic(JIRA_USERNAME, JIRA_PASS).baseUri(JIRA_BASE_URL));

        return requestAttachment.get();
    }

    public static RequestSpecification getMultipart() {
        Header contentType = new Header("Content-Type", "multipart/form-data");
        Header authorization = new Header("Authorization", authToken);
        List<Header> headerList = new ArrayList<Header>();
        headerList.add(contentType);
        headerList.add(authorization);
        Headers header = new Headers(headerList);
        requestAttachment.set(given().headers(header).baseUri(JIRA_BASE_URL));

        return requestAttachment.get();
    }

    public static RequestSpecification get() {
        if (isNull(request.get())) {
            request.set(given().header("authorization", authToken).contentType(JSON).baseUri(JIRA_BASE_URL));
        }
        return request.get();
    }

    public static String encode(String userName, String password) {
        return new String(Base64.getEncoder().encode((userName + ":" + password).getBytes()));
    }

}
