package web.caseintake.inboxitems.ELEM_119878;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.UserType;
import data.models.caseintake.*;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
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

public class DateFormatSupportyyyyMMddSecondTest extends CIBaseWebTest {

    private static final String CIOMS_FILE_NAME = "Cioms_YYYY-MM-DD.pdf";

    @TmsLinks({@TmsLink("ELEM-122913")})
    @Description("CI | US | Date Format supports \"yyyy-MM-dd\"")
    @Test(groups = {"ELEM-121442", "Formal", "Regression"})
    public void dateFormatSupportyyyyMMddSecondTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        SDDto sdDto = FileUtil.getSdModelByFileName(CIOMS_FILE_NAME);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .trigger();
        inbox = SOQLHelpers.getIntakeFromInboxId(inbox, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(inbox,
                        CaseComponentModel.builder()
                                .manufacturerReceiptDate("16-JUL-2019").build()))
                .add(new VerifyInitialFollowUpFieldsFeature(inbox, InitialFollowUpComponentModel.builder()
                        .manufacturerReceiptDate("16-JUL-2019")
                        .localReceiptDate("16-JUL-2019")
                        .build()))
                .add(new VerifyEventSectionFieldsFeature(inbox, EventComponentModel.builder()
                        .eventAsReported(EventEncodingTerms.SKIN_NECROSIS)
                        .startDate("10-FEB-2023 00:00 AM")
                        .build()))
                .add(new VerifyProductComponentFieldsFeature(inbox, ProductComponentModel.builder()
                        .productNameAsReported(ProductEncodingTerms.CHLOROPTIC)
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
