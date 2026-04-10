package web.caseintake.inboxitems.ELEM_143494;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySourceDocumentPresentInGridFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static data.enums.caseintake.ItemStatus.TRIAGE_ACCEPTED;
import static data.enums.caseintake.ItemStatus.TRIAGE_REJECTED;
import static utils.E2bFormUtil.getUniqueE2bEuTriageForm;

@Log
public class VerifyITriageForMultipleICSRDateTimeTest extends CIBaseWebTest {
    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-145998")})
    @Description("UAT | iTriage- E2B Enhancement | Multiple ICSR | Verify E2B ICSR record is Auto Accepted or Rejected then System should capture the Triage Date/Time by when system performs Triage activity")
    @Test(groups = {"ELEM-145998", "V7.2", "UAT"})
    public void verifyITriageForMultipleICSRDateTimeTest() throws ParseException {
        File inputFile = getUniqueE2bEuTriageForm("R3_ELEM-145998.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triageRejectedSDModel()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triageAcceptSDModel()))
                .add(new VerifyInboxHeaderFeature(acceptedModel(), ItemsCategory.GENERAL))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, true))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        String triageAcceptedDateTime= SOQLHelpers.getTriageDate("a5WHo000000cxEmMAI", TRIAGE_ACCEPTED.getLabel(), UserType.EU_STANDARD_USER);
        log.info(dateParser(triageAcceptedDateTime));
        String triageRejectedDateTime= SOQLHelpers.getTriageDate("a5WHo000000cxEmMAI", TRIAGE_REJECTED.getLabel(), UserType.EU_STANDARD_USER);
        log.info(dateParser(triageRejectedDateTime));
    }
    private InboxComponentModel triageInProgressModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_INPROGRESS)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.IN_PROGRESS)
                .build().editOf(inboxItemModel);
    }
    private InboxComponentModel acceptedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.ACCEPTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }
    private SDDto triageRejectedSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_002.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Rejected")
                .build();
    }
    private SDDto triageAcceptSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Accepted")
                .build();
    }
    private String dateParser(String DateTime) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");
        SimpleDateFormat output = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date d = sdf.parse(DateTime);
        return output.format(d);
    }
}