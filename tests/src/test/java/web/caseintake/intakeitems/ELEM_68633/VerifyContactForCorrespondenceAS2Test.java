package web.caseintake.intakeitems.ELEM_68633;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyReporterSectionContactForCorrespondenceFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bR2PlusForm;

public class VerifyContactForCorrespondenceAS2Test extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-68885")})
    @Description("Intake record created from Inbox with Email/AS2 Channel -> Intake form -> \"Reporters\" section " +
            "has more than one related record -> \"Contact for Correspondence\" field = \"No\" by default " +
            "for the first related record.")
    @Test
    public void verifyContactForCorrespondenceAS2Test() {
        File inputFile = getUniqueE2bR2PlusForm();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyReporterSectionContactForCorrespondenceFeature(inboxItemModel, getNoReporterModel()))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private ReportersComponentModel getNoReporterModel() {
        return ReportersComponentModel.builder()
                .contactCorrespondence("No")
                .build();
    }
}