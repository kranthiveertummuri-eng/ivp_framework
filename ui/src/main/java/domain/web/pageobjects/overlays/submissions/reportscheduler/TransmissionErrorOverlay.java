package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;

public class TransmissionErrorOverlay implements ITransmissionErrorOverlay {

    private final static String PAGE_TITLE = "Error Message";

    private final SelenideElement parent = $$x(".//h1").filter(visible).find(exactText(PAGE_TITLE)).closest(".slds-modal__container"),
            errorCodeInput = parent.$$x(".//label").find(text("Error Code")).closest(".slds-grid").$x(".//input"),
            errorMessageInput = parent.$$x(".//label").find(text("Error Message")).closest(".slds-grid").$x(".//textarea"),
            errorIdInput = parent.$$x(".//label").find(text("Error Id")).closest(".slds-grid").$x(".//input"),
            closeButton = parent.$$(".modal-footer button").find(exactText("Close")),
            clickHereButton = parent.$$("span").find(text("warning")).parent().$x(".//a");


    @Override
    public ITransmissionErrorOverlay verifyClickHereButtonNotPresent() {
        clickHereButton.shouldNotBe(visible,Duration.ofSeconds(30));
        return this;
    }
}
