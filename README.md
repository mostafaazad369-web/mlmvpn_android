# mlevpn DNS

نسخهٔ اندروید با تمرکز بر انتخاب DNS امن از قابلیت سیستمی Private DNS.

## ارائه‌دهندگان
- Cloudflare: `one.one.one.one`
- Google Public DNS: `dns.google`
- Quad9: `dns.quad9.net`

## استفاده
1. ارائه‌دهنده را انتخاب کنید.
2. نام میزبان را کپی کنید.
3. تنظیمات Private DNS اندروید را باز کنید.
4. گزینهٔ Private DNS provider hostname را انتخاب، نام میزبان را وارد و ذخیره کنید.

## محدودیت‌ها
برنامه نمی‌تواند Private DNS سراسری را بی‌اجازه تغییر دهد. کاربر باید تغییر را در تنظیمات سیستم تأیید کند. Private DNS اندروید از DNS-over-TLS استفاده می‌کند. این روش IP عمومی را تغییر نمی‌دهد و VPN یا پراکسی نیست؛ فقط ممکن است محدودیت‌های مبتنی بر DNS را رفع کند.

## Build محلی
- JDK 17 نصب کنید.
- Android SDK Platform 36 و Build Tools 36.0.0 نصب کنید.
- در ریشهٔ پروژه اجرا کنید: `./gradlew :app:assembleDebug`
- خروجی در `app/build/outputs/apk/debug/` قرار می‌گیرد.

## ساخت خودکار
GitHub Actions در هر Push به شاخهٔ `dns-only-rebuild` و Pull Request به `main` تلاش می‌کند APK آزمایشی بسازد. در صورت موفقیت، فایل `mlevpn-dns-debug` در بخش Artifacts همان اجرای Actions قرار می‌گیرد.
