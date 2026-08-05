import service.StatusCodeService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> statusCodes = List.of(
                200, 201, 204, 301, 400, 401, 403, 404, 404, 500, 200, 200, 503
        );

        StatusCodeService service = new StatusCodeService();

        System.out.println("Успешных запросов: " + service.countSuccessful(statusCodes));
        System.out.println("Ошибок клиента (4xx): " + service.countClientErrors(statusCodes));
        System.out.println("Есть 5xx: " + service.hasServerError(statusCodes));
        System.out.println("Самый частый код: " + service.findMostFrequentCode(statusCodes).orElse(-1));
        System.out.printf("Процент успешных: %.1f%%%n", service.calculateSuccessPercentage(statusCodes));

    }
}