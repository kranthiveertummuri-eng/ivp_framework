package domain.web.pageobjects.overlays.submissions.reportsubmission;

import domain.web.pageobjects.components.caseSubmission.INewPicklist;

import java.util.Map;

public interface ISearchOverlay<T> {

    INewPicklist<ISearchOverlay> pickList();

    T save();

    T cancel();

    ISearchOverlay<T> verifySearchOverlayOpened();

    ISearchOverlay<T> selectValue(String value);

    ISearchOverlay<T> setSearch(String value);
}
