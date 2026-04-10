package domain.web.featuresimpl.caseintake.inboxrecord;

import com.codeborne.selenide.Selenide;
import data.dto.DVRDto;
import data.dto.SDDto;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import helpers.SOQLHelpers;

import java.util.Map;

import static utils.JavaScriptFunction.waitForHTML;

public class OpenAndVerifyDVRReportWithSeverity extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    SDDto sdDto;
    private IInboxItemRecordPage page;
    private final Map<String, String> expectedData;
    DVRDto dVRDto;
    private final UserType user;
    private final String severity;

    public OpenAndVerifyDVRReportWithSeverity(InboxComponentModel model, SDDto sdDto, Map<String, String> expectedData, DVRDto dVRDto, UserType user, String severity) {
        this.model = model;
        this.sdDto = sdDto;
        this.expectedData = expectedData;
        this.dVRDto = dVRDto;
        this.user=user;
        this.severity=severity;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void execute() {
        if(dVRDto.isOpenReport()) {
            SOQLHelpers.waitUntilInboxDocumentExtractionStatusEquals(model.getId(), DocumentExtractionStatusCIIB.COMPLETE, user);
            Selenide.refresh();
            waitForHTML();
            page.getSourceDocumentsComponent().openDocument(sdDto.getFileName()).openDVRReport();
        }
        page.getBoxPreviewerComponent().verifyDVRReportDataWithSeverity(expectedData, dVRDto.isDataPresent(), dVRDto.isCloseReport(), severity);
    }
}
