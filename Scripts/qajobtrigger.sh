#!/bin/bash

set -e

GITLAB_TOKEN=${GITLAB_TOKEN}
jobname="execute_QA_tests"
projId='454'
branch_name="master"

curl --request POST --form "token=$CI_JOB_TOKEN" --form ref=$branch_name -F "variables[PTE_CODE]=$PTE_CODE" -F "variables[SUITE_NAME]=$SUITE_NAME" -F "variables[EMAIL_RECIPIENTS]=$EMAIL_RECIPIENTS" "https://gitlab.rwts-tools.com/api/v4/projects/$projId/trigger/pipeline"

pipelineId=$(curl --header "PRIVATE-TOKEN: ${GITLAB_TOKEN}" "https://gitlab.rwts-tools.com/api/v4/projects/$projId/pipelines/latest?ref=${branch_name}" | cut -d ',' -f1 | cut -d ':' -f2)

jobId=$(curl --header "PRIVATE-TOKEN: ${GITLAB_TOKEN}" "https://gitlab.rwts-tools.com/api/v4/projects/$projId/pipelines/$pipelineId/jobs" | jq '.[] | .id, .name' | grep -B 1 "$jobname" | cut -d '"' -f1)

curl --request POST --header "PRIVATE-TOKEN: ${GITLAB_TOKEN}" "https://gitlab.rwts-tools.com/api/v4/projects/$projId/jobs/$jobId/play"
