package repository.dvr;

import data.models.dvr.DVRRequestModel;

import java.util.List;

public class TemplateDVRDataRepo implements IDVRDataRepo {
    @Override
    public List<DVRRequestModel> getDVRResults(String documentName) {
        return List.of(DVRRequestModel.builder()
                .generated_file_id("663396323439")
                .source_document_id(documentName)
                .file_type("e2b_dvr")
                .build());
    }
}
