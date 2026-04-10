package web.caseintake.intakeitems.ELEM_77173;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeSDTableColumnsFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.E2bFormUtil.getUniqueE2bR2PlusForm;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyIntakeSDColumnsTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-77642"))
    @Description("Intake record created manually or via Email channel and has appropriate fields/columns from " +
            "the \"Source Document\" object on the SD grid")
    @Test
    public void verifyIntakeSDColumnsTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyIntakeSDTableColumnsFeature(intake, getSdModelByFileName(DUMMY_CIOMS), getEmailColumns()))
                .trigger();
    }

    @TmsLinks(@TmsLink("ELEM-77649"))
    @Description("Intake record created via AS2 Gateway channel and has appropriate fields/columns " +
            "from the \"Source Document\" object on the SD grid")
    @Test(groups = {"Regression"})
    public void verifyIntakeSDColumnsFromAS2Test() {
        File inputFile = getUniqueE2bR2PlusForm();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new VerifyIntakeSDTableColumnsFeature(inboxItemModel, getSDModel(), getAS2Columns()))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private List<String> getEmailColumns() {
        return List.of("Preview",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Justification",
                "Document Validity");
    }

    private List<String> getAS2Columns() {
        return List.of("Preview",
                "Storage File Type",
                "File Name",
                "Created Date",
                "E2B File Type",
                "Reason",
                "Justification",
                "Document Validity");
    }
}
