import { useEffect, useState, useCallback } from 'react';
import countryApi from '../api/countryApi';
import type { Country } from '../api/types/Country';

const useCountries = () => {
    const [countries, setCountries] = useState<Country[]>([]);
    const [loading, setLoading] = useState<boolean>(true);
    const [error, setError] = useState<Error | null>(null);

    const fetch = useCallback(async () => {
        setLoading(true);
        try {
            const response = await countryApi.getCountries();
            setCountries(response.data);
        } catch (error) {
            setError(error instanceof Error ? error : new Error('An unknown error occurred.'))
        } finally {
            setLoading(false);
        }
    }, []);


    useEffect(() => {
        void fetch();
    }, [fetch]);

    return { countries, loading, error, fetch };
};

export default useCountries;
