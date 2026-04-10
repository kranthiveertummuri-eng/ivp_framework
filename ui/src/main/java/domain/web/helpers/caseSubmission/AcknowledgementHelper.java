package domain.web.helpers.caseSubmission;

import data.models.caseSubmission.CaseModel;
import data.models.sfobjects.AckResponseDetailsModel;
import data.models.sfobjects.AckResponseModel;
import data.models.sfobjects.AcknowledgementModel;
import io.qameta.allure.Step;
import lombok.extern.java.Log;
import repository.reportrepo.ack.ConsumerAckRecordRepo;
import retrofit2.Response;
import salesforce.SalesforceController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Log
public class AcknowledgementHelper {

    public static class getAcknowledgementResponse {

        @Step("Get Response when send wrong request model")
        public static AckResponseModel getResponseWrongModel(CaseModel caseModel) {
            var response = getModel(caseModel);
            AckResponseDetailsModel ackResponseModel
                    = new ConsumerAckRecordRepo().getResponseModel(getModel(caseModel));
            return getAckResponseModel(String.valueOf(response.code()),
                    ackResponseModel.getErrorDetails().get(0).getErrorMessage());
        }

        @Step("Get response model by Ack Status")
        public static AckResponseModel getResponseModelByAckStatus(CaseModel caseModel, String ackStatus) {
            var response = getModelByStatus(caseModel, ackStatus);
            return getAckResponseModel(String.valueOf(response.code()), response.message());
        }

        public static AckResponseModel getExpected200ResponseModel() {
            return getAckResponseModel("200", "OK");
        }

        public static AckResponseModel getExpected500ResponseModel() {
            return getAckResponseModel("500", "Malformed JSON: Expected '[' at the beginning of List/Set");
        }

        public static AckResponseModel getDocIdEmptyResponseModel(CaseModel caseModel) {
            var response = getDocIdEmptyModel(caseModel);
            AckResponseDetailsModel ackResponseModel = new ConsumerAckRecordRepo().getResponseModel(response);
            return getAckResponseModel(String.valueOf(response.code()),
                    ackResponseModel.getErrorDetails().get(0).getErrorMessage());
        }

        public static AckResponseModel getReportInstanceIdEmptyResponseModel() {
            var response = getReportInstanceIdEmptyModel();
            AckResponseDetailsModel ackResponseModel = new ConsumerAckRecordRepo().getResponseModel(response);
            return getAckResponseModel(String.valueOf(response.code()),
                    ackResponseModel.getErrorDetails().get(0).getErrorMessage());
        }

        public static Response getReportInstanceIdEmptyModel() {
            return SalesforceController.acknowledgement(AcknowledgementModel.builder()
                    .report_instance_id(null)
                    .acknowledgment_status("01")
                    .build());
        }

        public static void updateSubmittedReportToSubmissionStateReport(String reportId) {
            SalesforceController.acknowledgement(AcknowledgementModel.builder()
                    .report_instance_id(reportId)
                    .acknowledgment_date(LocalDateTime.now().plusDays(5).format(DateTimeFormatter.ofPattern("YYYY-MM-dd hh:mm:ss")))
                    .build());
        }

        public static AckResponseModel getWrongValueReportInstanceIdResponseModel(
                String wrongValueReportInstanceId) {
            var response = getWrongValueReportInstanceIdModel(wrongValueReportInstanceId);
            AckResponseDetailsModel ackResponseModel = new ConsumerAckRecordRepo().getResponseModel(response);
            return getAckResponseModel(String.valueOf(response.code()),
                    ackResponseModel.getErrorDetails().get(0).getErrorMessage());
        }

        public static AckResponseModel getExpected400WithValueReportInstanceIdThatAbsentInSFResponseModel(String wrongValueReportInstanceId) {
            return getAckResponseModel("400",
                    "Reports with ids (" + wrongValueReportInstanceId + ") don`t exist in Salesforce");

        }

