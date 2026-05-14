import useAccommodations from '../hooks/useAccommodations.ts';
import {
    Box,
    CircularProgress,
    FormControl,
    InputLabel,
    MenuItem,
    Select,
    Dialog,
    DialogTitle,
    DialogContent,
    Typography,
    IconButton
} from '@mui/material';

import CloseIcon from '@mui/icons-material/Close';
import AccommodationGrid from './components/layout/Accommodation/AccommodationGrid.tsx';
import { useState } from 'react';
import type { Accommodation } from "../api/types/accommodation.ts";

interface AccommodationGridProps {
    accommodations: Accommodation[];
    onOpen: (accommodation: Accommodation) => void;
}

const AccommodationPage = () => {
    const { accommodations, loading } = useAccommodations();

    const [selectedAccommodation, setSelectedAccommodation] = useState<Accommodation | null>(null);
    const [open, setOpen] = useState(false);

    const [conditionFilter, setConditionFilter] = useState('');

    const filteredAccommodations = accommodations.filter((a) => {
        if (!conditionFilter) return true;
        return a.state === conditionFilter;
    });

    const handleOpen = (accommodation: Accommodation) => {
        setSelectedAccommodation(accommodation);
        setOpen(true);
    };

    const handleClose = () => {
        setOpen(false);
        setSelectedAccommodation(null);
    };

    return (
        <Box className="products-box">

            {/* FILTER */}
            <FormControl sx={{ minWidth: 200, mb: 3 }}>
                <InputLabel>Condition</InputLabel>

                <Select
                    value={conditionFilter}
                    label="Type"
                    onChange={(e) => setConditionFilter(e.target.value as string)}
                >
                    <MenuItem value="">All</MenuItem>
                    <MenuItem value="HOTEL">HOTEL</MenuItem>
                    <MenuItem value="ROOM">ROOM</MenuItem>
                </Select>
            </FormControl>

            {/* LOADING */}
            {loading && (
                <Box className="progress-box">
                    <CircularProgress />
                </Box>
            )}

            {/* GRID */}
            {!loading && (
                <AccommodationGrid
                    accommodations={filteredAccommodations}
                    onOpen={handleOpen}
                />
            )}

            <Dialog open={open} onClose={handleClose} fullWidth maxWidth="sm">
                <DialogTitle>
                    Accommodation Details

                    <IconButton
                        onClick={handleClose}
                        style={{ position: 'absolute', right: 10, top: 10 }}
                    >
                        <CloseIcon />
                    </IconButton>
                </DialogTitle>

                <DialogContent dividers>
                    {selectedAccommodation && (
                        <>
                            <Typography variant="h6">
                                {selectedAccommodation.name}
                            </Typography>

                            <Typography>
                                {selectedAccommodation.numRooms}
                            </Typography>

                            <Typography>
                                Price: {selectedAccommodation.category} €
                            </Typography>

                            <Typography>
                                Location: {selectedAccommodation.category}
                            </Typography>
                        </>
                    )}
                </DialogContent>
            </Dialog>

        </Box>
    );
};

export default AccommodationPage;