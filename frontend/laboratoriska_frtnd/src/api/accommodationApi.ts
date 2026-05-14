import axiosInstance from './axios/axios.ts';
import type { Accommodation } from "./types/accommodation.ts";


const accommodationApi = {
    getAccommodations: async () => {
        return await axiosInstance.get<Accommodation[]>('/accommodations');
    },

    findWithDetailsById: async (id: string) => {
        return await axiosInstance.get<Accommodation>(`/accommodations/${id}`);
    }
};

export default accommodationApi;
