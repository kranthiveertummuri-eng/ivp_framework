package domain.web.pageobjects.pages.caseprocessing.caserecordpage;

import data.dto.RecordPageHeaderDto;

import java.util.List;

public interface ICPRecordPageHeader {

    ICPRecordPageHeader verifyCaseNumber(String expectedCaseNumber);

    ICPRecordPageHeader verifyBusinessUnit(String expectedBusinessUnit);

    ICPRecordPageHeader verifyOwner(String expectedOwner);

    ICPRecordPageHeader verifyPathComponentTexts(List<String> expectedTexts);

    ICPRecordPageHeader verifyCPRecordPageHeaderFields(RecordPageHeaderDto recordPageHeaderDto);
}
