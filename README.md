# **Dropbox Business API Integration**

### 📘 **Overview**
This project demonstrates secure integration with the **Dropbox Business API** using **Java**.  
It retrieves team member details through the `/team/members/list` endpoint using OAuth 2.0 authentication.

---

### ⚙️ **Tech Stack**
- **Language:** Java  
- **API:** Dropbox Business API  
- **Libraries:** `java-dotenv`, `kotlin-stdlib`  
- **Tools:** Postman, VS Code, GitHub  

---

### 🔐 **Authentication**
- Dropbox OAuth 2.0 access token generated from the Developer Console.  
- Scopes used: `team_info.read`, `team_data.member`, `events.read`, `account_info.read`, `members.read`.  
- Token stored securely in `.env` and loaded dynamically using `java-dotenv` — **never hardcoded**.  

---

### 💻 **Code Explanation**

The program securely interacts with the **Dropbox Business API** to retrieve team member details.  
Below is a breakdown of the main steps in the code:

---

#### 1. **Load the Dropbox Access Token**
```java
Dotenv dotenv = Dotenv.load();
String ACCESS_TOKEN = dotenv.get("DROPBOX_TOKEN");
```
Loads the Dropbox access token from the `.env` file using the `java-dotenv` library.  
This prevents hardcoding sensitive credentials directly in the source code.

---

#### 2. **Establish HTTP Connection**
```java
URL url = new URL("https://api.dropboxapi.com/2/team/members/list");
HttpURLConnection conn = (HttpURLConnection) url.openConnection();
```
`HttpURLConnection` is used to create and manage an HTTP connection to the Dropbox API endpoint.  
It allows sending requests and receiving responses over HTTPS.

---

#### 3. **Set Request Type and Headers**
```java
conn.setRequestMethod("POST");
conn.setRequestProperty("Authorization", "Bearer " + ACCESS_TOKEN);
conn.setRequestProperty("Content-Type", "application/json");
conn.setDoOutput(true);
```
Defines the HTTP request type (`POST`) and attaches headers:
- **Authorization** → sends the OAuth access token  
- **Content-Type** → specifies JSON format for the request body

---

#### 4. **Send Request Data**
```java
String jsonInput = "{"limit": 10}";
try (OutputStream os = conn.getOutputStream()) {
    os.write(jsonInput.getBytes("utf-8"));
}
```
Sends a small JSON payload (`{"limit": 10}`) to request a limited list of team members.

---

#### 5. **Read and Display the Response**
```java
int responseCode = conn.getResponseCode();
BufferedReader reader = new BufferedReader(new InputStreamReader(
    (responseCode >= 200 && responseCode < 300)
        ? conn.getInputStream()
        : conn.getErrorStream()
));
```
Reads the JSON response from Dropbox and prints it to the console.  
If the status code is `200`, it indicates a successful API call.

---

**✅ Output Example:**
```json
{
    "members": [
        {
            "profile": {
                "team_member_id": "dbmid:AABAXVOyPOQK23mhQnRG5Qvr0N43EdyXZG8",
                "account_id": "dbid:AADmd41vjdSSoa4cTThk5nuu4inQW5qJCBw",
                "email": "harshalpatel45678@gmail.com",
                "email_verified": true,
                "secondary_emails": [],
                "status": {
                    ".tag": "active"
                },
                "name": {
                    "given_name": "Harshal",
                    "surname": "Patel",
                    "familiar_name": "Harshal",
                    "display_name": "Harshal Patel",
                    "abbreviated_name": "HP"
                },
                "membership_type": {
                    ".tag": "full"
                },
                "joined_on": "2025-11-08T07:10:38Z",
                "groups": [
                    "g:dc137a89fab0635a0000000000000003"
                ],
                "member_folder_id": "13224115153",
                "root_folder_id": "13234324433"
            },
            "role": {
                ".tag": "team_admin"
            }
        }
    ],
    "cursor": "AAAUEqlHJuwBdby8F1KmhPIWOZCGJ-ULH7BQG9siaf1nDV9gRI2LlyMSi5cuS4rA6yYoVA_JeS-DLkYIRSfq6ynvVJaBDZv6ku286fv_0_VccQ",
    "has_more": false
}

```

---

### 🛡️ **Security**
- `.env`, `lib/`, and `.class` files are excluded via `.gitignore`.  
- Access tokens are securely stored and never committed to GitHub.  
- Prevents exposure of sensitive credentials or dependencies.

---

### 🧰 **How to Run**
```bash
javac -cp ".;lib/java-dotenv-5.2.2.jar;lib/kotlin-stdlib-1.9.22.jar" DropboxTeamMembers.java
java -cp ".;lib/java-dotenv-5.2.2.jar;lib/kotlin-stdlib-1.9.22.jar" DropboxTeamMembers
```

---

### 👤 **Author**
**Harshal Patel**  
Java Backend Developer  
GitHub: [@harshal045](https://github.com/harshal045)
