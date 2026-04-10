package domain.web.pageobjects.pages.caseintake.intakeDashboard;

import java.util.List;

public interface IIntakeDashboardPage {
    IIntakeDashboardPage verifyIntakeDashboardText();

    IIntakeDashboardPage verifyIntakeDashboardTexts(List<String> fields);
}
