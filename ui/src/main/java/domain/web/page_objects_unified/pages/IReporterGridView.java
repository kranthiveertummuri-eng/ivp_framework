package domain.web.page_objects_unified.pages;

import java.util.List;

public interface IReporterGridView {

    IReporterGridView verifyReporterNameText(String ReporterName);

    IReporterGridView clickReporterNewButton();

    IReporterGridView clickReporterGridLink(String gridLink);

    IReporterGridView clickReporterGridEditIcon(String gridLink);

    IReporterGridView clickReporterGridDeleteIcon(String gridLink);

    IReporterGridView clickReorderButton();

    IReporterGridView clickReorderSaveButton();

    IReporterGridView clickReorderCancelButton();

    IReporterGridView performReorderingReporterReorders(String[] linkVal, String reorderOption);

    IReporterGridView verifyReporterReorderList(List<String> reorderValues);

    List<String> getReporterReorderList();
}
