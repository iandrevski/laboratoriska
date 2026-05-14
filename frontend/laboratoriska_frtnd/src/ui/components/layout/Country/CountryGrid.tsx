import type { Country } from '../../../../api/types/Country.ts';
import { Grid } from '@mui/material';
import CountryCard from './CountryCard.tsx';

interface CountryGridProps {
    countries: Country[];
}

const CountryGrid = ({ countries }: CountryGridProps) => {
    return (
        <Grid container spacing={{ xs: 2, md: 3 }}>
            {countries.map((country) => (
                <Grid size={{ xs: 12, sm: 6, md: 4, lg: 3 }}>
                    <CountryCard country={country}/>
                </Grid>
            ))}
        </Grid>
    );
};

export default CountryGrid;
