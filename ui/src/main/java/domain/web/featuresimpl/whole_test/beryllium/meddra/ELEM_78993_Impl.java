package domain.web.featuresimpl.whole_test.beryllium.meddra;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IMeddraBrowserSectionOverlay;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import org.testng.annotations.Listeners;
import utils.JavaScriptFunction;

import static utils.WaitUtils.waitForSpinnerToDisappear;

@Listeners(utils.TestListener.class)
public class ELEM_78993_Impl implements Feature {
    IMeddraBrowserSectionOverlay meddraBrowserSectionOverlay = UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    IMedDRABrowserOverlay medDraBrowserOverlay = CaseIntakePageFactory.getMedDRABrowserOverlay();


    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseProcessingPageFactory.getCaseDetailsPage()
                .clickNewEvent();
        meddraBrowserSectionOverlay.clickMedDRASearchButton()
                .selectHierarchyName("PT")
                .fillSearchTerm("Fever neonatal")
                .clickOnSearchButton();
        waitForSpinnerToDisappear();
        meddraBrowserSectionOverlay.selectPTValue()
                .selectLLTValue()
                .selectSecondarySynonymsValue()
                .clickOnSelectButton()
                .verifyMedDRAHierarchyValuesbyFieldName("SOC","Pregnancy, puerperium and perinatal conditions")
                .verifyMedDRAHierarchyValuesbyFieldName("HLGT","Neonatal and perinatal conditions")
                .verifyMedDRAHierarchyValuesbyFieldName("HLT","Newborn complications NEC")
                .verifyMedDRAHierarchyValuesbyFieldName("PT","Fever neonatal")
                .verifyMedDRAHierarchyValuesbyFieldName("LLT","Fever neonatal");
        medDraBrowserOverlay.clickConfirmButton()
                .verifyEncodeSuccess();
        UnifiedPageFactory.getEventFullViewEdit()
                .clickOnSaveButton()
                .clickOnEventInGrid("Fever neonatal");
        Selenide.sleep(1000);
        waitForSpinnerToDisappear();
        meddraBrowserSectionOverlay.verifyEventasReported("Fever neonatal")
                .verifyEventMedDRASOC("Pregnancy, puerperium and perinatal conditions")
                .verifyEventMedDRAHLGT("Neonatal and perinatal conditions")
                .verifyEventMedDRAHLT("Newborn complications NEC")
                .verifyEventMedDRAPT("Fever neonatal")
                .verifyEventMedDRALLT("Fever neonatal");

    }
}
