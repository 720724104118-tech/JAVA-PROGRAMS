abstract class CloudFileSystem {

    private String fileName;
    private double storageSize;

    // Maximum permitted file size
    final double MAX_FILE_SIZE = 1000.0;

    // Constructor
    CloudFileSystem(String fileName, double storageSize) {
        this.fileName = fileName;
        this.storageSize = storageSize;
    }

    // Getter method
    double getSize() {
        return storageSize;
    }

    // Common validation method
    void validateFile() {

        if (storageSize <= 0) {
            System.out.println("Invalid file size!");
        }
        else if (storageSize > MAX_FILE_SIZE) {
            System.out.println("File exceeds maximum permitted size!");
        }
        else {
            System.out.println("File validation successful.");
        }
    }

    // Common display method
    void displayFileDetails() {
        System.out.println("File Name: " + fileName);
        System.out.println("Storage Size: " + storageSize + " MB");
    }

    // Abstract method
    abstract double calculateStorageCost();
}

// Image File
class CloudImageFile extends CloudFileSystem {

    CloudImageFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return 2.0 * getSize();
    }
}

// Video File
class CloudVideoFile extends CloudFileSystem {

    CloudVideoFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return 5.0 * getSize();
    }
}

// Document File
class CloudDocumentFile extends CloudFileSystem {

    CloudDocumentFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return 1.0 * getSize();
    }
}

// Main class
public class CloudStorageManager {

    public static void main(String[] args) {

        CloudFileSystem image =
            new CloudImageFile("Photo.jpg", 100);

        CloudFileSystem video =
            new CloudVideoFile("Movie.mp4", 200);

        CloudFileSystem document =
            new CloudDocumentFile("Notes.pdf", 50);

        System.out.println("----- IMAGE FILE -----");
        image.displayFileDetails();
        image.validateFile();
        System.out.println("Storage Cost: Rs. " +
            image.calculateStorageCost());

        System.out.println("\n----- VIDEO FILE -----");
        video.displayFileDetails();
        video.validateFile();
        System.out.println("Storage Cost: Rs. " +
            video.calculateStorageCost());

        System.out.println("\n----- DOCUMENT FILE -----");
        document.displayFileDetails();
        document.validateFile();
        System.out.println("Storage Cost: Rs. " +
            document.calculateStorageCost());
    }
}
