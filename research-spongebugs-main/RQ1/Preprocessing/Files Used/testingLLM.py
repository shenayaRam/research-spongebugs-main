# # has the token, used to check if LLM works at all. This is a test file, not part of the main pipeline.
# import requests

# API_URL = "https://llm.uod.otago.ac.nz/v1/chat/completions"
# API_KEY = "sk-y4hUBYJOEtXZVBDqbjbeGQ"

# HEADERS = {
#     "Content-Type": "application/json",
#     "Authorization": f"Bearer {API_KEY}"
# }

# payload = {
#     "model": "Kimi-K2.5",
#     "stream": False,
#     "messages": [
#         {"role": "user", "content": "Why is Python great for API integrations?"}
#     ]
# }

# try:
#     response = requests.post(API_URL, json=payload, headers=HEADERS, timeout=60)
#     response.raise_for_status()

#     result = response.json()
#     print(result["choices"][0]["message"]["content"])

# except requests.exceptions.RequestException as e:
#     print(f"HTTP Request failed: {e}")

import requests, os, json

API_URL = "https://llm.uod.otago.ac.nz/v1/chat/completions"
API_KEY = os.environ.get("OTAGO_LLM_API_KEY", "sk-y4hUBYJOEtXZVBDqbjbeGQ")

payload = {
    "model": "Kimi-K2.5",
    "messages": [
        {"role": "system", "content": "You are a Java repair system. Return ONLY corrected Java code."},
        {"role": "user", "content": "Fix this Java file:\n\npublic class Test { public static void main(String[] args) { int x = 1; } }"}
    ],
    "temperature": 0.1,
    "max_tokens": 512,
    "stream": False
}

r = requests.post(API_URL, json=payload, headers={
    "Content-Type": "application/json",
    "Authorization": f"Bearer {API_KEY}"
}, timeout=60)

print(r.status_code)
print(json.dumps(r.json(), indent=2))