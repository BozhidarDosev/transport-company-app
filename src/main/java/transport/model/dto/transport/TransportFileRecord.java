package transport.model.dto.transport;

import java.time.LocalDate;

public record TransportFileRecord(
        Long id,
        String from,
        String to,
        LocalDate departure,
        LocalDate arrival,
        double price,
        boolean paid,
        Long driverId,
        Long companyId
) {

    public String toLine() {
        return id + ";" +
                from + ";" +
                to + ";" +
                departure + ";" +
                arrival + ";" +
                price + ";" +
                paid + ";" +
                driverId + ";" +
                companyId;
    }

    public static TransportFileRecord fromLine(String line) {
        String[] p = line.split(";");

        return new TransportFileRecord(
                Long.parseLong(p[0]),
                p[1],
                p[2],
                LocalDate.parse(p[3]),
                LocalDate.parse(p[4]),
                Double.parseDouble(p[5]),
                Boolean.parseBoolean(p[6]),
                Long.parseLong(p[7]),
                Long.parseLong(p[8])
        );
    }
}
