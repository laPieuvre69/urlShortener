import React, { useState } from 'react'

const API_BASE = import.meta.env.VITE_API_BASE || "http://localhost:8080";

export default function ShortenForm(){
  const [url, setUrl] = useState('')
  const [result, setResult] = useState<string|null>(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState<string|null>(null)

  async function onSubmit(e: React.FormEvent){
    e.preventDefault()
    setLoading(true); setError(null)
    try {
      const res = await fetch((import.meta.env.VITE_API_BASE ?? '') + '/api/urls', {
        method: 'POST',
        headers: {'Content-Type':'application/json'},
        body: JSON.stringify({ longUrl: url })
      })
      if(!res.ok) throw new Error('API error')
      const data = await res.json()
      setResult(data.shortUrl)
    } catch (err:any) {
      setError(err.message || 'Erreur')
    } finally { setLoading(false) }
  }

  return (
    <div>
      <form onSubmit={onSubmit}>
        <input style={{width: 480}} value={url} onChange={e=>setUrl(e.target.value)} placeholder="https://example.org" />
        <button style={{marginLeft:8}} disabled={loading}>Raccourcir</button>
      </form>
      {error && <div style={{color:'red'}}>{error}</div>}
      {result && <div style={{marginTop:12}}>URL courte: <a href={result} target="_blank" rel="noreferrer">{result}</a></div>}
    </div>
  )
}
