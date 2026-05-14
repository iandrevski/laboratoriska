import { Box, Button, Card, CardActions, CardContent, Typography } from '@mui/material';
import InfoIcon from '@mui/icons-material/Info';
import EditIcon from '@mui/icons-material/Edit';
import DeleteIcon from '@mui/icons-material/Delete';
import type { Host } from '../../../../api/types/host.ts';
import { useNavigate } from 'react-router';

interface HostCardProps {
    host: Host;
}

const HostCard = ({ host }: HostCardProps) => {
    const navigate = useNavigate();

    return (
        <Card sx={{ maxWidth: 300 }}>
            <CardContent>
                <Typography variant='h5'>{host.name} {host.surname}</Typography>
            </CardContent>
            <CardActions sx={{ justifyContent: 'space-between' }}>
                <Button
                    startIcon={<InfoIcon/>}
                    onClick={() => navigate(`/hosts/${host.id}`)}
                >
                    Info
                </Button>
            </CardActions>
        </Card>
    );
};

export default HostCard;
