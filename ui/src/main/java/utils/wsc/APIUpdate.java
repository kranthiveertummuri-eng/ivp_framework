package utils.wsc;

import com.sforce.soap.partner.sobject.SObject;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.BusinessUnit;
import data.sobjectfields.*;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;
import utils.TimeUtils;
import utils.wsc.api_query.UserQuery;

import java.util.Calendar;
import java.util.Date;
import java.util.Objects;

import static utils.wsc.api_query.CaseQuery.*;

public class APIUpdate implements IAPIUpdate {

    @Override
    public IAPIUpdate changeCaseOwner(String caseId, AppUser newOwner) {
        String ownerId = APIPageFactory.getUserQuery().getUserIdByUsername(newOwner.getUsername(), newOwner);
        for (int i = 0; i < 3; i++) {
            changeCaseOwner(caseId, newOwner, ownerId);
            if (ownerId.equals(APIPageFactory.getCaseQuery().getCaseOwnerIdById(caseId, newOwner))) {
                break;
            }
            TimeUtils.waitABit(TimeUtils.TIMEOUT_L);
        }
        return this;
    }

    private synchronized void changeCaseOwner(String caseId, AppUser newOwner, String ownerId) {
        SObject cp = new SObject(CaseFields.CASE_SOBJECT_NAME);
        cp.setSObjectField(CaseFields.ID.getName(), caseId);
        cp.setSObjectField(CaseFields.CASE_OWNER_ID.getName(), ownerId);
        WSC.update(cp, newOwner);
    }

    @Override
    public IAPIUpdate changeInboxOwner(String inboxId, AppUser newOwner) {
        String ownerId = UserQuery.getUserIdByUsernameD(newOwner.getUsername(), newOwner);
        SObject inbox = new SObject(InboxFields.INBOX_SOBJECT_NAME);
        inbox.setSObjectField(InboxFields.ID.getName(), inboxId);
        inbox.setSObjectField(InboxFields.OWNER_ID.getName(), ownerId);
        WSC.update(inbox, newOwner);
        return this;
    }

    @Override
    public IAPIUpdate changeInboxOwner(String inboxId, AppUser newOwner, AppUser queryUser) {
        String ownerId = UserQuery.getUserIdByUsernameD(newOwner.getUsername(), newOwner);
        SObject inbox = new SObject(InboxFields.INBOX_SOBJECT_NAME);
        inbox.setSObjectField(InboxFields.ID.getName(), inboxId);
        inbox.setSObjectField(InboxFields.OWNER_ID.getName(), ownerId);
        WSC.update(inbox, queryUser);
        return this;
    }

    @Override
    public IAPIUpdate changeIntakeOwner(String inboxId, AppUser newOwner) {
        String ownerId = UserQuery.getUserIdByUsernameD(newOwner.getUsername(), newOwner);
        SObject inbox = new SObject(IntakeFields.INTAKE_SOBJECT_NAME);
        inbox.setSObjectField(IntakeFields.ID.getName(), inboxId);
        inbox.setSObjectField(IntakeFields.OWNER_ID.getName(), ownerId);
        WSC.update(inbox, newOwner);
        return this;
    }

    @Override
    public IAPIUpdate changeIntakeOwner(String inboxId, AppUser newOwner, AppUser queryUser) {
        String ownerId = UserQuery.getUserIdByUsernameD(newOwner.getUsername(), newOwner);
        SObject inbox = new SObject(IntakeFields.INTAKE_SOBJECT_NAME);
        inbox.setSObjectField(IntakeFields.ID.getName(), inboxId);
        inbox.setSObjectField(IntakeFields.OWNER_ID.getName(), ownerId);
        WSC.update(inbox, queryUser);
        return this;
    }
    @Override
    public IAPIUpdate changeCase(CaseComponentModel caseComponentModel, AppUser user) {
        SObject cp = new SObject(CaseFields.CASE_SOBJECT_NAME);
        cp.setSObjectField(CaseFields.ID.getName(), caseComponentModel.getCaseId());
        if (Objects.nonNull(caseComponentModel.getRequiringIntervention())) {
            cp.setSObjectField(CaseFields.INTERVENTION_REQUIRED.getName(), caseComponentModel.getRequiringIntervention());
        }
        if (Objects.nonNull(caseComponentModel.getIsOverrideSeriousnessChecked())) {
            cp.setSObjectField(CaseFields.OVERRIDE_CASE_SERIOUSNESS.getName(), caseComponentModel.getIsOverrideSeriousnessChecked());
        }
        WSC.update(cp, user);
        return this;
    }

