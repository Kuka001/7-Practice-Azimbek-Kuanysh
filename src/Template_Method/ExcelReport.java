package Template_Method;

public class ExcelReport extends ReportGenerator {
    @Override
    protected void formatData() {
        System.out.println("Форматирование данных для Excel отчета");
    }

    @Override
    protected void generateHeaders() {
        System.out.println("Генерация заголовков для Excel отчета");
    }

    @Override
    protected void generateBody() {
        System.out.println("Генерация тела для Excel отчета");
    }

    @Override
    protected void saveReport() {
        System.out.println("Сохранение отчета в .xlsx файл");
    }
}