        public static AckResponseModel getExpected400WithWrongFormatReportInstanceIdResponseModel(String wrongValueReportInstanceId) {
            return getAckResponseModel("400", "Invalid format of Salesforce Id: " + wrongValueReportInstanceId + "");
        }

        public static AckResponseModel getWrongFormatAcknowledgmentDateResponseModel(
                CaseModel caseModel, String wrongFormatDate) {
            var response = getWrongFormatAcknowledgmentDateModel(caseModel, wrongFormatDate);
            AckResponseDetailsModel ackResponseModel = new ConsumerAckRecordRepo().getResponseModel(response);
            return getAckResponseModel(String.valueOf(response.code()),
                    ackResponseModel.getErrorDetails().get(0).getErrorMessage());
        }

        public static AckResponseModel getExpected400WithWrongAcknowledgmentDateResponseModel(String wrongFormatDate) {
            return getAckResponseModel("400",
                    "Incorrect datetime format: " + wrongFormatDate +
                            ". Acceptable formats: YYYY-MM-DD hh:mm:ss, YYYY-MM-DDThh:mm:ssZ, YYYY-MM-DDThh:mm:ss.sss");
        }


        @Step("Get response model with wrong AcknowledgementStatus format")
        public static AckResponseModel getAcknowledgementStatusWithWrongFormatResponseModel(
                CaseModel caseModel, String wrongAcknowledgementStatus) {
            var response = getAcknowledgementStatusWithWrongFormatModel(caseModel, wrongAcknowledgementStatus);
            AckResponseDetailsModel ackResponseModel = new ConsumerAckRecordRepo().getResponseModel(response);
            return getAckResponseModel(String.valueOf(response.code()),
                    ackResponseModel.getErrorDetails().get(0).getErrorMessage());
        }

        public static AckResponseModel getExpected400WithWrongAcknowledgmentStatusResponseModel(String wrongAcknowledgementStatus) {
            return getAckResponseModel("400", "Wrong status codes provided: " + wrongAcknowledgementStatus + "");
        }

        @Step("Get response model with empty ViewerDocId")
        public static AckResponseModel getViewerDocIdEmptyResponseModel(CaseModel caseModel) {
            var response = getViewerDocIdEmptyModel(caseModel);

            AckResponseDetailsModel ackResponseModel = new ConsumerAckRecordRepo().getResponseModel(response);

            return getAckResponseModel(String.valueOf(response.code()),
                    ackResponseModel.getErrorDetails().get(0).getErrorMessage());
        }

        @Step("Get responce model with empty Acknowledgement Status")
        public static AckResponseModel getAcknowledgementStatusEmptyResponseModel(CaseModel caseModel) {
            var response = getAcknowledgementStatusEmptyModel(caseModel);
            AckResponseDetailsModel ackResponseModel = new ConsumerAckRecordRepo().getResponseModel(response);
            return getAckResponseModel(String.valueOf(response.code()),
                    ackResponseModel.getErrorDetails().get(0).getErrorMessage());
        }

        @Step("Get Acknowledgement Date Empty Response Model")
        public static AckResponseModel getAcknowledgementDateEmptyResponseModel(CaseModel caseModel) {
            var response = SalesforceController.acknowledgement(getAcknowledgementDateEmptyModel(caseModel.getVersions()
                    .get(0)
                    .getReports()
                    .get(0)
                    .getReportId()));
            AckResponseDetailsModel ackResponseModel = new ConsumerAckRecordRepo().getResponseModel(response);
            return getAckResponseModel(String.valueOf(response.code()),
                    ackResponseModel.getErrorDetails().get(0).getErrorMessage());
        }

        @Step("Get expected 400 Response")
        public static AckResponseModel getExpected400ResponseModel(String emptyField) {
            return getAckResponseModel("400", "(" + emptyField + ") cannot be null or empty");
        }

