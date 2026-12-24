import Link from "next/link";

const modules = [
  "Inventory",
  "Billing and GST invoices",
  "Instagram and WhatsApp orders",
  "Udhaar and customer dues",
  "Storefront catalog",
  "AI product listings",
];

export default function Home() {
  return (
    <main>
      <section className="hero">
        <p className="eyebrow">DukaanOS</p>
        <h1>Run your whole shop from one place.</h1>
        <p className="subtext">
          Built for small shopkeepers and Instagram sellers: inventory, billing,
          orders, payments, customers, reports, and AI that does the boring work.
        </p>
        <p>
          <Link className="cta-link" href="/onboarding">
            Set up your shop
          </Link>{" "}
          <Link className="cta-link" href="/dashboard">
            Open the dashboard
          </Link>
        </p>
      </section>

      <section className="grid" aria-label="DukaanOS modules">
        {modules.map((module) => (
          <article className="card" key={module}>
            <h2>{module}</h2>
          </article>
        ))}
      </section>
    </main>
  );
}
