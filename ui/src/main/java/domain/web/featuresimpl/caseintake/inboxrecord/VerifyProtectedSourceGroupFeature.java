package domain.web.featuresimpl.caseintake.inboxrecord;


import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.io.File;
import java.util.List;

import static utils.FileUtil.getFileType;
import static utils.WaitUtils.waitForSpinnerToDisappear;


@Deprecated
public class VerifyProtectedSourceGroupFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SourceGroup group;
    private final List<File> files;
    private IInboxItemRecordPage page;


    public VerifyProtectedSourceGroupFeature(InboxComponentModel model, SourceGroup group, List<File> files) {
        this.model = model;
        this.group = group;
        this.files = files;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        switchDocumentToProtected(0);
        waitForSpinnerToDisappear(30000);
        page.getSourceGroupsComponent()
                .expandSourceGroup(group)
                .addFile(group)
                .verifyDocumentPresentInSourceGroup(group, files.get(0).getName(), false)
                .selectDocumentFromMultiSelectDropdown(group,files.get(1).getName());
        switchDocumentToProtected(1);
        waitForSpinnerToDisappear(30000);
        page.getSourceGroupsComponent()
                .save()
                .verifyErrorMessage("Source Group shouldn't contain Protected Source document")
                .addFile(group)
                .selectDocumentFromMultiSelectDropdown(group,files.get(2).getName())
                .save()
                .verifyFileExists(group, files.get(2).getName(),true);
        switchDocumentToProtected(2);
        waitForSpinnerToDisappear(30000);
        page.getSourceGroupsComponent()
                .verifyFileExists(group, files.get(2).getName(),false);
    }

    public void switchDocumentToProtected(int index) {
        SDTableFeature sdTableFeature = new SDTableFeature(getSDModel (files.get(index)));
        sdTableFeature.clickOnProtectedToggle(files.get(index).getName());

    }

    private SDDto getSDModel(File file) {
        return SDDto.builder()
                .fileName(file.getName())
                .storageFileType(getFileType(file.getName()))
                .build();
    }
}
