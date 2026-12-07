# Google AdSense setup (v4.4.0)

**Project:** BOOST FLAG RUSH v4.4.0 — Country Flag Arena Game
**Developer:** Victor Ezhil  
**AdSense Publisher ID:** `ca-pub-3286584236618316`  
**Site Domain:** `https://countryflagbattles.vercel.app`

---

## Website integration

The website is standard HTML, not AMP. It loads the AdSense library once per page and uses a
responsive display unit with publisher `ca-pub-3286584236618316` and slot `9982294506`.
The Android app uses native AdMob placements; website AdSense markup is removed from its bundled
offline WebView page.

```html
<script async src="https://pagead2.googlesyndication.com/pagead/js/adsbygoogle.js?client=ca-pub-3286584236618316"
     crossorigin="anonymous"></script>
```

Place this display unit where an ad is intended to appear:
```html
<ins class="adsbygoogle"
     style="display:block"
     data-ad-client="ca-pub-3286584236618316"
     data-ad-slot="9982294506"
     data-ad-format="auto"
     data-full-width-responsive="true"></ins>
<script>(adsbygoogle = window.adsbygoogle || []).push({});</script>
```

Ad availability depends on the site being approved in AdSense, the configured unit being active,
and applicable consent/serving requirements. Adding the code does not itself guarantee impressions.

## Publishing checklist

1. Verify the site in the [Google AdSense Console](https://adsense.google.com/) and request review.
2. Confirm the publisher record at `https://countryflagbattles.vercel.app/ads.txt`:
   `google.com, pub-3286584236618316, DIRECT, f08c47fec0942fa0`
3. Use Google's consent tools and disclosures for regions where consent is required.
4. Do not copy AMP ad snippets into these standard HTML pages. `<amp-ad>` requires a valid AMP
   document and AMP runtime; create a separate AMP page if AMP support is needed.

### `ads.txt`
Ensure `ads.txt` is accessible at the root of your domain:

`app-ads.txt` is separate and is used by the Android advertising setup.

---
*Boost Flag Rush v4.4.0 · Developed by Victor Ezhil*