        @Step("Get model with empty docId")
        private static Response getDocIdEmptyModel(CaseModel caseModel) {
            return SalesforceController.acknowledgement(getAcknowledgementDocIdEmptyModel(caseModel.getVersions()
                    .get(0)
                    .getReports()
                    .get(0)
                    .getReportId()));
        }

        @Step("Get model with wrong report instance Id value")
        private static Response getWrongValueReportInstanceIdModel(String wrongValueReportInstanceId) {
            return SalesforceController.acknowledgement(AcknowledgementModel.builder()
                    .report_instance_id(wrongValueReportInstanceId)
                    .acknowledgment_status("01")
                    .build());
        }

        @Step("Get model with wrong Acknowledgment Date format")
        private static Response getWrongFormatAcknowledgmentDateModel(
                CaseModel caseModel, String wrongFormatDate) {
            return SalesforceController.acknowledgement(AcknowledgementModel.builder()
                    .report_instance_id(caseModel.getVersions().get(0).getReports().get(0).getReportId())
                    .acknowledgment_status("01")
                    .acknowledgment_date(wrongFormatDate)
                    .build());
        }

        @Step("Get model with wrong Acknowledgement Status format")
        private static Response getAcknowledgementStatusWithWrongFormatModel(
                CaseModel caseModel, String wrongAcknowledgementStatus) {
            return SalesforceController.acknowledgement(createAcknowledgementModel(caseModel,
                    wrongAcknowledgementStatus));
        }

        @Step("Get model with empty Acknowledgement Decoded Viewer")
        private static AcknowledgementModel getAcknowledgementDecodedViewerEmptyModel(String reportId) {
            return AcknowledgementModel.builder()
                    .report_instance_id(reportId)
                    .acknowledgment_status("01")
                    .decoded_viewer_ack_doc_id(null)
                    .build();
        }

        @Step("Get model with empty AcknowledgementDocId")
        private static AcknowledgementModel getAcknowledgementDocIdEmptyModel(String reportId) {
            return AcknowledgementModel.builder()
                    .report_instance_id(reportId)
                    .acknowledgment_status("01")
                    .acknowledgement_doc_id(null)
                    .build();
        }

        @Step("Get model with empty AcknowledgementDate")
        private static AcknowledgementModel getAcknowledgementDateEmptyModel(String reportId) {
            return AcknowledgementModel.builder()
                    .report_instance_id(reportId)
                    .acknowledgment_date(null)
                    .acknowledgment_status("01")
                    .build();
        }

        @Step("Get model with empty ViewerDocId")
        private static Response getViewerDocIdEmptyModel(CaseModel caseModel) {
            return SalesforceController.acknowledgement(getAcknowledgementDecodedViewerEmptyModel(caseModel.getVersions()
                    .get(0)
                    .getReports()
                    .get(0)
                    .getReportId()));
        }

        @Step("Get model with empty AcknowledgementStatus")
        private static Response getAcknowledgementStatusEmptyModel(CaseModel caseModel) {
            return SalesforceController.acknowledgement(createAcknowledgementModel(caseModel, null));
        }

        @Step("Get Model with wrong request")
        private static Response getModel(CaseModel caseModel) {
            return SalesforceController.acknowledgementWrong(createAcknowledgementModel(caseModel, "01"));
        }

        @Step("Get Ack Response Model")
        private static AckResponseModel getAckResponseModel(final String s, final String errorMessage) {
            return AckResponseModel.builder().errorCode(s).errorMessage(errorMessage).build();
        }

        @Step("Build Acknowledgement Model")
        private static AcknowledgementModel createAcknowledgementModel(final CaseModel caseModel, final String s) {
            return AcknowledgementModel.builder()
                    .report_instance_id(caseModel.getVersions().get(0).getReports().get(0).getReportId())
                    .acknowledgment_status(s)
                    .build();
        }

        @Step("Get model by status")
        private static Response getModelByStatus(CaseModel caseModel, String ackStatus) {
            return SalesforceController.acknowledgement(createAcknowledgementModel(caseModel, ackStatus));
        }
    }
}
