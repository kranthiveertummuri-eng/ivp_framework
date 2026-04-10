package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class ProductHistoryFullViewEdit implements IProductHistoryFullViewEdit {

    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    private final SelenideElement stDate = parent.$$("label").findBy(text("Start Date")).parent().$x(".//input");
    private final SelenideElement endDate = parent.$$("label").findBy(text("End Date")).parent().$x(".//input");

    private final SelenideElement prodNameRepo = parent.$$("label").findBy(text("Product Name As Reported")).parent().$x(".//input");
    private final SelenideElement indicateAsRepo = parent.$$("label").findBy(text("Indication As Reported")).parent().$x(".//input");
    private final SelenideElement reactAsRepo = parent.$$("label").findBy(text("Reaction As Reported")).parent().$x(".//input");

    private final SelenideElement comments = parent.$$("label").findBy(text("Comments")).parent().$x(".//textarea[contains(@name, 'Comment_EN')]");


    @Override
    public IProductHistoryFullViewEdit selectStartDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Start_Date", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Start_Date", nfValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();

    }

    @Override
    public IProductHistoryFullViewEdit setStartDate(String startDateValue) {
        stDate.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(startDateValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit selectEndDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("End_Date", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("End_Date", nfValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();

    }

    @Override
    public IProductHistoryFullViewEdit setEndDate(String endDateValue) {
        endDate.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(endDateValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit checkEndDateFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "End_Date__c");
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit selectContinuing(String continuingValue) {
        getCaseProcessingComponents(parent, "Continuing", this).selectItem(continuingValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit selectProductNameAsReportedNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Product_Name_As_Reported", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Product_Name_As_Reported", nfValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();

    }

    @Override
    public IProductHistoryFullViewEdit setProductNameAsReported(String prodNameRepoValue) {
        prodNameRepo.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(prodNameRepoValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit checkProductNameFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Product Name");
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit checkGenericNameFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Generic Name");
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit setIndicationAsReported(String indicatAsRepoValue) {
        indicateAsRepo.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(indicatAsRepoValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit checkIndicationMedDRALLTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Indication - MedDRA LLT");
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit checkIndicationMedDRAPTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Indication - MedDRA PT");
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit setReactionAsReported(String reactAsRepoValue) {
        reactAsRepo.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(reactAsRepoValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit checkReactionMedDRALLTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Reaction - MedDRA LLT");
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit checkReactionMedDRAPTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Reaction - MedDRA PT");
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }

    @Override
    public IProductHistoryFullViewEdit setComments(String commentValue) {
        comments.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(commentValue);
        return UnifiedPageFactory.getProductHistoryFullViewEditPage();
    }


}
