package ObjectSerializerAndDesirializers;

import JGitConfig.JGitConfig;

import java.util.Map;

public interface GitObject {

    public default DecompressorDTO getDecompressorDTO(){return null;};

    public default String getType(){
        return "";
    }

    public default String customizeContent(Map<String, String> kvlm, String... args) {
        return null;
    }

    public default String deSerializer(String path) {
        String content = JGitConfig.fileUtils.readFileContentAndConvertToString(path);
        String sha;
        try{
            sha = FileCompressorDecompressor.compressor(content, JGitConfig.WORKTREE);
        }
        catch (Exception e){
            return null; // failure of read.
        }
        return sha;
    }


    public default DecompressorDTO serializer(String sha) {
        try{
            return FileCompressorDecompressor.deCompressor(sha, JGitConfig.WORKTREE);
        }
        catch (Exception e){
            return null;
        }
    }
}
