package web.caseintake.intakeitems.ELEM_151695;

import data.dto.CaseCompareDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseprocessing.CaseMergeFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.DateHelper;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ItemStatus.PENDING_AS_FOLLOWUP;
import static data.picklists.CaseValidity.VALID_CASE;
import static data.picklists.CountrySnowflake.US;

public class VerifySimplificationOfIntakeCreationScreenTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-158093")})
    @Description("CI | Manual Intake | Verify required set of fields are displayed in the manual intake creation form")
    @Test(groups = {"ELEM-158093","SmokeV8", "FullIVP"})
    public void verifySimplificationOfIntakeCreationScreenTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.US_SUPERVISOR_USER);

        add(new FillCaseOverviewComponentFeature(intakeItemModel, getCountryModel()))
                .add(new CreateNewCaseFromIntakeFeature(intakeItemModel))
                .add(new CreateIntakeManuallyFeature(getIntakeModel()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intakeItemModel.getId());
        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new VerifyIntakeCaseOverviewFieldsFeature(intake,expectedCaseModel()))
                .add(new VerifyInitialFollowUpFieldsFeature(intake, followUpModel()))
                .add(new UpdateCaseIntakeStatusFeature(intake, caseModel.getCaseNumber(), getCaseCompareModel()))
                .add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new ChangeCaseOwnerFeature(caseModel.getId(), AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new NavigateToCase(caseModel.getId()))
                .add(new CaseMergeFeature(caseModel))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getIntakeModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .manufacturerReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .caseSerious(true)
                .otherSerious(true)
                .medicallySignificant(true)
                .requiringIntervention(true)
                .causedProlongedHospitalization(true)
                .lifeThreatening(true)
                .resultsInDeath(true)
                .disablingIncapacitating(true)
                .congenitalAnomalyBirthDefect(true)
                .medicallyConfirmed(MedicallyConfirmedSnowflake.NOT_APPLICABLE)
                .caseCausality(CaseCausalitySnowflake.NOT_RELATED)
                .CaseListedness(CaseListednessSnowflake.LISTED)
                .caseValidity(CaseValiditySnowflake.VALID_CASE.getLabelLocalized())
                .caseClassification(CaseClassificationValues.CLINICAL_TRIAL)
                .build();
    }
    private CaseComponentModel expectedCaseModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .caseSerious(true)
                .otherSerious(true)
                .medicallySignificant(true)
                .requiringIntervention(true)
                .causedProlongedHospitalization(true)
                .lifeThreatening(true)
                .resultsInDeath(true)
                .disablingIncapacitating(true)
                .congenitalAnomalyBirthDefect(true)
                .medicallyConfirmed(MedicallyConfirmedSnowflake.NOT_APPLICABLE)
                .caseCausality(CaseCausalitySnowflake.NOT_RELATED)
                .caseListedness(CaseListednessSnowflake.LISTED.getLabelLocalized())
                .caseValidity(VALID_CASE)
                .caseClassification(CaseClassificationValues.CLINICAL_TRIAL)
                .build();
    }
    private InitialFollowUpComponentModel followUpModel(){
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .manufacturerReceiptDate(DateHelper.getPastDate())
                .build();
    }
    private CaseCompareDto getCaseCompareModel(){
        return CaseCompareDto.builder()
                .relationship("Suspected Follow Up")
                .justification("Incoming file is not related to existing case selected")
                .intakeStatus(PENDING_AS_FOLLOWUP)
                .build();
    }
    private CaseComponentModel getCountryModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }
}