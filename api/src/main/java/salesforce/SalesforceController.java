package salesforce;

import data.enums.caseintake.UserType;
import data.models.*;
import data.models.docprocessing.DocProcessingRequestModel;
import data.models.dvr.DVRRequestModel;
import data.models.sfobjects.AcknowledgementModel;
import data.models.sfobjects.IntakeInformationResponseModel;
import data.models.sfobjects.ObjectCreationResponseModel;
import data.models.sfobjects.QueryResponseModel;
import data.models.token.Token;
import data.models.token.response.Env;
import helpers.EnvironmentHelper;
import lombok.extern.java.Log;
import retrofit.RetrofitCallAdapter;
import retrofit2.Response;

import java.util.HashMap;
import java.util.List;

import static helpers.EnvironmentHelper.ENV;

@Log
public class SalesforceController {
    public static CreateSalesforceResponseModel createEmailInboxItem(InboxItems intakeItemModels) {
        return RetrofitCallAdapter.execute(SalesforceClient.getClientForUser(UserType.US_SUPERVISOR_USER)
                        .createInboxItem(intakeItemModels, ENV.getCINameSpace()))
                .body();
    }
    public static CreateSalesforceResponseModel createJpEmailInboxItem(InboxItems intakeItemModels) {
        return RetrofitCallAdapter.execute(SalesforceClient.getJpStandardUser()
                        .createInboxItem(intakeItemModels, ENV.getCINameSpace()))
                .body();
    }

