package domain.web.featuresimpl.japan.caseintake.inboxitem;

import com.codeborne.selenide.Selenide;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.InboxRecordBaseFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import helpers.SOQLHelpers;
import data.dto.DVRDto;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.Map;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyDVRReportFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    SDDto sdDto;
    private SDTableFeature sdTableFeature;
    private IInboxItemRecordPage page;
    private Map<String, String> expectedData;
    DVRDto dVRDto;
    private UserType user;

    public VerifyDVRReportFeature(InboxComponentModel model, SDDto sdDto, Map<String, String> expectedData, DVRDto dVRDto, UserType user) {
        this.model = model;
        this.sdDto = sdDto;
        this.expectedData = expectedData;
        this.dVRDto = dVRDto;
        this.user=user;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void execute() {
        sdTableFeature = new SDTableFeature(sdDto);
        if(dVRDto.isOpenReport()) {
            SOQLHelpers.waitUntilInboxDocumentExtractionStatusEquals(model.getId(), DocumentExtractionStatusCIIB.COMPLETE, user);
            Selenide.refresh();
            waitForHTML();
            sdTableFeature.openDVRReport();
        }
        page.getBoxPreviewerComponent().verifyDVRReportData(expectedData, dVRDto.isDataPresent(), dVRDto.isCloseReport());
    }
}
