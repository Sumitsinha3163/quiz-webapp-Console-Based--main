import java.io.*;
import java.util.*;

public class QuestionLoader {
    public static List<Question> loadQuestions(String fileName) throws IOException {
        List<Question> questions = new ArrayList<>();

        InputStream is = QuestionLoader.class.getResourceAsStream("/" + fileName);
        if (is == null) {
            throw new FileNotFoundException("File not found in resources: " + fileName);
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            if (line.startsWith("Q:")) {
                String question = line.substring(3).trim();

                String[] options = new String[4];
                for (int i = 0; i < 4; i++) {
                    String optLine = reader.readLine();
                    options[i] = optLine.length() > 3 ? optLine.substring(3).trim() : optLine.trim();
                }

                String ansLine = reader.readLine();
                char correctAnswer = ansLine.split(":")[1].trim().charAt(0);

                questions.add(new Question(question, options, correctAnswer));
            }
        }

        reader.close();
        return questions;
    }
}
