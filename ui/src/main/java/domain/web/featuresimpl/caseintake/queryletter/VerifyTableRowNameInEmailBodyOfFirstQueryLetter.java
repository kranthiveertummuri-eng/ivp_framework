package domain.web.featuresimpl.caseintake.queryletter;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyTableRowNameInEmailBodyOfFirstQueryLetter implements Feature {

    private final List<String> patientColumnName;
    private final String tableName;
         public VerifyTableRowNameInEmailBodyOfFirstQueryLetter(String tableName,List<String> patientColumnName)
    {
        this.tableName=tableName;
        this.patientColumnName=patientColumnName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickFirstQueryLetterInSidePanel()
                .verifyTableColumnNameInEmailBody(tableName, patientColumnName);

    }

}
