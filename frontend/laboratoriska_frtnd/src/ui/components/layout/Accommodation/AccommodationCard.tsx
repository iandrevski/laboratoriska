import { Box, Button, Card, CardActions, CardContent, Typography } from '@mui/material';
import InfoIcon from '@mui/icons-material/Info';
import EditIcon from '@mui/icons-material/Edit';
import DeleteIcon from '@mui/icons-material/Delete';
import type { Accommodation } from '../../../../api/types/accommodation.ts';
import { useNavigate } from 'react-router';

interface AccommodationCardProps {
    accommodation: Accommodation;
    onOpen: (accommodation: Accommodation) => void;
}

const AccommodationCard = ({ accommodation, onOpen }: AccommodationCardProps) => {
    const navigate = useNavigate();

    return (
        <Card sx={{ maxWidth: 300 }}>
            <CardContent>
                <Typography variant='h5'>{accommodation.name}</Typography>
            </CardContent>
            <CardActions sx={{ justifyContent: 'space-between' }}>
                <Button onClick={() => onOpen(accommodation)}>
                    View Details
                </Button>
            </CardActions>
        </Card>
    );
};

export default AccommodationCard;
