import type { Host } from "./host"

export interface Accommodation {
    id: number,
    name: string,
    category: string,
    state: string,
    host: Host,
    numRooms: number
}