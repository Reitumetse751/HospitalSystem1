A console-based Java application that replaces paper-based patient admission processes in a hospital ward. The system manages patient records and bed allocations for a 20-bed ward arranged in a 4×5 layout.Core Features at a Glance
Patient Management 
Register patients with unique IDs (prevents duplicates)

Search patients by ID

Update patient details

Delete patients (automatically releases beds)

Display all patients with formatted output

Bed Management 
20 beds in a 4×5 grid layout

Allocate beds to Inpatients only

Release beds on discharge

View: Ward layout, available beds, occupied beds

Prevents allocation when no beds available
 Reports
Complete patient list

Bed occupancy summary (available/occupied/percentage)

Sort patients by surname or Patient ID

 Object-Oriented Design 
PatientCategory enum (INPATIENT, OUTPATIENT, EMERGENCY)

Patient base class with encapsulation

Inpatient subclass with inheritance

Constructor chaining using super()

Method overriding for displayDetails()

 Unit Testing 
CRUD operation tests

Bed allocation/release tests

Validation tests (duplicate IDs, occupied beds, full ward)

Sorting tests
Reference 
DeepSeek
