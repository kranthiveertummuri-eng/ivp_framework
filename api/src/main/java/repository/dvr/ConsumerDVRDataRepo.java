package repository.dvr;

import data.models.CreateSalesforceResponseModel;
import data.models.dvr.DVRResults;
import repository.RecordRepository;
import util.JsonUtil;

import static salesforce.SalesforceController.getDVR;

public class ConsumerDVRDataRepo {

    public DVRResults getDVRResults(String documentName) {
        CreateSalesforceResponseModel responseModel = getDVR(RecordRepository
                .getTemplateDVR()
                .getDVRResults(documentName));
        return new JsonUtil(responseModel).getDVR();
    }
}
