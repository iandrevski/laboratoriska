package mk.finki.lab1b.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class HostStatsDto {
    private Long good;
    private Long bad;
    private Long rented;
    private Long available;

    public HostStatsDto(Long good, Long bad, Long rented, Long available) {
        this.good = good;
        this.bad = bad;
        this.rented = rented;
        this.available = available;
    }
}
