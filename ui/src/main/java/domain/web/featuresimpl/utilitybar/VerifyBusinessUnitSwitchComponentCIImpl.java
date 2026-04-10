package domain.web.featuresimpl.utilitybar;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.JavaScriptFunction;

import java.util.List;
import java.util.stream.Collectors;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyBusinessUnitSwitchComponentCIImpl extends IntakeRecordBaseFeature implements Feature {

    private final BusinessUnit defaultBU;
    private final BusinessUnit targetBU;
    private final List<BusinessUnit> available;

    public VerifyBusinessUnitSwitchComponentCIImpl(BusinessUnit defaultBU, BusinessUnit targetBU, List<BusinessUnit> available) {
        this.defaultBU = defaultBU;
        this.targetBU = targetBU;
        this.available = available;
    }


    @Override
    public void init() {
        openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getUtilityBarFooter()
                .clickOnSwitchBusinessUnit()
                .verifyAvailableBusinessUnits(available.stream().map(BusinessUnit::getName).collect(Collectors.toList()))
                .verifySelectedBusinessUnits(defaultBU.getName())
                .selectBusinessUnit(targetBU.getName())
                .verifyOKAndCancelButtonsPresent()
                .verifyWarningMessage(UIStrings.SWITCH_BU_WARNING_MESSAGE)
                .clickCancel();
        openIntakeListView(ItemsCategory.GENERAL);
        List<String> defaultBUIds = CaseIntakePageFactory.getIntakeItemPage().extractIntakeIDs();
        Selenide.refresh();
        waitForHTML();
        UnifiedPageFactory.getUtilityBarFooter()
                .clickOnSwitchBusinessUnit()
                .selectBusinessUnit(targetBU.getName())
                .clickOk();
        Selenide.refresh();
        waitForHTML();
        openIntakeListView(ItemsCategory.GENERAL);
        List<String> targetBUIds = CaseIntakePageFactory.getIntakeItemPage().extractIntakeIDs();
        System.out.println("================>" +targetBUIds);
        System.out.println("================>" +defaultBUIds);
        Assert.assertFalse(targetBUIds.containsAll(defaultBUIds), "Page is not reloaded");

        UnifiedPageFactory.getUtilityBarFooter()
                .clickOnSwitchBusinessUnit()
                .verifySelectedBusinessUnits(targetBU.getName())
                .selectBusinessUnit(defaultBU.getName())
                .clickOk();
    }
}

