# Smart LMS — Testing Plan (Second Review)

Run automated unit tests from the project root:
```bash
mvn test
```

JUnit 5 tests cover password hashing, incorrect-password rejection, malformed hashes,
UserFactory role mapping, and polymorphic dashboard paths.

## Manual functional test checklist
| ID | Test | Expected result |
|---|---|---|
| T01 | Register with valid details | Student account is created |
| T02 | Register using an existing email | Duplicate-email message |
| T03 | Login with valid student details | Student dashboard opens |
| T04 | Login with wrong password | Generic invalid-credentials message |
| T05 | Student opens admin route | HTTP 403 access denied |
| T06 | Student enrolls in a course | Course appears in dashboard |
| T07 | Student enrolls twice | Duplicate enrollment prevented |
| T08 | Admin adds a course | Course appears in catalogue |
| T09 | Admin deletes a course | Course is removed |
| T10 | Search courses | Matching cards remain visible |
| T11 | Logout | Session ends |

## Capture real evidence after testing
- Student registration/login
- Student dashboard and enrolled courses
- Course search result
- Admin course management
- MySQL Workbench tables and sample rows
- VS Code terminal showing `mvn test` results

Do not report tests as passed until you execute them on your computer.
