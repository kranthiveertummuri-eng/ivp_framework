package web.caseintake.helpers;

import data.picklists.DocumentExtractionStatusCISD;
import data.enums.caseintake.StorageFileName;
import data.models.SourceDocumentModel;
import data.models.docprocessing.DocProcessingRequestModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import utils.RandomUtil;

import static data.picklists.DocumentExtractionStatusCISD.SUCCESS;

public class DocProcessingHelper {

    private static final String FILE_ID = new RandomUtil(0, 99999999).getValue().toString();

    public static SourceDocumentModel getBaseSDModel() {
        return SourceDocumentModel.builder()
                .storageFileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                .storageFileId(new RandomUtil(0, 9999999).getValue().toString())
                .storageFileType("XML")
                .documentExtractionGroup(1)
                .documentExtractionStatus(SUCCESS.getName())
//                .documentExtractionStatusDescription("Test Description")
                .E2BinitialFollowup("Initial")
                .build();
    }

    public static SourceDocumentModel getE2BViewerSDModel() {
        return SourceDocumentModel.builder()
                .storageFileName(RandomString.make(10).concat(".pdf"))
                .storageFileId(FILE_ID)
                .storageFileType("PDF")
                .documentExtractionGroup(1)
                .documentExtractionStatus(SUCCESS.getName())
                .build();
    }


    public static DocProcessingRequestModel getDuplicateRequest(String inboxId) {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inboxId)
                .documentExtractionStatus(DocumentExtractionStatusCISD.DUPLICATE.getName())
                .build();
    }

    private static String getRandomStorageFileId() {
        return String.format("Box_ID_%s", new RandomUtil(0, 9999999).getValue());
    }
}
