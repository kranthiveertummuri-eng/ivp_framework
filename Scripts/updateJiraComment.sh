#!/bin/bash

issueKey=${JIRA_ISSUEKEY}
jira_username=${JIRA_USR}
jira_pass=${JIRA_PASSWORD}
package_version=$1
package_id=$2
commit_id=$3
env=$4
time=`date +"%d-%b-%Y"["%T"]`

curl -D- -u $jira_username:$jira_pass -X POST \
		  -H "Content-Type: application/json" \
		  -H "X-Atlassian-Token: nocheck" \
		  "https://jira.rwts-tools.com/rest/api/2/issue/$issueKey/comment" \
		  -d \
		  '{
    "body": "Package Details: \n Package Id: '$package_id' \n Package Version: '$package_version' \n Environment: '$env' \n Commit Id: '$commit_id' \n Package Creation Time: '$time'"
	}'
			
