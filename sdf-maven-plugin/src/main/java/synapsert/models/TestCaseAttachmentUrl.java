package synapsert.models;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class TestCaseAttachmentUrl {

	final static ConcurrentMap<String, String> attachmentUrl = new ConcurrentHashMap<>();

	public static void put(String tcKey, String url) {
		attachmentUrl.put(tcKey, url);
	}

	public static String get(String tcKey) {
		return attachmentUrl.get(tcKey).toString();
	}

}
