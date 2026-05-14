import useCountries from '../hooks/useCountries.ts';
import { Box, CircularProgress } from '@mui/material';
import CountryGrid from './components/layout/Country/CountryGrid.tsx';
import { useState } from 'react';
import { FormControl, InputLabel, Select, MenuItem } from '@mui/material';


const AuthorsPage = () => {
    const { countries, loading } = useCountries();

    const [selectedContinent, setSelectedContinent] = useState<string>('');

    const filteredCountries = countries.filter((country) => {
        if (!selectedContinent) return true;
        return country.continent === selectedContinent;
    });

    return (
        <Box className='products-box'>
            <FormControl fullWidth>
                <InputLabel>Continent</InputLabel>
                <Select
                    value={selectedContinent}
                    label="Continent"
                    onChange={(e) => setSelectedContinent(e.target.value)}
                >
                    <MenuItem value="">All</MenuItem>
                    <MenuItem value="Europe">Europe</MenuItem>
                    <MenuItem value="Asia">Asia</MenuItem>
                    <MenuItem value="Africa">Africa</MenuItem>
                    <MenuItem value="North America">North America</MenuItem>
                    <MenuItem value="South America">South America</MenuItem>
                    <MenuItem value="Australia">Australia</MenuItem>
                </Select>
            </FormControl>
            {loading && (
                <Box className='progress-box'>
                    <CircularProgress/>
                </Box>
            )}
            {!loading && <CountryGrid countries={filteredCountries}/>}
        </Box>

    );
};

export default AuthorsPage;
