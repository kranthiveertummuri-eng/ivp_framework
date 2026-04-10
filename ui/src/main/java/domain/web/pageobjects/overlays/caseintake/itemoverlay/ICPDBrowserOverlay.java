package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import data.picklists.CountrySnowflake;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;

public interface ICPDBrowserOverlay {

    ICPDBrowserOverlay verifyCountryFilled(CountrySnowflake expectedCountry);

    IProductOverlay closeBrowser();

    ICPDBrowserOverlay clickSearchBtn(String nameType);

    ICPDBrowserOverlay selectFirstRecord();

    ICPDBrowserOverlay executeBrowserSearch();

    ICPDBrowserOverlay selectFirstProductWithName(String productName);

    ICPDBrowserOverlay clickSelectBtn();

    IProductSectionOverlay clickConfirmSelectionBtn();

    ICPDBrowserOverlay selectNameTypeDropdown(String nameType);

}
