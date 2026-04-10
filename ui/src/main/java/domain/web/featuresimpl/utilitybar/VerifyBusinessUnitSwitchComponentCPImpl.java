package domain.web.featuresimpl.utilitybar;

import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import org.testng.Assert;
import utils.JavaScriptFunction;

import java.util.List;
import java.util.stream.Collectors;

public class VerifyBusinessUnitSwitchComponentCPImpl extends CaseItemRecordBasePage implements Feature {

    private final BusinessUnit defaultBU;
    private final BusinessUnit targetBU;
    private final List<BusinessUnit> available;

    public VerifyBusinessUnitSwitchComponentCPImpl(BusinessUnit defaultBU, BusinessUnit targetBU, List<BusinessUnit> available) {
        this.defaultBU = defaultBU;
        this.targetBU = targetBU;
        this.available = available;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
    }

    @Override
    public void execute() {
        List<String> defaultBUIds = UnifiedPageFactory.getCaseItemsPage().extractCaseIDs();
        UnifiedPageFactory.getUtilityBarFooter()
                .clickOnSwitchBusinessUnit()
                .verifyAvailableBusinessUnits(available.stream().map(BusinessUnit::getName).collect(Collectors.toList()))
                .verifySelectedBusinessUnits(defaultBU.getName())
                .selectBusinessUnit(targetBU.getName())
                .verifyOKAndCancelButtonsPresent()
                .verifyWarningMessage(UIStrings.SWITCH_BU_WARNING_MESSAGE)
                .clickCancel()
                .selectBusinessUnit(targetBU.getName())
                .clickOk();

        JavaScriptFunction.waitForHTML();
        List<String> targetBUIds = UnifiedPageFactory.getCaseItemsPage().extractCaseIDs();
        Assert.assertFalse(targetBUIds.containsAll(defaultBUIds), "Page is not reloaded");

        UnifiedPageFactory.getUtilityBarFooter()
                .clickOnSwitchBusinessUnit()
                .verifySelectedBusinessUnits(targetBU.getName())
                .selectBusinessUnit(defaultBU.getName())
                .clickOk();
    }
}

