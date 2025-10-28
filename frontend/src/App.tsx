import React from 'react'
import ShortenForm from './components/ShortenForm'

export default function App(){
  return (
    <div style={{fontFamily: 'system-ui', padding: 24}}>
      <h1>Mini URL Shortener</h1>
      <ShortenForm />
    </div>
  )
}
