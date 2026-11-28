import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUtils {

    public boolean isDirectory(String path) {
        return Files.isDirectory(Path.of(path));
    }

    public boolean isFile(String path) {
        return Files.isRegularFile(Path.of(path));
    }

    public String createFile(String path) {
        Path targetPath = Path.of(path);
        if (Files.isRegularFile(targetPath)) {
            return targetPath.toString();
        }

        try {
            if (targetPath.getParent() != null) {
                Files.createDirectories(targetPath.getParent());
            }
            Files.createFile(targetPath);
            return targetPath.toString();
        } catch (FileAlreadyExistsException e) {
            if (Files.isRegularFile(targetPath)) {
                return targetPath.toString();
            }
            throw new UncheckedIOException("Path exists and is not a regular file: " + path, e);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to create file: " + path, e);
        }
    }

    public byte[] readFileContent(String path) {
        try {
            return Files.readAllBytes(Path.of(path));
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read file: " + path, e);
        }
    }
}
