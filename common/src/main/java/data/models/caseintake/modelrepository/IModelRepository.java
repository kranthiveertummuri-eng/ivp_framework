package data.models.caseintake.modelrepository;

import data.models.caseintake.InboxComponentModel;

public interface IModelRepository {
    InboxComponentModel globalInvalidSupervisorRecord(String inboxItem);

    InboxComponentModel globalInvalidIntakeRecord(String inboxItem);

    InboxComponentModel globalInProgressSupervisorRecord(String inboxItem);

    InboxComponentModel globalInProgressIntakeRecord(String inboxItem);

    InboxComponentModel globalAcceptedSupervisorRecord(String inboxItem);

    InboxComponentModel globalNewInboxRecord(String inboxItem);

    InboxComponentModel affiliateCompleteSupervisorRecord(String inboxItem);

    InboxComponentModel affiliateInProgressIntakeRecord(String inboxItem);

    InboxComponentModel globalDuplicateIntakeRecord(String inboxItem);

    InboxComponentModel globalDuplicateSupervisorGroupRecord(String inboxItem);

    InboxComponentModel globalDuplicateSupervisorRecord(String inboxItem);

    InboxComponentModel globalDuplicateIntakeGroupRecord(String inboxItem);

    InboxComponentModel affiliateDuplicateIntakeRecord(String inboxItem);

    InboxComponentModel affiliateDuplicateIntakeGroupRecord(String inboxItem);

    InboxComponentModel affiliateDuplicateSupervisorRecord(String inboxItem);

    InboxComponentModel affiliateDuplicateSupervisorGroupRecord(String inboxItem);

    InboxComponentModel affiliateInProgressSupervisorRecord(String inboxItem);

    InboxComponentModel affiliateAcceptedIntakeRecord(String inboxItem);

    InboxComponentModel affiliateAcceptedIntakeGroupRecord(String inboxItem);

    InboxComponentModel affiliateAcceptedSupervisorRecord(String inboxItem);

    InboxComponentModel affiliateAcceptedSupervisorGroupRecord(String inboxItem);

    InboxComponentModel affiliateIntakeIntakeRecord(String inboxItem);

    InboxComponentModel affiliateIntakeSupervisorRecord(String inboxItem);

    InboxComponentModel affiliateInvalidIntakeRecord(String inboxItem);

    InboxComponentModel affiliateInvalidSupervisorRecord(String inboxItem);

    InboxComponentModel affiliateNewInboxRecord(String inboxItem);

    InboxComponentModel globalNewInboxGroupRecord(String inboxItem);

    InboxComponentModel globalInvalidSupervisorGroupRecord(String inboxItem);

    InboxComponentModel globalInvalidIntakeGroupRecord(String inboxItem);

    InboxComponentModel globalInProgressSupervisorGroupRecord(String inboxItem);

    InboxComponentModel globalInProgressIntakeGroupRecord(String inboxItem);

    InboxComponentModel globalAcceptedIntakeGroupRecord(String inboxItem);

    InboxComponentModel globalAcceptedSupervisorGroupRecord(String inboxItem);

    InboxComponentModel globalAcceptedIntakeRecord(String inboxItem);

    InboxComponentModel affiliateCompleteSupervisorGroupRecord(String inboxItem);

    InboxComponentModel affiliateInProgressIntakeGroupRecord(String inboxItem);

    InboxComponentModel affiliateInProgressSupervisorGroupRecord(String inboxItem);

    InboxComponentModel affiliateIntakeIntakeGroupRecord(String inboxItem);

    InboxComponentModel affiliateIntakeSupervisorGroupRecord(String inboxItem);

    InboxComponentModel affiliateInvalidIntakeGroupRecord(String inboxItem);

    InboxComponentModel affiliateInvalidSupervisorGroupRecord(String inboxItem);

    InboxComponentModel affiliateNewInboxGroupRecord(String inboxItem);
}
