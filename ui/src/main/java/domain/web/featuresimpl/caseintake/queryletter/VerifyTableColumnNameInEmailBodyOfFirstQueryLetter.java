package domain.web.featuresimpl.caseintake.queryletter;

import data.constans.UIStrings;
import data.dto.QueryLetterWidgetDto;
import data.models.caseintake.QueryLetterComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.ArrayList;
import java.util.List;

public class VerifyTableColumnNameInEmailBodyOfFirstQueryLetter implements Feature {

    private final List<String> patientColumnName;
    private final String ColumnName;
    public VerifyTableColumnNameInEmailBodyOfFirstQueryLetter(String ColumnName,List<String> patientColumnName)
    {
        this.ColumnName=ColumnName;
        this.patientColumnName=patientColumnName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickFirstQueryLetterInSidePanel()
                .verifyTableColumnNameInEmailBody(ColumnName, patientColumnName);

    }

}
