package web.caseintake.intakeitems.ELEM_77227;

import data.dto.CaseErrorWarningDto;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.PatientComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.CaseErrors.PATIENT_DOB_LESS_THAN_CRD;

public class VerifyDOBFromPatientCRDAndMRDRulesTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-78348")})
    @Description("Intake item created manually -> CRD less than Patient's birth date -> CRD from the Initial/Follow-up " +
            "section and the field 'Date of Birth' from the Patient section are highlighted and have warning messages")
    @Test(enabled = false)
    public void verifyDOBFromPatientCRDAndMRDRulesTest() {
        add(new CreateIntakeManuallyFeature(getCaseModel())).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new VerifyPatientDVCFeature(intake, getPatientErrorModel(), true))
                .add(new VerifyInitialFollowUpDVCFeature(intake, getInitialFollowUpErrorModel(), true))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, getErrorList(), true))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .dateOfBirth(DateHelper.getCurrentDateFormatDMY())
                .build();
    }

    private PatientComponentModel getPatientErrorModel() {
        return PatientComponentModel.builder()
                .dateOfBirth(PATIENT_DOB_LESS_THAN_CRD.getName())
                .build();
    }

    private InitialFollowUpComponentModel getInitialFollowUpErrorModel() {
        return InitialFollowUpComponentModel.builder()
                .centralReceiptDate(PATIENT_DOB_LESS_THAN_CRD.getName())
                .build();
    }


    private CaseErrorWarningDto getPatientDOBErrorModel() {
        return CaseErrorWarningDto.builder()
                .section("Patient")
                .message(PATIENT_DOB_LESS_THAN_CRD.getName())
                .build();
    }

    private CaseErrorWarningDto getInitialCRDModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Version")
                .message(PATIENT_DOB_LESS_THAN_CRD.getName())
                .build();
    }


    private List<CaseErrorWarningDto> getErrorList() {
        return List.of(getPatientDOBErrorModel(), getInitialCRDModel());
    }
}