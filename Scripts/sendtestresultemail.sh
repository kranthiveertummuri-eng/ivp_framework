#!/bin/bash
orgid="$orgid"
envid="$envid"
region="$region"

set -e
### This shell is generating some variable using a template to send the email ###
### This script is written and managed by DevOps Team ###
#####===== Imp Vars=====#####
DATE=`date +"%d-%b-%Y"["%T"]`

# fetching the recipients from the template
#recipient=$(cat mailsend/template/email_template.txt | grep -A1 "Recipients" | awk NR==2 | tr -d '["]' | sed -e 's/,/ /g')
recipient=${EMAIL_RECIPIENTS}
echo -e "Recipients list: $recipient\n"


# fetching the subject line from the template
sed -i 's/${TEAM_NAME}/'"${TEAM_NAME}"'/g' mailsend/template/email_template.txt
subject=$(cat mailsend/template/email_template.txt | grep -A1 "Subject" | awk NR==2 | tr -d '["]')
echo -e "Subject line: $subject\n"

#####===== EOV =====#####

# send email
echo -e "Sending email...\n"
mutt -a ../tests/Artifacts/Lightning_Email_Report.html -e "set content_type=text/html charset=UTF-8" -s "$subject - $DATE" -- $recipient < ../tests/Artifacts/EmailReport.html
echo -e "\t\t Done\n"
