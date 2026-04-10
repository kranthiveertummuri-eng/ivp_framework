package web.actinium.v8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.IntermediaryReporterComponentModel;
import data.picklists.*;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM157735_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_157735_Verify_Fields_For_Intermediary_Reporter_Section extends NoLoginWebTest {
    List<String> intermediaryReportersGridColumns;
    private String intermediaryReporterPartyToUpdate;
    private IntakeComponentModel intakeModel;
    private IntermediaryReporterComponentModel intermediaryReportersModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_157735_CI() {
        intermediaryReporterPartyToUpdate = PartySnowflake.PTY_212.getLabelLocalized();
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        intermediaryReportersModel = IntermediaryReporterComponentModel.builder()
                .caseVersion("")
                .intermediaryReporterParty(PartySnowflake.PTY_003.getLabelLocalized())
                .intermediarySourceParty(PartySnowflake.PTY_322.getLabelLocalized())
                .reportToIntermediarySource(true)
                .reportToIntermediary(true)
                .build();
        intermediaryReportersGridColumns = List.of(
                UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_REPORTER_PARTY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.REPORT_TO_INTERMEDIARY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_SOURCE_PARTY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.REPORT_TO_INTERMEDIARY_SOURCE__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CASE_VERSION__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel()
                );
    }

    @TmsLinks({@TmsLink("ELEM-157735")})
    @Test(description = "CI | Verify Fields for New CSR Section | Intermediary Reporter",
            groups = {"ELEM-157735","Actinium_Smoke", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_157735_Verify_Fields_For_Intermediary_Reporter_Section() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM157735_Impl(intermediaryReportersModel, intermediaryReportersGridColumns, intermediaryReporterPartyToUpdate)).trigger();
    }
}
