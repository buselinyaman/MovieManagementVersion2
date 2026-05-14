import { useState } from 'react'
import Home from './components/Home';
import Category from './components/Category';
import Movie from './components/Movie';
import Classification from './components/Classification';
import About from './components/About';
import Pdf from './components/Pdf';
import './App.css'

function App() {
  const [page, setPage] = useState('home');

  const handle = (arg) => {
      setPage(arg);
  }

  return (
    <div>
      <ul>
        <li><a style={{color: 'white'}} onClick={() => handle('home')}>Home</a></li>
        <li><a style={{color: 'wheat'}} onClick={() => handle('movie')}>Movies</a></li>
        <li><a style={{color: 'wheat'}} onClick={() => handle('category')}>Categories</a></li>
        <li><a style={{color: 'wheat'}} onClick={() => handle('classification')}>Classifications</a></li>
        <li><a style={{color: 'wheat'}} onClick={() => handle('pdf')}>Pdf</a></li>
        <li><a style={{color: 'wheat'}} onClick={() => handle('about')}>About</a></li>
      </ul>

      {page === 'home' && <Home/>}
      {page === 'movie' && <Movie/>}
      {page === 'category' && <Category/>}
      {page === 'classification' && <Classification/>}
      {page === 'pdf' && <Pdf/>}
      {page === 'about' && <About/>}
    </div>
  )
}

export default App