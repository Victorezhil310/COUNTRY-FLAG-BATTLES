# 🚀 Google AdSense Integration & Live Setup Guide (v4.0)

**Project:** BOOST FLAG RUSH v4.0 — Country Flag Arena Game  
**Developer:** Victor Ezhil  
**AdSense Publisher ID:** `ca-pub-3286584236618316`  
**Site Domain:** `https://countryflagbattles.vercel.app`

---

## 📋 Overview of Compliance Features Included

In Version 4.0, all Google AdSense requirements and policy regulations have been fully implemented across the website and game arena:

1. **Mandatory Legal & Policy Pages**:
   - 🛡️ **Privacy Policy**: [`privacy-policy.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/privacy-policy.html) & [`privacy.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/privacy.html) (GDPR, CCPA, DART Cookie, Third-party disclosure)
   - 📜 **Terms & Conditions**: [`terms.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/terms.html) & [`terms-and-conditions.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/terms-and-conditions.html)
   - 🍪 **Cookie Policy**: [`cookie-policy.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/cookie-policy.html)
   - ℹ️ **About Us**: [`about.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/about.html)
   - 📬 **Contact Us**: [`contact.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/contact.html)
   - 🤝 **Community Guidelines**: [`community-guidelines.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/community-guidelines.html)
   - ⚖️ **DMCA / Copyright Policy**: [`dmca.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/dmca.html) & [`copyright.html`](file:///D:/ENGLISH MOVIES/VICTOR FLAGSA/copyright.html)

2. **Technical & SEO Files**:
   - `ads.txt` & `app-ads.txt`: Containing `google.com, pub-3286584236618316, DIRECT, f08c47fec0942fa0`
   - `robots.txt`: Unrestricted indexing pointing to sitemap
   - `sitemap.xml`: Auto-generated indexing map for all pages & flag images

3. **Policy-Safe Ad Containers**:
   - Explicit **"ADVERTISEMENT"** labeling above all ad units.
   - Strict separation from interactive game canvas to prevent accidental clicks.
   - Native auto-ads tag `<amp-auto-ads>` enabled for automated ad optimization.

---

## 🛠️ Step-by-Step Instructions to Make Ads Live

### Step 1: Verify Publisher ID (`ca-pub-3286584236618316`)
Your Publisher ID is embedded in every HTML file in the project:
```html
<meta name="google-adsense-account" content="ca-pub-3286584236618316">
<script async src="https://pagead2.googlesyndication.com/pagead/js/adsbygoogle.js?client=ca-pub-3286584236618316" crossorigin="anonymous"></script>
```

### Step 2: Configure Your Ad Unit IDs
In `index.html` (and `docs/index.html`), replace the placeholder ad slot IDs with your real AdSense Ad Unit IDs from the [Google AdSense Console](https://adsense.google.com/):

1. Go to **Google AdSense Console** -> **Ads** -> **By ad unit**.
2. Create two **Display Ad Units** (Responsive):
   - **Header Banner Ad Unit**
   - **Footer Banner Ad Unit**
3. Open `index.html` and replace `data-ad-slot="1234567890"` and `data-ad-slot="0987654321"` with your actual 10-digit Ad Unit IDs:

```html
<!-- Top Header Ad Slot -->
<div class="ad-slot-wrapper">
  <span class="ad-label">Advertisement</span>
  <div class="ad-box">
    <ins class="adsbygoogle"
         style="display:block; width:100%; height:90px;"
         data-ad-client="ca-pub-3286584236618316"
         data-ad-slot="YOUR_HEADER_SLOT_ID_HERE"
         data-ad-format="auto"
         data-full-width-responsive="true"></ins>
    <script>(adsbygoogle = window.adsbygoogle || []).push({});</script>
  </div>
</div>
```

### Step 3: Verify `ads.txt` Status
Ensure `ads.txt` is accessible at the root of your domain:
- `https://countryflagbattles.vercel.app/ads.txt`
- `https://your-github-pages-url/ads.txt`

It must contain:
```text
google.com, pub-3286584236618316, DIRECT, f08c47fec0942fa0
```

### Step 4: Submit Site for Review in AdSense Console
1. Log into your [Google AdSense Dashboard](https://adsense.google.com/).
2. Click **Sites** -> **Add Site**.
3. Enter your live domain URL: `https://countryflagbattles.vercel.app` (or your custom domain).
4. Click **Request Review**.
5. Once approved, real ads will render automatically across all designated policy-safe slots!

---

## 🔒 Safety & Policy Checklist

- ✅ **No Accidental Clicks**: Ad slots are placed outside the HTML5 canvas collision area.
- ✅ **GDPR & CCPA Cookie Consent**: Interactive banner saves user preferences in `localStorage`.
- ✅ **No Deceptive Layouts**: Clear "ADVERTISEMENT" header badges prevent confusing users.
- ✅ **Mobile Responsive**: Flexbox containers automatically adapt ad dimensions to phone, tablet, and desktop viewports.

---
*Boost Flag Rush v4.0 · Developed by Victor Ezhil*
