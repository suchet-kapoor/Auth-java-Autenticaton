import { useEffect, useState } from 'react'
import './App.css'

type Health = { status: string; message: string }

function App() {
  const [health, setHealth] = useState<Health | null>(null)
  const [error, setError] = useState<string | null>(null)
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    fetch('/api/health')
      .then((res) => {
        if (!res.ok) throw new Error(`HTTP ${res.status}`)
        return res.json() as Promise<Health>
      })
      .then((data) => setHealth(data))
      .catch((err) => setError(err instanceof Error ? err.message : String(err)))
      .finally(() => setLoading(false))
  }, [])

  return (
    <main className="welcome">
      <div className="card">
        <h1>Welcome 👋</h1>
        <p className="subtitle">You're looking at the new frontend for the Auth demo app.</p>

        <div
          className={`health ${!loading && health?.status === 'UP' ? 'ok' : ''} ${
            !loading && error ? 'down' : ''
          }`}
        >
          {loading && <span className="dot pulse" />}
          {!loading && health && <span className="dot ok" />}
          {!loading && error && <span className="dot down" />}
          <span>
            {loading && 'Checking backend…'}
            {!loading && health && (
              <>
                Backend <strong>{health.status}</strong> — {health.message}
              </>
            )}
            {!loading && error && <>Backend unreachable ({error})</>}
          </span>
        </div>
      </div>
    </main>
  )
}

export default App
