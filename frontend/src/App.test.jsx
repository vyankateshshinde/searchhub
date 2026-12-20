
import {
  render,
  screen,
  fireEvent,
  waitFor,
} from '@testing-library/react'

import {
  describe,
  it,
  expect,
  vi,
  beforeEach,
} from 'vitest'

import App from './App'
import { searchProducts } from './services/productService'

vi.mock('./services/productService', () => ({
  searchProducts: vi.fn(),
}))

describe('App Component', () => {
  beforeEach(() => {
    vi.clearAllMocks()
  })

  it('should display the Product Search heading', () => {
    render(<App />)

    expect(
      screen.getByRole('heading', { name: 'Product Search' })
    ).toBeInTheDocument()
  })

  it('should display the search input', () => {
    render(<App />)

    expect(
      screen.getByPlaceholderText('Search products by name...')
    ).toBeInTheDocument()
  })

  it('should display the initial search instruction', () => {
    render(<App />)

    expect(
      screen.getByText('Search for products')
    ).toBeInTheDocument()
  })

  it('should display products after searching', async () => {
    searchProducts.mockResolvedValue({
      items: [
        {
          id: 'FIX-001',
          name: 'Alpha Drill',
          category: 'TOOLS',
          priceCents: 10000,
        },
      ],
      page: 0,
      size: 20,
      total: 1,
      totalPages: 1,
    })

    render(<App />)

    fireEvent.change(
      screen.getByPlaceholderText('Search products by name...'),
      { target: { value: 'drill' } }
    )

    fireEvent.click(
      screen.getByRole('button', { name: 'Search' })
    )

    expect(
      await screen.findByText('Alpha Drill')
    ).toBeInTheDocument()

    expect(searchProducts).toHaveBeenCalledWith({
      query: 'drill',
      category: '',
      page: 0,
      size: 20,
    })
  })

  it('should filter products by category', async () => {
    searchProducts.mockResolvedValue({
      items: [],
      page: 0,
      size: 20,
      total: 0,
      totalPages: 0,
    })

    render(<App />)

    fireEvent.click(
      screen.getByRole('button', { name: 'Search' })
    )

    await waitFor(() => {
      expect(searchProducts).toHaveBeenCalledTimes(1)
    })

    const categorySelect = screen.getByRole('option', {
      name: 'All Categories',
    }).parentElement

    fireEvent.change(categorySelect, {
      target: { value: 'TOOLS' },
    })

    await waitFor(() => {
      expect(searchProducts).toHaveBeenLastCalledWith({
        query: '',
        category: 'TOOLS',
        page: 0,
        size: 20,
      })
    })
  })

  it('should load the next page', async () => {
    searchProducts.mockResolvedValue({
      items: [
        {
          id: 'FIX-001',
          name: 'Alpha Drill',
          category: 'TOOLS',
          priceCents: 10000,
        },
      ],
      page: 0,
      size: 20,
      total: 40,
      totalPages: 2,
    })

    render(<App />)

    fireEvent.click(
      screen.getByRole('button', { name: 'Search' })
    )

    expect(
      await screen.findByText('Alpha Drill')
    ).toBeInTheDocument()

    fireEvent.click(
      screen.getByRole('button', { name: 'Next' })
    )

    await waitFor(() => {
      expect(searchProducts).toHaveBeenLastCalledWith({
        query: '',
        category: '',
        page: 1,
        size: 20,
      })
    })
  })
})
