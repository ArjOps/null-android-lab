# null — Android Exploit Chain CTF

[![Download APK](https://img.shields.io/badge/Download-APK-brightgreen)](https://github.com/ArjOps/null-android-lab/releases/download/v1.0.0/null.apk)

> **⚠️ WARNING:** This application is intentionally vulnerable. Run it only in an isolated Android Emulator (API 30+). Do not install it on your primary device.

* **App Name:** `null`
* **Package Name:** `com.nullx.app`

---

## 📖 The Challenge
This APK contains **13 distinct vulnerabilities**, but only **5 of them chain together** to compromise the vault and decrypt the hidden flag. Your objective is to identify and exploit the correct chain.

## 🎯 The 5-Step Exploit Chain
Can you figure out how these connect?

1. **Exported Debug Activity:** Leaks a ContentProvider URI and a debug token.
2. **SQL Injection:** The ContentProvider allows dumping the encrypted ciphertext from the database.
3. **Insecure Logging:** The AES Initialization Vector (IV) is leaked to Logcat.
4. **Insecure Data Storage:** The first half of the encryption key is exposed in plaintext.
5. **Native Library:** The encrypted second half of the key is hidden.

---

## 🛡️ Full Vulnerability Index (13 Total)
1. Exported Debug Activity (Information Leak)
2. SQL Injection (Content Provider)
3. Insecure Logging (IV Leak)
4. Insecure Data Storage (Plaintext Key)
5. Hardcoded Native Secret
6. Exported Broadcast Receiver (PIN Reset)
7. WebView JavaScript Bridge
8. Intent Redirection
9. FileProvider Path Traversal
10. Debuggable Application
11. Hardcoded Admin Credentials
12. Cleartext Traffic Allowed
13. Weak PIN & No Rate Limiting

---

## 🚀 Getting Started
1. Download [null.apk](https://github.com/ArjOps/null-android-lab/releases/download/v1.0.0/null.apk) from the Releases page.
2. Install it on an Android Emulator:
   ```bash
   adb install null.apk
   ```

## 🏆 Flag Format
The flag follows the format: `FLAG{...}`

## ⚠️ Spoilers & Policies
* **Stuck?** Check the full solution walkthrough in [WRITEUP.md](WRITEUP.md).
* **Security Policy:** Read [SECURITY.md](SECURITY.md) for responsible disclosure and lab guidelines.
