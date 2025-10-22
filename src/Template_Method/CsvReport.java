package Template_Method;

public class CsvReport extends ReportGenerator {
    @Override
    protected void formatData() {
        System.out.println("Форматирование данных с разделителями-запятыми для CSV");
    }

    @Override
    protected void generateHeaders() {
        System.out.println("Генерация строки заголовков для CSV");
    }

    @Override
    protected void generateBody() {
        System.out.println("Генерация строк данных для CSV");
    }
}