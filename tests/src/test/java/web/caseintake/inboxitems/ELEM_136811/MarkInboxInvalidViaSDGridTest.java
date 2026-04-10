package web.caseintake.inboxitems.ELEM_136811;


import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.SourceGroup.INVALID_DOCUMENTS;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.enums.caseintake.StorageFileName.JPEG_SAMPLE;
import static data.picklists.DocumentExtractionStatusCIIB.NOT_STARTED;
import static utils.FileUtil.getSdModelByFileName;
import static web.caseintake.helpers.InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem;

public class MarkInboxInvalidViaSDGridTest extends CIBaseWebTest {
    private final static String COMMENT = RandomString.make(10);

    @TmsLinks({@TmsLink("ELEM-137379")})
    @Description("CI | Inbox | Source Document Grid | Mark Document as Invalid")
    @Test(groups = {"ELEM-137379", "SanityV7"})
    public void markInboxInvalidViaSDGridTest() {
        InboxComponentModel globalInbox = createRealGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        add(new MarkSDAsInvalidFromSDGridFeature(globalInbox, getSDModel1(), COMMENT))
                .add(new VerifyDocPresentInSourceGroupFeature(globalInbox, INVALID_DOCUMENTS, List.of(getSDModel1().getFileName()), true))
                .add(new MarkAllSDAsInvalidInUngroupedSDSectionFeature(globalInbox, COMMENT))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel1() {
        return SDDto.builder()
                .documentStatus(NOT_STARTED.getName())
                .build()
                .editOf(getSdModelByFileName(JPEG_SAMPLE));
    }

    private SDDto getSDModel2() {
        return SDDto.builder()
                .documentStatus(NOT_STARTED.getName())
                .build()
                .editOf(getSdModelByFileName(CIOMS));
    }
    private SDDto getVerifiedSDModel1() {
        return SDDto.builder()
                .fileName(StorageFileName.JPEG_SAMPLE.getName())
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .groupName("Invalid")
                .invalidJustification(COMMENT)
                .build();
    }
    private SDDto getVerifiedSDModel2() {
        return SDDto.builder()
                .fileName(StorageFileName.CIOMS.getName())
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .groupName("Invalid")
                .invalidJustification(COMMENT)
                .build();
    }
}