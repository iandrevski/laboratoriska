import axiosInstance from './axios/axios.ts';
import type { Host } from './types/host.ts';


const hostApi = {
    getHosts: async () => {
        return await axiosInstance.get<Host[]>('/hosts');
    },

    findWithDetailsById: async (id: string) => {
        return await axiosInstance.get<Host>(`/hosts/${id}`);
    }

};

export default hostApi;
