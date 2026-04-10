package component;

import io.restassured.response.Response;
import lombok.extern.java.Log;
import org.apache.http.HttpStatus;
import org.testng.Assert;

import java.io.File;
import java.nio.file.FileSystems;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

@Log
public class ApiServices implements IApiServices {

    @Override
    public Response getService(String contentType, HashMap<String, String> map) {
        Response response = given().contentType(contentType).headers(map).when().get();
        return response;
    }

    @Override
    public Response postService(String uri, String contentType, HashMap<String, String> map, String apiBody) {
        baseURI = uri;
        Response response = given().contentType(contentType).headers(map).body(apiBody).when().post();
        return response;
    }

    @Override
    public Response postServiceWithPath(String uri, String contentType, HashMap<String, String> map, String apiBody, String path) {
        baseURI = uri;
        Response response = given().contentType(contentType).headers(map).body(apiBody).when().post(path);
        return response;
    }

    @Override
    public Response postServiceWithMultipart(String uri, HashMap<String, String> map, HashMap<String, String> multipartMap) {
        baseURI = uri;
        Response response = given().headers(map)
                .multiPart("handlerConfig", new File(FileSystems.getDefault().getPath(multipartMap.get("ConfigJsonFile"))
                        .toString()), "application/json")
                .multiPart("attachments", new File(FileSystems.getDefault().getPath(multipartMap.get("AttachmentXmlFile")).toString()),
                        multipartMap.get("AttachmentMimeType"))
                .when().post();
        response.prettyPrint();
        return response;
    }

    @Override
    public Response postServiceWithMultipartSingleAttachment(String uri, HashMap<String, String> map, HashMap<String, String> multipartMap) {
        baseURI = uri;
        Response response = given().headers(map)
                .multiPart("handlerConfig", new File(FileSystems.getDefault().getPath(multipartMap.get("ConfigJsonFile"))
                        .toString()), "application/json")
                .when().post();
        return response;
    }
    @Override
    public Response postServiceWithMultipartSingleAttachment(String uri, HashMap<String, String> map, File file) {
        baseURI = uri;
        Response response = given().headers(map)
                .multiPart("handlerConfig", file, "application/json")
                .when().post();
        //System.out.println(baseURI);
        return response;
    }


    @Override
    public List<String> postServiceMultiPartWithParsedResponse(String uri, HashMap<String, String> map, HashMap<String, String> multipartMap, String groovyCondition) {
        baseURI = uri;
        List<String> batchNameIdList = new ArrayList<>();
        try {
            Response response = given().headers(map)
                    .multiPart("handlerConfig",
                            new File(FileSystems.getDefault().getPath(multipartMap.get("ConfigJsonFile"))
                                    .toString()),"application/json").when().post();
            batchNameIdList = response.then().assertThat().statusCode(200).extract().body().jsonPath()
                    .getList(groovyCondition);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return batchNameIdList;
    }

    @Override
    public String postServiceMultiPartWithResponseString(String uri, HashMap<String, String> map, HashMap<String, String> multipartMap) {
        baseURI = uri;
        String responseString = null;
        try {
            Response response = given().headers(map)
                    .multiPart("handlerConfig",
                            new File(FileSystems.getDefault().getPath(multipartMap.get("ConfigJsonFile"))
                                    .toString()),"application/json").when().post();
            responseString = response.getBody().asString();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return responseString;
    }
    @Override
    public Response postServiceCreateInboxWithCompute(String uri, HashMap<String, String> map, File file) {
        baseURI = uri;
        Response response = given().headers(map).multiPart("files",file).when().post();
        log.info("Please find Inbox Creating response below -->");
        response.prettyPrint();
        Assert.assertEquals(HttpStatus.SC_OK, response.getStatusCode());
        return response;
    }
}
