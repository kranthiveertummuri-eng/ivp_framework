package domain.web.pageobjects.components;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import utils.JavaScriptFunction;
import utils.TimeUtils;

public class WorklistTableComponent {
    private final SelenideElement parent;

    private By rowWithCellText(String cellText) {
        return By.xpath(".//tr[.//text()='" + cellText + "']");
    }
    public WorklistTableComponent(SelenideElement parent) {
        this.parent = parent;
    }

    public void searchItem(String item) {
        parent.$("input[type=search]").setValue(item);
        TimeUtils.waitABit(TimeUtils.TIMEOUT_M);
        parent.$x(".//button[@name='refreshButton']").execute(JavaScriptFunction.jsClick());
        TimeUtils.waitABit(TimeUtils.TIMEOUT_M);
        parent.$x(".//button[@name='refreshButton']").execute(JavaScriptFunction.jsClick());
        JavaScriptFunction.waitForSpinner();
    }
    public void clickOnColumnHeader(String columnHeader) {
        parent.$x(".//th//a//span[text()='" + columnHeader + "']").execute(JavaScriptFunction.jsClick());
    }

    public boolean checkIfItemIsPresent(String item) {
        TimeUtils.tryWaitUntil(()-> parent.$(rowWithCellText(item)).exists(), TimeUtils.TIMEOUT_L);
        return parent.$(rowWithCellText(item)).exists();
    }


}
