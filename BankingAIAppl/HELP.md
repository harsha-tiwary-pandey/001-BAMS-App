# Banking AI

A small Spring AI chat API that uses three tools backed by an in-memory H2 database:

- `getAccountDetails` returns the account holder and account type.
- `getBalance` returns the account balance.
- `getTransactionDetails` returns up to 10 recent transactions.

The database is initialized with sample accounts `100001` and `100002` at startup.

## Run

Install [Ollama](https://ollama.com), then download the model:

```powershell
ollama pull llama3.1
```

Start the app with Ollama running:

```powershell
.\mvnw.cmd spring-boot:run
```

Ollama defaults to `http://localhost:11434`. To use a different Ollama server, set
`OLLAMA_BASE_URL` before starting the app.

Send a chat message:

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/chat `
  -ContentType "application/json" `
  -Body '{"message":"What is the balance of account 100001?"}'
```

The response is JSON with an `answer` field. The H2 console is available at
`http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:bankdb`, user: `sa`).
