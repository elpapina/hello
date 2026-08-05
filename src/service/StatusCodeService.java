package service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StatusCodeService {

    public long countSuccessful(List<Integer> statusCodes) {
        return statusCodes.stream()
                .filter(code -> code >= 200 && code < 300)
                .count();
    }

    public long countClientErrors(List<Integer> statusCodes) {
        return statusCodes.stream()
                .filter(code -> code >= 400 && code < 500)
                .count();
    }

    public boolean hasServerError(List<Integer> statusCodes) {
        return statusCodes.stream()
                .anyMatch(code -> code >= 500 && code < 600);
    }

    public Optional<Integer> findMostFrequentCode(List<Integer> statusCodes) {
        return statusCodes.stream()
                .collect(Collectors.groupingBy(code -> code, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    public double calculateSuccessPercentage(List<Integer> statusCodes) {
        if (statusCodes.isEmpty()) return 0.0;
        return (double) countSuccessful(statusCodes) / statusCodes.size() * 100;
    }
}