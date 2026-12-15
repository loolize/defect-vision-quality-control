import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class AutomaticInspection extends BaseInspection implements InspectionMethod{
    private final InspectionImage image;
    private final List<TemplateCell> cells;
    private final CellAnalyzer analyzer;

    public AutomaticInspection(InspectionImage image, List<TemplateCell> cells){
        this.image = image;
        this.cells = List.copyOf(cells);
        this.analyzer = new CellAnalyzer();
    }



    @Override
    public InspectionStatus inspect(Inspection inspection, Scanner scanner){

        List<CellResult> results = analyzer.analyzeCells(
                image.getImage(), cells, inspection.getInspectionId()
        );

        System.out.println("\nРезультаты проверки:");

        
        List<Integer> emptyPositions = new ArrayList<>();
        List<Integer> uncertainPositions = new ArrayList<>();

        for (int i = 0; i < results.size(); i++) {
            CellResult result = results.get(i);
            inspection.addResult(result);

            int position = cells.get(i).getPositionNumber();

            System.out.println("Ячейка " + position + " - " + result.getAutomaticState());

            if (result.isEmpty()) {
                emptyPositions.add(position);
            }

            
            if (result.isUncertain()) {
                uncertainPositions.add(position);
            }
        }
        // for (CellResult result : results) {
        //     inspection.addResult(result);

        //     System.out.println("Ячейка " + result.getCellId() + " - " + result.getAutomaticState());
        // }

        InspectionStatus status = inspection.makePreliminaryDecision();


        System.out.println("\nПустые ячейки: " + emptyPositions);

        System.out.println("Неопределенные ячейки: " + uncertainPositions);

        System.out.println("\nПредварительное заключение: " + status);

        System.out.print("Подтвердить результат? (да/нет): ");


        String answer = scanner.nextLine().trim();
        if (answer.equalsIgnoreCase("нет")){

            printOptions();

            System.out.print("Выберите правильный результат: ");

            String choice = scanner.nextLine();
            InspectionStatus selected = getStatusByChoice(choice);

            if (selected != null) { status = selected;}


        }

        return status;
        
    }


}
