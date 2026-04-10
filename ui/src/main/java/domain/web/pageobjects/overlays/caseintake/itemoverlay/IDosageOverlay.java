package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import java.time.LocalDate;

public interface IDosageOverlay {

    IDosageOverlay addStartDate(LocalDate startDate);
    IDosageOverlay addEndDate(LocalDate endDate);
    IDosageOverlay addDosageText(String dosageText);
    IDosageOverlay addDose(String dose);
    IDosageOverlay selectDoseUnit(String doseUnit);

    IDosageOverlay selectRouteOfAdministration(String route);

    IDosageOverlay selectFrequency(String frequency);

    IDosageOverlay selectParentRouteOfAdministration(String route);

    void saveDosageInformation();
    void cancelDosageInformation();
    IDosageOverlay closeDosageInfo();
    IDosageOverlay verifyDosage(String recordName);
    IDosageOverlay verifyROA(String recordName);
    IDosageOverlay verifyParentROA(String recordName);
}
