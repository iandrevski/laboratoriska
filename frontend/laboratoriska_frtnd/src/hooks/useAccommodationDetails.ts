import { useCallback, useEffect, useState } from 'react';
import bookApi from '../api/accommodationApi';
import type { Accommodation } from '../api/types/accommodation';

const useAccommodationsDetails = (id?: string) => {
    const [accommodationDetails, setAccommodationDetails] = useState<Accommodation | null>(null);
    const [loading, setLoading] = useState<boolean>(false);
    const [error, setError] = useState<Error | null>(null);

    const fetch = useCallback(async () => {
        if (!id) {
            return;
        }

        setLoading(true);

        try {
            const response = await bookApi.findWithDetailsById(id);
            setAccommodationDetails(response.data);
            setError(null);
        } catch (err) {
            setError(err instanceof Error ? err : new Error('An unknown error occurred.'));
        } finally {
            setLoading(false);
        }
    }, [id]);

    useEffect(() => {
        void fetch();
    }, [fetch]);

    return { accommodationDetails, loading, error };
};

export default useAccommodationsDetails;
