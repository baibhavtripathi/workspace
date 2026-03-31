# Test Guide: UI Runtime Interaction Testing

## Objective
Validate all key frontend runtime interactions and page routing in CortexFlow Console.

## 1) Start Full Stack
```bash
docker compose up --build
```

Open: http://localhost:5173

## 2) Smoke Validation
- App loads without blank screen
- Sidebar visible with links:
  - Dashboard
  - Cases
  - Tasks
  - AI Insights
  - Admin
- Topbar visible

## 3) Navigation Interaction Tests
For each sidebar link:
1. Click link
2. Verify active style changes
3. Confirm destination content card appears
4. Browser URL updates correctly

Pages to verify:
- `/`
- `/cases`
- `/tasks`
- `/insights`
- `/admin`

## 4) Component Rendering Checks
- Dashboard: all metric cards visible
- Cases: page title and description visible
- Tasks: page title and description visible
- AI Insights: page title and description visible
- Admin: page title and description visible

## 5) UX & Responsiveness Checks
- Resize browser width to mobile/tablet/desktop
- Confirm sidebar/layout adapts correctly
- Ensure no overlapping text/buttons

## 6) Console & Network Checks
- Open browser dev tools
- Confirm no critical runtime errors in console
- Confirm no failing static asset requests

## 7) Regression Check (after any style/component change)
- Repeat sections 2 to 6
- Verify no route breakage and styles still apply

## 8) Success Criteria
- All routes navigable
- All primary sections render correctly
- No critical JS errors
- Responsive behavior acceptable for MVP
