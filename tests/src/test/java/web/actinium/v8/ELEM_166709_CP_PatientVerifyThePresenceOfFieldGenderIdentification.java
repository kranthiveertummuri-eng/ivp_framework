package web.actinium.v8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientAllFieldsFeature;
import domain.web.featuresimpl.caseintake.patient.VerifyAvailablePatientGenderIdentificationOptions;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

@Listeners(utils.TestListener.class)
public class ELEM_166709_CP_PatientVerifyThePresenceOfFieldGenderIdentification extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private List<String> genderIdentificationOptions;
    private PatientComponentModel patientComponentModel;
    private PatientComponentModel patientComponentModelPII;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153933_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        genderIdentificationOptions = List.of(
                GenderIdentificationSnowflake.CISGENDER_MAN_BOY.getLabelLocalized(),
                GenderIdentificationSnowflake.CISGENDER_WOMAN_GIRL.getLabelLocalized(),
                GenderIdentificationSnowflake.TRANSGENDER_MAN_TRANS_MAN_FEMALE_TO_MALE.getLabelLocalized(),
                GenderIdentificationSnowflake.TRANSGENDER_WOMAN_TRANS_WOMAN_MALE_TO_FEMALE.getLabelLocalized(),
                GenderIdentificationSnowflake.OTHER_GENDER_CATEGORY_PLEASE_SPECIFY.getLabelLocalized(),
                GenderIdentificationSnowflake.DECLINE_TO_ANSWER.getLabelLocalized()
        );

        patientComponentModel = PatientComponentModel.builder()
                .firstName("John")
                .genderIdentification(GenderIdentificationSnowflake.DECLINE_TO_ANSWER.getLabelLocalized())
                .build();

        patientComponentModelPII = PatientComponentModel.builder()
                .firstName(UIStrings.PROTECTED)
                .genderIdentification(UIStrings.PROTECTED)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-166709")})
    @Test(description = "V8.1 | CP | Patient | Verify the presence of field Gender Identification",
            groups = {"ELEM-166709", "Actinium_Sanity", "Sanity", "V8.1", "Actinium"})
    public void ELEM_166709_CP_PatientVerifyThePresenceOfFieldGenderIdentification() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new VerifyAvailablePatientGenderIdentificationOptions(genderIdentificationOptions)).trigger();
        add(new FillPatientComponentFeature(patientComponentModel)).trigger();
        add(new VerifyPatientAllFieldsFeature(patientComponentModel)).trigger();
        add(new LoginAnotherUserFeature(AppUser.DATA_ENTRY_USER_2)).trigger();
        add(new NavigateToCase(caseModel.getCaseId(), false)).trigger();
        add(new VerifyPatientAllFieldsFeature(patientComponentModelPII)).trigger();

    }

}
