# Testing Results

| Test | Input | Expected Result | Actual Result |
|------|-------|-----------------|---------------|
| Add charge | ID 1, amount 2000 | Balance 7000 | Success. Balance: 7000.0|
| Pay bill | ID 1, amount 3000 | Balance 4000 | Success. Balance: 4000.0|
| Overpayment | ID 1, amount 5000 | Rejected, balance 4000 | Rejected. Balance: 4000.0|
| Invalid amount | -100 | Rejected | Rejected. Balance: 4000.0|
| Update specialization | ID 4, Surgeon | Specialization updated | Appointment shows Surgeon |
| Unknown ID | 999 | Person not found | ID not found.|
| Invalid menu input | 99 | Error message | Invalid menu choice.|
| Exit | 0 | Program terminates | Goodbye.|