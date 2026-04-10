package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.io.File;

import static java.time.Duration.ofMinutes;
import static utils.JavaScriptFunction.waitForHTML;

public class UploadOnIntakeUniqueFileFeature extends IntakeRecordBaseFeature implements Feature {

    private final File file;
    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public UploadOnIntakeUniqueFileFeature(InboxComponentModel model, SDDto sdDto, File file) {
        this.model = model;
        this.file = file;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .addNewAttachment()
                .uploadFile(file)
                .clickUpload()
                .clickOnSaveButton();
        page.verifyPopupNotDisplayed();
        waitForHTML(ofMinutes(1));
    }
}
