package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDosageOverlay;
import data.models.caseintake.DosageComponentModel;

public interface IDosageInformationComponent extends ExpandableSection{
    IDosageInformationComponent verifyDosageInformationRecords(int records);
    IDosageOverlay editRow(DosageComponentModel productModel);

    IDosageOverlay clickOnRecord(String record);

    IDosageOverlay clickOnRecord(int record);
}
