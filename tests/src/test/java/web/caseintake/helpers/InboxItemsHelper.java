package web.caseintake.helpers;

import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.InboxModel;
import data.models.caseintake.InboxComponentModel;
import data.models.sfobjects.RecordModel;
import helpers.EnvironmentHelper;
import helpers.SOQLHelpers;
import lombok.Getter;
import lombok.extern.java.Log;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import repository.inbox.ConsumerInboxRecordDataRepo;
import utils.EmailUtils;
import utils.WaitUtils;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Log
public final class InboxItemsHelper {
    public static class InboxItem {
        @Getter
        private static List<String> inboxItemIDs = new ArrayList<>();

        public static InboxComponentModel createEmailInboxItemRealFlow(StorageFileName... storageFileName) {
            String subject = RandomString.make(10);
            new EmailUtils().sendEmailWithSubject(subject, storageFileName);
            System.out.printf("SUBJECT -- " + subject);
            WaitUtils.until(() -> SOQLHelpers.getInboxBySubject(subject, UserType.ADMIN), Duration.ofMinutes(3));
            return SOQLHelpers.getInboxBySubject(subject, UserType.ADMIN);
        }

        public static InboxComponentModel createEmailInboxItemRealFlow(String subject, StorageFileName... storageFileName) {
            new EmailUtils().sendEmailWithSubject(subject, storageFileName);
            WaitUtils.until(() -> SOQLHelpers.getInboxBySubject(subject, UserType.ADMIN), Duration.ofMinutes(3));
            return SOQLHelpers.getInboxBySubject(subject, UserType.ADMIN);
        }

        public static InboxComponentModel createEmailInboxItemRealFlowJP(StorageFileName... storageFileName) {
            String subject = RandomString.make(10);
            new EmailUtils().sendEmailWithSubject(EnvironmentHelper.ENV.getJpBuEmail(), subject, storageFileName);
            WaitUtils.until(() -> SOQLHelpers.getInboxBySubject(subject, UserType.JP_USER), Duration.ofMinutes(3));
            return SOQLHelpers.getInboxBySubject(subject, UserType.JP_USER);
        }
        public static InboxComponentModel createEmailInboxItemRealFlow(File... fileName) {
            String subject = RandomString.make(10);
            new EmailUtils().sendEmailWithSubject(EnvironmentHelper.ENV.getGlobalBUEmail(), subject, fileName);
            WaitUtils.until(() -> SOQLHelpers.findInboxBySourceDocName(fileName[0].getName().split("\\.")[0]), Duration.ofMinutes(3));
            return SOQLHelpers.findInboxBySourceDocName(fileName[0].getName().split("\\.")[0]);
        }


        public static InboxComponentModel createEmailInboxItemRealFlowWithSubject(String subject, File... fileName) {
            new EmailUtils().sendEmailWithSubject(EnvironmentHelper.ENV.getGlobalBUEmail(), subject, fileName);
            WaitUtils.until(() -> SOQLHelpers.findInboxBySourceDocName(fileName[0].getName().split("\\.")[0]), Duration.ofMinutes(3));
            return SOQLHelpers.findInboxBySourceDocName(fileName[0].getName().split("\\.")[0]);
        }

        public static InboxComponentModel createLiteratureEmailInboxItemRealFlow(File... fileName) {
            String subject = "Literature" + RandomString.make(10);
            new EmailUtils().sendEmailWithSubject(EnvironmentHelper.ENV.getLiteratureEmail(), subject, fileName);
            WaitUtils.until(() -> SOQLHelpers.getInboxBySubject(subject, UserType.LITERATURE_USER), Duration.ofMinutes(5));
            return SOQLHelpers.getInboxBySubject(subject, UserType.LITERATURE_USER);
        }

        public static InboxComponentModel createAS2InboxItem() {
            InboxModel model = new ConsumerInboxRecordDataRepo().getAS2InboxModel();
            inboxItemIDs.add(model.getId());
            return InboxComponentModel.builder()
                    .inboxItem(model.getName())
                    .id(model.getId())
                    .build();
        }

