# LLM-Powered File System Assistant

A Spring Boot application that uses a local LLM through Ollama to understand natural language commands and perform file system operations such as reading, writing, listing files, and searching inside text/PDF documents.

## Features

- Natural language commands  
- Read file content  
- Write content to files  
- Search keywords in text files  
- Search keywords in PDF files  
- List files in folders  
- Local AI processing with Ollama  
- REST API with Spring Boot  

## Tech Stack

- Java 17+  
- Spring Boot  
- Spring AI  
- Ollama  
- Maven  
- Apache PDFBox  

## How the Project Works

1. User sends a prompt to the REST API  
   Example: `Read from test.txt`

2. Spring Boot receives the request.

3. The LLM running in Ollama interprets the user's intent.

4. Spring AI maps the request to the correct tool/function.

5. The application performs the file operation.

6. A response is returned to the user.

## Architecture Flow

```text
User Prompt -> Controller -> AI Service -> Tool Execution -> File System -> Response
