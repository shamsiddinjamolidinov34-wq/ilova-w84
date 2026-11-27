<!DOCTYPE html>
<html lang="uz">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
  <title>BozorHub — Savdo, Xizmat va Ijara Ilovasi</title>
  <style>
    :root {
      --primary: #16a34a;
      --primary-dark: #15803d;
      --primary-soft: #dcfce7;
      --service: #0284c7;
      --service-dark: #0369a1;
      --service-soft: #e0f2fe;
      --rental: #d97706;
      --rental-dark: #b45309;
      --rental-soft: #fef3c7;
      --bg: #f1f5f9;
      --surface: #ffffff;
      --text: #0f172a;
      --muted: #64748b;
      --border: #e2e8f0;
      --danger: #dc2626;
      --radius-lg: 20px;
      --radius-md: 14px;
      --radius-sm: 10px;
      --shadow: 0 10px 30px rgba(15, 23, 42, 0.08);
    }

    * {
      box-sizing: border-box;
      margin: 0;
      padding: 0;
      font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Inter, sans-serif;
      -webkit-tap-highlight-color: transparent;
    }

    body {
      background: #e2e8f0;
      color: var(--text);
      display: flex;
      justify-content: center;
      min-height: 100vh;
    }

    /* Mobil ilova konteyneri (desktopda ham mobil ramkada, kichik ekranda to'liq ekran) */
    .app-shell {
      width: 100%;
      max-width: 480px;
      min-height: 100vh;
      background: var(--bg);
      display: flex;
      flex-direction: column;
      position: relative;
      box-shadow: 0 0 50px rgba(15, 23, 42, 0.14);
    }

    /* Yuqori panel */
    .app-header {
      position: sticky;
      top: 0;
      z-index: 30;
      background: rgba(255, 255, 255, 0.94);
      backdrop-filter: blur(12px);
      border-bottom: 1px solid var(--border);
      padding: 12px 16px;
    }

    .header-top {
      display: flex;
      align-items: center;
      justify-content: space-between;
      gap: 10px;
      margin-bottom: 10px;
    }

    .brand {
      display: flex;
      align-items: center;
      gap: 8px;
      font-size: 1.2rem;
      font-weight: 800;
      letter-spacing: -0.02em;
    }

    .brand-badge {
      width: 34px;
      height: 34px;
      border-radius: 10px;
      background: linear-gradient(135deg, var(--primary), var(--service));
      color: #fff;
      display: grid;
      place-items: center;
      font-size: 1.05rem;
    }

    .brand span {
      color: var(--primary);
    }

    .city-pill {
      font-size: 0.78rem;
      font-weight: 600;
      color: var(--text);
      background: var(--bg);
      border: 1px solid var(--border);
      padding: 6px 10px;
      border-radius: 999px;
      display: flex;
      align-items: center;
      gap: 4px;
    }

    .search-row {
      display: flex;
      align-items: center;
      background: var(--bg);
      border: 1px solid var(--border);
      border-radius: var(--radius-sm);
      padding: 0 10px;
      gap: 8px;
    }

    .search-row input {
      flex: 1;
      border: none;
      background: transparent;
      padding: 9px 4px;
      font-size: 0.9rem;
      color: var(--text);
      outline: none;
    }

    .clear-btn {
      border: none;
      background: #cbd5e1;
      color: var(--text);
      width: 18px;
      height: 18px;
      border-radius: 50%;
      font-size: 0.7rem;
      cursor: pointer;
      display: none;
      align-items: center;
      justify-content: center;
    }

    .clear-btn.visible {
      display: inline-flex;
    }

    /* Asosiy kontent */
    .app-content {
      flex: 1;
      padding: 14px 16px 88px;
      display: flex;
      flex-direction: column;
      gap: 16px;
    }

    /* Hero banner */
    .hero-banner {
      background: linear-gradient(135deg, #0f172a 0%, #1e293b 55%, #14532d 100%);
      color: #fff;
      border-radius: var(--radius-lg);
      padding: 18px;
      box-shadow: var(--shadow);
    }
