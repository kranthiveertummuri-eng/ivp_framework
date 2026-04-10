package web.caseintake.intakeitems.ELEM_158589;

import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.event.EditEvent_Impl;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.caseintake.intakeitems.DeleteEventByNameFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseAllFieldsFeature_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventAllFieldsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

@Listeners(utils.TestListener.class)
public class ELEM_152996_CI extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private final String eventName_AlwaysSerious_1 = "Hepatic actinomycosis" , eventName_AlwaysSerious_2="Ulnar dimelia";
    private final String eventName_NonSerious_1 = "Device moved" , eventName_NonSerious_2 = "Fever";
    private EventComponentModel eventModel_AlwaysSerious_1 , eventModel_AlwaysSerious_2 , eventModel_NonSerious_1, eventModel_NonSerious_2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152996_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        eventModel_NonSerious_1 = EventComponentModel.builder()
                .eventAsReported(ProductEncodingTerms.DEVICE_MOVED)
                .alwaysSerious(false)
                .medicallySignificantBoolean(false)
                .build();

        eventModel_NonSerious_2 = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.FEVER)
                .alwaysSerious(false)
                .medicallySignificantBoolean(false)
                .build();

        eventModel_AlwaysSerious_1 = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.HEPATIC_ACTINOMYCOSIS)
                .alwaysSerious(true)
                .medicallySignificantBoolean(true)
                .build();

        eventModel_AlwaysSerious_2 = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.ULNAR_DIMELIA)
                .alwaysSerious(true)
                .medicallySignificantBoolean(true)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-152996")})
    @Test(groups = {"ELEM-152996", "Actinium_Formal", "English", "V8"},
            description = "Verify updation of case level seriousness when event is reencoded multiple times")
    public void ELEM_152996_CI_Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.US_GLOBAL_INTAKE_USER_1, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();

        //Go to event section and search for event on MedDra browser - Device Moved and save the Event.
        add(new EncodeEventAndSaveFeature(eventName_NonSerious_1)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_NonSerious_1))).trigger();

        //Verify Case Serious checkbox in the overview is unchecked
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(false).build())).trigger();

        //Re-encode above event which present in configured Always serious list in the system. Save it and Open in full view
        add(new EditEvent_Impl(eventName_NonSerious_1, eventModel_AlwaysSerious_1, true)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_AlwaysSerious_1))).trigger();

        //Verify Case Serious checkbox in the overview is Checked
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(true).build())).trigger();

        //Again open same event in edit mode and Re-encode with one which is not present in Auto seriousness list.
        //Click on Save
        //Example- Fever
        add(new EditEvent_Impl(eventName_AlwaysSerious_1, eventModel_NonSerious_2, true)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_NonSerious_2))).trigger();

        //Verify Case Serious checkbox in the overview is unchecked
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(false).build())).trigger();

        //Encode a new event which present in configured Always serious list in the system.
        add(new EncodeEventAndSaveFeature(eventName_AlwaysSerious_2)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_AlwaysSerious_2))).trigger();

        //Verify Case Serious checkbox in the overview is Checked
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(true).build())).trigger();

        //Now delete this event - Ulnar dimelia and verify case seriousness of the case is updated.
        InboxComponentModel model = InboxComponentModel.builder()
                .id(intakeModel.getIntakeId())
                .intakeItem(intakeModel.getIntakeNumber())
                .build();
        add(new DeleteEventByNameFeature(model, true, eventName_AlwaysSerious_2)).trigger();

        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(false).build())).trigger();
    }

}

