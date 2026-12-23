import Link from "next/link";

const navItems = [
  { label: "Overview", href: "/dashboard", active: true },
  { label: "Inventory", href: "/dashboard", active: false },
  { label: "Billing", href: "/dashboard", active: false },
  { label: "Orders", href: "/dashboard", active: false },
  { label: "Customers and udhaar", href: "/dashboard", active: false },
  { label: "Storefront", href: "/dashboard", active: false },
  { label: "AI assistant", href: "/dashboard", active: false },
];

const stats = [
  { label: "Today's sales", hint: "From POS billing" },
  { label: "Orders today", hint: "Walk-in, Instagram, WhatsApp" },
  { label: "Low-stock items", hint: "Needs reorder" },
  { label: "Udhaar due", hint: "Customer balances" },
];

export default function DashboardPage() {
  return (
    <div className="dashboard">
      <aside className="sidebar">
        <Link className="brand" href="/">
          DukaanOS
        </Link>
        <p className="shop-name">Your shop</p>
        <nav aria-label="Dashboard">
          <ul className="nav-list">
            {navItems.map((item) => (
              <li key={item.label}>
                <Link
                  className={item.active ? "nav-link nav-link-active" : "nav-link"}
                  href={item.href}
                  aria-current={item.active ? "page" : undefined}
                >
                  {item.label}
                </Link>
              </li>
            ))}
          </ul>
        </nav>
      </aside>

      <section className="dashboard-main">
        <header className="dashboard-header">
          <div>
            <p className="eyebrow">Dashboard</p>
            <h1 className="dashboard-title">Good day, shopkeeper.</h1>
          </div>
          <span className="status-pill">Backend: /api/health</span>
        </header>

        <div className="stat-grid">
          {stats.map((stat) => (
            <article className="stat-card" key={stat.label}>
              <p className="stat-label">{stat.label}</p>
              <p className="stat-value">—</p>
              <p className="stat-hint">{stat.hint}</p>
            </article>
          ))}
        </div>

        <article className="panel">
          <h2>Recent orders</h2>
          <p className="empty-state">
            No orders yet. Orders from your shop, Instagram, and WhatsApp will
            show up here once order capture is built.
          </p>
        </article>
      </section>
    </div>
  );
}
