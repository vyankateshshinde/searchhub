
import { useEffect, useState } from 'react'
import './App.css'
import { searchProducts } from './services/productService'

function App() {
  const [query, setQuery] = useState('')
  const [searchTerm, setSearchTerm] = useState('')
  const [category, setCategory] = useState('')
  const [page, setPage] = useState(0)
  const [size, setSize] = useState(20)

  const [products, setProducts] = useState([])
  const [total, setTotal] = useState(0)
  const [totalPages, setTotalPages] = useState(0)

  const [hasSearched, setHasSearched] = useState(false)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  useEffect(() => {
    if (!hasSearched) return

    let cancelled = false

    async function fetchProducts() {
      try {
        setLoading(true)
        setError('')

        const data = await searchProducts({
          query: searchTerm,
          category,
          page,
          size,
        })

        if (!cancelled) {
          setProducts(data.items)
          setTotal(data.total)
          setTotalPages(data.totalPages)
        }
      } catch (err) {
        if (!cancelled) {
          setError(err.message)
          setProducts([])
          setTotal(0)
          setTotalPages(0)
        }
      } finally {
        if (!cancelled) {
          setLoading(false)
        }
      }
    }

    fetchProducts()

    return () => {
      cancelled = true
    }
  }, [hasSearched, searchTerm, category, page, size])

  function handleSearch(event) {
    event.preventDefault()
    setPage(0)
    setSearchTerm(query.trim())
    setHasSearched(true)
  }

  return (
   <div className="container py-5">
  <header className="app-header">
    <h1>Product Search</h1>
    <p>Search and discover products by name and category.</p>
  </header>

  <main className="search-container">
    <section className="search-panel">
          <form onSubmit={handleSearch}>
            <div className="input-group mb-3">
              <input
                type="search"
                className="form-control"
                placeholder="Search products by name..."
                value={query}
                onChange={(event) => setQuery(event.target.value)}
                maxLength={80}
              />

              <button
                type="submit"
                className="btn btn-primary px-4"
                disabled={loading}
              >
                Search
              </button>
            </div>
          </form>

          <div className="row g-3">
            <div className="col-12 col-sm-6">
              <select
                className="form-select"
                value={category}
                onChange={(event) => {
                  setCategory(event.target.value)
                  setPage(0)
                }}
              >
                <option value="">All Categories</option>
                <option value="TOOLS">Tools</option>
                <option value="OFFICE">Office</option>
                <option value="ELECTRONICS">Electronics</option>
              </select>
            </div>

            <div className="col-12 col-sm-6">
              <select
                className="form-select"
                value={size}
                onChange={(event) => {
                  setSize(Number(event.target.value))
                  setPage(0)
                }}
              >
                <option value={10}>10 per page</option>
                <option value={20}>20 per page</option>
                <option value={30}>30 per page</option>
                <option value={50}>50 per page</option>
                <option value={100}>100 per page</option>
              </select>
            </div>
          </div>
        </section>

        {!hasSearched && (
          <div className="empty-state">
            <h5>Search for products</h5>
            <p className="mb-0">
              Enter a product name and click Search to see results.
            </p>
          </div>
        )}

        {hasSearched && (
          <section>
            <div className="results-header">
              <h2>Products</h2>
              <span className="results-count">
                {total} products found
              </span>
            </div>

            {loading && (
              <div className="text-center py-5">
                <div className="spinner-border text-primary" />
                <p className="text-secondary mt-2">
                  Loading products...
                </p>
              </div>
            )}

            {error && (
              <div className="alert alert-danger">{error}</div>
            )}

            {!loading && !error && (
              <>
                {products.length === 0 ? (
                  <div className="empty-state">
                    <h5>No products found</h5>
                    <p className="mb-0">
                      Try another search term or category.
                    </p>
                  </div>
                ) : (
                  <div className="row g-3">
                    {products.map((product) => (
                      <div
                        className="col-12 col-sm-6 col-lg-4"
                        key={product.id}
                      >
                        <article className="card product-card">
                          <div className="card-body">
                            <h3 className="product-name">
                              {product.name}
                            </h3>

                            <span className="category-badge">
                              {product.category}
                            </span>

                            <p className="product-price">
                              ${(product.priceCents / 100).toFixed(2)}
                            </p>
                          </div>
                        </article>
                      </div>
                    ))}
                  </div>
                )}

                {totalPages > 0 && (
                  <div className="pagination-container">
                    <button
                      className="btn btn-outline-primary"
                      disabled={page === 0}
                      onClick={() => setPage((current) => current - 1)}
                    >
                      Previous
                    </button>

                    <span className="page-indicator">
                      Page {page + 1} of {totalPages}
                    </span>

                    <button
                      className="btn btn-outline-primary"
                      disabled={page + 1 >= totalPages}
                      onClick={() => setPage((current) => current + 1)}
                    >
                      Next
                    </button>
                  </div>
                )}
              </>
            )}
          </section>
        )}
      </main>
    </div>
  )
}

export default App
