import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NetSales {
    enum Policy { SALE_MONTH, EVENT_MONTH }
    record Sale(String id, YearMonth month, BigDecimal amount) {}
    record Refund(String id, String saleId, YearMonth month, BigDecimal amount) {}

    static BigDecimal total(List<Sale> sales, List<Refund> refunds, YearMonth month, Policy policy) {
        Map<String, Sale> byId = new HashMap<>();
        BigDecimal net = BigDecimal.ZERO;
        for (Sale sale : sales) {
            if (sale.amount().signum() <= 0 || byId.putIfAbsent(sale.id(), sale) != null) {
                throw new IllegalArgumentException("Invalid or duplicate sale: " + sale.id());
            }
            if (sale.month().equals(month)) net = net.add(sale.amount());
        }
        Map<String, Refund> seen = new HashMap<>();
        Map<String, BigDecimal> refunded = new HashMap<>();
        for (Refund refund : refunds) {
            Refund prior = seen.putIfAbsent(refund.id(), refund);
            if (prior != null) {
                if (!prior.equals(refund)) throw new IllegalArgumentException("Conflicting refund: " + refund.id());
                continue;
            }
            Sale sale = byId.get(refund.saleId());
            if (sale == null || refund.month().isBefore(sale.month()) || refund.amount().signum() <= 0) {
                throw new IllegalArgumentException("Invalid refund: " + refund.id());
            }
            if (refunded.merge(sale.id(), refund.amount(), BigDecimal::add).compareTo(sale.amount()) > 0) {
                throw new IllegalArgumentException("Over-refund: " + sale.id());
            }
            YearMonth bookingMonth = policy == Policy.SALE_MONTH ? sale.month() : refund.month();
            if (bookingMonth.equals(month)) net = net.subtract(refund.amount());
        }
        return net;
    }

    public static void main(String[] args) {
        YearMonth october = YearMonth.of(2026, 10);
        YearMonth november = october.plusMonths(1);
        var sales = List.of(new Sale("S1", october, new BigDecimal("129.90")),
                            new Sale("S2", november, new BigDecimal("89.00")));
        var refund = new Refund("R1", "S1", november, new BigDecimal("29.90"));
        var refunds = List.of(refund, refund);
        var orderMonth = total(sales, refunds, november, Policy.SALE_MONTH);
        var eventMonth = total(sales, refunds, november, Policy.EVENT_MONTH);
        if (orderMonth.compareTo(new BigDecimal("89.00")) != 0
            || eventMonth.compareTo(new BigDecimal("59.10")) != 0) throw new AssertionError("Policy totals");
        System.out.printf("sale month=%s, event month=%s, difference=%s%n", orderMonth, eventMonth,
                          orderMonth.subtract(eventMonth));
    }
}
