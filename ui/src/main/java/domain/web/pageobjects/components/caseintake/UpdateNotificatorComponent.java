package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class UpdateNotificatorComponent implements IUpdateNotificatorComponent {
    private final SelenideElement parent = $x(".//div[contains(@class,'SObjectUpdateNotificator') and not(contains(@class,'Request'))]"),
            refreshButton = parent.$x(".//a[@class='refresh_page_button']");

    @Override
    public IInboxItemRecordPage refresh() {
        refreshButton.shouldBe(Condition.visible, Duration.ofSeconds(30));
        refreshButton.execute(jsClick());
        waitForSpinnerToDisappear();
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
}
