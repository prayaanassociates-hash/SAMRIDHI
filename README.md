# Samridhi (native Android, Kotlin + Jetpack Compose)

Tabs: Analyze, Watchlist, Portfolio, Backtest.

## What it does
- BUY / HOLD / SELL on ~1 week, ~1 month or ~3 month timelines.
- Technical score: trend, MACD, RSI, Bollinger bands, recent return, volume.
- Safety filters: ADX (ignore choppy markets), weekly-trend filter (no buys against a falling weekly trend),
  2-day confirmation, minimum reward-to-risk for buys.
- Context score: market index trend, fundamentals (earnings growth, debt, P/E), news headline sentiment,
  your own view slider, earnings-date warning.
- Risk plan: ATR stop-loss, trailing stop, target, reward-to-risk, position-size calculator.
- Watchlist ranked by score; Portfolio with P/L, stops, targets and exit status.
- Alerts (notifications) for BUY/SELL flips, stop hit and target reached (checked about every 15 minutes).
- Backtest with trades, win rate, average win/loss, drawdown vs buy-and-hold, costs included, and a
  "tune for this stock" option that checks the chosen settings on unseen data.

## Build and install
1. Install Android Studio (developer.android.com/studio).
2. File > Open > this Samridhi folder. Accept prompts to download Gradle and Android SDK 34.
   Wait for the Gradle sync to finish.
3. Run on a phone with USB debugging, or Build > Build APK(s) and install the APK.

## Honest limits
- Prices come from Yahoo's unofficial public endpoints: usually delayed, can change or rate-limit.
  Fundamentals need a Yahoo "crumb" request and may be unavailable; the app then skips that factor.
- Sector trend is not included (market index only). News sentiment is a rough keyword count.
- Background alerts and the watchlist use price signals only; the Analyze tab adds the full context.
- For true real-time prices replace Api.chart() in Data.kt with a broker API (Zerodha Kite Connect,
  Upstox, Angel One SmartAPI, Dhan, Alpaca, Polygon). Keep returning List<Candle>.

Educational tool, not financial advice.

## Get an APK without installing Android Studio (GitHub Actions)
1. Create a free GitHub account and a new repository.
2. Upload the contents of this folder (app, gradle, build.gradle.kts, settings.gradle.kts, gradle.properties).
3. In the repository choose Add file > Create new file, name it `.github/workflows/build.yml`, paste in build.yml, commit.
4. Open the Actions tab, wait for "Build APK" to finish (about 5 minutes), open the run, download `Samridhi-debug-apk`.
5. Unzip it, copy app-debug.apk to your phone, open it, and allow "Install unknown apps" when asked.

## AI features (added in 2.1)
- AI tab: chat with Claude about the stock open on the Analyze tab. It answers only from the app's numbers.
  Needs your own API key (console.anthropic.com); paste it in the AI tab. Stored on the phone only.
  The model name is editable in the same box in case Anthropic retires or renames models.
- AI news score: with a key saved, headlines are scored by Claude (replaces the keyword count). Without a key the keyword score is used.
- ML model: a small on-device model estimates the chance the price is higher in 5 / 20 / 60 days (matching the timeline).
  It is trained on the first 70% of history and used in the score only when it beats a naive guess on the unseen last 30%.
  Otherwise it is shown but ignored. It is not part of the backtest.
- Never publish this app with your key inside. For a shared app, put the key on your own server instead.

## Look and feel (2.2)
Restyled in the spirit of popular Indian investing apps: white background, teal-green accent, big price header with
green/red change, area chart with 1W/1M/3M pills, flat bordered cards, key-number grid, watchlist rows with mini
trend lines, holdings summary on the Portfolio tab. Light and dark modes. No third-party logos or names are used.
