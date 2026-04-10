package domain.web.featuresimpl.caseintake.queryletter;

import data.constans.UIStrings;
import data.models.caseintake.QueryLetterBodyDto;
import data.models.caseintake.QueryLetterComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyQueryLetterBodyDetailsFeature implements Feature {
    private final QueryLetterBodyDto queryLetterBodyDto;

    public VerifyQueryLetterBodyDetailsFeature(QueryLetterBodyDto queryLetterBodyDto) {
        this.queryLetterBodyDto = queryLetterBodyDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage().clickFirstQueryLetterInSidePanel();
        if (Objects.nonNull(queryLetterBodyDto.getColumnNames()))
            UnifiedPageFactory.getQueryLetterFullView()
                    .verifyTableColumnNameInEmailBody(queryLetterBodyDto.getTableName(), queryLetterBodyDto.getColumnNames());

        if (Objects.nonNull(queryLetterBodyDto.getCaseTableProduct()))
            UnifiedPageFactory.getQueryLetterFullView()
                    .verifyTableRowValueInEmailBody(UIStrings.CASE,UIStrings.PRODUCT, queryLetterBodyDto.getCaseTableProduct());

        if (Objects.nonNull(queryLetterBodyDto.getCaseTableAdverseEvent()))
            UnifiedPageFactory.getQueryLetterFullView()
                    .verifyTableRowValueInEmailBody(UIStrings.CASE,UIStrings.ADVERSE_EVENTS, queryLetterBodyDto.getCaseTableAdverseEvent());

        if (Objects.nonNull(queryLetterBodyDto.getCaseTableRecordNumber()))
            UnifiedPageFactory.getQueryLetterFullView()
                    .verifyTableRowValueInEmailBody(UIStrings.CASE,UIStrings.RECORD_NUMBER, queryLetterBodyDto.getCaseTableRecordNumber());

        if (Objects.nonNull(queryLetterBodyDto.getColumnLabels()))
            UnifiedPageFactory.getQueryLetterFullView()
                    .verifyTableLabelNameInEmailBody(queryLetterBodyDto.getTableName(),queryLetterBodyDto.getColumnLabels());
    }
}
