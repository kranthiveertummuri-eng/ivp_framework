package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseprocessing.IArchiveCPWorklistOverlay;
import domain.web.pageobjects.pages.caseprocessing.caseitems.CaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import helpers.SOQLHelpers;
import org.testng.Assert;

import static org.testng.Assert.assertEquals;

public class VerifyIfCaseIsPresentInAllCasesWorklistFeature extends CaseItemRecordBasePage implements Feature {

    private final String caseNumber;
    private final boolean shouldBePresent;

    public VerifyIfCaseIsPresentInAllCasesWorklistFeature(String caseNumber, boolean shouldCaseBePresent) {
        this.caseNumber = caseNumber;
        this.shouldBePresent = shouldCaseBePresent;
    }


    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseItemsPage()
                .verifyIfCaseIsPresentInAllCasesWorklist(caseNumber, shouldBePresent);
    }

}