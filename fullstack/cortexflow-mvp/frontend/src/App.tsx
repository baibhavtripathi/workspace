import { NavLink, Route, Routes } from "react-router-dom";

function Section({ title, subtitle }: { title: string; subtitle: string }) {
  return (
    <div className="card">
      <h2>{title}</h2>
      <p>{subtitle}</p>
    </div>
  );
}

function Dashboard() {
  return (
    <div className="grid">
      <Section title="Open Cases" subtitle="128 Active" />
      <Section title="SLA Breaches" subtitle="4 Critical" />
      <Section title="AI Auto-Decision Rate" subtitle="72%" />
      <Section title="Avg Turnaround" subtitle="14h 23m" />
    </div>
  );
}

function Cases() {
  return (
    <div className="card">
      <h2>Cases</h2>
      <p>Enterprise-grade case list and detail management workspace.</p>
    </div>
  );
}

function Tasks() {
  return (
    <div className="card">
      <h2>Task Inbox</h2>
      <p>Camunda human tasks with SLA indicators and assignment actions.</p>
    </div>
  );
}

function Insights() {
  return (
    <div className="card">
      <h2>AI Insights</h2>
      <p>LLM-generated rationale, confidence scores, and recommendation traces.</p>
    </div>
  );
}

function Admin() {
  return (
    <div className="card">
      <h2>Admin</h2>
      <p>Role/permission controls, feature flags, and compliance settings.</p>
    </div>
  );
}

export default function App() {
  return (
    <div className="layout">
      <aside className="sidebar">
        <h1>CortexFlow</h1>
        <nav>
          <NavLink to="/">Dashboard</NavLink>
          <NavLink to="/cases">Cases</NavLink>
          <NavLink to="/tasks">Tasks</NavLink>
          <NavLink to="/insights">AI Insights</NavLink>
          <NavLink to="/admin">Admin</NavLink>
        </nav>
      </aside>
      <main className="content">
        <header className="topbar">
          <h2>Intelligent Case Orchestration Console</h2>
          <button>Dark Mode</button>
        </header>
        <Routes>
          <Route path="/" element={<Dashboard />} />
          <Route path="/cases" element={<Cases />} />
          <Route path="/tasks" element={<Tasks />} />
          <Route path="/insights" element={<Insights />} />
          <Route path="/admin" element={<Admin />} />
        </Routes>
      </main>
    </div>
  );
}
