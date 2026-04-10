package domain.web.page_objects_unified.overlays;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.codeborne.selenide.*;
import data.SystemProperties;
import data.constans.UIStrings;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.pages.IStudyFullView;
import domain.web.page_objects_unified.pages.IStudyFullViewEdit;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.OverlaysComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.Reporter;
import reporting.ExtentReports.ExtentTestManager;
import utils.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.LocalizationUtils.translate;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.TimeUtils.waitABit;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class StudyOverlay implements IStudyOverlay {

    private final SelenideElement studyBrowserParent = ACTIVE_WINDOW_PARENT;
    private final SelenideElement parent = $x("//div[contains(@class, 'modal-body') or contains(@class,'" + SystemProperties.NAMESPACE_CI + "CSRFormWrapper')  or @class = 'windowViewMode-maximized active lafPageHost']");
    SelenideElement productParent = $x("//article[contains(@class, 'IVPBASEStudyProducts')]");
    SelenideElement StartDate_Txt = $x("//input[contains(@name,'__Start_Date__c')]");
    SelenideElement protocolID_Txt = $x("//input[contains(@name,'__Study_Number__c')]");
    SelenideElement studyBrowserProtocolID = $x("(//div[contains(@class,'modal-body')])[2]//*[text()='Protocol ID']/parent::*//input");
    SelenideElement protocolID_Txt1 = studyBrowserParent.$x(".//*[text()='" + translate("Protocol ID") + "']/following-sibling::div/input");
    SelenideElement studyBrowserIcon = $x("//button[@title='Study Browser']");
    SelenideElement studyBrowserResultWindow = $("article." + SystemProperties.NAMESPACE_CORE + "StudyResultPanel." + SystemProperties.NAMESPACE_CORE + "StudyBrowser");
    SelenideElement selectStudyItem_Radio = studyBrowserResultWindow.$x(".//span[text()='" + translate("Select Item 1") + "']//parent::label");
    SelenideElement select_btn = $x("//button[text()='" + translate("Select") + "']");
    SelenideElement studyProductAdd = $x("//span[text()='Study Product(s)']//following::button[text()='Add']");
    SelenideElement warningMsg = $x("//div[@id='prompt-message-wrapper']//li");
    SelenideElement warningCloseBtn = $x("//button[text()='" + translate("Close") + "']");
    SelenideElement warningOKBtn = $x("//button[text()='OK']");
    private final SelenideElement studyProtocolxpath = $x("//input[contains(@name,'__Study_Number__c')]");
    SelenideElement deleteOnStudyProductSection = $x("//button[@title='WHO-ACI-002']/ancestor::td/parent::tr/td//button[@name='delete']");
    ElementsCollection blinding = $$x("//*[@data-label='Blinding Status']//lightning-base-formatted-text");
    SelenideElement searchButton = $$x("//button[@type='submit']").get(1);
    SelenideElement verifyPopUp = $x("//*[text()='Study Products: Ensure at least 1 study group and 1 study product are selected.']/ancestor::div/following-sibling::footer//button[text()='Close']");
    SelenideElement addGroup = $x("//button[@title='" + LocalizationUtils.translate("Add") + "']");
    SelenideElement addAllProduct = $x("//button[text()='" + LocalizationUtils.translate("Add All") + "']");
    SelenideElement addProduct = productParent.$x(".//button[text()='" + LocalizationUtils.translate("Add") + "']");
    SelenideElement pencilStartDate = $x("//*[text()='Edit Start Date']/ancestor::button");
    SelenideElement enterDate = $x("//input[@name='dt-inline-edit-dateLocal']");
    SelenideElement pencilEndDate = $x("//*[text()='Edit End Date']/ancestor::button");
    SelenideElement radioRunIN = $x("//*[text()='Run-In']/ancestor::tr/td[2]//span[2]");
    SelenideElement producttext = $x("//lightning-primitive-cell-factory[@data-label='Product Name']//lightning-base-formatted-text");
    SelenideElement studyProduct_footer = $$("label").findBy(text("Study Product(s)")).parent().sibling(0);
    SelenideElement protocolIdMessage = $x("//div[contains(@id,'Study_Number')]//li");
    SelenideElement btnInactiveStudiesExc = $x("//label[text()='" + translate("Inactive Studies") + "']//following::span[text()='" + translate("Exclude Inactive Studies") + "']");
    SelenideElement btnInactiveStudiesInc = $x("//label[text()='" + translate("Inactive Studies") + "']//following::span[text()='" + translate("Include Inactive Studies") + "']");
    SelenideElement warningInactiveStudies = $x("//*[text()='You are attempting to enter an intake for an inactive study/study arm']");
    SelenideElement btnStudyCaseEdit = $x("//span[text()='Study']//following::span[@title='Protocol ID']//following::button[@name='edit'][1]");
    SelenideElement saveButton = $x("//button[@type='submit']");
    SelenideElement warningInactiveStudiesIntake = $x("//*[text()='You are attempting to enter an intake for an inactive study/study arm']");
    SelenideElement warningInactiveStudiesCase = $x("//*[text()='You are attempting to enter a case for an inactive study/study arm']");
    SelenideElement studyArmInfoParent = $x("//section[@class='tabContent active']//div[@class='oneWorkspaceTabWrapper']");
    SelenideElement btnEditCase = $x("//*[contains(@id,'IVPBASE__CSR_Study')]//button[@title='Edit']");
    ElementsCollection totalRadioButton = $$x("//span[@class='slds-radio_faux']");
    public ArrayList<String> storedValue = new ArrayList<>();
    SelenideElement reloadMessage = $x("//*[contains(text(),'looking at a older version')]");
    SelenideElement reloadButton = $x("//button[text()='Reload']");
    private final OverlaysComponent overlaysComponent = new OverlaysComponent(studyBrowserParent);
    SelenideElement studyProducts_Pkt = $x("//*[@class='slds-select' and @name='picklist']");
    SelenideElement studyProductsAdd_Btn = $x("//article[@class='slds-card " + SystemProperties.NAMESPACE_CORE + "StudyProducts']//button[text()='" + LocalizationUtils.translate("Add") + "']");
    SelenideElement productsDropDownButton = $x(".//td[contains(@class,'showProducts')]//button");
    SelenideElement studyProductsSelect = $x(".//div[contains(@class, \"product-selector\")]//select");

    @Override
    public ArrayList<String> getStoredValue() {
        return storedValue;
    }

    @Override
    public IStudyOverlay verifyProductFormat(String productFullName) {
        String productName = UiStringUtils.getShortProductNameFromFullProductName(productFullName);
        String productNameStrengthWithUnit = UiStringUtils.getProductNameStrengthWithUnit(productFullName);
        String productFormulation = UiStringUtils.getProductFormulation(productFullName);
        Assert.assertEquals(productFullName, productName + " (" + productFormulation + ", " + productNameStrengthWithUnit + ")");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay storeFirstProductNameFromProductGrid() {
        String productName = new OverlaysComponent(productParent).getListOfColumnValues(LocalizationUtils.translate("Product Name")).get(0);
        TestContext.setProductName(productName);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay reloadTab() {
        if (reloadMessage.isDisplayed()) {
            warningCloseBtn.click();
            reloadButton.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
            Selenide.sleep(3000);
            saveButton.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
            Selenide.sleep(5000);
        }
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay StoreValue(String label) {
        Selenide.sleep(1000);
        JavaScriptFunction.waitForPageLoad();
        ElementsCollection unblindValue = $$x("//td[@data-label='" + label + "']//lightning-base-formatted-text");

        for (int i = 0; i < unblindValue.size(); i++) {
            Selenide.sleep(1000);
            storedValue.add(unblindValue.get(i).getText().toString());
            JavaScriptFunction.waitForPageLoad();
        }

        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyradiobuttonCount(int count) {
        JavaScriptFunction.waitForPageLoad();
        int size = totalRadioButton.size();
        totalRadioButton.shouldHave(CollectionCondition.sizeGreaterThan(count));
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyTitle(String title) {
        SelenideElement tabTitle = $x("//section[@class='tabContent active oneConsoleTab']//a[@tabindex='0' and @title='" + title + "']//span[2]");
        tabTitle.shouldBe(visible).shouldBe(enabled);
        String val = tabTitle.getText().toString().trim();
        Assert.assertEquals(val, title);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickGridSecondTime(String labelName, String fieldName) {
        SelenideElement editGridButton = $x("(//span[text()='" + labelName + "']//following::span[@title='" + fieldName + "']//following::button[@name='view'][1])[2]");
        editGridButton.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay closeOpenTabCP(String productId, int index) {
        SelenideElement closeTab = $x("(//button[@title='Close " + productId + "'])[" + index + "]");
        closeTab.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay closeOpenTab(String productId) {

        SelenideElement closeTab = $x("//button[contains(@title,'Close " + productId + "')]");
        closeTab.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay editButton(int index) {
        ElementsCollection editcoll = $$x("//button[@title='Edit']");
        boolean flag = false;
        for (int i = 0; i < editcoll.size(); i++) {
            Selenide.sleep(1000);
            if (editcoll.get(i).isDisplayed() && editcoll.get(i).isEnabled()) {
                int k = i + 1;
                SelenideElement btnEdit = $x("(//button[@title='Edit'])[" + k + "]");
                btnEdit.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
                flag = true;
            }
            if (flag == true) {
                break;
            }
        }
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickEdit() {
        new FullViewComponent($x("//article[contains(@class, 'slds-card')][.//*[contains(text(),'Study Information')]]")).clickComponentEdit();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay editGrid(String labelName, String fieldName) {
        Selenide.sleep(2000);
        SelenideElement editGridButton = $x("//span[text()='" + labelName + "']//following::span[@title='" + fieldName + "']//following::button[@name='view'][1]");
        editGridButton.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public ICaseDetails clickSaveButton() {
        waitForHTML();
        saveButton.should(exist,Duration.ofSeconds(25)).shouldBe(enabled,Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IStudyFullView clickSaveButtonAndGetToStudyFullView() {
        saveButton.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyOverlay studyCaseEdit() {
        Selenide.sleep(2000);

        btnStudyCaseEdit.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        Selenide.sleep(2000);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyInactiveStudiesWarning() {
        warningInactiveStudiesCase.shouldBe(visible);
        Reporter.log("Inactive studies Case ,Inactive Studies Warning for Case is showing");
        return UnifiedPageFactory.getStudyOverlay();

    }


    @Override
    public IStudyOverlay pressEnter() {
        protocolID_Txt.pressEnter();
        Selenide.sleep(15000);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay inactiveStudiesExc() {
        btnInactiveStudiesExc.shouldBe(visible);
        Reporter.log("Inactive studies ,Exclude Inactive Studies showing");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickInactiveStudiesToggleOn() {
        btnInactiveStudiesExc.shouldBe(visible).click();
        Reporter.log("Inactive studies ,Exclude Inactive Studies clicked");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickInactiveStudiesToggleOff() {
        btnInactiveStudiesInc.shouldBe(visible).click();
        Reporter.log("Inactive studies ,Include Inactive Studies clicked");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyInactiveStudiesToggleOn() {
        btnInactiveStudiesInc.shouldBe(visible);
        Reporter.log("Inactive studies ,Include Inactive Studies showing");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyInactiveStudiesToggleOff() {
        btnInactiveStudiesExc.shouldBe(visible);
        Reporter.log("Inactive studies ,Exclude Inactive Studies showing");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyInactiveStudiesWarningIntake() {
        warningInactiveStudiesIntake.shouldBe(visible);
        Reporter.log("Inactive studies Intake ,Inactive Studies Warning for Intake is showing");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyInactiveStudiesWarningCase() {
        warningInactiveStudiesCase.shouldBe(visible);
        Reporter.log("Inactive studies Case ,Inactive Studies Warning for Case is showing");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyDeleteSuccessMessage() {
        SelenideElement deleteSuccessMessage = $x("//span[@class='toastMessage slds-text-heading--small forceActionsText' and text()='Delete Successful']");
        deleteSuccessMessage.shouldBe(visible);
        Reporter.log("Delete Study Arm ,Delete Successful message is displayed");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay addProduct() {
        JavaScriptFunction.waitForHTML();
        addProduct.shouldBe(exist, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getStudyOverlay();
    }
    @Override
    public IStudyOverlay verifyAddButtonIsEnabled() {
        addProduct.shouldBe(exist, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectStudyProduct(String studyProductName) {
        studyBrowserParent.$x(".//tr[.//*[text() = '" + studyProductName + "']]//input").scrollIntoView(INLINE_CENTER).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectStudyProducts(List<String> studyProductNames) {
        for (String studyProductName : studyProductNames) {
            selectStudyProduct(studyProductName);
        }
        return UnifiedPageFactory.getStudyOverlay();
    }
    @Override
    public IStudyOverlay removeStudyProducts(List<String> studyProductNames) {
        for (String studyProductName : studyProductNames) {
            removeStudyProduct(studyProductName);
        }
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay removeStudyProduct(String studyProductName) {
        studyBrowserParent.$x(".//tr[.//*[text() = '" + studyProductName + "']]//button[@name='delete']").scrollIntoView(INLINE_CENTER).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyIfStudyProductAreInSelectedGrid(List<String> studyProducts) {
        for (String studyProductName : studyProducts) {
            verifyIfStudyProductIsInSelectedGrid(studyProductName);
        }
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyIfStudyProductIsInSelectedGrid(String studyProductName) {
        studyBrowserParent.$x(".//tr[.//*[text() = '" + studyProductName + "']]//button[@name='delete']").scrollIntoView(INLINE_CENTER).shouldBe(exist);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay checkProductNameChangeButtonNotPresent() {
        productsDropDownButton.shouldNotBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay checkProductNameChangeButtonPresent() {
        productsDropDownButton.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay addProductUntilDropDownEnable(String blindingStatus) {
        productsDropDownButton.click(ClickOptions.usingJavaScript());
        ElementsCollection productToAddCount = $$x("//lightning-menu-item//a//span[contains(.,\" (\")]");
        List<String> productToAdd = productToAddCount.texts();
        for (String product : productToAdd) {
            changeBlindingStatus(blindingStatus);
            changeProductNameforUnblind(product);
            addProduct.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());

        }
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay addAllProduct() {
        Selenide.sleep(1000);
        waitForSpinnerToDisappear();
        addAllProduct.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectRunIn() {
        JavaScriptFunction.waitForPageLoad();
        radioRunIN.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verfiyStudyProductFooterContainsFrdSlash() {
        String studyProductFooter = studyProduct_footer.shouldBe(visible, Duration.ofSeconds(5)).getText();
        Pattern special = Pattern.compile("()/");
        Matcher hasSpecial = special.matcher(studyProductFooter);
        Assert.assertTrue(hasSpecial.find());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verfiyprotocolIdMessageandcolor(String message) {
        String studyProductmessage = protocolIdMessage.shouldBe(visible, Duration.ofSeconds(5)).getText();
        String messagecolor = protocolIdMessage.shouldBe(visible, Duration.ofSeconds(5)).getCssValue("color");
        Assert.assertEquals(message, studyProductmessage);
        Assert.assertEquals(messagecolor, "rgba(46, 132, 74, 1)");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectOpenLabelStudy(String protocolID) {
        overlaysComponent.selectRadioButtonByColumnAndValue(LocalizationUtils.translate(StudyOverlayFieldsList.BLINDING_TYPE.text), LocalizationUtils.translate(UIStrings.OPEN_LABEL));
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectStudyProtocolPhase(String protocolID, String protocolPhase) {
        JavaScriptFunction.waitForPageLoad();
        SelenideElement select_Study_RunIn_Radio = $x("//div[contains(@class, 'modal-body')] //*[text()='" + protocolPhase + "']/ancestor::tr//*[text()='" + protocolID + "']/ancestor::tr//span/label");
        select_Study_RunIn_Radio.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(10)).
                scrollIntoView(true).
                click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }


    @Override
    public IStudyOverlay selectBlindedStudy(String protocolID) {
        Selenide.sleep(2000);
        JavaScriptFunction.waitForPageLoad();
        SelenideElement select_Study_Blineded_Radio = $x("//div[contains(@class, 'modal-body')] //*[text()='" + translate("Double blinded") + "']/ancestor::tr//*[text()='" + protocolID + "']/ancestor::tr//span/label");
        select_Study_Blineded_Radio.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).
                scrollIntoView(true).
                click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectFirstStudyWithBlindingTypeEqualsOpenLabel() {
        overlaysComponent.selectRadioButtonByColumnAndValue(LocalizationUtils.translate(StudyOverlayFieldsList.BLINDING_TYPE.text), LocalizationUtils.translate("Open label"));
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectStudyByStudyArmName(String studyArmName) {
        overlaysComponent.selectRadioButtonByColumnAndValue(translate(UIStrings.STUDY_ARM_NAME), studyArmName);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectStudyProduct(String protocolID, String StudyArmName) {
        SelenideElement select_Study_Protocol_Radio =
                $x("//div[contains(@class, 'modal-body')] //*[text()='"+StudyArmName+"']/ancestor::td[@data-label='"+UIStrings.STUDY_ARM_NAME+"']/ancestor::tr //span/input");
        select_Study_Protocol_Radio.shouldBe(visible,Duration.ofSeconds(45)).shouldBe(enabled,Duration.ofSeconds(10)).
                scrollIntoView(true).
                execute(jsClick());
        return UnifiedPageFactory.getStudyOverlay();
    }


    @Override
    public IStudyOverlay verfiyStudyProductFooterStudyName(String studyName) {
        String studyProductFooter = studyProduct_footer.shouldBe(visible, Duration.ofSeconds(5)).getText();
        Assert.assertEquals(studyName, studyProductFooter);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public String getProductValue() {
        JavaScriptFunction.waitForPageLoad();
        String productName = producttext.shouldBe(visible).getText();
        return productName;
    }

    @Override
    public IStudyOverlay addGroup() {
        JavaScriptFunction.waitForPageLoad();
        addGroup.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay oneStudyGroupOneProduct() {
        waitForSpinnerToDisappear();
        verifyPopUp.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickSearchButton() {
        searchButton.shouldBe(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        waitForHTML();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay deleteStudyProduct() {
        SelenideElement deleteConfirm = $x("//button[@name='ok']");
        deleteOnStudyProductSection.should(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        deleteConfirm.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectStudyGroup(String number) {
        Selenide.sleep(5000);
        SelenideElement element = $x("//*[text()='Select Item " + number + "']");
        element.shouldBe(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyStudyPopupGridLinkOrder(List<String> list) {
        Selenide.sleep(5000);
        JavaScriptFunction.waitForPageLoad();
        ElementsCollection gridLinks = $$x("//div[@class='modal-body scrollable slds-modal__content slds-p-around--medium']//tr[@class='slds-line-height_reset']/th//span[@class='slds-truncate']");
        //gridLinks.get(4).shouldBe(visible,Duration.ofSeconds(10));
        ArrayList<String> list1 = new ArrayList<>();
        int count = gridLinks.size();
        for (int i = 0; i < count; i++) {
            if (!gridLinks.get(i).getText().trim().isBlank() || !gridLinks.get(i).getText().trim().isEmpty()) {
                list1.add(gridLinks.get(i).getText());
                System.out.println(gridLinks.get(i).getText());
            }
        }
        Assert.assertTrue(list1.equals(list));
        ExtentTestManager.getTest().createNode("Study Blinding Columns order check").pass("");
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay enterProtocolInBrowser(String id) {
        JavaScriptFunction.waitForHTML(); waitABit();
        studyBrowserProtocolID.shouldBe(visible,Duration.ofSeconds(20))
                .setValue(id);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clearProtocolInBrowser() {
        protocolID_Txt1.shouldBe(visible, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay enterProtocolID(String id) {
        protocolID_Txt.shouldBe(visible, Duration.ofSeconds(10)).setValue(id);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickStudyBrowser() {
        studyBrowserIcon.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        JavaScriptFunction.waitForPageLoad();
        Selenide.sleep(3000);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectStudyItemOne() {
        JavaScriptFunction.waitForPageLoad();
        selectStudyItem_Radio.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled, TimeUtils.TIMEOUT_XXL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay selectAnyStudyItem(String itemNumber) {
        Selenide.sleep(5000);
        SelenideElement selectRadio = $x("//span[text()='" + translate("Select Item") + " " + itemNumber + "']//parent::label");
        selectRadio.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickStudyBrowserSelectionBtn() {
        select_btn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).execute(jsClick());
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyFullViewEdit clickSelect() {
        select_btn.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyOverlay verifyBlindingStatusValue(String value1) {
        System.out.println(blinding.size());
        String value = blinding.get(0).shouldBe(visible, Duration.ofSeconds(10)).getText();
        Assert.assertEquals(value1, value);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyBlindingStatus2Value(String value1) {
        String value = blinding.get(0).shouldBe(visible, Duration.ofSeconds(10)).getText();
        Assert.assertEquals(value1, value);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyColumnValuebyIndex(String column, String value1, int index) {
        ElementsCollection columns = $$x("//*[@data-label='" + column + "']//lightning-base-formatted-text");
        String value = columns.get(index).shouldBe(visible, Duration.ofSeconds(10)).getText();
        Assert.assertEquals(value1, value);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay changeBlindingStatus(String value) {
        Selenide.sleep(2000);
        //SelenideElement BlindingStatus = $x("//td[contains(@class,'showBlindingStatus')]//lightning-button-menu");
        ElementsCollection BlindingStat = $$x("//td[contains(@class,'showBlindingStatus')]//lightning-button-menu");
        TimeUtils.tryWaitUntil(() -> BlindingStat.size() > 0);
        BlindingStat.get(0).scrollIntoView(true);
        Selenide.sleep(2000);
        //BlindingStatus.shouldBe(visible,Duration.ofSeconds(10)).shouldBe(enabled,Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        BlindingStat.get(BlindingStat.size() - 1).shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(500);
        ElementsCollection selectBlindingStatus = $$x("//span[text()='" + value + "']");
        selectBlindingStatus.get(selectBlindingStatus.size() - 1).shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        JavaScriptFunction.waitForPageLoad();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay changeBlindingStatus(String productName, String blindingStatus) {
        By row = By.xpath(".//tr[.//text()=\"" + productName + "\"]");
        By blindingStatusButton = By.xpath(".//td[contains(@class,'showBlindingStatus')]//lightning-button-menu");
        By blindingStatusOptionInDropDown = By.xpath(".//span[text()='" + translate(blindingStatus) + "']");

        for (int i = 0; i < 5; i++) {
            $(row).shouldBe(visible)
                    .$(blindingStatusButton).shouldBe(enabled)
                    .click(ClickOptions.usingJavaScript());
            if ($(row).$(blindingStatusOptionInDropDown).isDisplayed()) {
                $(row).$(blindingStatusOptionInDropDown).click(ClickOptions.usingJavaScript());
                break;
            }
        }
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay VerifyBlindingStatusValue(String expected) {
        SelenideElement BlindingStatus = $x("//td[contains(@class,'showBlindingStatus')]//lightning-button-menu");
        BlindingStatus.scrollIntoView(true);
        BlindingStatus.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        ElementsCollection coll = $$x("//div[@role='menu']//lightning-menu-item//span[@class='slds-truncate']");
        coll.forEach(e -> e.getText().contains(expected));
        coll.stream().filter(e -> e.getText().contains(expected));
        coll.forEach(e -> System.out.println(e.getText()));
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyBlindingStatusDropdownItems(String value) {
        Selenide.sleep(4000);
        ElementsCollection menuItems = $$x("//td[@class='showBlindingStatus']//span[@interop-menuitem_menuitem]");
        String[] ar = value.split(";");
        for (int i = 0; i < menuItems.size(); i++) {
            Assert.assertEquals("Option not present", menuItems.get(i).getText(), ar[i]);
        }
        JavaScriptFunction.waitForPageLoad();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyProductNameDropdownItems(String value) {
        Selenide.sleep(4000);
        ElementsCollection menuItems = $$x("//td[contains(@class,'showProduct')]//span[@interop-menuitem_menuitem]");
        String[] ar = value.split(";");
        for (int i = 0; i < menuItems.size(); i++) {
            Assert.assertEquals("Option not present", menuItems.get(i).getText(), ar[i]);
        }
        JavaScriptFunction.waitForPageLoad();
        return UnifiedPageFactory.getStudyOverlay();
    }


    @Override
    public IStudyOverlay changeProductNameforUnblindFirst(String value) {
        //Selenide.sleep(4000);
        SelenideElement productDrop = $x("(//td[contains(@class,'showProducts')]//button)[1]");
        productDrop.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(enabled, Duration.ofSeconds(40)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(500);
        ElementsCollection selectProductName = $$x("//span[text()='" + value + "']");
        selectProductName.get(selectProductName.size() - 1).shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        ElementsCollection coll = $$x("//div[@role='menu']//lightning-menu-item//span[@class='slds-truncate']");
        //coll.forEach(e->e.getText().contains(expected));
        coll.stream().filter(e -> !e.getText().contains(value));
        coll.forEach(e -> System.out.println(e.getText()));
        JavaScriptFunction.waitForPageLoad();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay changeProductNameforUnblind(String value) {
        Selenide.sleep(2000);
        //SelenideElement productDropDown = $x("//td[contains(@class,'showProducts')]//button");
        ElementsCollection productDrop = $$x("//td[contains(@class,'showProducts')]//button");
        productDrop.get(productDrop.size() - 1).shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(500);
        ElementsCollection selectProductName = $$x("//span[text()='" + value + "']");
        selectProductName.get(selectProductName.size() - 1).shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        JavaScriptFunction.waitForPageLoad();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay changeProductNameforUnblind(String productName, String newName) {
        By row = By.xpath(".//tr[.//text()=\"" + productName + "\"]");
        By productsDropDownButton = By.xpath(".//td[contains(@class,'showProducts')]//button");
        By productOptionInDropDown = By.xpath(".//span[text()='" + newName + "']");

        for (int i = 0; i < 5; i++) {
            $(row).shouldBe(visible)
                    .$(productsDropDownButton).shouldBe(enabled)
                    .click(ClickOptions.usingJavaScript());
            if ($(row).$(productOptionInDropDown).isDisplayed()) {
                $(row).$(productOptionInDropDown).click(ClickOptions.usingJavaScript());
                break;
            }
        }
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickStudyBrowserAddAllBtn() {
        Selenide.sleep(1000);
        JavaScriptFunction.waitForPageLoad();
        addAllProduct.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        JavaScriptFunction.waitForPageLoad();
        return UnifiedPageFactory.getStudyOverlay();
    }


    @Override
    public IStudyOverlay enterProtocolId(String StudyNum) {
        studyProtocolxpath.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled, TimeUtils.TIMEOUT_XL).sendKeys(StudyNum);
        return UnifiedPageFactory.getStudyOverlay();
    }


    @Override
    public IStudyOverlay clickCloseButton() {
        warningCloseBtn.shouldBe(visible).click();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyWarningMessage() {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode("Warning Message");
        extentTest.log(Status.INFO, "Warning Message::" + warningMsg.getText()).pass("Pass");
        //warningCloseBtn.shouldBe(visible,Duration.ofSeconds(10)).shouldBe(enabled,Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    public IStudyOverlay verifyWarningMessageNotDispaly() {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode("Warning Message");
        //extentTest.log(Status.INFO,"Warning Message::" + warningCloseBtn.getText()).pass("Pass");
        warningCloseBtn.shouldNotBe(visible);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay startDateOnStudyGroupOverlay(String value) {
        pencilStartDate.click(ClickOptions.usingJavaScript());
        enterDate.setValue(value);
        actions().pause(500).sendKeys(Keys.TAB);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay endDateOnStudyGroupOverlay(String value) {
        pencilEndDate.click(ClickOptions.usingJavaScript());
        enterDate.setValue(value);
        actions().pause(500).sendKeys(Keys.TAB);
        return UnifiedPageFactory.getStudyOverlay();
    }

    public IStudyOverlay verifyNoticeMessage(String message) {
        SelenideElement verifyMessage = $x("//*[contains(text(),'" + message + "')]");
        verifyMessage.shouldBe(visible, Duration.ofSeconds(10));
        warningOKBtn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyFieldWithLabel(String label, String value) {
        SelenideElement fieldToVerify = $x("//span[text()='" + label + "']//following-sibling::div/lightning-formatted-text[text()='" + value + "']");
        fieldToVerify.shouldBe(visible, Duration.ofSeconds(10));
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyValueByFieldName(String label, String value) {
        Assert.assertEquals(getValueByFieldName(label), value);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public String getValueByFieldName(String label) {
        SelenideElement field = $x("//div[contains(@class, 'modal-body')]//*[@data-label='" + label + "']//lightning-base-formatted-text");
        field.scrollIntoView("{inline: \"center\"}");
        return field.shouldBe(visible).getText();
    }

    @Override
    public IStudyOverlay verifyFieldLabelPresent(String label) {
        SelenideElement fieldToVerify = $x("//span[@class='slds-form-element__label' and text()='" + label + "'] | //label[@class='slds-form-element__label' and text()='" + label + "']");
        fieldToVerify.shouldBe(visible, Duration.ofSeconds(10));
        return UnifiedPageFactory.getStudyOverlay();
    }

    public IStudyOverlay verifyFieldsWithValues(String label, String value) {
        SelenideElement fieldToVerify = $x("//span[@class='slds-form-element__label' and text()='" + label + "'] | //label[@class='slds-form-element__label' and text()='" + label + "']");
        fieldToVerify.shouldBe(visible, Duration.ofSeconds(10));
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyItemNotPresentInProductNameDropdown(String value) {
        Selenide.sleep(4000);
        ElementsCollection menuItems = $$x("//td[contains(@class,'showProduct')]//span[@interop-menuitem_menuitem]");
        String[] ar = value.split(";");
        for (int i = 0; i < menuItems.size(); i++) {
            Assert.assertNotSame("Option is present but expected not present", menuItems.get(i).getText(), ar[i]);
        }
        JavaScriptFunction.waitForPageLoad();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickDeleteButtonByValue(String value) {
        SelenideElement fieldToVerify = $x("//lightning-base-formatted-text[text()='" + value + "']/ancestor::tr//button[@name='delete']");
        fieldToVerify.should(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(1000);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyValuesForColumn(String column, List<String> list) {
        SelenideElement parent = $x("//div[contains(@class,'modal-body')]");
        ElementsCollection elements = parent.$$x(".//*[@data-label='" + column + "']//lightning-base-formatted-text");
        elements.last().scrollIntoView("{inline: \"center\"}");
        elements.last().shouldBe(visible);
        elements.shouldBe(CollectionCondition.exactTexts(list));
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyStudyBrowserFormPresent() {
        SelenideElement studyBrowserForm = $x("//h2[text()='" + translate("Study Browser") + "']");
        studyBrowserForm.shouldBe(exist, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyStudyAutoEncodeFailureResultPopUpMessage(String message) {
        SelenideElement studyAutoEncodeFailureMessage = $x("//lightning-notice-content//lightning-formatted-text");
        studyAutoEncodeFailureMessage.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(exactText(message));
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay setProtocolId(String protocolId) {
        overlaysComponent.setValueToInputField(LocalizationUtils.translate(StudyOverlayFieldsList.PROTOCOL_ID.text), protocolId);
        return UnifiedPageFactory.getStudyOverlay();
    }
    @Override
    public IStudyOverlay selectStudyProductCheckBoxByProductName(String studyProductName) {
        overlaysComponent.selectCheckBoxByColumnAndValue(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__STUDY_BROWSER__STUDY_PRODUCTS.getLocalizedLabel(), studyProductName);
        return UnifiedPageFactory.getStudyOverlay();
    }


    private enum StudyOverlayFieldsList {
        PROTOCOL_ID("Protocol ID"),
        BLINDING_TYPE("Blinding Type");
        public final String text;

        StudyOverlayFieldsList(String text) {
            this.text = text;
        }

    }
}
