package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.TimeUtils;
import data.constans.UIStrings;

import java.util.List;

import static com.codeborne.selenide.Condition.visible;


public class QueryLetterViewAll implements IQueryLetterViewAll {
    private static final String SCROLL_TO_CENTER_PARAMETER = "{block: 'center', inline: 'nearest'}";
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final By gridColumnHeaderItem = By.xpath(".//th[@role = 'gridcell']//span[@class='slds-truncate']");
    private By gridColumnCells(String columnName) {
        return By.xpath(".//td[@data-label='" + columnName + "'] | .//th[@data-label='" + columnName + "']");
    }

    @Override
    public IQueryLetterViewAll verifyQueryLetterGridColumns(List<String> queryLetterGridColumns) {
        TimeUtils.tryWaitUntil(() -> parent.shouldBe(visible, TimeUtils.TIMEOUT_XL).$$(gridColumnHeaderItem).texts().equals(queryLetterGridColumns), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(parent.$$(gridColumnHeaderItem).texts(), queryLetterGridColumns);
        return UnifiedPageFactory.getQueryLetterViewAll();
    }

    @Override
    public IQueryLetterViewAll verifyLetterIdColumnValues(List<String> letterIdColumnValues) {
        TimeUtils.tryWaitUntil(() -> parent.$$(gridColumnCells(UIStrings.LETTER_ID)).texts().containsAll(letterIdColumnValues), TimeUtils.TIMEOUT_XL);
        Assert.assertEqualsNoOrder(parent.$$(gridColumnCells(UIStrings.LETTER_ID)).texts(), letterIdColumnValues);
        return UnifiedPageFactory.getQueryLetterViewAll();
    }
    @Override
    public IQueryLetterViewAll verifyQueryLetterRecordCounts(int queryLetterCount) {
        TimeUtils.tryWaitUntil(() -> parent.$$(gridColumnCells(UIStrings.LETTER_ID)).size() > 0, TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(parent.$$(gridColumnCells(UIStrings.LETTER_ID)).size(), queryLetterCount);
        return UnifiedPageFactory.getQueryLetterViewAll();
    }
}
