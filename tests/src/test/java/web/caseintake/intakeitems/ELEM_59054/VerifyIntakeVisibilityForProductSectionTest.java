package web.caseintake.intakeitems.ELEM_59054;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.R2_PRODUCT_ENCODED;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyIntakeVisibilityForProductSectionTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-61310")})
    @Description("Verify Intake visibility if Intake item includes only Product information")
    @Test (groups = {"ELEM-61310", "SanityV7", "Intake", "Access", "Regression"})
    public void verifyIntakeVisibilityForProductSectionTest() {
        File file = getUniqueE2bR2Form(R2_PRODUCT_ENCODED);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_2.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new VerifyAccessToIntakeFeature(inboxItemModel, false))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus(DocumentExtractionStatusCIIB.EXTRACTED.getName())
                .build();
    }
}


