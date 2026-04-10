package domain.web.pageobjects.overlays.caseprocessing;

import data.dto.LocalImputabilityAssessmentFieldsBooleanDto;
import data.models.caseprocessing.LocalImputabilityAssessmentComponentModel;
import domain.web.page_objects_unified.pages.ILocalPacketView;

public interface IImputabilityAssessmentOverlay {

    IImputabilityAssessmentOverlay AddAllMandatoryFields(LocalImputabilityAssessmentComponentModel model);

    IImputabilityAssessmentOverlay setEvent(String value);

    IImputabilityAssessmentOverlay setProduct(String value);

    IImputabilityAssessmentOverlay setChronology(String value);

    IImputabilityAssessmentOverlay setSemiology(String value);

    IImputabilityAssessmentOverlay setBibliography_Extrinsic_Accountability(String value);

    IImputabilityAssessmentOverlay setImputabilityScore(String value);

    ILocalPacketView clickSaveButton();

    IImputabilityAssessmentOverlay verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled);

    IImputabilityAssessmentOverlay verifyIfFieldsAreEnabled(LocalImputabilityAssessmentFieldsBooleanDto fieldsDto);

    ILocalPacketView clickCancelButton();
}
