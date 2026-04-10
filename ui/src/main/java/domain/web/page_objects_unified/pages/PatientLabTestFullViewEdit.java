package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.sobjectfields.PatientLabTestFields;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$;

public class PatientLabTestFullViewEdit implements IPatientLabTestFullViewEdit {
    private SelenideElement parent = $("div.slds-modal__content.slds-p-around--medium");
    private SelenideElement medDRASearchButton = parent.$x(".//button[@title='" + LocalizationUtils.translate("MedDRA Launcher") + "']");
    private FullViewEditComponent formUtils = new FullViewEditComponent(parent);

    @Override
    public IPatientLabTestFullViewEdit setLabTestReported(String labTestReported) {
        formUtils.setValueToInputField(PatientLabTestFields.LAB_TEST_REPORTED, labTestReported);
        return UnifiedPageFactory.getPatientLabTestFullViewEdit();
    }

    @Override
    public IPatientLabTestFullViewEdit setLabTestReportedAndPressEnter(String labTestReported) {
        formUtils.setValueToInputFieldAndPressEnter(PatientLabTestFields.LAB_TEST_REPORTED, labTestReported);
        return UnifiedPageFactory.getPatientLabTestFullViewEdit();
    }

    @Override
    public IPatientLabTestFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(formUtils.checkIfEncodedSuccessfullyMessageExist());
        formUtils.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getPatientLabTestFullViewEdit();
    }

    @Override
    public IPatientLabTestFullViewEdit verifyLabTestReported(String labTestReported) {
        TimeUtils.tryWaitUntil(() -> labTestReported.equals(formUtils.getFieldInputText(PatientLabTestFields.LAB_TEST_REPORTED)));
        Assert.assertEquals(formUtils.getFieldInputText(PatientLabTestFields.LAB_TEST_REPORTED), labTestReported);
        return UnifiedPageFactory.getPatientLabTestFullViewEdit();
    }

    @Override
    public IPatientLabTestFullViewEdit verifyLabTestMedDraLLT(String medDraLLT) {
        TimeUtils.tryWaitUntil(() -> medDraLLT.equals(formUtils.getFieldMedDraText(LocalizationUtils.translate(UIStrings.LAB_TEST_MED_DRA_LLT))));
        Assert.assertEquals(formUtils.getFieldMedDraText(LocalizationUtils.translate(UIStrings.LAB_TEST_MED_DRA_LLT)), medDraLLT);
        return UnifiedPageFactory.getPatientLabTestFullViewEdit();
    }

    @Override
    public IPatientLabTestFullViewEdit verifyLabTestMedDraPT(String medDraPT) {
        TimeUtils.tryWaitUntil(() -> medDraPT.equals(formUtils.getFieldMedDraText(LocalizationUtils.translate(UIStrings.LAB_TEST_MED_DRA_PT))));
        Assert.assertEquals(formUtils.getFieldMedDraText(LocalizationUtils.translate(UIStrings.LAB_TEST_MED_DRA_PT)), medDraPT);
        return UnifiedPageFactory.getPatientLabTestFullViewEdit();
    }
}

