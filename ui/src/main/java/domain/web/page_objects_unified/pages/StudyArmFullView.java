package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.enums.InterfaceLanguage;
import data.sobjectfields.StudyArmFields;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import org.testng.Assert;
import utils.DateUtil;
import utils.TestContext;
import utils.TimeUtils;

import java.util.List;

import static com.codeborne.selenide.Selenide.$x;
import static utils.LocalizationUtils.translate;

public class StudyArmFullView implements IStudyArmFullView {
    private final SelenideElement parent = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')]");
    GridComponent gridComponent = new GridComponent(parent);
    FullViewComponent fullViewComponent = new FullViewComponent(parent);

    private final static String ACTIVE_LABEL_JAPANESE = "有効";

    @Override
    public IStudyFullViewEdit clickEditButtonStudyArm() {
        new FullViewComponent(Selenide.$x("//p[contains(@id, 'IVPBASE__CSR_Study_Arm__')]")).clickComponentEdit();
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyArmFullView verifyColumnsInGrid(String labelName, List<String> list) {
        UnifiedPageFactory.getStudyFullView().verifyColumnsInGrid(labelName, list);
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyArmFullView verifyStudyArmGridContainsItem(String gridName, String Product) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(gridName, Product));
        Assert.assertTrue(gridComponent.checkIfRowWithExactTextExists(gridName, Product));
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyFullView verifyDateFormatOfUnblindingDateField() {
        String date = gridComponent.getCellText(RelatedList.STUDY_PRODUCTS.getText(), "Unblinded", "Unblinding Date");
        new DateUtil().DateFormatValidate("dd-MMM-yyyy", date);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyArmFullView verifyThatStudyArmNameFieldIsPresent() {
        Assert.assertNotNull(fullViewComponent.getFieldText(translate(StudyArmFields.STUDY_ARM_NAME_EN.getLabel())));
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyArmFullView verifyThatStudyArmStageFieldIsPresent() {
        Assert.assertTrue(fullViewComponent.checkIfFieldExists(translate(StudyArmFields.STUDY_ARM_STAGE.getLabel())));
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyArmFullView verifyThatStudyArmPhaseFieldIsPresent() {
        Assert.assertTrue(fullViewComponent.checkIfFieldExists(translate(StudyArmFields.STUDY_ARM_PHASE.getLabel())));
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyArmFullView verifyThatBlindingTypeFieldIsPresent() {
        Assert.assertTrue(fullViewComponent.checkIfFieldExists(translate(StudyArmFields.BLINDING_TYPE.getLabel())));
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyArmFullView verifyThatStartDateFieldIsPresent() {
        Assert.assertTrue(fullViewComponent.checkIfFieldExists(StudyArmFields.START_DATE));
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyArmFullView verifyThatEndDateFieldIsPresent() {
        Assert.assertTrue(fullViewComponent.checkIfFieldExists(StudyArmFields.END_DATE));
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyArmFullView verifyThatActiveFieldIsPresent() {
        String label = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE
                ? ACTIVE_LABEL_JAPANESE
                : translate(StudyArmFields.ACTIVE.getLabel());
        Assert.assertTrue(fullViewComponent.checkIfFieldExists(label));
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyArmFullView verifyThatCodedFieldIsPresent() {
        Assert.assertTrue(fullViewComponent.checkIfFieldExists(translate(StudyArmFields.CODED.getLabel())));
        return UnifiedPageFactory.getStudyArmFullView();
    }

    // Study Products related list
    @Override
    public IProductFullView clickOnStudyProductInGrid(String productNameAsReported) {
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.STUDY_PRODUCTS.getText(), productNameAsReported);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IStudyArmFullView verifyStudyProductEncoding(String productNameAsReported, boolean shouldBeEncoded) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextHasEncodedCell(translate(RelatedList.STUDY_PRODUCTS.getText()), productNameAsReported) == shouldBeEncoded);
        Assert.assertEquals(gridComponent.checkIfRowWithTextHasEncodedCell(translate(RelatedList.STUDY_PRODUCTS.getText()), productNameAsReported), shouldBeEncoded);
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyArmFullView verifyStudyProductBlindingStatus(String productName, String blindingStatus) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getCellTextByPartialColumnName(translate(RelatedList.STUDY_PRODUCTS.getText()), productName, translate("Blinding Status"))
                .equals(blindingStatus));
        Assert.assertEquals(gridComponent.getCellTextByPartialColumnName(translate(RelatedList.STUDY_PRODUCTS.getText()), productName, translate("Blinding Status")),
                blindingStatus);
        return UnifiedPageFactory.getStudyArmFullView();
    }

}
