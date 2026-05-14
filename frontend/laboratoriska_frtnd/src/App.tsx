import { BrowserRouter, Route, Routes } from 'react-router-dom';
import HostPage from './ui/HostPage';
import CountryPage from './ui/CountryPage'
import AccommodationPage from './ui/AccommodationPage'
import Layout from './ui/components/layout/Layout/Layout'
import HostDetailsPage from './ui/pages/HostDetailsPage';
import AccommodationDetailsPage from './ui/pages/AccommodationDetailsPage';
import CountryDetailsPage from './ui/pages/CountryDetailsPage';

function App() {

  return (
      <BrowserRouter>
        <Routes>
          <Route path='/' element={<Layout />}>
            <Route path='hosts' element={<HostPage />} />
            <Route path='countries' element={<CountryPage />} />
            <Route path='accommodations' element={<AccommodationPage />} />
            <Route path='hosts/:id' element={<HostDetailsPage />} />
            <Route path='accommodations/:id' element={<AccommodationDetailsPage />} />
            <Route path='countries/:id' element={<CountryDetailsPage />} />
          </Route>
        </Routes>
      </BrowserRouter>

  )
}

export default App
