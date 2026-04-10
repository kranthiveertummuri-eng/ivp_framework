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
public class ELEM_152516_CI extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private final String eventName_AlwaysSerious = "Hepatic necrosis";
    private final String eventName_NonSerious = "Fever";
    private EventComponentModel eventModel_AlwaysSerious, eventModel_NonSerious, eventSeriousnessModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152516_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        eventModel_AlwaysSerious = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.HEPATIC_NECROSIS)
                .alwaysSerious(true)
                .medicallySignificantBoolean(true)
                .build();

        eventModel_NonSerious = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.FEVER)
                .alwaysSerious(false)
                .medicallySignificantBoolean(false)
                .build();

        eventSeriousnessModel = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.HEPATIC_NECROSIS)
                .alwaysSerious(false)
                .medicallySignificantBoolean(false)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-152516")})
    @Test(groups = {"ELEM-152516", "Actinium_Smoke", "Actinium_Formal", "English", "V8"},
            description = "v8 | CI| Changes to CSR form when event present in \"Always serious\" list is encoded")
    public void ELEM_152516_CI_Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();

        //Go to event section and encode an event which present in configured Always serious list in the system.
        add(new EncodeEventAndSaveFeature(eventName_AlwaysSerious)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_AlwaysSerious))).trigger();

        //If an event is automatically marked as serious at the event level, it will need to roll-up to the case level.
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(true).build())).trigger();

        //Encode another event which is not a present in Auto seriousness list
        add(new EncodeEventAndSaveFeature(eventName_NonSerious)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_NonSerious))).trigger();

        //Delete the first encoded product which was part of Auto Serious list
        InboxComponentModel model = InboxComponentModel.builder()
                .id(intakeModel.getIntakeId())
                .intakeItem(intakeModel.getIntakeNumber())
                .build();

        add(new DeleteEventByNameFeature(model, true, eventName_AlwaysSerious)).trigger();

        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(false).build())).trigger();

        //Re-encode event with one which is present in Auto seriousness list.
        add(new EncodeEventAndSaveFeature(eventName_AlwaysSerious)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_AlwaysSerious))).trigger();

        //Verify the Case level seriousness is also updated under Case overview section
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(true).build())).trigger();

        //Now try to uncheck Medically Significant and Always Serious checkbox manually for the event and save
        add(new EditEvent_Impl(eventName_AlwaysSerious, eventSeriousnessModel, false)).trigger();

        //Case Seriousness should be updated at case level seriousness
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(false).build())).trigger();
    }

}

