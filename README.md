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

## Build
با Android Studio و JDK 17 پروژه را Sync و از مسیر Build > Build APK(s) بسازید.
