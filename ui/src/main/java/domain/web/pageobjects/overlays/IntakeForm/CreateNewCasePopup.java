package domain.web.pageobjects.overlays.IntakeForm;

import com.codeborne.selenide.*;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.pageobjects.components.createCSRWithSnowflake.InsertCSRDataInSnowflake;
import domain.web.pageobjects.components.createCSRWithSnowflake.UpdateIntakeStatus;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static data.SystemProperties.getValue;
import static utils.JavaScriptFunction.jsClick;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CreateNewCasePopup implements ICreateNewCasePopup {
    SelenideElement parent = $x(".//div[@class='slds-modal__container ']");
    public SelenideElement popUpMessage = $x(".//div[text()='Do you want to proceed to create a new IVP case?']");
    public SelenideElement yesButton = parent.$x(".//button[text()='" + LocalizationUtils.translate("Yes") + "']");
    SelenideElement noButton = parent.$x(".//button[text()='No']");
    ElementsCollection studyWarningMessageList = parent.$$x(".//div[text()='Study']");
    ElementsCollection eventWarningMessageList = parent.$$x(".//div[text()='Event']");
    ElementsCollection productWarningMessageList = parent.$$x(".//div[text()='Product']");
    ElementsCollection caseOverviewWarningMessageList = parent.$$x(".//div[text()='Case Overview']");
    SelenideElement proceedAnyway = parent.$x(".//button[text()='" + LocalizationUtils.translate("Proceed anyway") + "']");

    ElementsCollection studyWarningMessageValueList = parent.$$x(".//div[text()='Study']/following-sibling::div");
    ElementsCollection productWarningMessageValueList = parent.$$x(".//div[text()='Product']/following-sibling::div");
    ElementsCollection eventWarningMessageValueList = parent.$$x(".//div[text()='Event']/following-sibling::div");
    public static List<String> createCaseWarningMessages = new ArrayList<>();


    @Override
    public ICreateNewCasePopup verifyPopupText(String message) {
        popUpMessage.shouldBe(Condition.visible, Duration.ofSeconds(20)).shouldHave(Condition.text(message));
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyPopupYesButton() {
        yesButton.shouldBe(Condition.visible, Duration.ofSeconds(20)).shouldBe(Condition.enabled, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyPopupNoButton() {
        noButton.shouldBe(Condition.visible, Duration.ofSeconds(20)).shouldBe(Condition.enabled);
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup clickNoButton() {
        noButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20));
        noButton.click();
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public IDuplicateSearchPage verifyPopUpNotDisplayed() {
        Selenide.sleep(10000);
        popUpMessage.shouldNot(visible);
        return CaseIntakePageFactory.getDuplicateSearchOverlay();
    }

    @Override
    public ICreateNewCasePopup clickOnYesButton() {
        yesButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getCreateNewCasePopup();

    }
    @Override
    public IIntakeItemScreen clickOnProceedAnyway() {

        proceedAnyway.shouldBe(Condition.exist, Duration.ofSeconds(20)).execute(jsClick());

        Selenide.sleep(30000);
        waitForSpinnerToDisappear();

        IIntakeItemScreen intakeItemScreen = CaseIntakePageFactory.getIntakeScreenPage();
        Selenide.sleep(30000);
        waitForSpinnerToDisappear();
        String intakeStatus = intakeItemScreen.getIntakeStatus();

        if(getValue("release").equals("V6")){
        // if (intakeStatus.equalsIgnoreCase("Pending As Initial")) {
            if ((intakeStatus.equalsIgnoreCase("Marked As Initial")) || (intakeStatus.equalsIgnoreCase("Pending As Initial"))) {
                //Updating Intake Status with Mock API
                String intakeNumber = intakeItemScreen.getIntakeItemNumber();
                System.out.println(intakeNumber);
                String caseNumber = "2020EXT_" + intakeNumber.replace("IT-", "");
                UpdateIntakeStatus updateIntakeStatus = new UpdateIntakeStatus();
                updateIntakeStatus.updateIntakeStatus(intakeNumber, caseNumber);
                Selenide.refresh();
                Selenide.sleep(10000);

                //Insert CSR in Snowflake
                System.out.println("DB steps");
                InsertCSRDataInSnowflake insertCSRDataInSnowflake = new InsertCSRDataInSnowflake();
                String intakeCanonicalJson = insertCSRDataInSnowflake.getIntakeCanonicalJson(intakeNumber);
                String caseNumber_Intake = insertCSRDataInSnowflake.getCaseNumberForIntake(intakeNumber);
                String caseNumber_Case = caseNumber_Intake + "_CSR";

                //Forming Json for CSR
                String formedJsonForCSR = insertCSRDataInSnowflake.
                        manipulateIntakeJson(intakeCanonicalJson, caseNumber_Case, caseNumber, "Data Entry");

                //Form Insert Query
                String insertQuery = insertCSRDataInSnowflake.formInsertQuery(formedJsonForCSR, caseNumber_Case, caseNumber);

                //Insert CSR Query in Snowflake
                insertCSRDataInSnowflake.insertCsr(insertQuery, caseNumber);
            }
        }
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public ICreateNewCasePopup verifyStudyWarningMessageNotDisplayed() {
        studyWarningMessageList.shouldHave(CollectionCondition.size(0));
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyEventWarningMessageIsDisplayed() {
        eventWarningMessageList.shouldHave(CollectionCondition.sizeGreaterThan(0));
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyEventWarningMessageIsNotDisplayed() {
        eventWarningMessageList.shouldHave(CollectionCondition.size(0));
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public IIntakeItemScreen clickOnProceedAnywayForMarkedAsInitial() {
        proceedAnyway.shouldBe(visible, Duration.ofSeconds(20)).click();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }


    @Override
    public ICreateNewCasePopup verifyStudyWarningMessageIsDisplayed() {
        studyWarningMessageList.shouldHave(CollectionCondition.sizeGreaterThan(0));
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyTextOfStudyWarningMessageDisplayed() {
        for (String messages : createCaseWarningMessages) {
            studyWarningMessageValueList.shouldHave(CollectionCondition.texts(messages));
        }
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyTextOfProductWarningMessageDisplayed() {
        for (String messages : createCaseWarningMessages) {
            productWarningMessageValueList.shouldHave(CollectionCondition.texts(messages));
        }
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyTextOfEventWarningMessageDisplayed() {
        for (String messages : createCaseWarningMessages) {
            eventWarningMessageValueList.shouldHave(CollectionCondition.texts(messages));
        }
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyProductWarningMessageIsNotDisplayed() {
        productWarningMessageList.shouldHave(CollectionCondition.size(0));
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyProductWarningMessageIsDisplayed() {
        productWarningMessageList.shouldHave(CollectionCondition.sizeGreaterThan(0));
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup verifyCaseOverviewWarningMessageIsDisplayed() {
        caseOverviewWarningMessageList.shouldHave(CollectionCondition.sizeGreaterThan(0));
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public void addWarningMessage(String createCaseWarningMessage) {

        createCaseWarningMessages.add(createCaseWarningMessage);
    }

    @Override
    public void removeExistingCaseCreationMessage() {
        createCaseWarningMessages.clear();
    }
}
