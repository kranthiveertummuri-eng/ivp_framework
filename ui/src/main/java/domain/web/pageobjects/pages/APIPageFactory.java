package domain.web.pageobjects.pages;

import utils.wsc.*;
import utils.wsc.api_query.*;


public class APIPageFactory extends PageFactory {

    public static IAPIUpdate getAPIUpdate() {
        return wrap(new APIUpdate(), IAPIUpdate.class);
    }

    public static IAPIInsert getAPIInsert() {
        return wrap(new APIInsert(), IAPIInsert.class);
    }

    public static IAPIDelete getAPIDelete() {
        return wrap(new APIDelete(), IAPIDelete.class);
    }

    public static ICaseQuery getCaseQuery() {
        return wrap(new CaseQuery(), ICaseQuery.class);
    }

    public static IRestAPIUpdate getRestAPIUpdateQuery() {
        return wrap(new RestAPIUpdate(), IRestAPIUpdate.class);
    }

    public static ICSRVersionQuery getCSRVersionQuery() {
        return wrap(new CSRVersionQuery(), ICSRVersionQuery.class);
    }

    public static ICSRReporterQuery getCSRReporterQuery() {
        return wrap(new CSRReporterQuery(), ICSRReporterQuery.class);
    }
    public static ICSRPatientQuery getCSRPatientQuery() {
        return wrap(new CSRPatientQuery(), ICSRPatientQuery.class);
    }
    public static ICSRReportQuery getCSRReportQuery() {
        return wrap(new CSRReportQuery(), ICSRReportQuery.class);
    }
    public static IInboxQuery getInboxQuery() {
        return wrap(new InboxQuery(), IInboxQuery.class);
    }

    public static IIntakeQuery getIntakeQuery() {
        return wrap(new IntakeQuery(), IIntakeQuery.class);
    }

    public static IRefQualificationDetailQuery getRefQualificationDetailQuery() {
        return wrap(new RefQualificationDetailQuery(), IRefQualificationDetailQuery.class);
    }

    public static ISourceDocumentQuery getSourceDocumentQuery() {
        return wrap(new SourceDocumentQuery(), ISourceDocumentQuery.class);
    }

    public static IUserQuery getUserQuery() {
        return wrap(new UserQuery(), IUserQuery.class);
    }

    public static IProductQuery getProductQuery() {
        return wrap(new ProductQuery(), IProductQuery.class);
    }

    public static IRefCaseCategoryQuery getRefCaseCategoryQuery() {
        return wrap(new RefCaseCategoryQuery(), IRefCaseCategoryQuery.class);
    }

    public static IRefBusinessUnitQuery getRefBusinessUnitQuery() {
        return wrap(new RefBusinessUnitQuery(), IRefBusinessUnitQuery.class);
    }

    public static IRefCountryQuery getRefCountryQuery() {
        return wrap(new RefCountryQuery(), IRefCountryQuery.class);
    }

    public static IRecordTypeQuery getRecordTypeQuery() {
        return wrap(new RecordTypeQuery(), IRecordTypeQuery.class);
    }

    public static IRefAgeUnitQuery getRefAgeUnitQuery() {
        return wrap(new RefAgeUnitQuery(), IRefAgeUnitQuery.class);
    }

    public static IRefGenderQuery getRefGenderQuery() {
        return wrap(new RefGenderQuery(), IRefGenderQuery.class);
    }

    public static IRefReporterQualificationQuery getRefReporterQualificationQuery() {
        return wrap(new RefReporterQualificationQuery(), IRefReporterQualificationQuery.class);
    }

    public static IRefStudyTypeQuery getRefStudyTypeQuery() {
        return wrap(new RefStudyTypeQuery(), IRefStudyTypeQuery.class);
    }

    public static IRefStudyPhaseQuery getRefStudyPhaseQuery() {
        return wrap(new RefStudyPhaseQuery(), IRefStudyPhaseQuery.class);
    }

    public static IRefStudyQuery getRefStudyQuery() {
        return wrap(new RefStudyQuery(), IRefStudyQuery.class);
    }

