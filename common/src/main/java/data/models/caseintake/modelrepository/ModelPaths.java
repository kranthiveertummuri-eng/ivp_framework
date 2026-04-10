package data.models.caseintake.modelrepository;

import java.nio.file.Path;

enum ModelPaths {

    GLOBAL_NEW("global_new.ser"),
    GLOBAL_NEW_GROUP("global_new_group.ser"),
    GLOBAL_INVALID_SUPERVISOR("global_invalid_supervisor.ser"),
    GLOBAL_INVALID_INTAKE("global_invalid_intake.ser"),
    GLOBAL_IN_PROGRESS_SUPERVISOR("global_in_progress_supervisor.ser"),
    GLOBAL_IN_PROGRESS_INTAKE("global_in_progress_intake.ser"),
    GLOBAL_ACCEPTED_SUPERVISOR("global_accepted_supervisor.ser"),
    GLOBAL_INVALID_SUPERVISOR_GROUP("global_invalid_supervisor_group.ser"),
    GLOBAL_INVALID_INTAKE_GROUP("global_invalid_intake_group.ser"),
    GLOBAL_IN_PROGRESS_SUPERVISOR_GROUP("global_in_progress_supervisor_group.ser"),
    GLOBAL_IN_PROGRESS_INTAKE_GROUP("global_in_progress_intake_group.ser"),
    GLOBAL_ACCEPTED_SUPERVISOR_GROUP("global_accepted_supervisor_group.ser"),
    GLOBAL_ACCEPTED_INTAKE_GROUP("global_accepted_intake_group.ser"),
    GLOBAL_ACCEPTED_INTAKE("global_accepted_intake.ser"),
    GLOBAL_DUPLICATE_SUPERVISOR_GROUP("global_duplicate_supervisor_group.ser"),
    GLOBAL_DUPLICATE_INTAKE("global_duplicate_intake.ser"),
    GLOBAL_DUPLICATE_SUPERVISOR("global_duplicate_supervisor.ser"),
    GLOBAL_DUPLICATE_INTAKE_GROUP("global_duplicate_intake_group.ser"),
    AFFILIATE_COMPLETE("affiliate_complete.ser"),
    AFFILIATE_COMPLETE_GROUP("affiliate_complete_group.ser"),
    AFFILIATE_IN_PROGRESS_INTAKE("affiliate_in_progress_intake.ser"),
    AFFILIATE_IN_PROGRESS_SUPERVISOR("affiliate_in_progress_supervisor.ser"),
    AFFILIATE_ACCEPTED_SUPERVISOR("affiliate_accepted_supervisor.ser"),
    AFFILIATE_ACCEPTED_INTAKE("affiliate_accepted_intake.ser"),
    AFFILIATE_DUPLICATE_INTAKE("affiliate_duplicate_intake.ser"),
    AFFILIATE_DUPLICATE_SUPERVISOR("affiliate_duplicate_supervisor.ser"),
    AFFILIATE_INTAKE_INTAKE("affiliate_intake_intake.ser"),
    AFFILIATE_INTAKE_SUPERVISOR("affiliate_intake_supervisor.ser"),
    AFFILIATE_INVALID_INTAKE("affiliate_invalid_intake.ser"),
    AFFILIATE_INVALID_SUPERVISOR("affiliate_invalid_supervisor.ser"),
    AFFILIATE_NEW("affiliate_new.ser"),
    AFFILIATE_NEW_GROUP("affiliate_new_group.ser"),
    AFFILIATE_IN_PROGRESS_INTAKE_GROUP("affiliate_in_progress_intake_group.ser"),
    AFFILIATE_IN_PROGRESS_SUPERVISOR_GROUP("affiliate_in_progress_supervisor_group.ser"),
    AFFILIATE_ACCEPTED_SUPERVISOR_GROUP("affiliate_accepted_supervisor_group.ser"),
    AFFILIATE_ACCEPTED_INTAKE_GROUP("affiliate_accepted_intake_group.ser"),
    AFFILIATE_DUPLICATE_SUPERVISOR_GROUP("affiliate_duplicate_supervisor_group.ser"),
    AFFILIATE_DUPLICATE_INTAKE_GROUP("affiliate_duplicate_intake_group.ser"),
    AFFILIATE_INTAKE_INTAKE_GROUP("affiliate_intake_intake_group.ser"),
    AFFILIATE_INTAKE_SUPERVISOR_GROUP("affiliate_intake_supervisor_group.ser"),
    AFFILIATE_INVALID_INTAKE_GROUP("affiliate_invalid_intake_group.ser"),
    AFFILIATE_INVALID_SUPERVISOR_GROUP("affiliate_invalid_supervisor_group.ser"),
    ;

    private static final String DIR = "target/";
    private final String fileName;

    ModelPaths(String fileName) {
        this.fileName = fileName;
    }

    public Path getPath() {
        return Path.of("", DIR + fileName);
    }
}
