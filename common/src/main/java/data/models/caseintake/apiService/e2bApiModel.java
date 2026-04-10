package data.models.caseintake.apiService;


import lombok.Builder;
import lombok.Data;

import java.util.HashMap;

@Builder
@Data
public class e2bApiModel {
HashMap<String, String> headersMap;
HashMap<String, String> multipartMap;
String contentType;
String uri;
String requestBody;
}
