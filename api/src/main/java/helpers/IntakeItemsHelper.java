package helpers;

import data.enums.caseintake.UserType;
import data.models.sfobjects.IntakeInformationResponseModel;
import lombok.Getter;
import lombok.extern.java.Log;
import data.models.caseintake.InboxComponentModel;
import repository.intake.ConsumerIntakeRecordDataRepo;

import java.util.HashSet;
import java.util.Set;

@Log
public final class IntakeItemsHelper {
    public static class IntakeItem {
        @Getter
        private static Set<String> intakeItemIDs = new HashSet<>();

        public static InboxComponentModel createIntakeItem() {
            IntakeInformationResponseModel intake = new ConsumerIntakeRecordDataRepo().getIntake();
            intakeItemIDs.add(intake.getId());
            InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                    .intakeItem(intake.getName())
                    .id(intake.getId())
                    .build();
            log.info(inboxItemModel.toString());
            return inboxItemModel;
        }
        public static InboxComponentModel createIntakeItem(UserType user) {
            IntakeInformationResponseModel intake = new ConsumerIntakeRecordDataRepo().getIntake(user);
            intakeItemIDs.add(intake.getId());
            InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                    .intakeItem(intake.getName())
                    .id(intake.getId())
                    .build();
            log.info(inboxItemModel.toString());
            return inboxItemModel;
        }

        public static InboxComponentModel createIntakeItemWithEvent() {
            IntakeInformationResponseModel intake = new ConsumerIntakeRecordDataRepo().getIntakeWithEventSection();
            intakeItemIDs.add(intake.getId());
            return InboxComponentModel.builder()
                    .intakeItem(intake.getName())
                    .id(intake.getId())
                    .build();
        }

        public static InboxComponentModel createIntakeItemWithSD() {
            IntakeInformationResponseModel intake = new ConsumerIntakeRecordDataRepo().getIntakeWithSD();
            intakeItemIDs.add(intake.getId());
            return InboxComponentModel.builder()
                    .intakeItem(intake.getName())
                    .id(intake.getId())
                    .build();
        }

        public static InboxComponentModel createIntakeItemWithAllSections() {
            IntakeInformationResponseModel intake = new ConsumerIntakeRecordDataRepo().getIntakeWithAllSections();
            intakeItemIDs.add(intake.getId());
            return InboxComponentModel.builder()
                    .intakeItem(intake.getName())
                    .id(intake.getId())
                    .build();
        }

        public static InboxComponentModel createCaseItem() {
            IntakeInformationResponseModel intake = new ConsumerIntakeRecordDataRepo().getCPCase();
            return InboxComponentModel.builder()
                    .intakeItem(intake.getCaseNumber())
                    .id(intake.getId())
                    .build();
        }
    }
}
