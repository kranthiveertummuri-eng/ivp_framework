package domain.web.pageobjects.components.caseSubmission;

import java.util.List;
import java.util.Map;


public interface INewPicklist<T> {

    T newSelectItem(Map<String, Boolean> items);

    T saveSelection();

    INewPicklist<T> verifyValueAccessibleToSelect(String value);

    INewPicklist<T> verifyValueSelected(String value);

    List<String> getAssignmentGroupList();
}
