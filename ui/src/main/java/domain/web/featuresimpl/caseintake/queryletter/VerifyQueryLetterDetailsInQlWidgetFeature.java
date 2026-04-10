package domain.web.featuresimpl.caseintake.queryletter;

import data.constans.UIStrings;
import data.dto.QueryLetterWidgetDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyQueryLetterDetailsInQlWidgetFeature implements Feature {
    private final QueryLetterWidgetDto queryLetterWidgetDto;

    public VerifyQueryLetterDetailsInQlWidgetFeature(QueryLetterWidgetDto queryLetterWidgetDto) {
        this.queryLetterWidgetDto = queryLetterWidgetDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (!Objects.isNull(queryLetterWidgetDto.getStatus()))
            UnifiedPageFactory.getCaseDetailsPage().verifyQueryLetterStatusInQlWidget(queryLetterWidgetDto.getLetterId(), queryLetterWidgetDto.getStatus());
        if (Objects.nonNull(queryLetterWidgetDto.getTimestamp()))
            UnifiedPageFactory.getCaseDetailsPage().verifyQueryLetterTimestampInQlWidget(queryLetterWidgetDto.getLetterId(), queryLetterWidgetDto.getTimestamp());
        if (Objects.nonNull(queryLetterWidgetDto.getSender()))
            UnifiedPageFactory.getCaseDetailsPage().verifyQueryLetterSenderInQlWidget(queryLetterWidgetDto.getLetterId(), queryLetterWidgetDto.getSender());
    }
}
