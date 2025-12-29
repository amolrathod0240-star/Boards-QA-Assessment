## Exploratory Test Charters

### Charter 1: Tenant Isolation & RBAC
Goal: Ensure users only access permitted data.

Activities:
- Login as Admin (Tenant A)
- Create board
- Login as Tenant B → verify not visible
- Login as Viewer → verify edit blocked

Heuristics: CRUD, SFDIPOT

---

### Charter 2: Cross-Browser Sanity
Goal: Validate core flows across browsers.

Activities:
- Create board
- Rename board
- Archive board
- Drag-drop card

Browsers: Chrome, Firefox, Safari
