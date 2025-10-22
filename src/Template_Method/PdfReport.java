package Template_Method;

public class PdfReport extends ReportGenerator {
    @Override
    protected void formatData() {
        System.out.println("Форматирование данных для PDF отчета");
    }

    @Override
    protected void generateHeaders() {
        System.out.println("Генерация заголовков для PDF отчета");
    }

    @Override
    protected void generateBody() {
        System.out.println("Генерация тела для PDF отчета");
    }
}