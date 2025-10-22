package Template_Method;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.logging.Logger;

public abstract class ReportGenerator {
    private static final Logger LOGGER = Logger.getLogger(ReportGenerator.class.getName());

    public final void generateReport() {
        LOGGER.info("Начало генерации отчета");
        collectData();
        formatData();
        generateHeaders();
        generateBody();
        if (customerWantsSave()) {
            saveReport();
        } else {
            sendByEmail();
        }
        LOGGER.info("Генерация отчета завершена");
    }

    protected void collectData() {
        System.out.println("Сбор общих данных для отчета");
    }

    protected abstract void formatData();
    protected abstract void generateHeaders();
    protected abstract void generateBody();

    protected void saveReport() {
        System.out.println("Сохранение отчета в файл по умолчанию");
    }

    protected void sendByEmail() {
        System.out.println("Отправка отчета по электронной почте");
    }

    protected boolean customerWantsSave() {
        String answer = getUserInput();
        return answer.toLowerCase().startsWith("y") || answer.toLowerCase().startsWith("д");
    }

    private String getUserInput() {
        String answer = null;
        System.out.print("Хотите сохранить отчет в файл? (y/n) ");
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        try {
            answer = in.readLine();
        } catch (Exception e) {
            System.out.println("Ошибка ввода");
        }
        if (answer == null || (!answer.toLowerCase().startsWith("y") && !answer.toLowerCase().startsWith("д") && !answer.toLowerCase().startsWith("n") && !answer.toLowerCase().startsWith("н"))) {
            return "n";
        }
        return answer;
    }
}