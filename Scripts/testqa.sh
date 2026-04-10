pwd
ls -lrt
cd tests/Artifacts/JiraArtifacts
cat test_status.txt | grep -c 'Passed' > passed.txt
sed -i '1s/^/tc_passed- /' passed.txt
cat test_status.txt | grep -c 'Failed' > failed.txt
sed -i '1s/^/tc_failed- /' failed.txt
paste -d, {team_name,passed,failed}.txt > test_result.txt
cat test_result.txt
cp test_result.txt ./../test_result.txt
cd ..
cat test_result.txt
cd ../../
