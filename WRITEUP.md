# Exploit Chain Writeup (SPOILERS)

**Flag:** `FLAG{null_4pp_ch41n_c0mpl3t3}`

This app contains 13 vulnerabilities, but only 5 chain together to decrypt the flag. 

### Prerequisites
* Android Emulator (API 30+)
* ADB installed
* Python 3 (with `pycryptodome` installed)

### Step 1: Exported Debug Activity Leaks the Entry Point
The `DiagnosticsActivity` is exported without permissions and leaks the ContentProvider URI and debug token.
```bash
adb shell am start -n com.nullx.app/.debug.DiagnosticsActivity
