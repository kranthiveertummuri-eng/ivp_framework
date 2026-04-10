package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;


public class IntermediaryReportersViewAll implements IIntermediaryReportersViewAll {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final GridComponent gridComponent = new GridComponent(parent);


    @Override
    public IIntermediaryReportersViewAll verifyIntermediaryReporterGridIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfGridIsDisplayed(RelatedList.INTERMEDIARY_REPORTERS.getText()), TimeUtils.TIMEOUT_XL);
        Assert.assertTrue(gridComponent.checkIfGridIsDisplayed(RelatedList.INTERMEDIARY_REPORTERS.getText()), "Intermediary Reporter grid is not displayed");
        return UnifiedPageFactory.getIntermediaryReporterViewAll();
    }

    @Override
    public IIntermediaryReportersFullView clickOnIntermediaryReporterInGridByIntermediaryReporterParty(String intermediaryReporterParty) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), intermediaryReporterParty));
        gridComponent.clickOnHyperlinkByCellWithExactText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), intermediaryReporterParty);
        return UnifiedPageFactory.getIntermediaryReportersFullView();
    }
}
