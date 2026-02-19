const API_BASE = "http://localhost:8080/api"

export async function createCase(data) {
  const res = await fetch(`${API_BASE}/cases`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(data)
  })

  if (!res.ok) {
    const text = await res.text()
    throw new Error(text)
  }

  return res.json()
}

export async function getWallet(userId) {
  const res = await fetch(`${API_BASE}/wallet/${userId}`)
  return res.json()
}
