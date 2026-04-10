package web.actinium.v_8_5;

import data.dto.InitialFollowUpGridDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.CreateIntakeFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.DateUtil;
import web.salesforce.NoLoginWebTest;

public class ELEM_178009_CI_E2B_R2_VerifyAutoCalculationOfVersionAndCaseMrdBasedOnLrdCrd extends NoLoginWebTest {
    private final String initialLRD = "10-AUG-2024";
    private final String lrdStep7 = "04-AUG-2024";
    private final String lrdStep15 = "29-JUL-2024";
    private final String crdStep10 = "01-AUG-2024";
    private final String mrdStep13 = "13-AUG-2024";
    private final String initialCRD = "07-AUG-2024";
    private final CaseComponentModel caseComponentModel = CaseComponentModel.builder()
            .manufacturerReceiptDate(initialCRD)
            .build();
    private final CaseComponentModel caseComponentModelStep8 = CaseComponentModel.builder()
            .manufacturerReceiptDate(lrdStep7)
            .build();
    private final CaseComponentModel caseComponentModelStep11 = CaseComponentModel.builder()
            .manufacturerReceiptDate(crdStep10)
            .build();
    private final CaseComponentModel caseComponentModelStep13 = CaseComponentModel.builder()
            .manufacturerReceiptDate(mrdStep13)
            .build();
    private final CaseComponentModel caseComponentModelStep16 = CaseComponentModel.builder()
            .manufacturerReceiptDate(mrdStep13)
            .build();
    private final InitialFollowUpGridDto initialFollowUpGridDto = InitialFollowUpGridDto.builder()
            .mrd(initialCRD)
            .build();
    private final InitialFollowUpGridDto initialFollowUpStep9GridDto = InitialFollowUpGridDto.builder()
            .mrd(lrdStep7)
            .build();
    private final InitialFollowUpGridDto initialFollowUpStep12GridDto = InitialFollowUpGridDto.builder()
            .mrd(crdStep10)
            .build();
    private final InitialFollowUpGridDto initialFollowUpStep16GridDto = InitialFollowUpGridDto.builder()
            .mrd(lrdStep15)
            .build();
    private IntakeComponentModel intakeModel;
    private IntakeComponentModel intakeModelStep13;
    private InitialFollowUpComponentModel initialFollowUpComponentModelStep7;
    private InitialFollowUpComponentModel initialFollowUpComponentModelStep10;
    private InitialFollowUpComponentModel initialFollowUpComponentModelStep15;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_178009_CI_E2B_R2_VerifyAutoCalculationOfVersionAndCaseMrdBasedOnLrdCrd() {
        intakeModel = IntakeComponentModel.builder()
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getLabelLocalized())
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .centralReceiptDate(DateUtil.convertInputDateToLocalDate(initialCRD))
                .localReceiptDate(DateUtil.convertInputDateToLocalDate(initialLRD))
                .build();
        intakeModelStep13 = IntakeComponentModel.builder()
                .manufacturerReceiptDate(DateUtil.convertInputDateToLocalDate(mrdStep13))
                .mrdJustification(Justification.UPDATING_TO_DATE_WHEN_RECORD_WAS_RECEIVED_BY_COMPANY_REPRESENTATIVE.getValue())
                .build();
        initialFollowUpComponentModelStep7 = InitialFollowUpComponentModel.builder()
                .initialFollowUp(InitialFollowUp.EMPTY_STRING)
                .localReceiptDate(lrdStep7)
                .build();
        initialFollowUpComponentModelStep10 = InitialFollowUpComponentModel.builder()
                .initialFollowUp(InitialFollowUp.EMPTY_STRING)
                .centralReceiptDate(crdStep10)
                .build();

        initialFollowUpComponentModelStep15 = InitialFollowUpComponentModel.builder()
                .initialFollowUp(InitialFollowUp.EMPTY_STRING)
                .localReceiptDate(lrdStep15)
                .build();


    }

    @TmsLinks({@TmsLink("ELEM-178009")})
    @Test(groups = {"Actinium", "ELEM-178009", "Sanity", "Formal", "English", "V8.5"},
            alwaysRun = true, description = "CI | MRD Auto calculation | Verify auto calculation of Version and Case MRD based on LRD & CRD\n")
    public void ELEM_178009_CI_E2B_R2_VerifyAutoCalculationOfVersionAndCaseMrdBasedOnLrdCrd() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        //step 5
        add(new VerifyCaseAllFieldsFeature_Impl(caseComponentModel)).trigger();
        //step 6
        add(new VerifyInitialFollowUpInInitialFollowUpGridFeature(initialFollowUpGridDto)).trigger();
        //step 7
        add(new EditAndSaveInitialFollowUpFeature(initialFollowUpComponentModelStep7)).trigger();
        //step 8
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(caseComponentModelStep8)).trigger();
        //step 9
        add(new VerifyInitialFollowUpInInitialFollowUpGridFeature(initialFollowUpStep9GridDto)).trigger();
        //step 10
        add(new EditAndSaveInitialFollowUpFeature(initialFollowUpComponentModelStep10)).trigger();
        //step 11
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(caseComponentModelStep11)).trigger();
        //step 12
        add(new VerifyInitialFollowUpInInitialFollowUpGridFeature(initialFollowUpStep12GridDto)).trigger();
        //step 13
        add(new EditIntakeFeature(intakeModelStep13)).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(caseComponentModelStep13)).trigger();
        //step 14
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyInitialFollowUpInInitialFollowUpGridFeature(initialFollowUpStep12GridDto)).trigger();
        //step 15
        add(new EditAndSaveInitialFollowUpFeature(initialFollowUpComponentModelStep15)).trigger();
        //step 16
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(caseComponentModelStep16)).trigger();
        add(new VerifyInitialFollowUpInInitialFollowUpGridFeature(initialFollowUpStep16GridDto)).trigger();

    }
}

