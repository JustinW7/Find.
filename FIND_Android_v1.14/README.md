# FIND v1.14
Offline-first Android prototype. Bundles the latest FIND v1.14 HTML, also included as FIND_v1.14.html for browser preview. Lowercase f launcher icon, emerald dark theme. Existing application ID com.find.finance retained. Version code 15.

## Build
JDK 17, Android SDK platform 35 and Gradle 8.13 required. Run `bash build.sh`. The first build may require internet for Gradle dependencies. APK: app/build/outputs/apk/debug/app-debug.apk.

## Features
Records, expense/income/transfer entry, income privacy toggle, analysis and insurance renewal countdowns, category budgets, custom categories, calendar, accounts, cashbooks, monthly planning, savings goals, 18 financial calculators, Life Cost, recurring expenses and income, settings, JSON backup/restore and CSV export. Recurring transactions are processed on app opening, not by background reminders.

## Limitations
Java WebView localStorage, not encrypted SQLite. Backups contain private data in plain text. No internet permission, native biometric lock or background notifications. Android compilation and on-device testing have not been performed in this environment. Back up existing data before installing an update. A matching signing key is needed to update an installed APK without uninstalling it.

V1.13 adds savings boxes and goal switching, remaining savings balances, category search, editable transaction dates, and recurring schedules with monthly intervals and day selection.

V1.14 projects recurring income and expenses into Plan > Next month using the selected month and repeat schedule, separately from actual Records and manual plan entries.
