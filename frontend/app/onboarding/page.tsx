"use client";

import Link from "next/link";
import { FormEvent, useMemo, useState } from "react";

type ShopType = "kirana" | "instagram" | "general";

const shopTypes: { value: ShopType; label: string; hint: string }[] = [
  { value: "kirana", label: "Kirana / grocery shop", hint: "Inventory, billing and udhaar first" },
  { value: "instagram", label: "Instagram seller", hint: "Storefront link and orders first" },
  { value: "general", label: "General store", hint: "A bit of everything" },
];

function toSlug(name: string) {
  return name
    .toLowerCase()
    .trim()
    .replace(/[^a-z0-9]+/g, "-")
    .replace(/^-+|-+$/g, "");
}

export default function OnboardingPage() {
  const [step, setStep] = useState(1);
  const [shopName, setShopName] = useState("");
  const [ownerName, setOwnerName] = useState("");
  const [shopType, setShopType] = useState<ShopType>("kirana");
  const [city, setCity] = useState("");
  const [upiId, setUpiId] = useState("");
  const [saved, setSaved] = useState(false);

  const slug = useMemo(() => toSlug(shopName) || "your-shop", [shopName]);
  const canContinue = shopName.trim().length > 1 && ownerName.trim().length > 1;

  function handleSubmit(event: FormEvent) {
    event.preventDefault();
    // Local only for now. Auth and the shop API land in the next slices,
    // and this payload becomes the POST /api/shops request body.
    localStorage.setItem(
      "dukaanos-shop",
      JSON.stringify({ shopName, ownerName, shopType, city, upiId, slug }),
    );
    setSaved(true);
  }

  if (saved) {
    return (
      <main>
        <section className="hero">
          <p className="eyebrow">Shop created</p>
          <h1>{shopName} is ready.</h1>
          <p className="subtext">
            Your storefront link will be dukaanos.in/{slug}. Next we add login
            and staff roles, then your first products.
          </p>
          <p>
            <Link className="cta-link" href="/dashboard">
              Open the dashboard
            </Link>
          </p>
        </section>
      </main>
    );
  }

  return (
    <main>
      <section className="hero">
        <p className="eyebrow">Set up your shop · Step {step} of 2</p>
        <h1>Two minutes, and your dukaan is online.</h1>
      </section>

      <form className="onboarding-form" onSubmit={handleSubmit}>
        {step === 1 ? (
          <>
            <label>
              Shop name
              <input
                value={shopName}
                onChange={(event) => setShopName(event.target.value)}
                placeholder="Sharma Kirana Store"
                required
              />
            </label>
            <label>
              Your name
              <input
                value={ownerName}
                onChange={(event) => setOwnerName(event.target.value)}
                placeholder="Owner name"
                required
              />
            </label>
            <fieldset>
              <legend>What kind of shop is it?</legend>
              {shopTypes.map((type) => (
                <label className="choice" key={type.value}>
                  <input
                    type="radio"
                    name="shopType"
                    value={type.value}
                    checked={shopType === type.value}
                    onChange={() => setShopType(type.value)}
                  />
                  <span>
                    <strong>{type.label}</strong>
                    <small>{type.hint}</small>
                  </span>
                </label>
              ))}
            </fieldset>
            <button
              className="cta-link"
              type="button"
              disabled={!canContinue}
              onClick={() => setStep(2)}
            >
              Continue
            </button>
          </>
        ) : (
          <>
            <label>
              City
              <input
                value={city}
                onChange={(event) => setCity(event.target.value)}
                placeholder="Gurugram"
              />
            </label>
            <label>
              UPI ID for payments (optional)
              <input
                value={upiId}
                onChange={(event) => setUpiId(event.target.value)}
                placeholder="yourshop@upi"
              />
            </label>
            <p className="empty-state">
              Storefront preview: <strong>dukaanos.in/{slug}</strong> — this is
              the link you will share on Instagram and WhatsApp.
            </p>
            <div className="form-actions">
              <button className="secondary-link" type="button" onClick={() => setStep(1)}>
                Back
              </button>
              <button className="cta-link" type="submit">
                Create my shop
              </button>
            </div>
          </>
        )}
      </form>
    </main>
  );
}
