package ObjectSerializerAndDesirializers;

import FileUtils.FileUtils;
import JGitConfig.JGitConfig;

public class Blob implements GitObject{

    @Override
    public String deSerializer(String path) {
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

    @Override
    public DecompressorDTO serializer(String sha) {
        try{
            return FileCompressorDecompressor.deCompressor(sha, JGitConfig.WORKTREE);
        }
        catch (Exception e){
            return null;
        }
    }
}
