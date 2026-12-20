
import { describe, it, expect, vi, afterEach } from 'vitest'
import { searchProducts } from './productService'

describe('Product Service', () => {
  afterEach(() => {
    vi.unstubAllGlobals()
  })

  it('should call API with default search parameters', async () => {
    const mockResponse = {
      items: [],
      page: 0,
      size: 20,
      total: 0,
      totalPages: 0,
    }

    const fetchMock = vi.fn().mockResolvedValue({
      ok: true,
      json: vi.fn().mockResolvedValue(mockResponse),
    })

    vi.stubGlobal('fetch', fetchMock)

    const result = await searchProducts({})

    expect(fetchMock).toHaveBeenCalledWith(
      'http://localhost:8080/api/products/search?q=&page=0&size=20'
    )

    expect(result).toEqual(mockResponse)
  })

  it('should include category in API request', async () => {
    const fetchMock = vi.fn().mockResolvedValue({
      ok: true,
      json: vi.fn().mockResolvedValue({ items: [] }),
    })

    vi.stubGlobal('fetch', fetchMock)

    await searchProducts({
      query: 'drill',
      category: 'TOOLS',
      page: 1,
      size: 10,
    })

    expect(fetchMock).toHaveBeenCalledWith(
      'http://localhost:8080/api/products/search?q=drill&page=1&size=10&category=TOOLS'
    )
  })

  it('should throw error when API request fails', async () => {
    const fetchMock = vi.fn().mockResolvedValue({
      ok: false,
      status: 400,
    })

    vi.stubGlobal('fetch', fetchMock)

    await expect(searchProducts({}))
      .rejects.toThrow('Search failed (400)')
  })
})
