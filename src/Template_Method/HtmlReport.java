package Template_Method;

public class HtmlReport extends ReportGenerator {
    @Override
    protected void formatData() {
        System.out.println("Форматирование данных для HTML отчета");
    }

    @Override
    protected void generateHeaders() {
        System.out.println("Генерация <header> для HTML отчета");
    }

    @Override
    protected void generateBody() {
        System.out.println("Генерация <body> для HTML отчета");
    }
}