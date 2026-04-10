package web.caseintake.intakeitems.ELEM_155530;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.InterfaceLanguage;
import data.picklists.ACKStatus;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateCaseManuallyFromIntakeInCIOnlyModeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeACKStatusFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;

public class ELEM_155530_ACKNACKWhenNewCaseCreatedViaPDMASampleFile extends NoLoginWebTest {

    private E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.PMDA)
            .xmlName("PMDA_ELEM_120268_pos")
            .build();

    @TmsLinks({@TmsLink("ELEM-155530")})
    @Description("Japan| ACK/NACK - when New Case Created via PDMA sample file than E2B Ack icon should turn green at Intake Summary and respective inbox automatically without refreshing the page.")
    @Test(groups = {"ELEM-155530", "Smoke", "V8", "Japan", "CI"})
    public void ELEM_155530_ACKNACKWhenNewCaseCreatedViaPDMASampleFile() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();

        String intakeId = APIPageFactory.getIntakeQuery().getIntakeIdByInboxId(e2bDto.getInboxId());

        APIPageFactory.getAPIUpdate().changeIntakeOwner(intakeId, TestContext.getAppUser());

        IntakeComponentModel intakeModel = IntakeComponentModel.builder()
                .id(intakeId)
                .build();

        InboxComponentModel intakeModel2 = InboxComponentModel.builder()
                .id(intakeId)
                .intakeItem(APIPageFactory.getIntakeQuery().getIntakeNameById(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeId))
                .build();

        add(new OpenIntakeByIdFeature(intakeModel.getId(), intakeModel)).trigger();

        add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intakeModel2)).trigger();
        add(new CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature(intakeModel2, NEW_CASE_CREATED)).trigger();
        add(new VerifyIntakeACKStatusFeature(intakeModel2, ACKStatus.POSITIVE_ACK.getName())).trigger();

        String inboxItem = APIPageFactory.getInboxQuery().getInboxById(e2bDto.getInboxId());

        InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                .id(e2bDto.getInboxId())
                .inboxItem(inboxItem)
                .build();

        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName())).trigger();
    }
}