package web.caseintake.inboxitems.ELEM_119878;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.models.caseintake.*;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.UserType;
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

public class DateFormatSupportddMMMyyyyThirdTest extends CIBaseWebTest {

    private static final String CIOMS_FILE_NAME = "CIOMS V7.pdf";

    @TmsLinks({@TmsLink("ELEM-122910")})
    @Description("CI | US | Date Format supports \"dd-MMM-yyyy\"")
    @Test(groups = {"ELEM-122910", "Formal", "SmokeV7", "Debug"})
    public void dateFormatSupportddMMMyyyyThirdTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        SDDto sdDto = FileUtil.getSdModelByFileName(CIOMS_FILE_NAME);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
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
                .add(new VerifyEventSectionFieldsFeature(inbox, EventComponentModel.builder()
                        .eventAsReported(EventEncodingTerms.SKIN_NECROSIS)
                        .startDate("25-JAN-2023 00:00 AM")
                        .build()))
                .add(new OpenProductSectionFeature(ProductComponentModel.builder().productNameAsReported(ProductEncodingTerms.ALPHARIX).build()))
                .add(new VerifyDosageInformationFilledFeature(inbox, DosageComponentModel.builder()
                        .firstDose("01-FEB-2023")
                        .build(), 1))
                .triggerWithoutLogin();

    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(CIOMS_FILE_NAME), "application/pdf");
        return ciomsAttachment;
    }
}