    public static CreateSalesforceResponseModel createAS2InboxItem(AS2InboxItems intakeItemModels) {
        return RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                        .createAS2InboxItem(intakeItemModels, ENV.getCINameSpace()))
                .body();
    }

    public static Response<Env> getSessionId(Token token) {
        return RetrofitCallAdapter.execute(SalesforceClient.getClient()
                .getSessionId(token));
    }

    public static Response<Env> getSessionIdByUSer(Token token) {
        return RetrofitCallAdapter.execute(SalesforceClient.getTokenByUser()
                .getSessionId(token));
    }

    public static CreateSalesforceResponseModel getDocProcessingResults(DocProcessingRequestModel docProcessingRequestModel) {
        return RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                        .getAS2DocProcessingResults(docProcessingRequestModel, ENV.getCINameSpace()))
                .body();
    }

    public static CreateSalesforceResponseModel getPrintReportNotification(DocProcessingRequestModel docProcessingRequestModel) {
        return RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                        .getAS2DocProcessingResults(docProcessingRequestModel, ENV.getCINameSpace()))
                .body();
    }

    public static CreateSalesforceResponseModel getDVR(List<DVRRequestModel> dvrRequestModels) {
        return RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                        .getDVR(dvrRequestModels, ENV.getCINameSpace()))
                .body();
    }

    public static void deleteInbox(String id) {
        RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                .deleteInbox(id, ENV.getCINameSpace()));
    }

    public static ObjectCreationResponseModel createIntakeItem(HashMap<String, Object> intakeObjectMap) {
        return RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                        .createIntakeItem(intakeObjectMap, ENV.getCINameSpace()))
                .body();
    }
    public static ObjectCreationResponseModel createIntakeItem(UserType user, HashMap<String, Object> intakeObjectMap) {
        return RetrofitCallAdapter.execute(SalesforceClient.getClientForUser(user)
                        .createIntakeItem(intakeObjectMap, ENV.getCINameSpace()))
                .body();
    }

    public static ObjectCreationResponseModel createCase(HashMap<String, Object> caseObjectMap) {
        return RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                        .createCase(caseObjectMap))
                .body();
    }
    public static ObjectCreationResponseModel createCase(UserType user, HashMap<String, Object> caseObjectMap) {
        return RetrofitCallAdapter.execute(SalesforceClient.getClientForUser(user)
                        .createCase(caseObjectMap))
                .body();
    }

    public static ObjectCreationResponseModel createCPCase(HashMap<String, Object> caseObjectMap) {
        return RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                        .createCase(caseObjectMap))
                .body();
    }

    public static IntakeInformationResponseModel getIntakeById(String id) {
        return RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                        .getIntakeById(id, ENV.getCINameSpace()))
                .body();
    }
    public static IntakeInformationResponseModel getIntakeById(UserType user, String id) {
        return RetrofitCallAdapter.execute(SalesforceClient.getClientForUser(user)
                        .getIntakeById(id, ENV.getCINameSpace()))
                .body();
    }

    public static IntakeInformationResponseModel getCaseById(String id) {
        return RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                        .getCaseById(id))
                .body();
    }

    public static QueryResponseModel executeQuery(String query) {
        return executeQuery(query, SalesforceClient.getAdmin());
    }

    public static QueryResponseModel executeQuery(String query, SalesforceApi client) {
        return RetrofitCallAdapter.execute(client.executeQuery(query))
                .body();
    }

    public static void deleteIntake(String id) {
        try {
            RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                    .deleteIntake(id, ENV.getCINameSpace()));
        } catch (RuntimeException ex) {
            RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                    .deleteIntake(id, ENV.getCINameSpace()));
            log.info("Retrying deletion of intake with id: " + id);
        }
    }

    public static ObjectCreationResponseModel createCsrVersion(HashMap<String, Object> csrVersionMap) {
        return RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                        .createCSRVersion(csrVersionMap, ENV.getCoreNameSpace()))
                .body();
    }
    public static ObjectCreationResponseModel createCsrVersion(UserType user, HashMap<String, Object> csrVersionMap) {
        return RetrofitCallAdapter.execute(SalesforceClient.getClientForUser(user)
                        .createCSRVersion(csrVersionMap, ENV.getCoreNameSpace()))
                .body();
    }

    public static void updateIntakeStatus(String apexCode) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .updateIntakeStatus(apexCode));
    }

    public static void updateIntakeStatus(List<HashMap<String, Object>> mapList) {
        Response<CreateSalesforceResponseModel> model = RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .updateIntakeStatus(mapList, ENV.getCINameSpace()));
        log.info(model.toString());
    }


    public static void updateIntakeOwner(HashMap<String, Object> map, String intakeId) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .updateIntakeOwner(map, ENV.getCINameSpace(), intakeId));
    }

    public static void updateCommentsNarrativeSection(HashMap<String, Object> updatedCommentsNarrativeMap, String id) {
        RetrofitCallAdapter.execute(SalesforceClient.getCPUser()
                .updateCommentNarrativeSection(updatedCommentsNarrativeMap, ENV.getCoreNameSpace(), id));
    }

    public static void updatePatientSection(HashMap<String, Object> updatedPatientMap, String id) {
        RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                .updatePatientSection(updatedPatientMap, ENV.getCoreNameSpace(), id));
    }

    public static void updateSourceDocumentSection(HashMap<String, Object> updatedSDMap, String id) {
        RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                .updateSourceDocument(updatedSDMap, ENV.getCINameSpace(), id));
    }


    public static void createCSRStudy(HashMap<String, Object> csrStudyObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .createCSRStudy(csrStudyObjectMap, ENV.getCoreNameSpace()));
    }

    public static void createCSRLiterature(HashMap<String, Object> csrLiteratureObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .createCSRLiterature(csrLiteratureObjectMap, ENV.getCoreNameSpace()));
    }

    public static void createCSRReporter(HashMap<String, Object> csrReporterObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .createCSRReporter(csrReporterObjectMap, ENV.getCoreNameSpace()));
    }

    public static void createCSRPatient(HashMap<String, Object> csrPatientObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                .createCSRPatient(csrPatientObjectMap, ENV.getCoreNameSpace()));
    }

    public static void createCSRParent(HashMap<String, Object> csrParentObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .createCSRParent(csrParentObjectMap, ENV.getCoreNameSpace()));
    }

    public static void createCSRProduct(HashMap<String, Object> csrProductObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .createCSRProduct(csrProductObjectMap, ENV.getCoreNameSpace()));
    }

    public static void createCSRReaction(HashMap<String, Object> csrReactionObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .createCSRReaction(csrReactionObjectMap, ENV.getCoreNameSpace()));
    }

    public static void createCSRDocument(HashMap<String, Object> csrDocumentObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .createCSRDocument(csrDocumentObjectMap, ENV.getCoreNameSpace()));
    }

    public static void createSourceDocument(HashMap<String, Object> sourceDocumentObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .createSourceDocument(sourceDocumentObjectMap, ENV.getCINameSpace()));
    }

    public static void createNarrativeComment(HashMap<String, Object> sourceDocumentObjectMap) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .createNarrativeComments(sourceDocumentObjectMap, ENV.getCoreNameSpace()));
    }

    public static void changeReportStatus(ErrorReportModelRequest errorReportModelRequest) {
        RetrofitCallAdapter.execute(SalesforceClient.getAdmin().changeReportStatus(List.of(errorReportModelRequest), EnvironmentHelper.ENV.getCSNameSpace()));
    }

    public static void changeReportStatusToTransmissionError(TransmissionErrorReportModelRequest errorReportModelRequest) {
        RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                .changeReportStatusTE(errorReportModelRequest, EnvironmentHelper.ENV.getCSNameSpace()));
    }

    public static void changeCaseAutoScheduleStatus(AutoScheduleErrorModelRequest autoScheduleErrorModelRequest) {
        RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .changeAutoScheduleStatus(List.of(autoScheduleErrorModelRequest), EnvironmentHelper.ENV.getCSNameSpace()));
    }

    public static Response acknowledgement(AcknowledgementModel acknowledgementModel) {
        return RetrofitCallAdapter.execute(SalesforceClient.getStandardUser()
                .acknowledgement(List.of(acknowledgementModel), EnvironmentHelper.ENV.getCSNameSpace()));
    }

    public static Response acknowledgementWrong(AcknowledgementModel acknowledgementModel) {
        return RetrofitCallAdapter.execute(SalesforceClient.getAdmin()
                .acknowledgementWrong(acknowledgementModel, EnvironmentHelper.ENV.getCSNameSpace()));
    }

}