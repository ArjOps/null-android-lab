# null — Android Exploit Chain CTF

[![Download APK](https://img.shields.io/badge/Download-APK-brightgreen)](https://github.com/ArjOps/null-android-lab/releases/download/v1.0.0/null.apk)

**WARNING:** This application is intentionally vulnerable. Run it only in an isolated Android Emulator (API 30+). Do not install it on your primary device.

* **App Name:** `null`
* **Package Name:** `com.nullx.app`
  
[![Download APK](https://img.shields.io/badge/Download-APK-brightgreen)](https://github.com/ArjOps/null-android-lab/releases/download/v1.0.0/null.apk)

**WARNING:** This application is intentionally vulnerable. Run it only in an isolated Android Emulator (API 30+). Do not install it on your primary device.

* **App Name:** `null`
* **Package Name:** `com.nullx.app`

## 📖 The Challenge
This APK contains 13 distinct vulnerabilities. However, only **5 of them chain together** to compromise the vault and decrypt the hidden flag. Your objective is to find the correct chain.

## 🎯 The 5-Step Exploit Chain
Can you figure out how these connect?
1. **Exported Debug Activity:** Leaks a ContentProvider URI and a debug token.
2. **SQL Injection:** The ContentProvider allows dumping the encrypted ciphertext from the database.
3. **Insecure Logging:** The AES Initialization Vector (IV) is leaked to Logcat.
4. **Insecure Data Storage:** The first half of the encryption key is stored in plaintext SharedPreferences.
5. **Native Secret:** The second half of the encryption key is hardcoded in a C++ `.so` library.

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

## 🚀 Getting Started
1. Download the [null.apk](https://github.com/ArjOps/null-android-lab/releases/download/v1.0.0/null.apk) from the Releases page.
2. Install it on an Android Emulator (`adb install null.apk`).
3. Try to extract the flag using the tools available in your environment (ADB, JADX, Frida, etc.).

## 🏆 Flag Format
The flag follows the format: `FLAG{...}`

## ⚠️ Spoilers
If you get stuck and want to see the full solution, read the [WRITEUP.md](WRITEUP.md). If you want to know the security policy, read [SECURITY.md](SECURITY.md).* `com.nullx.app`

## 📖 The Challenge
This APK contains 13 distinct vulnerabilities. However, only **5 of them chain together** to compromise the vault and decrypt the hidden flag. Your objective is to find the correct chain.

## 🎯 The 5-Step Exploit Chain
Can you figure out how these connect?
1. **Exported Debug Activity:** Leaks a ContentProvider URI and a debug token.
2. **SQL Injection:** The ContentProvider allows dumping the encrypted ciphertext from the database.
3. **Insecure Logging:** The AES Initialization Vector (IV) is leaked to Logcat.
4. **Insecure Data Storage:** The first half of the encryption key is stored in plaintext SharedPreferences.
5. **Native Secret:** The second half of the encryption key is hardcoded in a C++ `.so` library.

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

## 🚀 Getting Started
1. Download the [null.apk](https://github.com/ArjOps/null-android-lab/releases/download/v1.0.0/null.apk) from the Releases page.
2. Install it on an Android Emulator (`adb install null.apk`).
3. Try to extract the flag using the tools available in your environment (ADB, JADX, Frida, etc.).

## 🏆 Flag Format
The flag follows the format: `FLAG{...}`

## ⚠️ Spoilers
If you get stuck and want to see the full solution, read the [WRITEUP.md](WRITEUP.md). If you want to know the security policy, read [SECURITY.md](SECURITY.md).
