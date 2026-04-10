package component;

import lombok.Builder;
import lombok.Data;

import java.util.HashMap;


@Builder
@Data
public class ApiParametersModel {
    public  String contentType;
    public HashMap<String, String> map;
    public HashMap<String, String> multiPartmap;
    public String protocol;
    public String serverName;
    public String apiPath;
    public String apiJson;
    public String groovyCondition;
    public String apiURI= protocol+serverName+apiPath;
}
