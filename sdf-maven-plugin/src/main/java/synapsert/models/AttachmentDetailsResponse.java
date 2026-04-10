package synapsert.models;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AttachmentDetailsResponse {
	private String fileName;
	private String mimeType;
	private int id;
	private String filePath;

}
