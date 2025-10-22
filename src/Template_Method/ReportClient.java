package Template_Method;

public class ReportClient {
    public static void main(String[] args) {
        System.out.println("--- Генерация PDF отчета ---");
        ReportGenerator pdfReport = new PdfReport();
        pdfReport.generateReport();

        System.out.println("\n--- Генерация Excel отчета ---");
        ReportGenerator excelReport = new ExcelReport();
        excelReport.generateReport();

        System.out.println("\n--- Генерация HTML отчета ---");
        ReportGenerator htmlReport = new HtmlReport();
        htmlReport.generateReport();

        System.out.println("\n--- Генерация CSV отчета ---");
        ReportGenerator csvReport = new CsvReport();
        csvReport.generateReport();
    }
}