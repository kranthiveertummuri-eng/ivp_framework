package salesforce;

import data.models.*;
import data.models.docprocessing.DocProcessingRequestModel;
import data.models.dvr.DVRRequestModel;
import data.models.sfobjects.AcknowledgementModel;
import data.models.sfobjects.IntakeInformationResponseModel;
import data.models.sfobjects.ObjectCreationResponseModel;
import data.models.sfobjects.QueryResponseModel;
import data.models.token.Token;
import data.models.token.response.Env;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.HashMap;
import java.util.List;

public interface SalesforceApi {
    @POST("/services/apexrest/{namespace}/v1/inbox-items?channel=Email")
    Call<CreateSalesforceResponseModel> createInboxItem(@Body InboxItems intakeItemModels, @Path("namespace") String nameSpace);

    @POST("/services/apexrest/{namespace}/v1/inbox-items?channel=AS2")
    Call<CreateSalesforceResponseModel> createAS2InboxItem(@Body AS2InboxItems as2InboxItems, @Path("namespace") String nameSpace);

    @Headers({"Content-Type: text/xml", "SOAPAction: login"})
    @POST("/services/Soap/u/44.0")
    Call<Env> getSessionId(@Body Token token);

    @POST("/services/apexrest/{namespace}/v1/e2b/extraction")
    Call<CreateSalesforceResponseModel> getAS2DocProcessingResults(@Body DocProcessingRequestModel docProcessingRequestModel,
                                                                   @Path("namespace") String nameSpace);

    @POST("/services/apexrest/{namespace}/v1/e2b/extraction")
    Call<CreateSalesforceResponseModel> sendPrintReportNotification(@Body DocProcessingRequestModel docProcessingRequestModel,
                                                                    @Path("namespace") String nameSpace);

    @POST("/services/apexrest/{namespace}/v1/generate-report-async/results")
    Call<CreateSalesforceResponseModel> getDVR(@Body List<DVRRequestModel> dvrRequestModels, @Path("namespace") String nameSpace);

    @DELETE("/services/data/v53.0/sobjects/{namespace}__Inbox__c/{id}")
    Call<Void> deleteInbox(@Path("id") String id, @Path("namespace") String nameSpace);

    @POST("/services/data/v53.0/sobjects/{namespace}__Intake__c")
    Call<ObjectCreationResponseModel> createIntakeItem(@Body HashMap<String, Object> intakeObjectMap, @Path("namespace") String nameSpace);

    @POST("/services/data/v53.0/sobjects/Case")
    Call<ObjectCreationResponseModel> createCase(@Body HashMap<String, Object> caseObjectMap);

    @GET("/services/data/v53.0/sobjects/{namespace}__Intake__c/{id}")
    Call<IntakeInformationResponseModel> getIntakeById(@Path("id") String id, @Path("namespace") String nameSpace);

    @GET("/services/data/v53.0/sobjects/Case/{id}")
    Call<IntakeInformationResponseModel> getCaseById(@Path("id") String id);

    @DELETE("/services/data/v53.0/sobjects/{namespace}__Intake__c/{id}")
    Call<Void> deleteIntake(@Path("id") String id, @Path("namespace") String nameSpace);

    @GET("/services/data/v53.0/query")
    Call<QueryResponseModel> executeQuery(@Query(value = "q", encoded = true) String query);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Version__c")
    Call<ObjectCreationResponseModel> createCSRVersion(@Body HashMap<String, Object> csrVersionModel, @Path("core_namespace") String coreNameSpace);

    @PATCH("/services/apexrest/{ci_namespace}/v1.0/intake-status-safetycase")
    Call<CreateSalesforceResponseModel> updateIntakeStatus(@Body List<HashMap<String, Object>> intakeModel, @Path("ci_namespace") String ciNameSpace);

    @PATCH("/services/data/v53.0/sobjects/{namespace}__Intake__c/{id}")
    Call<Void> updateIntakeOwner(@Body HashMap<String, Object> updatedIntakeOwnerMap, @Path("namespace") String nameSpace, @Path("id") String id);

