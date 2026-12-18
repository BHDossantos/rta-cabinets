# RTA Measure native preview

RTA Measure is a small offline native companion for converting cabinet measurements between inches and millimeters before returning to the existing storefront. There is no embedded website, login, telemetry, quote, order, checkout or payment. Conversions are not a cabinet fit/clearance guarantee.

The Native previews workflow builds a debug Android APK and an iOS Simulator app ZIP, in separate jobs. The local Android preview key is disposable and not intended for updates or publication. The simulator app is unsigned and does not install on a physical iPhone. The preview package ID is provisional and not a store identity. Test data steps on both platforms: convert 36 in to 914.4 mm, convert 914.4 mm to 36 in, and reject blank, zero, and out-of-range values. A future release needs native device QA, branding, final bundle IDs and approved signing; no store publication is configured.
