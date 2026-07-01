# has the token, used to check if LLM works at all. This is a test file, not part of the main pipeline.
import requests

API_URL = "https://llm.uod.otago.ac.nz/v1/chat/completions"
API_KEY = "sk-y4hUBYJOEtXZVBDqbjbeGQ"

HEADERS = {
    "Content-Type": "application/json",
    "Authorization": f"Bearer {API_KEY}"
}

payload = {
    "model": "Kimi-K2.5",
    "stream": False,
    "messages": [
        {"role": "user", "content": "Why is Python great for API integrations?"}
    ]
}

try:
    response = requests.post(API_URL, json=payload, headers=HEADERS, timeout=60)
    response.raise_for_status()

    result = response.json()
    print(result["choices"][0]["message"]["content"])

except requests.exceptions.RequestException as e:
    print(f"HTTP Request failed: {e}")