        public static InboxComponentModel createGlobalEmailInboxItem(String subject) {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getGlobalEmailInbox(subject);
            inboxItemIDs.add(inboxModel.getId());
            return InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
        }

        public static InboxComponentModel createGlobalAfricaEmailInboxItem() {
            return InboxComponentModel.builder()
                    .inboxItem(new ConsumerInboxRecordDataRepo().getGlobalAfricaEmailInbox().getName())
                    .build();
        }

        public static InboxComponentModel createGlobalAsiaEmailInboxItem() {
            return InboxComponentModel.builder()
                    .inboxItem(new ConsumerInboxRecordDataRepo().getGlobalAsiaEmailInbox().getName())
                    .build();
        }

        public static InboxComponentModel createAffiliateEmailInboxItem() {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getAffiliateEmailInbox();
            inboxItemIDs.add(inboxModel.getId());
            return InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
        }

        public static InboxComponentModel createGlobalEmailInboxItem() {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getGlobalEmailInbox();
            inboxItemIDs.add(inboxModel.getId());
            return InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
        }

        public static InboxComponentModel createRealGlobalEmailInboxItem() {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getRealGlobalEmailInbox();
            inboxItemIDs.add(inboxModel.getId());
            InboxComponentModel newModel = InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
            log.info(newModel.toString());
            return newModel;
        }

        public static InboxComponentModel createRealGlobalEmailInboxItem(Map<File, String> attachments) {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getRealGlobalEmailInbox(attachments);
            inboxItemIDs.add(inboxModel.getId());
            InboxComponentModel newModel = InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
            log.info(newModel.toString());
            return newModel;
        }
        public static InboxComponentModel createRealJpEmailInboxItem(Map<File, String> attachments) {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getRealJpEmailInbox(attachments);
            inboxItemIDs.add(inboxModel.getId());
            InboxComponentModel newModel = InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
            log.info(newModel.toString());
            return newModel;
        }

        public static InboxComponentModel createRealGlobalEmailInboxItem(StorageFileName storageFileName, String fileType) {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getRealGlobalEmailInbox(storageFileName, fileType);
            inboxItemIDs.add(inboxModel.getId());
            return InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
        }

        public static InboxComponentModel createRealGlobalEmailInboxTakedaItem() {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getRealGlobalEmailInboxTakedaAttachments();
            inboxItemIDs.add(inboxModel.getId());
            return InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
        }

        public static InboxComponentModel createRealGlobalEmailInboxUnsupportedFileItem() {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getRealGlobalEmailInboxUnsupportedAttachments();
            inboxItemIDs.add(inboxModel.getId());
            return InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
        }

