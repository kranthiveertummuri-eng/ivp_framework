package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;

public class SubstanceInformationFullViewPage implements ISubstanceInformationFullViewPage {

    SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    private final SelenideElement substanceEditButton = parent.$x(".//button[@title='Edit']");

    private final FullViewComponent fullViewComponent = new FullViewComponent(ACTIVE_WINDOW_PARENT);

    @Override
    public ISubstanceInformationFullViewPage verifySubstanceName(String substanceName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Substance Name", substanceName);
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public ISubstanceInformationFullViewPage verifyWarningMessage(String label, String message, boolean status) {

        if(status)
            Assert.assertEquals(message,fullViewComponent.getFieldWarning(label));
        else
            Assert.assertFalse(fullViewComponent.getFieldWarningStatus(label));

        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public ISubstanceInformationFullViewPage verifyUnit(String unit) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Strength [Unit]", unit);
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public ISubstanceInformationFullViewPage verifySubstanceNameLabel() {
        fullViewComponent.checkIfFieldIsVisible(UIStrings.SUBSTANCE_NAME);
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }


    @Override
    public ISubstanceInformationFullViewPage verifyStrengthLabel() {
        fullViewComponent.checkIfFieldIsVisible(UIStrings.STRENGTH);
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public ISubstanceInformationFullViewPage clickOnSubstanceEditBtn() {
        fullViewComponent.clickComponentEdit();
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public ISubstanceInformationEditPage clickOnEditButton() {
        fullViewComponent.clickComponentEdit();
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

    @Override
    public ISubstanceInformationFullViewPage verifyStrengthUnitLabel() {
        fullViewComponent.checkIfFieldIsVisible(UIStrings.STRENGTH_UNIT_WITH_BRACKETS);
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public ISubstanceInformationFullViewPage verifySubstanceTermIDVersionLabel() {
        fullViewComponent.checkIfFieldIsVisible(UIStrings.SUBSTANCE_TERMID_VERSION);
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public ISubstanceInformationFullViewPage verifySubstanceTermIDVersionValue(String value) {
        Assert.assertEquals(value,fullViewComponent.getFieldText(UIStrings.SUBSTANCE_TERMID_VERSION));
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public ISubstanceInformationFullViewPage verifySubstanceTermIDValue(String value) {
        Assert.assertEquals(value,fullViewComponent.getFieldText(UIStrings.SUBSTANCE_TERMID));
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }


    @Override
    public ISubstanceInformationFullViewPage verifySubstanceTermIDLabel() {
        fullViewComponent.checkIfFieldIsVisible(UIStrings.SUBSTANCE_TERMID);
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public ISubstanceInformationFullViewPage verifyToolTip(String label, String toolTip) {
        Assert.assertEquals(fullViewComponent.getToolTipTextMessage(label), toolTip,
                "ToolTip text message for label "+label+" is incorrect");
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }
}
