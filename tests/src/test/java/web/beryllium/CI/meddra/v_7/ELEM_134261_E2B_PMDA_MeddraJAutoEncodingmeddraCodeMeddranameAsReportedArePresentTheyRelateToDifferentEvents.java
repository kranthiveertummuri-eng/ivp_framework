package web.beryllium.CI.meddra.v_7;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import db.objects.RefMedDraSynMappingSnowflake;
import db.models.RefMedDraSynMappingModel;
import domain.web.featuresimpl.caseintake.event.VerifyEventEncoding_Impl;
import domain.web.featuresimpl.caseintake.event.VerifyEventOnEventDetailsPage_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.EventComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_134261_E2B_PMDA_MeddraJAutoEncodingmeddraCodeMeddranameAsReportedArePresentTheyRelateToDifferentEvents extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.PMDA)
            .xmlName("PMDA_ELEM_120268_pos")
            .build();
    private String eventAsReported;
    private RefMedDraSynMappingModel refMedDraSynMappingModel;

    private EventComponentModel eventModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_134261_E2B_PMDA() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        refMedDraSynMappingModel = RefMedDraSynMappingSnowflake.SYN_537669.getEvent();
        eventAsReported = RefMedDraSynMappingSnowflake.SYN_563062.getEvent().getSynonymDescription();
        eventModel = EventComponentModel.builder()
                .eventAsReported(eventAsReported)
                .medDraSOC(refMedDraSynMappingModel.getJsonDataSocNameLocalized())
                .medDraHLGT(refMedDraSynMappingModel.getJsonDataHlgtNameLocalized())
                .medDraHLT(refMedDraSynMappingModel.getJsonDataHltNameLocalized())
                .medDraLLT(refMedDraSynMappingModel.getJsonDataLltNameLocalized())
                .medDraPT(refMedDraSynMappingModel.getJsonDataPtNameLocalized())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-134261")})
    @Test(groups = {"Beryllium", "ELEM-134261", "Regression", "Smoke", "Japan", "V7"},
            description = "CI | PMDA| Meddra (J) Auto encoding | Event | Event Information | Meddra Code, MeddraName As Reported are present & they relate to different events > Verify that the Event is successfully encoded")
    public void ELEM134261_Impl() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyEventEncoding_Impl(eventAsReported, true)).trigger();
        add(new VerifyEventOnEventDetailsPage_Impl(eventModel)).trigger();
    }
}
