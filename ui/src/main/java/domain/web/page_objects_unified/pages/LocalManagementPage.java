package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.util.List;

import static data.constans.UIStrings.CSR_LOCAL_ID2;
import static utils.LocalizationUtils.translate;

public class LocalManagementPage implements ILocalManagementPage {
    private SelenideElement parent = Selenide.$x("//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')][.//h2/text()='" + UIStrings.LOCAL_MANAGEMENT + "']");

    private final GridComponent gridComponent = new GridComponent(parent);

    @Override
    public ILocalPacketView clickLocalPackageInGrid(String gridName, String cellText) {
        SelenideElement viewButtonInGrid = parent.$x(".//lightning-accordion-section[.//h2[contains(.//text(),'" + gridName + "')]]//tr[.//text()='" + cellText + "']//button[@name='view']");
        viewButtonInGrid.shouldBe(Condition.enabled).click();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyLocalPackageColumns(String gridName, List<String> listOfColumns){

        TimeUtils.tryWaitUntil(() -> gridComponent.checkGridContainsColumnsInCertainOrderNew(LocalizationUtils.translate(RelatedList.COI.getText()), listOfColumns));
        Assert.assertTrue(gridComponent.checkGridContainsColumnsInCertainOrderNew(translate(RelatedList.COI.getText()), listOfColumns));
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCSRLocalID(String gridName, String uniqueValues, String csrID) {
        String actual = gridComponent.getCellTextNew(gridName, uniqueValues, UIStrings.CSR_LOCAL_ID2);
        Assert.assertEquals(actual, csrID, "Wrong CSR ID");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCountry(String gridName, String uniqueValues, String countryName) {

        String actual = gridComponent.getCellTextNew(gridName, uniqueValues, UIStrings.COUNTRY);
        Assert.assertEquals(actual, countryName, "Wrong Country Name");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyStatus(String gridName, String uniqueValues, String statusValue) {
        String actual = gridComponent.getCellTextNew(gridName, uniqueValues, UIStrings.STATUS);
        Assert.assertEquals(actual, statusValue, "Wrong Status Value");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyOwner(String gridName, String uniqueValues, String owner) {
        String actual = gridComponent.getCellTextNew(gridName, uniqueValues, UIStrings.OWNER);
        Assert.assertEquals(actual, owner, "Wrong Owner Value");
        return UnifiedPageFactory.getLocalPacketView();
    }
}