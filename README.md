# AES Encryption & Decryption Web Application

A Java 17 + Spring Boot web application demonstrating AES-256-GCM encryption and decryption.

## Run in Eclipse
1. Install JDK 17 and Eclipse IDE for Java Developers.
2. Extract this project ZIP.
3. In Eclipse choose **File → Import → Maven → Existing Maven Projects**.
4. Select the extracted `AES_Web_Application` folder and finish.
5. Wait for Maven dependencies to download.
6. Open `AesWebApplication.java` and choose **Run As → Java Application**.
7. Open http://localhost:8080

## Run with Maven
`mvn spring-boot:run`

## Render deployment
1. Push the complete project folder to a GitHub repository.
2. In Render choose **New → Web Service**, connect the repository, and select **Docker** as the runtime.
3. Leave Dockerfile path as `./Dockerfile` and root directory blank if the Dockerfile is at repository root.
4. Deploy. Render will provide a public URL.

## AES key configuration
The included default key is only for local classroom demonstration. For Render, create an environment variable named `AES_KEY_BASE64` containing a Base64-encoded, randomly generated 32-byte key. Keep it private and do not commit it to GitHub. Use the same key for later decryption of messages encrypted by that deployment. If the key changes, old ciphertext cannot be decrypted.

A Base64 key can be generated locally with Java or another trusted cryptographic random generator. Do not use a key from a public example in a real system.

## Notes
- AES-GCM uses a fresh random 96-bit nonce for every encryption.
- Output is Base64 of nonce + authenticated ciphertext.
- This is an educational demonstration, not a complete production messaging service.
