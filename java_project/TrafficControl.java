import java.io.*;

public class TrafficControl {
    public static void main(String[] args) {
        try {
            // Set path to your Python executable if needed
            String pythonScriptPath = "D:\\AI_Traffic_Project\\yolov5\\emergency_detector.py";

            ProcessBuilder processBuilder = new ProcessBuilder("python", pythonScriptPath);
            processBuilder.redirectErrorStream(true);
            Process process = processBuilder.start();

            // Print output from Python script
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            process.waitFor();
            System.out.println("Detection complete.");

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}