package web.caseintake.inboxitems.ELEM_123671;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.SourceGroup;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class SDGridEnhancementFullScreenWidthTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-122793"), @TmsLink("ELEM-122794")})
    @Description("SD Grid Enhancement-Full Screen Width and Sections Positions")
    @Test(enabled = false, groups = {"ELEM-122793", "ELEM-122794", "Formal", "Regression", "Sanity", "GridEnhancement", "SanityV7"})
    public void sdGridEnhancementFullScreenWidthTest() {
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(StorageFileName.CIOMS);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, ciomsForm()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, emailSubject(inboxItemModel)))
                .add(new SwitchDocumentToProtectedFeature(inboxItemModel, ciomsForm()))
                .add(new AddNewSourceGroupFeature(inboxItemModel))
                .add(new AddDocumentToSourceGroupFeature(inboxItemModel, SourceGroup.GROUP1, ciomsForm().getFileName()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, SourceGroup.GROUP1))
                .add(new VerifySourceDocumentSectionIsDisplayedOnWholePageFeature(inboxItemModel))
                .add(new VerifySourceGroupsSectionIsUnderSourceDocumentSectionFeature(inboxItemModel))
                .add(new VerifyIntakesSectionIsUnderSourceGroupsSectionFeature(inboxItemModel))
                .trigger();

    }

    public SDDto ciomsForm() {
        return SDDto.builder()
                .fileName("CIOMS.pdf")
                .storageFileType("PDF")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .build();
    }

    public SDDto emailSubject(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName(inboxItemModel.getEmailSubject() + ".pdf")
                .storageFileType("PDF")
                .build();
    }
}