    @Override
    public IAPIUpdate changeUnblindingUser(String productId, AppUser newUnblindingUser) {
        String newUnblindingUserId = UserQuery.getUserIdByUsernameD(newUnblindingUser.getUsername(), newUnblindingUser);
        SObject product = new SObject(ProductFields.PRODUCT_SOBJECT_NAME);
        product.setSObjectField(ProductFields.ID.getName(), productId);
        product.setSObjectField(ProductFields.UNBLINDING_USER_ID.getName(), newUnblindingUserId);
        WSC.update(product, newUnblindingUser);
        return this;
    }

    @Override
    public IAPIUpdate changeUnblindingDate(String productId, Date date) {
        SObject product = new SObject(ProductFields.PRODUCT_SOBJECT_NAME);
        product.setSObjectField(ProductFields.ID.getName(), productId);
        product.setSObjectField(ProductFields.UNBLINDING_DATE.getName(), date);
        WSC.update(product, TestContext.getAppUser());
        return this;
    }

    @Override
    public IAPIUpdate changeNarrativeSupplement(String caseId, String narrativeSupplementText) {
        String assessmentId = APIPageFactory.getCSRAssessmentQuery().getIdByCSRId(caseId);
        SObject csrAssessment = new SObject(CSRAssessmentFields.CSR_ASSESSMENT_SOBJECT_NAME);
        csrAssessment.setSObjectField(CSRAssessmentFields.ID.getName(), assessmentId);
        csrAssessment.setSObjectField(CSRAssessmentFields.NARRATIVE_SUPPLEMENT_EN.getName(), narrativeSupplementText);
        WSC.update(csrAssessment, TestContext.getAppUser());
        return this;
    }

    @Override
    public IAPIUpdate changeEventProductAssessmentCausality(String caseId, String productName, String eventPT, String reporterCausality, String companyCausality, String reporterCausalitySource, String companyCausalitySource) {
        String csrReactionId = APIPageFactory.getCSRProdReactionQuery().getIdByCaseIdProductNameAndEventPT(caseId, productName, eventPT);
        SObject csrAssessment = new SObject(CSRProdReactionFields.CSR_PROD_REACTION_SOBJECT_NAME);
        csrAssessment.setSObjectField(CSRProdReactionFields.ID.getName(), csrReactionId);
        csrAssessment.setSObjectField(CSRProdReactionFields.REPORTER_CAUSALITY.getName(), reporterCausality);
        csrAssessment.setSObjectField(CSRProdReactionFields.COMPANY_CAUSALITY.getName(), companyCausality);
        csrAssessment.setSObjectField(CSRProdReactionFields.COMPANY_CAUSALITY_SOURCE.getName(), companyCausalitySource);
        csrAssessment.setSObjectField(CSRProdReactionFields.REPORTER_CAUSALITY_SOURCE.getName(), reporterCausalitySource);
        WSC.update(csrAssessment, TestContext.getAppUser());
        return this;
    }
    @Override
    public IAPIUpdate changeCaseNarrative(String caseId, String caseNarrative) {
        String assessmentId = APIPageFactory.getCSRAssessmentQuery().getIdByCSRId(caseId);
        SObject csrAssessment = new SObject(CSRAssessmentFields.CSR_ASSESSMENT_SOBJECT_NAME);
        csrAssessment.setSObjectField(CSRAssessmentFields.ID.getName(), assessmentId);
        csrAssessment.setSObjectField(CSRAssessmentFields.NARRATIVE_TEXT_EN.getName(), caseNarrative);
        WSC.update(csrAssessment, TestContext.getAppUser());
        return this;
    }

    @Override
    public IAPIUpdate updateReporter(ReportersComponentModel reportersComponentModel) {
        SObject reporter = new SObject(CSRReporterFields.CSR_REPORTER_SOBJECT_NAME);
        setSObjectField(reporter, CSRReporterFields.ID.getName(), reportersComponentModel.getId());
        setSObjectField(reporter, CSRReporterFields.FIRST_NAME_EN.getName(), reportersComponentModel.getFirstName());
        setSObjectField(reporter, CSRReporterFields.LAST_NAME_EN.getName(), reportersComponentModel.getLastName());
        WSC.update(reporter, AppUser.SYSTEM_ADMIN_USER);
        return APIPageFactory.getAPIUpdate();
    }

