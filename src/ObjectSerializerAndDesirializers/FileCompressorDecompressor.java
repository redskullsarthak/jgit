package ObjectSerializerAndDesirializers;

import FileUtils.FileUtils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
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

    // for simplicity, message has null value for the message.
    public static Map<String, String> kvlmParser(String content){
        Map<String, String> map = new HashMap<>();
        String [] contentSplit = content.split(" ");
        if(contentSplit.length % 2 != 1){
            return Collections.emptyMap();
        }
        int index = 0;
        while(index < contentSplit.length - 1){
            map.put(contentSplit[index++], index < contentSplit.length ? contentSplit[index++] : null);
        }
        return map;
    }

    public static String kvlmWriter(Map<String, String> kvlm){
        StringBuilder content = new StringBuilder();
        for(Map.Entry<String, String> entry : kvlm.entrySet()){
            if(entry.getValue() != null){
                content.append(entry.getKey()).append(" ").append(entry.getValue());
                content.append('\n');
            }
            else {
                content.append(entry.getKey());
            }
        }
        return content.toString();
    }

    public static TreeLeafDTO  treeParser(String content){
        String[] split = content.strip().split(" ");
        TreeLeafDTO dto = new TreeLeafDTO();
        int index = 0;
        while(index<split.length){
            TreeTuple t = new TreeTuple();
            t.mode = split[index++];
            String[] anotherSplit = split[index++].split("\\x00");
            t.filePath = anotherSplit[0];
            t.sha = anotherSplit[0];
            dto.getLeaves().add(t);
        }
        return dto;
    }
}
