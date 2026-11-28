package HashObjectUtils;

import JGitConfig.JGitConfig;
import ObjectSerializerAndDesirializers.FileCompressorDecompressor;

import java.security.NoSuchAlgorithmException;
import java.util.Objects;

public class HashObjectUtils {
    public static String hash(String ... args) throws NoSuchAlgorithmException {
        String hashContent;
        if(Objects.equals(args[0], "--w")){
            String fileContent = JGitConfig.fileUtils.readFileContentAndConvertToString(args[1]);
            if(fileContent == null){
                return null;
            }
            hashContent = FileCompressorDecompressor.compressor(fileContent, JGitConfig.WORKTREE);
            System.out.print(hashContent);
        }
        System.out.print(hashContent = FileCompressorDecompressor.generateHash(JGitConfig.WORKTREE));
        return hashContent;
    }
}
