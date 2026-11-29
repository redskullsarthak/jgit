package FileUtils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class FileUtils {

    public String jgit(String workTree, String fullPath){
        if(fullPath != null){
            return createDirectory(fullPath);
        }
        String full = workTree + "/.jgit";
        return createDirectory(full);
    }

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

    public String createDirectory(String path){
        if(isDirectory(path)){
            return path;
        }
        try {
            Path p = Files.createDirectory(Path.of(path));
            return p.toString();
        }
        catch (Exception e){
           return "err";
        }
    }

    public byte[] readFileContent(String path) {
        try {
            return Files.readAllBytes(Path.of(path));
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read file: " + path, e);
        }
    }

    public String readFileContentAndConvertToString(String path){
        try{
            byte [] content = Files.readAllBytes(Path.of(path));
            StringBuilder sb = new StringBuilder();
            for(byte b : content){
                char c = (char) b;
                sb.append(c);
            }
            return sb.toString();
        }catch (IOException e){
            throw new UncheckedIOException("failed to read file", e);
        }
    }

    public String writeToFile(String path , String toWrite) throws IOException {
        Files.writeString(Path.of(path), toWrite);
        StringBuilder writtenContent = new StringBuilder();
        for(byte b : readFileContent(path)){
            char c = (char) b;
            writtenContent.append(c);
        }
        return writtenContent.toString();
    }

    public boolean dirCompare(String path1 , String originatingPath){
        String [] prevPath = originatingPath.strip().split("/");
        String [] forwardPath = path1.strip().split("/");
        int index = 0;
        StringBuilder s1 = new StringBuilder(), s2= new StringBuilder();
        if(prevPath.length > forwardPath.length){
            return false;
        }
        while(index < forwardPath.length){
            if(Objects.equals(prevPath[index], forwardPath[index])){
                s1.append('/').append(prevPath[index]);
                s2.append('/').append(forwardPath[index++]);
                if(isDirectory(s1.toString()) && isDirectory(s2.toString())){
                    continue;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
