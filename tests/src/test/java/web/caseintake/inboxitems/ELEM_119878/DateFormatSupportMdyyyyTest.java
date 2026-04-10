package web.caseintake.inboxitems.ELEM_119878;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.UserType;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpFieldsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeCaseOverviewFieldsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductComponentFieldsFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.SourceGroup.GROUP1;

public class DateFormatSupportMdyyyyTest extends CIBaseWebTest {

    private static final String CIOMS_FILE_NAME = "Cioms_mdyyyy_SlashSeperator_format.pdf";

    @TmsLinks({@TmsLink("ELEM-122902")})
    @Description("CI | US | Date Format supports \"M/d/yyyy\"")
    @Test(groups = {"ELEM-122902","Formal", "Regression", "Debug"})
    public void dateFormatSupportMdyyyyTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        SDDto sdDto = FileUtil.getSdModelByFileName(CIOMS_FILE_NAME);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        inbox = SOQLHelpers.getIntakeFromInboxId(inbox, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(inbox,
                        CaseComponentModel.builder()
                                .manufacturerReceiptDate("13-FEB-2023").build()))
                .add(new VerifyInitialFollowUpFieldsFeature(inbox, InitialFollowUpComponentModel.builder()
                        .manufacturerReceiptDate("13-FEB-2023")
                        .localReceiptDate("13-FEB-2023")
                        .build()))
                .add(new VerifyProductComponentFieldsFeature(inbox, ProductComponentModel.builder()
                        .productNameAsReported(ProductEncodingTerms.ALPHARIX)
                        .firstDose("01-FEB-2023")
                        .build()))
                .triggerWithoutLogin();

    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(CIOMS_FILE_NAME), "application/pdf");
        return ciomsAttachment;
    }
}
