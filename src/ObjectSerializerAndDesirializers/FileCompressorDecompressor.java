package ObjectSerializerAndDesirializers;

import FileUtils.FileUtils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;

public class FileCompressorDecompressor {


    public static String generateHash(String digestContent) throws NoSuchAlgorithmException {
        byte [] digestionContentInBytes = digestContent.getBytes(StandardCharsets.UTF_8);
        MessageDigest m = MessageDigest.getInstance("SHA-256");
        byte [] digest = m.digest(digestionContentInBytes);
        StringBuilder sb = new StringBuilder();
        for(byte b : digest){
            char c = (char) b;
            sb.append(c);
        }
        return sb.toString();
    }

    public static String compressor(String digestionContent, String workTree) throws NoSuchAlgorithmException {
        String sha = generateHash(digestionContent);
        byte [] digestionContentInBytes = digestionContent.getBytes(StandardCharsets.UTF_8);
        String gitObjectPath = workTree + "/.jgit/objects/" + sha;
        FileUtils fu = new FileUtils();
        fu.createFile(gitObjectPath);
        try(OutputStream os = new DeflaterOutputStream(new FileOutputStream(gitObjectPath))){
            os.write(digestionContentInBytes);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return sha;
    }

    public static DecompressorDTO deCompressor(String sha, String workTree){
        String finalPath = workTree + "/.jgit/objects/"+sha;
        byte [] allBytes;
        try(InputStream in = new InflaterInputStream(new FileInputStream(finalPath))){
            allBytes = in.readAllBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if(allBytes.length == 0){
            return new DecompressorDTO("", "", "");
        }
        String objType = null;
        String length = null;
        String content;
        boolean writingContent = false;
        StringBuilder builder = new StringBuilder();
        for(byte b : allBytes){
            char c = (char) b;
            if(c != ' ' && !writingContent) builder.append(c);
            else {
                if(objType == null){
                    objType = builder.toString();
                    builder = new StringBuilder();
                }
                else if(length == null){
                    length = builder.toString();
                    writingContent = true;
                    builder = new StringBuilder();
                }
            }
        }
        content = builder.toString();
        return new DecompressorDTO(objType, length, content);
    }
}