        public static InboxComponentModel createRealItAffiliateEmailInboxItem() {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getRealItAffiliateEmailInbox();
            inboxItemIDs.add(inboxModel.getId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
            log.info(model.toString());
            return model;
        }

        public static InboxComponentModel createRealCAAffiliateEmailInboxItem() {
            InboxModel inboxModel = new ConsumerInboxRecordDataRepo().getRealCAAffiliateEmailInbox();
            inboxItemIDs.add(inboxModel.getId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .inboxItem(inboxModel.getName())
                    .id(inboxModel.getId())
                    .build();
            log.info(model.toString());
            return model;
        }

        public static InboxComponentModel createAs2R2InboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2Inbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .fileName(record.getStorageFileName())
                    .build();
        }

        public static InboxComponentModel createAs2R2InboxItem(StorageFileName file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2Inbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R3InboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3Inbox();
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }

        public static InboxComponentModel createAs2R3InboxItem(String e2bR3FileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3Inbox(e2bR3FileName);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }

        public static InboxComponentModel createAs2R3InboxItemWithUniqueProductName(int indexOfICSR, String e2bR3FileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3InboxWithUniqueProduct(indexOfICSR, e2bR3FileName);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }
        public static InboxComponentModel createAs2R3EUTriageInboxItemWithUniqueProductName(int indexOfICSR, String e2bR3FileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3EUTriageInboxWithUniqueProduct(indexOfICSR, e2bR3FileName);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }

        public static InboxComponentModel createAs2R3InboxItemWithAllUniqueProductNames(String e2bR3FileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3InboxWithUniqueProducts(e2bR3FileName);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }

        public static InboxComponentModel createAs2R2PlusInboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2PlusInbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2EmaInboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2EmaInbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2PviInboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2PviInbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R3EMAInboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3EMAInbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R2EMAInboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2EMAInbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createDuplicateAs2R2PlsuInboxItem(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2PlusInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createDuplicateAs2R3EMAInboxItem(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3EMADuplicateInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }
        public static InboxComponentModel createDuplicateAs2R3EMAEUTriageInboxItem(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3EMAEUTriageDuplicateInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R3EMAInboxItem(StorageFileName file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3EMAInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R2EMAInboxItem(StorageFileName file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2EMAInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R2PVIInboxItem(StorageFileName file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2PviInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R2PlusInboxItem(StorageFileName file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2PlusInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createEMDRInboxRecord(String filename) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getEMDRInbox(filename);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }

        public static InboxComponentModel createPMDAInboxRecord(String filename) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getPMDAInbox(filename);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }

        public static InboxComponentModel createPMDAInboxRecord(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getPMDAInbox(file);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }

        public static InboxComponentModel createEMDRInboxRecord(File e2bfile) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getEMDRInbox(e2bfile);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }

        public static InboxComponentModel createAsEuTriageInboxItem(String storageFileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2EuTriageInbox(storageFileName);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel model = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info("Inbox model = " + model.toString());
            return model;
        }
    }

    public static class InboxItemNew {
        @Getter
        private static List<String> inboxItemIDs = new ArrayList<>();

        public static InboxComponentModel createAs2R2InboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2NewInbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .fileName(record.getStorageFileName())
                    .build();
        }

        public static InboxComponentModel createAs2R2InboxItem(StorageFileName file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2NewInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R2PlusInboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2PlusNewInbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R2PlusInboxItem(StorageFileName storageFileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2PlusNewInbox(storageFileName);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAsR2EmaInboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2EmaNewInbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2PviInboxItem() {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2PviNewInbox();
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2PviInboxItem(StorageFileName storageFileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2PviNewInbox(storageFileName);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2PviInboxItem(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2PviNewInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R2EMAInboxItem(StorageFileName storageFileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2EMANewInbox(storageFileName);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info(inboxItemModel.toString());

            return inboxItemModel;
        }

        public static InboxComponentModel createAs2HaSwissMedicInboxItem(String storageFileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2HaSwissMedicInbox(storageFileName);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info(inboxItemModel.toString());

            return inboxItemModel;
        }

        public static InboxComponentModel createAs2BpCanadaInboxItem(String storageFileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2BpCanadaInbox(storageFileName);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info(inboxItemModel.toString());

            return inboxItemModel;
        }

        public static InboxComponentModel createAs2BpMHRAInboxItem(String storageFileName) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2BpMHRAInbox(storageFileName);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info(inboxItemModel.toString());

            return inboxItemModel;
        }

        public static InboxComponentModel createAs2R2EMAInboxItem(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2EMANewInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R3EMAInboxItem(StorageFileName file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3EMANewInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R3EMAInboxItem(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R3EMANewInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R2NewInboxItem(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2FDANewInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }

        public static InboxComponentModel createAs2R2EMANewInboxItem(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2EMANewInbox(file);
            inboxItemIDs.add(record.getInboxId());
            InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
            log.info(inboxItemModel.toString());

            return inboxItemModel;
        }
        public static InboxComponentModel createAs2R2PlusInboxItem(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getAS2R2PlusNewInbox(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }
    }
    public static class InboxItemCompute{
        @Getter
        private static List<String> inboxItemIDs = new ArrayList<>();
        public static InboxComponentModel createE2BInbox(File file) {
            RecordModel record = new ConsumerInboxRecordDataRepo().getInboxDetails(file);
            inboxItemIDs.add(record.getInboxId());
            return InboxComponentModel.builder()
                    .fileName(record.getStorageFileName())
                    .inboxItem(record.getInbox().getName())
                    .id(record.getInboxId())
                    .build();
        }
    }
}
