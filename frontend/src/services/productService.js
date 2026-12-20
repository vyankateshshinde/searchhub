
const API_BASE_URL = 'http://localhost:8080/api/products'

export async function searchProducts({
  query = '',
  category = '',
  page = 0,
  size = 20,
}) {
  const params = new URLSearchParams({
    q: query,
    page: String(page),
    size: String(size),
  })

  if (category) {
    params.append('category', category)
  }

  const response = await fetch(
    `${API_BASE_URL}/search?${params.toString()}`
  )

  if (!response.ok) {
    throw new Error(`Search failed (${response.status})`)
  }

  return response.json()
}
