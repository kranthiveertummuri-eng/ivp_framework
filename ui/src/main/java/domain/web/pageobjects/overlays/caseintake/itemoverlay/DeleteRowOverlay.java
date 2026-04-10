package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.CONTINUE;
import static utils.JavaScriptFunction.jsClick;

public class DeleteRowOverlay implements IDeleteRowOverlay {

    private final SelenideElement parent = $(".modal-container.slds-modal__container "),
            continueButton = parent.$$("button").find(exactText(CONTINUE.getName())),
            cancelButton = $x("//div[contains(@class,'modal-body')]/following::button[text()='Continue']");

    @Override
    public IIntakeItemRecordPage clickContinue() {
        continueButton.shouldBe(exist, TimeUtils.TIMEOUT_XL ).execute(jsClick());
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }
}
