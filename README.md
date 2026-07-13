## Test Each Exercise

### Exercise 2: Read All Interns
Run `Exercise02_ReadAllInterns`
- Expected: prints list of all interns or empty list if no data

### Exercise 3: Interns with Track and Mentor Names
Run `Exercise03_InternsWithTrackAndMentor`
- Expected: shows intern name, email, track name, mentor name
- If no mentors: mentor column shows null

### Exercise 4: Find Intern by ID
Run `Exercise04_FindInternById`
- Change the ID in main() to test different interns
- Try ID that does not exist, should print "Intern not found"

### Exercise 5: Insert a New Intern
Run `Exercise05_InsertIntern`
- Expected: "Rows inserted: 1"
- Run Exercise 2 after to verify the new intern appears

### Exercise 6: Update Intern Mentor
Run `Exercise06_UpdateInternMentor`
- Expected: "Rows updated: 1"
- Run Exercise 2 after to verify the mentor changed

### Exercise 7: Delete an Intern
Run `Exercise07_DeleteInternById`
- Expected: "Rows deleted: 1"
- Run Exercise 2 after to verify the intern is gone
- Try deleting an intern with submissions, expect foreign key error

### Exercise 8: Find Interns by Track Name
Run `Exercise08_FindInternsByTrackName`
- Try "Backend", "Frontend", "DevOps"
- Try a track name that has no interns, should print empty list

### Exercise 9: Projects by Intern Name
Run `Exercise09_ProjectsByInternName`
- Try an intern name that has projects assigned
- Try a name with no projects, should print empty list

### Exercise 10: Count Interns per Track
Run `Exercise10_CountInternsPerTrack`
- Expected: shows each track with its intern count

### Exercise 11: Count Interns per Mentor
Run `Exercise11_CountInternsPerMentor`
- Expected: shows each mentor with their intern count

### Exercise 12: Assign Project to Intern
Run `Exercise12_AssignProjectToIntern`
- Expected: "Rows inserted: 1"
- Try same pair again, expect duplicate key error

### Exercise 13: All Intern-Project Assignments
Run `Exercise13_AllInternProjectAssignments`
- Expected: shows all intern-project pairs

### Exercise 14: Submissions
Run `Exercise14_Submissions`
- Expected: inserts a submission then shows all submissions
- Verify score and timestamp are correct

### Exercise 15: Update Project Status
Run `Exercise15_UpdateProjectStatus`
- Try "planned", "active", "completed"
- Run a query after to verify status changed

### Exercise 16: Handle Errors
Run `Exercise16_HandleErrors`
- Expected: 3 error messages with Message, SQLState, Error Code

### Exercise 17: Mini DAO Design
Run `Exercise17_MiniDaoDesign`
- Expected: shows all DAO operations working together
