import nu.pattern.OpenCV;
import org.opencv.core.*;

public class AlgorithmTest{

    public static void main(String[] args){
        OpenCV.loadLocally();

        CellAnalyzer analyzer = new CellAnalyzer();

        TemplateCell cell = new TemplateCell(1, 1, 1, 0, 0, 10, 10);

        int[] values = {5, 6, 17, 18};

        CellState[] expected = {
                CellState.EMPTY,
                CellState.UNCERTAIN,
                CellState.UNCERTAIN,
                CellState.FILLED
        };

        for (int i = 0; i < values.length; i++) {
            Mat image = new Mat(10, 10, CvType.CV_8UC1, new Scalar(255));

            for (int j = 0; j < values[i]; j++) {
                image.put(j / 10, j % 10, 0);
            }

            CellState actual = analyzer.analyzeCell(image, cell);

            System.out.println(values[i] + "%: " + actual + " | "  + (actual == expected[i] ? "PASS" : "FAIL"));

            image.release();

        }

        checkDecision(CellState.FILLED, InspectionStatus.FULL);
        checkDecision(CellState.EMPTY, InspectionStatus.EMPTY_CELL);
        checkDecision(CellState.UNCERTAIN, InspectionStatus.RECHECK);
    
    }

    private static void checkDecision(
            CellState state, InspectionStatus expected) {

        Inspection inspection = new Inspection(1, 1, 1, "");

        inspection.addResult(new CellResult(1, 1, state));

        InspectionStatus actual = inspection.makePreliminaryDecision();

        System.out.println(state + " -> " + actual  + " | " + (actual == expected ? "PASS" : "FAIL"));
    }

}

