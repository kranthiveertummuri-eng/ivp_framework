package domain.web.page_objects_unified.pages;

public interface ICauseOfDeathAutopsyFullView {

    ICauseOfDeathAutopsyFullView verifyCauseOfDeathAutopsyResult(String deathAutopsyResultValue);

    ICauseOfDeathAutopsyFullView verifyDescriptionAsReported(String descriptionValue);

    ICauseOfDeathAutopsyFullView verifyMedDRALLTField(String medDRALLTValue);

    ICauseOfDeathAutopsyFullView verifyMedDRAPTField(String medDRAPTValue);


}
