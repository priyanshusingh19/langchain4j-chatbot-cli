# Gemini AI Interactive Console (Java)

This is a simple Java-based interactive console application that utilizes Google's Gemini AI model via the **LangChain4j** framework. It allows you to chat with the `gemini-2.5-flash` model directly from your terminal.

## Features

- **Interactive Console Chat:** Have a back-and-forth conversation with Gemini directly in the console.
- **LangChain4j Integration:** Uses the official `langchain4j-google-ai-gemini` library to communicate with the Gemini API.
- **Environment Variables:** Easily manage your sensitive API keys using a `.env` file via `dotenv-java`.

## Prerequisites

- **Java JDK 17** or higher.
- **Maven** for building and managing dependencies.
- A **Google Gemini API Key**. You can get one from [Google AI Studio](https://aistudio.google.com/app/apikey).

## Setup & Run

1. **Clone the repository** (if from version control) and navigate to the project root:
   ```bash
   cd lc-gemini
   ```

2. **Configure Environment Variables:**
   - Create a file named `.env` in the root of the project directory. You can use `.env.example` as a template.
   - Add your Gemini API key to the `.env` file:
     ```env
     GOOGLE_API_KEY=your_actual_api_key_here
     ```

3. **Build the project:**
   Compile the code and manage dependencies using Maven:
   ```bash
   mvn clean compile
   ```

4. **Run the Application:**
   Execute the `Application` main class. In IDEs like IntelliJ or Eclipse, you can simply run `com.gangforcode.Application.main()`.

   Alternatively, via command line using `exec-maven-plugin`:
   ```bash
   mvn exec:java -Dexec.mainClass="com.gangforcode.Application"
   ```

## Usage

Once the application starts, you will see a prompt in the terminal:

```console
=====================================
🤖 Gemini AI Interactive Console
Type 'exit' to quit.
=====================================

You: 
```

- Type your question or message and hit **Enter**. The AI will process it and respond.
- Type `exit` and hit **Enter** to quit the application gracefully.

## Dependencies

- [LangChain4j Google AI Gemini](https://docs.langchain4j.dev/integrations/language-models/google-ai-gemini) (`dev.langchain4j:langchain4j-google-ai-gemini`)
- [Dotenv Java](https://github.com/cdimascio/dotenv-java) (`io.github.cdimascio:dotenv-java`)
