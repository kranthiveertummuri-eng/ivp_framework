package component;

import io.restassured.response.Response;

import java.io.File;
import java.util.HashMap;
import java.util.List;

public interface  IApiServices {
    public  Response getService(String contentType, HashMap<String, String> map);
    public Response postService(String uri, String contentType, HashMap<String, String> map, String apiBody );
    public Response postServiceWithPath(String uri, String contentType, HashMap<String, String> map, String apiBody, String path );
    public Response postServiceWithMultipart(String uri, HashMap<String, String> map, HashMap<String, String> multipartMap );
    public Response postServiceWithMultipartSingleAttachment(String uri, HashMap<String, String> map, HashMap<String, String> multipartMap );

    Response postServiceWithMultipartSingleAttachment(String uri, HashMap<String, String> map, File file);

    public List<String> postServiceMultiPartWithParsedResponse(String uri, HashMap<String, String> map, HashMap<String, String> multipartMap, String groovyCondition);
    public String postServiceMultiPartWithResponseString(String uri, HashMap<String, String> map, HashMap<String, String> multipartMap);

    Response postServiceCreateInboxWithCompute(String uri, HashMap<String, String> map, File file);
}
