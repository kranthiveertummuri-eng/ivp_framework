package component;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

import java.io.IOException;
import java.util.HashMap;

public class HttpClient {

	public CloseableHttpResponse get(String url, HashMap<String, String> headerMap) throws IOException {
		CloseableHttpClient httpClient = HttpClients.createDefault();
		HttpGet httpGet = new HttpGet(url);

		headerMap.forEach(httpGet::addHeader);

		return httpClient.execute(httpGet);
	}

	public CloseableHttpResponse post(String url, String requestBody, HashMap<String, String> headerMap) throws IOException {
		CloseableHttpClient httpClient = HttpClients.createDefault();
		HttpPost httpPost = new HttpPost(url);
		httpPost.setEntity(new StringEntity(requestBody)); // for payload

		headerMap.forEach(httpPost::addHeader);

		return httpClient.execute(httpPost);
	}

	public CloseableHttpResponse patch(String url, String requestBody, HashMap<String, String> headerMap) throws IOException {
		CloseableHttpClient httpClient = HttpClients.createDefault();
		HttpPatch httpPatch = new HttpPatch(url);
		httpPatch.setEntity(new StringEntity(requestBody));

		headerMap.forEach(httpPatch::addHeader);

		return httpClient.execute(httpPatch);
	}

}
