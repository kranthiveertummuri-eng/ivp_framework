package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import synapsert.models.TestArtifactsCollection;

import java.io.File;

public class DownloadSummaryReportAndUploadToJiraFeature implements Feature {

    private final String jiraId;

    public DownloadSummaryReportAndUploadToJiraFeature(String jiraId) {
        this.jiraId = jiraId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        File summaryReport = CaseProcessingPageFactory
                .getCaseProcessingComponents()
                .downloadSummaryReport();
        TestArtifactsCollection.addingArtifact(jiraId, summaryReport.getName());
    }
}