package domain.web.pageobjects.pages.caseprocessing.localcaseitems;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.WorklistTableComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;
import static utils.JavaScriptFunction.waitForHTML;

public class LocalCaseItemsPage implements ILocalCaseItemsPage {

    private SelenideElement parent = Selenide.$x(".//div[@tabindex][contains(@class,'active')]");

    private WorklistTableComponent worklistTableComponent = new WorklistTableComponent(parent);

    @Override
    public ILocalCaseItemsPage selectWorklist(String worklistName) {
        UnifiedPageFactory.getWrappedPageHeader()
                .openCategory(worklistName);
        return UnifiedPageFactory.getLocalCaseItemsPage();
    }
    @Override
    public ILocalCaseItemsPage verifyIfCaseCanBeFoundInCurrentWorklist(String caseNumber, boolean shouldBePresent) {
        worklistTableComponent.searchItem(caseNumber);
        for (int i = 0; i < 3; i++) {
            if (! worklistTableComponent.checkIfItemIsPresent(caseNumber)) {
                worklistTableComponent.clickOnColumnHeader(UIStrings.CSR_LOCAL_ID);
                TimeUtils.waitABit(TimeUtils.TIMEOUT_M);
            } else {
                break;
            }
        }
        Assert.assertEquals(shouldBePresent, worklistTableComponent.checkIfItemIsPresent(caseNumber), caseNumber + " state does not match expected");
        return UnifiedPageFactory.getLocalCaseItemsPage();
    }

    @Override
    public ILocalCaseItemsPage waitUntilLoaded() {
        TimeUtils.tryWaitUntil(() -> parent.$x(".//div[contains(@class, 'headerRegion')][.//text()='" + UIStrings.CSR_LOCAL+ "']").exists());
        return UnifiedPageFactory.getLocalCaseItemsPage();
    }


}