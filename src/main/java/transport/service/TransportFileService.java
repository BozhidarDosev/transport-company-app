package transport.service;

import transport.model.dto.transport.TransportFileRecord;
import transport.model.entity.Transport;
import transport.repository.TransportRepository;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TransportFileService {

    private static final Path FILE = Path.of("transports.txt");
    private final TransportRepository repository = new TransportRepository();

    public void exportToFile() {
        try {
            List<String> lines = repository.findAll().stream()
                    .map(this::mapToRecord)
                    .map(TransportFileRecord::toLine)
                    .toList();

            Files.write(FILE, lines);
            System.out.println("Transports exported to " + FILE.toAbsolutePath());
        } catch (Exception e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }

    public void showFromFile() {
        try {
            Files.lines(FILE)
                    .map(TransportFileRecord::fromLine)
                    .forEach(this::printRecord);
        } catch (Exception e) {
            System.out.println("File not found");
        }
    }

    private TransportFileRecord mapToRecord(Transport t) {
        return new TransportFileRecord(
                t.getId(),
                t.getStartPoint(),
                t.getEndPoint(),
                t.getDepartureDate(),
                t.getArrivalDate(),
                t.getPrice(),
                t.isPaid(),
                t.getDriver().getId(),
                t.getCompany().getId()
        );
    }


    private void printRecord(TransportFileRecord r) {
        System.out.println(
                r.id() + " | " +
                        r.from() + " -> " + r.to() +
                        " | " + r.departure() + " -> " + r.arrival() +
                        " | price=" + r.price() +
                        " | paid=" + (r.paid() ? "YES" : "NO") +
                        " | driverId=" + r.driverId() +
                        " | companyId=" + r.companyId()
        );
    }

}