    @Override
    public IAPIUpdate updatePatient(PatientComponentModel patientComponentModel) {
        SObject patient = new SObject(PatientFields.CSR_PATIENT_SOBJECT_NAME);
        setSObjectField(patient, PatientFields.ID.getName(), patientComponentModel.getId());
        setSObjectField(patient, PatientFields.SUBJECT_ID.getName(), patientComponentModel.getPatientSubjectId());
        WSC.update(patient, AppUser.SYSTEM_ADMIN_USER);
        return APIPageFactory.getAPIUpdate();
    }

    private void setSObjectField(SObject sObject, String fieldName, Object value) {
        if (value != null) {
            sObject.setSObjectField(fieldName, value);
        }
    }


    @Override
    public IAPIUpdate changeBusinessUnit(AppUser user, BusinessUnit businessUnit) {
        String businessUnitId = APIPageFactory.getRefBusinessUnitQuery().getBusinessUnitIdByUnitName(businessUnit.getName(), user);
        String userId = APIPageFactory.getUserQuery().getUserIdByUsername(user.getUsername(), user);
        SObject userObject = new SObject(UserFields.S_OBJECT_NAME);
        userObject.setSObjectField(CSRAssessmentFields.ID.getName(), userId);
        userObject.setSObjectField(UserFields.BUSINESS_UNIT.getName(), businessUnitId);
        WSC.update(userObject, AppUser.ALL_BU_FULL_IVP_USER);
        return this;
    }

    @Override
    public IAPIUpdate changeMRDDateForCase(String caseId, Calendar dateToUpdate, AppUser user) {
        SObject cp = new SObject(CaseFields.CASE_SOBJECT_NAME);
        cp.setSObjectField(CaseFields.ID.getName(), caseId);
        cp.setSObjectField(CaseFields.MANUFACTURER_RECEIPT_DATE.getName(), dateToUpdate);
        WSC.update(cp, user);

        return this;
    }

    @Override
    public IAPIUpdate updateCausalityAssesssment(String caseId, AppUser userModel) {
        getProdReactionIdByCaseId(caseId, userModel).forEach(id ->{
            SObject cp = new SObject(CSRProdReactionFields.CSR_PROD_REACTION_SOBJECT_NAME);
            cp.setSObjectField(CSRProdReactionFields.ID.getName(), id);
            cp.setSObjectField(CSRProdReactionFields.REPORTER_CAUSALITY.getName(), "3");
            cp.setSObjectField(CSRProdReactionFields.REPORTER_CAUSALITY_SOURCE.getName(), "1");
            cp.setSObjectField(CSRProdReactionFields.COMPANY_CAUSALITY.getName(), "3");
            cp.setSObjectField(CSRProdReactionFields.COMPANY_CAUSALITY_SOURCE.getName(), "1");
            WSC.update(cp, userModel);
        });
        return this;
    }

    @Override
    public IAPIUpdate updateListedness(String caseNumber, AppUser userModel) {
        getListednessIdByCaseNumber(caseNumber, userModel).forEach(id -> {
            SObject cp = new SObject(ListednessFields.LISTEDNESS_SOBJECT_NAME);
            cp.setSObjectField(ListednessFields.ID.getName(), id);
            cp.setSObjectField(ListednessFields.LISTEDNESS_IDS.getName(), "1");
            WSC.update(cp, userModel);
        });
        return this;
    }

    @Override
    public IAPIUpdate updateListedness(String caseNumber, String listednessValue, String justification, String justificationText, AppUser userModel) {
        getListednessIdByCaseNumber(caseNumber, userModel).forEach(id -> {
            SObject cp = new SObject(ListednessFields.LISTEDNESS_SOBJECT_NAME);
            cp.setSObjectField(ListednessFields.ID.getName(), id);
            cp.setSObjectField(ListednessFields.LISTEDNESS_IDS.getName(), listednessValue);
            cp.setSObjectField(ListednessFields.JUSTIFICATION.getName(), justification);
            cp.setSObjectField(ListednessFields.JUSTIFICATION_TEXT.getName(), justificationText);
            WSC.update(cp, userModel);
        });
        return this;
    }

    @Override
    public IAPIUpdate changeReportStatus(String reportId, String reportStatus, AppUser userModel) {
        SObject cp = new SObject(CSRReportFields.CSR_REPORT_SOBJECT_NAME);
        cp.setSObjectField(CSRReportFields.ID.getName(), reportId);
        cp.setSObjectField(CSRReportFields.STATUS.getName(), reportStatus);
        WSC.update(cp, userModel);

        return this;
    }
}
