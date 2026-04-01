import model.Alternative;
import model.Criterion;
import model.Evaluation;
import service.AlternativeService;
import service.CriterionService;
import service.DecisionAnalysisService;
import service.EvaluationService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AlternativeService alternativeService = new AlternativeService();
        CriterionService criterionService = new CriterionService();
        EvaluationService evaluationService = new EvaluationService();
        DecisionAnalysisService analysisService = new DecisionAnalysisService();

        while (true) {
            System.out.println("==========================================");
            System.out.println("Система підтримки прийняття рішень");
            System.out.println("1. Додати альтернативу");
            System.out.println("2. Переглянути альтернативи");
            System.out.println("3. Редагувати альтернативу");
            System.out.println("4. Додати критерій");
            System.out.println("5. Переглянути критерії");
            System.out.println("6. Редагувати критерій");
            System.out.println("7. Ввести оцінку альтернативи за критерієм");
            System.out.println("8. Переглянути матрицю оцінювання");
            System.out.println("9. Виконати аналіз і показати рейтинг");
            System.out.println("0. Вийти");
            System.out.println("==========================================");
            System.out.print("Ваш вибір: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Помилка: введіть число від 0 до 9.");
                continue;
            }

            switch (choice) {
                case 1:
                    addAlternative(sc, alternativeService);
                    break;
                case 2:
                    showAlternatives(alternativeService);
                    break;
                case 3:
                    editAlternative(sc, alternativeService);
                    break;
                case 4:
                    addCriterion(sc, criterionService);
                    break;
                case 5:
                    showCriteria(criterionService);
                    break;
                case 6:
                    editCriterion(sc, criterionService);
                    break;
                case 7:
                    addEvaluation(sc, alternativeService, criterionService, evaluationService);
                    break;
                case 8:
                    showEvaluationMatrix(alternativeService, criterionService, evaluationService);
                    break;
                case 9:
                    runAnalysis(alternativeService, criterionService, evaluationService, analysisService);
                    break;
                case 0:
                    System.out.println("Роботу програми завершено.");
                    sc.close();
                    return;
                default:
                    System.out.println("Невірний пункт меню.");
            }

            System.out.println();
        }
    }

    private static void addAlternative(Scanner sc, AlternativeService alternativeService) {
        System.out.println("\n--- Додавання альтернативи ---");

        System.out.print("Введіть назву альтернативи: ");
        String name = sc.nextLine();

        System.out.print("Введіть опис альтернативи: ");
        String description = sc.nextLine();

        alternativeService.addAlternative(name, description);
    }

    private static void showAlternatives(AlternativeService alternativeService) {
        System.out.println("\n--- Список альтернатив ---");

        List<Alternative> alternatives = alternativeService.getAll();

        if (alternatives.isEmpty()) {
            System.out.println("Альтернатив немає.");
            return;
        }

        for (Alternative alternative : alternatives) {
            System.out.println("ID: " + alternative.getId());
            System.out.println("Назва: " + alternative.getName());
            System.out.println("Опис: " + alternative.getDescription());
            System.out.println("-----------------------------------");
        }
    }

    private static void editAlternative(Scanner sc, AlternativeService alternativeService) {
        System.out.println("\n--- Редагування альтернативи ---");
        showAlternatives(alternativeService);

        System.out.print("Введіть ID альтернативи для редагування: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Помилка: ID має бути числом.");
            return;
        }

        System.out.print("Нова назва: ");
        String name = sc.nextLine();

        System.out.print("Новий опис: ");
        String description = sc.nextLine();

        alternativeService.updateAlternative(id, name, description);
    }

    private static void addCriterion(Scanner sc, CriterionService criterionService) {
        System.out.println("\n--- Додавання критерію ---");

        System.out.print("Введіть назву критерію: ");
        String name = sc.nextLine();

        String type;
        while (true) {
            System.out.print("Введіть тип критерію (maximize/minimize): ");
            type = sc.nextLine().trim().toLowerCase();

            if (type.equals("maximize") || type.equals("minimize")) {
                break;
            }

            System.out.println("Помилка: введіть тільки maximize або minimize.");
        }

        double weight;
        while (true) {
            try {
                System.out.print("Введіть вагу критерію: ");
                weight = Double.parseDouble(sc.nextLine());

                if (weight > 0) {
                    break;
                }

                System.out.println("Вага повинна бути більшою за 0.");
            } catch (Exception e) {
                System.out.println("Помилка: введіть число.");
            }
        }

        System.out.print("Введіть опис критерію: ");
        String description = sc.nextLine();

        criterionService.addCriterion(name, type, weight, description);
    }

    private static void showCriteria(CriterionService criterionService) {
        System.out.println("\n--- Список критеріїв ---");

        List<Criterion> criteria = criterionService.getAll();

        if (criteria.isEmpty()) {
            System.out.println("Критеріїв немає.");
            return;
        }

        for (Criterion criterion : criteria) {
            System.out.println("ID: " + criterion.getId());
            System.out.println("Назва: " + criterion.getName());
            System.out.println("Тип: " + criterion.getType());
            System.out.println("Вага: " + criterion.getWeight());
            System.out.println("Опис: " + criterion.getDescription());
            System.out.println("-----------------------------------");
        }
    }

    private static void editCriterion(Scanner sc, CriterionService criterionService) {
        System.out.println("\n--- Редагування критерію ---");
        showCriteria(criterionService);

        System.out.print("Введіть ID критерію для редагування: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Помилка: ID має бути числом.");
            return;
        }

        System.out.print("Нова назва: ");
        String name = sc.nextLine();

        String type;
        while (true) {
            System.out.print("Новий тип (maximize/minimize): ");
            type = sc.nextLine().trim().toLowerCase();

            if (type.equals("maximize") || type.equals("minimize")) {
                break;
            }

            System.out.println("Помилка: введіть тільки maximize або minimize.");
        }

        double weight;
        while (true) {
            try {
                System.out.print("Нова вага: ");
                weight = Double.parseDouble(sc.nextLine());

                if (weight > 0) {
                    break;
                }

                System.out.println("Вага повинна бути більшою за 0.");
            } catch (Exception e) {
                System.out.println("Помилка: введіть число.");
            }
        }

        System.out.print("Новий опис: ");
        String description = sc.nextLine();

        criterionService.updateCriterion(id, name, type, weight, description);
    }

    private static void addEvaluation(
            Scanner sc,
            AlternativeService alternativeService,
            CriterionService criterionService,
            EvaluationService evaluationService
    ) {
        System.out.println("\n--- Введення оцінки ---");

        System.out.println("Доступні альтернативи:");
        showAlternatives(alternativeService);

        System.out.println("Доступні критерії:");
        showCriteria(criterionService);

        int alternativeId;
        int criterionId;
        double value;

        try {
            System.out.print("Введіть ID альтернативи: ");
            alternativeId = Integer.parseInt(sc.nextLine());

            System.out.print("Введіть ID критерію: ");
            criterionId = Integer.parseInt(sc.nextLine());

            System.out.print("Введіть значення оцінки: ");
            value = Double.parseDouble(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Помилка: введено некоректні дані.");
            return;
        }

        evaluationService.addEvaluation(alternativeId, criterionId, value);
    }

    private static void showEvaluationMatrix(
            AlternativeService alternativeService,
            CriterionService criterionService,
            EvaluationService evaluationService
    ) {
        System.out.println("\n--- Матриця оцінювання ---");

        List<Alternative> alternatives = alternativeService.getAll();
        List<Criterion> criteria = criterionService.getAll();
        List<Evaluation> evaluations = evaluationService.getAll();

        if (alternatives.isEmpty() || criteria.isEmpty()) {
            System.out.println("Недостатньо даних для відображення матриці.");
            return;
        }

        System.out.print(String.format("%-20s", "Альтернатива"));

        for (Criterion criterion : criteria) {
            System.out.print(String.format("%-20s", criterion.getName()));
        }
        System.out.println();

        for (Alternative alternative : alternatives) {
            System.out.print(String.format("%-20s", alternative.getName()));

            for (Criterion criterion : criteria) {
                Double value = null;

                for (Evaluation evaluation : evaluations) {
                    if (evaluation.getAlternativeId() == alternative.getId()
                            && evaluation.getCriterionId() == criterion.getId()) {
                        value = evaluation.getValue();
                        break;
                    }
                }

                if (value == null) {
                    System.out.print(String.format("%-20s", "-"));
                } else {
                    System.out.print(String.format("%-20.2f", value));
                }
            }

            System.out.println();
        }
    }

    private static void runAnalysis(
            AlternativeService alternativeService,
            CriterionService criterionService,
            EvaluationService evaluationService,
            DecisionAnalysisService analysisService
    ) {
        System.out.println("\n--- Аналітичний блок ---");

        List<Alternative> alternatives = alternativeService.getAll();
        List<Criterion> criteria = criterionService.getAll();
        List<Evaluation> evaluations = evaluationService.getAll();

        if (alternatives.isEmpty()) {
            System.out.println("Немає альтернатив для аналізу.");
            return;
        }

        if (criteria.isEmpty()) {
            System.out.println("Немає критеріїв для аналізу.");
            return;
        }

        if (evaluations.isEmpty()) {
            System.out.println("Немає оцінок для аналізу.");
            return;
        }

        analysisService.analyze(alternatives, criteria, evaluations);
    }
}