    public static IRefResearchClassificationQuery getRefResearchClassificationQuery() {
        return wrap(new RefResearchClassificationQuery(), IRefResearchClassificationQuery.class);
    }

    public static ICSRAssessmentQuery getCSRAssessmentQuery() {
        return wrap(new CSRAssessmentQuery(), ICSRAssessmentQuery.class);
    }

    public static IRefEventOutcomeQuery getEventOutcomeQuery() {
        return wrap(new RefEventOutcomeQuery(), IRefEventOutcomeQuery.class);
    }

    public static ICSRProdReactionQuery getCSRProdReactionQuery() {
        return wrap(new CSRProdReactionQuery(), ICSRProdReactionQuery.class);
    }

    public static ICSRReactionQuery getCSRReactionQuery() {
        return wrap(new CSRReactionQuery(), ICSRReactionQuery.class);
    }

    public static IRefStrengthUnitQuery getRefStrengthUnitQuery() {
        return wrap(new RefStrengthUnitQuery(), IRefStrengthUnitQuery.class);
    }

    public static IRefFormulationQuery getRefFormulationQuery() {
        return wrap(new RefFormulationQuery(), IRefFormulationQuery.class);
    }

    public static IRefLicenseCodeTypeQuery getRefLicenseCodeTypeQuery() {
        return wrap(new RefLicenseCodeTypeQuery(), IRefLicenseCodeTypeQuery.class);
    }

    public static IRefCompanyQuery getRefCompanyQuery() {
        return wrap(new RefCompanyQuery(), IRefCompanyQuery.class);
    }

    public static IRefLicenseTypeQuery getRefLicenseTypeQuery() {
        return wrap(new RefLicenseTypeQuery(), IRefLicenseTypeQuery.class);
    }

    public static IRefCausalityQuery getRefCausalityQuery() {
        return wrap(new RefCausalityQuery(), IRefCausalityQuery.class);
    }

    public static IRefMedHistoryCondTypeQuery getRefMedHistoryCondTypeQuery() {
        return wrap(new RefMedHistoryCondTypeQuery(), IRefMedHistoryCondTypeQuery.class);
    }

    public static IRefAssessmentQuery getRefAssessmentQuery() {
        return wrap(new RefAssessmentQuery(), IRefAssessmentQuery.class);
    }

    public static IRefLabTestUnitQuery getRefLabTestUnitQuery() {
        return wrap(new RefLabTestUnitQuery(), IRefLabTestUnitQuery.class);
    }

    public static IRefArchiveJustificationIntakeQuery getRefArchiveJustificationIntakeQuery() {
        return wrap(new RefArchiveJustificationIntakeQuery(), IRefArchiveJustificationIntakeQuery.class);
    }

    public static IQueryLetterQuery getQueryLetterQuery() {
        return wrap(new QueryLetterQuery(), IQueryLetterQuery.class);
    }
    public static IAPIVerify getAPIVerify() {
        return wrap(new APIVerify(), IAPIVerify.class);
    }

    public static IRefReportFormQuery getRefReportFormQuery() {
        return wrap(new RefReportFormQuery(), IRefReportFormQuery.class);
    }

    public static IRefReportDestinationQuery getRefReportDestinationQuery() {
        return wrap(new RefReportDestinationQuery(), IRefReportDestinationQuery.class);
    }

    public static IRefLanguageQuery getRefLanguageQuery() {
        return wrap(new RefLanguageQuery(), IRefLanguageQuery.class);
    }

    public static IRefPartyAssociationQuery getRefPartyAssociationQuery() {
        return wrap(new RefPartyAssociationQuery(), IRefPartyAssociationQuery.class);
    }

    public static IRefPartyQuery getRefPartyQuery() {
        return wrap(new RefPartyQuery(), IRefPartyQuery.class);
    }

    public static IRefProductIngredientQuery geRefProductIngredientQuery() {
        return wrap(new RefProductIngredientQuery(), IRefProductIngredientQuery.class);
    }

}
