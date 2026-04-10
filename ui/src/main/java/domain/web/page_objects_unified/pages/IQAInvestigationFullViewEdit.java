package domain.web.page_objects_unified.pages;

import data.models.caseintake.QAInvestigationComponentModel;

public interface IQAInvestigationFullViewEdit {

    IQAInvestigationFullViewEdit clickQAInvestigationNewButton();

    IQAInvestigationFullViewEdit clickQAInvestigationGridLink(String gridLink);

    IQAInvestigationFullViewEdit clickQAInvestigationGridEditIcon(String gridLink);

    IQAInvestigationFullViewEdit clickQAInvestigationGridDeleteIcon(String gridLink);

    IQAInvestigationFullViewEdit clickQAInvestigationSaveButton();


    IQAInvestigationFullViewEdit selectInvestigationType();

    IQAInvestigationFullViewEdit selectInvestigationStatus(String value);

    IQAInvestigationFullViewEdit setQaReceivedDate(String date);

    IQAInvestigationFullViewEdit setBatchLot(String batchLot);

    IQAInvestigationFullViewEdit selectBatchLotTestedCB(boolean isChecked);

    IQAInvestigationFullViewEdit selectWithinSpecifications(String value);

    IQAInvestigationFullViewEdit setBatchLotResults(String batchLot);

    IQAInvestigationFullViewEdit setQAInvestigationResultDate(String date);

    IQAInvestigationFullViewEdit setQAInvestigationResults(String value);

    IQAInvestigationFullViewEdit setPQCNumber(String value);

    IQAInvestigationFullViewEdit setQAConclusion(String value);

    IQAInvestigationFullViewEdit fillQaInvestigationFields(QAInvestigationComponentModel qaInvestigationModel);
}
