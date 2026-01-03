package transport.service;

import transport.repository.ReportRepository;

import java.time.LocalDate;

public class ReportService {

    private final ReportRepository repository = new ReportRepository();

    public void printSummary() {
        System.out.println("Total transports: " + repository.countAllTransports());
        System.out.println("Total revenue (paid): " + repository.sumPaidTransports());
    }

    public void printTransportsByDriver() {
        repository.transportsCountByDriver()
                .forEach(r ->
                        System.out.println(r[0] + " -> " + r[1] + " transports")
                );
    }

    public void printRevenueByDriver() {
        repository.revenueByDriver()
                .forEach(r ->
                        System.out.println(r[0] + " -> " + r[1] + " revenue")
                );
    }

    public void printCompanyRevenuePeriod(
            Long companyId,
            LocalDate from,
            LocalDate to
    ) {
        Double revenue = repository.revenueForCompanyPeriod(companyId, from, to);
        System.out.println(
                "Company " + companyId +
                        " revenue from " + from +
                        " to " + to +
                        " = " + revenue
        );
    }
}
