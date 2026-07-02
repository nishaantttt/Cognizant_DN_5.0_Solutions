// 1. The Product Interface
interface Document {
    void open();
}

// 2. Concrete Product Implementations
class WordDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening a Word document (.docx)");
    }
}

class PdfDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening a PDF document (.pdf)");
    }
}

class ExcelDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening an Excel document (.xlsx)");
    }
}

// 3. The Abstract Creator
abstract class DocumentFactory {
    // This is the Factory Method
    public abstract Document createDocument();
}

// 4. Concrete Creators
class WordFactory extends DocumentFactory {
    @Override
    public Document createDocument() {
        return new WordDocument();
    }
}

class PdfFactory extends DocumentFactory {
    @Override
    public Document createDocument() {
        return new PdfDocument();
    }
}

class ExcelFactory extends DocumentFactory {
    @Override
    public Document createDocument() {
        return new ExcelDocument();
    }
}

// 5. Test Class
public class FactoryMethodPatternExample {
    public static void main(String[] args) {
        // We can switch factories easily without changing the rest of the code
        DocumentFactory factory = new PdfFactory();
        Document myDoc = factory.createDocument();
        myDoc.open();
        
        // Demonstrating another type
        DocumentFactory excelFactory = new ExcelFactory();
        Document report = excelFactory.createDocument();
        report.open();
    }
}