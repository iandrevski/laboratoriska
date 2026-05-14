import { useEffect, useState, useCallback } from 'react';
import bookApi from '../api/accommodationApi';
import type { Accommodation } from '../api/types/accommodation';

const useAccommodations = () => {
    const [accommodations, setAccommodations] = useState<Accommodation[]>([]);
    const [loading, setLoading] = useState<boolean>(true);
    const [error, setError] = useState<Error | null>(null);

    const fetch = useCallback(async () => {
        setLoading(true);
        try {
            const response = await bookApi.getAccommodations();
            setAccommodations(response.data);
        } catch (error) {
            setError(error instanceof Error ? error : new Error('An unknown error occurred.'))
        } finally {
            setLoading(false);
        }
    }, []);


    useEffect(() => {
        void fetch();
    }, [fetch]);

    return { accommodations, loading, error, fetch };
};

export default useAccommodations;