    @GET("/services/data/v53.0/tooling/executeAnonymous/")
    Call<Void> updateIntakeStatus(@Query(value = "anonymousBody", encoded = true) String apexCode);

    @PATCH("/services/data/v53.0/sobjects/{namespace}__CSR_Assessment__c/{id}")
    Call<Void> updateCommentNarrativeSection(@Body HashMap<String, Object> updatedCommentNarrativeMap, @Path("namespace") String nameSpace, @Path("id") String id);

    @PATCH("/services/data/v53.0/sobjects/{namespace}__CSR_Patient__c/{id}")
    Call<Void> updatePatientSection(@Body HashMap<String, Object> updatedPatientMap, @Path("namespace") String nameSpace, @Path("id") String id);

    @PATCH("/services/data/v53.0/sobjects/{namespace}__Source_Document__c/{id}")
    Call<Void> updateSourceDocument(@Body HashMap<String, Object> updatedSDMap, @Path("namespace") String nameSpace, @Path("id") String id);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Study__c")
    Call<Void> createCSRStudy(@Body HashMap<String, Object> csrStudyObjectMap, @Path("core_namespace") String coreNameSpace);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Literature__c")
    Call<Void> createCSRLiterature(@Body HashMap<String, Object> csrLiteratureObjectMap, @Path("core_namespace") String coreNameSpace);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Reporter__c")
    Call<Void> createCSRReporter(@Body HashMap<String, Object> csrReporterObjectMap, @Path("core_namespace") String coreNameSpace);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Patient__c")
    Call<Void> createCSRPatient(@Body HashMap<String, Object> csrPatientObjectMap, @Path("core_namespace") String coreNameSpace);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Parent__c")
    Call<Void> createCSRParent(@Body HashMap<String, Object> csrParentObjectMap, @Path("core_namespace") String coreNameSpace);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Product__c")
    Call<Void> createCSRProduct(@Body HashMap<String, Object> csrProductObjectMap, @Path("core_namespace") String coreNameSpace);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Assessment__c")
    Call<Void> createNarrativeComments(@Body HashMap<String, Object> csrAssessmentObjectMap, @Path("core_namespace") String coreNameSpace);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Reaction__c")
    Call<Void> createCSRReaction(@Body HashMap<String, Object> csrReactionObjectMap, @Path("core_namespace") String coreNameSpace);

    @POST("/services/data/v53.0/sobjects/{core_namespace}__CSR_Document__c")
    Call<Void> createCSRDocument(@Body HashMap<String, Object> csrDocumentObjectMap, @Path("core_namespace") String coreNameSpace);

    @POST("/services/data/v53.0/sobjects/{namespace}__Source_Document__c")
    Call<Void> createSourceDocument(@Body HashMap<String, Object> sourceDocumentObjectMap, @Path("namespace") String nameSpace);

    @PUT("/services/apexrest/{namespace}/v1.0/api/reports")
    Call<QueryResponseModel> changeReportStatus(
            @Body
            List<ErrorReportModelRequest> errorReportModelRequest,
            @Path("namespace")
            String nameSpace);

    @PUT("/services/apexrest/{namespace}/v1.0/api/transmission-results")
    Call<QueryResponseModel> changeReportStatusTE(
            @Body
            TransmissionErrorReportModelRequest errorReportModelRequest,
            @Path("namespace")
            String nameSpace);

    @PUT("/services/apexrest/{namespace}/v1.0/api/reportingrule-results")
    Call<QueryResponseModel> changeAutoScheduleStatus(
            @Body
            List<AutoScheduleErrorModelRequest> errorAutoScheduleModelRequest,
            @Path("namespace")
            String nameSpace);

    @PUT("/services/apexrest/{cs_namespace}/v1.0/api/ack-results")
    Call<Void> acknowledgement(
            @Body
            List<AcknowledgementModel> acknowledgementModels,
            @Path("cs_namespace")
            String nameSpace);

    @PUT("/services/apexrest/{cs_namespace}/v1.0/api/ack-results")
    Call<Void> acknowledgementWrong(
            @Body
            AcknowledgementModel acknowledgementModels,
            @Path("cs_namespace")
            String nameSpace);
}