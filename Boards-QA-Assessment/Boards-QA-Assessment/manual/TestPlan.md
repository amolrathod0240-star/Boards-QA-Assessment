## Test Plan – Boards Module

### Objective
Validate core functionality, security, and role-based access of Boards module.

### Scope
- Login & Remember Me
- Multi-tenant data isolation
- RBAC (Admin, Member, Viewer)
- Board & Card operations
- API validation

### Out of Scope
- Full mobile automation
- Production database validation
- Advanced performance testing

### Key Risks
- Tenant data leakage (HIGH)
- Viewer editing data (HIGH)
- Session persistence failure
- Drag-drop instability

### Test Levels
- Smoke
- Regression
- Exploratory

### Entry Criteria
- Test environment available
- Test credentials provided

### Exit Criteria
- Critical flows tested
- No open critical defects
