package domain.web.pageobjects.pages;

import domain.web.page_objects_unified.overlays.CPJDrugBrowserOverlay;
import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.page_objects_unified.pages.CaseDetails;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.pageobjects.components.caseprocessing.CaseProcessingComponents;
import domain.web.pageobjects.components.caseprocessing.ICaseProcessingComponents;
import domain.web.pageobjects.pages.caseprocessing.CPProductFullView;
import domain.web.pageobjects.pages.caseprocessing.ICPProductFullView;
import org.openqa.selenium.support.PageFactory;

import static domain.web.pageobjects.pages.PageFactory.wrap;


public class CaseProcessingPageFactory extends PageFactory {
    public static <T> ICaseDetails getCaseDetailsPage() {
        return wrap(new CaseDetails(), ICaseDetails.class);
    }
    public static ICPProductFullView getCPProductFullView() {
        return wrap(new CPProductFullView(), ICPProductFullView.class);
    }

    public static ICaseProcessingComponents getCaseProcessingComponents() {
        return wrap(new CaseProcessingComponents(), ICaseProcessingComponents.class);
    }
    public static ICPJDrugBrowserOverlay getCPJDrugBrowserOverlay() {
        return wrap(new CPJDrugBrowserOverlay(), ICPJDrugBrowserOverlay.class);
    }
}

