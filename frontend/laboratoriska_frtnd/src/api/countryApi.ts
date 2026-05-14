import axiosInstance from './axios/axios.ts';
import type { Country } from "../types/Country.ts";


const countryApi = {
    getCountries: async () => {
        return await axiosInstance.get<Country[]>('/countries');
    },
    findWithDetailsById: async (id: string) => {
        return await axiosInstance.get<Country>(`/countries/${id}`);
    }
};

export default countryApi;
