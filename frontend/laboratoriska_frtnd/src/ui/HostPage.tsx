import useHosts from '../hooks/useHosts.ts';
import { Box, CircularProgress } from '@mui/material';
import HostGrid from './components/layout/Host/HostGrid.tsx';

const HostPage = () => {
    const { hosts, loading } = useHosts();

    return (
        <Box className='products-box'>
            {loading && (
                <Box className='progress-box'>
                    <CircularProgress/>
                </Box>
            )}
            {!loading && <HostGrid hosts={hosts}/>}
        </Box>

    );
};

export default HostPage;
