package service;

import model.Alternative;
import model.Criterion;
import model.Evaluation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DecisionAnalysisService {

    public void analyze(
            List<Alternative> alternatives,
            List<Criterion> criteria,
            List<Evaluation> evaluations
    ) {
        Map<Integer, Map<Integer, Double>> matrix = new HashMap<>();

        for (Evaluation e : evaluations) {
            matrix
                    .computeIfAbsent(e.getAlternativeId(), k -> new HashMap<>())
                    .put(e.getCriterionId(), e.getValue());
        }

        Map<Integer, Double> scores = new HashMap<>();

        for (Alternative alternative : alternatives) {
            double totalScore = 0.0;

            for (Criterion criterion : criteria) {
                double value = matrix
                        .getOrDefault(alternative.getId(), new HashMap<>())
                        .getOrDefault(criterion.getId(), 0.0);

                double normalizedValue = normalizeValue(criterion, evaluations, value);
                totalScore += normalizedValue * criterion.getWeight();
            }

            scores.put(alternative.getId(), totalScore);
        }

        List<Map.Entry<Integer, Double>> ranking = new ArrayList<>(scores.entrySet());
        ranking.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        System.out.println("\nРезультати аналізу:");
        System.out.println("-----------------------------------");

        for (int i = 0; i < ranking.size(); i++) {
            int alternativeId = ranking.get(i).getKey();
            double score = ranking.get(i).getValue();

            Alternative alternative = findAlternativeById(alternatives, alternativeId);

            if (alternative != null) {
                System.out.printf("%d. %s -> %.4f%n", i + 1, alternative.getName(), score);
            }
        }

        if (!ranking.isEmpty()) {
            Alternative best = findAlternativeById(alternatives, ranking.get(0).getKey());

            if (best != null) {
                System.out.println("-----------------------------------");
                System.out.println("Найкраща альтернатива: " + best.getName());
                explainBestAlternative(best, criteria);
            }
        }
    }

    private double normalizeValue(Criterion criterion, List<Evaluation> evaluations, double value) {
        double max = evaluations.stream()
                .filter(e -> e.getCriterionId() == criterion.getId())
                .mapToDouble(Evaluation::getValue)
                .max()
                .orElse(1.0);

        double min = evaluations.stream()
                .filter(e -> e.getCriterionId() == criterion.getId())
                .mapToDouble(Evaluation::getValue)
                .min()
                .orElse(1.0);

        if (value == 0) {
            return 0;
        }

        if ("maximize".equalsIgnoreCase(criterion.getType())) {
            if (max == 0) {
                return 0;
            }
            return value / max;
        } else {
            return min / value;
        }
    }

    private Alternative findAlternativeById(List<Alternative> alternatives, int id) {
        for (Alternative alternative : alternatives) {
            if (alternative.getId() == id) {
                return alternative;
            }
        }
        return null;
    }

    private void explainBestAlternative(Alternative best, List<Criterion> criteria) {
        System.out.println("Пояснення рішення:");
        System.out.println("Альтернатива \"" + best.getName() + "\" отримала найвищу інтегральну оцінку.");
        System.out.println("Найбільший вплив на результат мали критерії з найбільшими вагами:");

        criteria.stream()
                .sorted(Comparator.comparingDouble(Criterion::getWeight).reversed())
                .limit(3)
                .forEach(c -> System.out.println("- " + c.getName() + " (вага: " + c.getWeight() + ")"));
    }
}