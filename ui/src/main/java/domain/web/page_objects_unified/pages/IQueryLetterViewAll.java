package domain.web.page_objects_unified.pages;

import java.util.List;

public interface IQueryLetterViewAll {
    IQueryLetterViewAll verifyQueryLetterGridColumns(List<String> queryLetterGridColumns);

    IQueryLetterViewAll verifyLetterIdColumnValues(List<String> letterIdColumnValues);

    IQueryLetterViewAll verifyQueryLetterRecordCounts(int queryLetterCount);
}
