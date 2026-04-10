package web.caseintake.helpers;

import data.models.docprocessing.DocProcessingResults;
import data.models.dvr.DVRResults;
import repository.dvr.ConsumerDVRDataRepo;

public class DVRHelper {
    public static DVRResults getDVRResults(DocProcessingResults docProcessingResults) {
        return new ConsumerDVRDataRepo().getDVRResults(getDocumentName(docProcessingResults));
    }

    private static String getDocumentName(DocProcessingResults docProcessingResults) {
        return docProcessingResults.getCreatedRecords().getSourceDocuments().get(0).getName();
    }

}
