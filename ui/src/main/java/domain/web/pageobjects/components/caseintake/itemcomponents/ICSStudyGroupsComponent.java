package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IStudyOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.ICaseStudyGroupFullView;

import java.util.List;

public interface ICSStudyGroupsComponent {

    IStudyOverlay openStudyGroupOverlay();

    ICSStudyGroupsComponent verifyTableColumns(List<String> columns);

    ICSStudyGroupsComponent verifyCodedStatus(Row row, boolean isValid);

    ICaseStudyGroupFullView openRelatedRecord(Row row);
}
