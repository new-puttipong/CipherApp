# 🚀 Quick Start Guide

## Building and Running the App

### Option 1: Using Android Studio (Recommended)

1. **Open Project**
   ```
   File → Open → Select CipherApp folder
   ```

2. **Wait for Gradle Sync**
    - Android Studio will automatically sync dependencies
    - Wait for the process to complete

3. **Run the App**
    - Click the green "Run" button (▶️) in the toolbar
    - Or press `Shift + F10` (Windows/Linux) or `Control + R` (Mac)
    - Select your device or emulator

### Option 2: Using Command Line

1. **Build the App**
   ```bash
   cd /Users/newputtipong/Documents/Coding/AndroidStudioProjects/CipherApp
   ./gradlew assembleDebug
   ```

2. **Install on Device**
   ```bash
   ./gradlew installDebug
   ```

3. **Run Tests**
   ```bash
   ./gradlew test
   ```

## Using the App

### Encrypting Text

1. **Select Cipher**
    - Tap on one of the cipher chips:
        - Caesar Cipher
        - Vigenère Cipher
        - ROT13 Cipher
        - XOR Cipher

2. **Choose Operation**
    - Ensure "Encrypt" is selected

3. **Enter Your Text**
    - Type or paste your plaintext in the input field

4. **Provide a Key** (if needed)
    - Caesar: Enter a number (e.g., `3`)
    - Vigenère: Enter a keyword (e.g., `SECRET`)
    - ROT13: No key needed
    - XOR: Enter any text (e.g., `MYKEY`)

5. **Encrypt**
    - Tap the "Encrypt" button
    - Your encrypted text appears in the output section

### Decrypting Text

1. **Select the Same Cipher** used for encryption

2. **Choose "Decrypt"** operation

3. **Enter the Ciphertext** in the input field

4. **Enter the Same Key** used for encryption

5. **Decrypt**
    - Tap the "Decrypt" button
    - Your original plaintext appears

## Examples

### Caesar Cipher Example
```
Input:     HELLO WORLD
Key:       3
Operation: Encrypt
Output:    KHOOR ZRUOG
```

### Vigenère Cipher Example
```
Input:     ATTACKATDAWN
Key:       LEMON
Operation: Encrypt
Output:    LXFOPVEFRNHR
```

### ROT13 Example
```
Input:     HELLO WORLD
Key:       (not needed)
Operation: Encrypt
Output:    URYYB JBEYQ
```

### XOR Example
```
Input:     HELLO
Key:       SECRET
Operation: Encrypt
Output:    (binary output)
```

## Tips

- **Caesar Cipher**: Only accepts numeric keys
- **ROT13**: Encrypting twice returns the original text
- **Vigenère**: Longer keys provide better security
- **XOR**: Same operation for encrypt and decrypt
- Use the **Clear** button to reset all fields

## Troubleshooting

### App Won't Build
- Ensure Android Studio is up to date
- Try: `File → Invalidate Caches → Invalidate and Restart`
- Check that Java 11 or higher is installed

### Gradle Sync Failed
- Check internet connection
- Try: `./gradlew clean build`
- Ensure SDK 35 is installed

### Tests Won't Run
- Right-click on test file → Run
- Or use: `./gradlew test`

## Project Structure

```
CipherApp/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   └── java/.../cipherapp/
│   │   │       ├── crypto/          ← Cipher algorithms
│   │   │       ├── viewmodel/       ← Business logic
│   │   │       ├── ui/screens/      ← UI components
│   │   │       └── MainActivity.kt
│   │   └── test/                    ← Unit tests
│   └── build.gradle.kts
├── README.md                        ← Full documentation
├── IMPLEMENTATION_SUMMARY.md        ← Implementation details
├── CHECKLIST.md                     ← Completion checklist
└── QUICK_START.md                   ← This file
```

---

Happy encrypting! 🔐

