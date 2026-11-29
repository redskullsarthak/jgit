package ObjectSerializerAndDesirializers;

import FileUtils.FileUtils;
import JGitConfig.JGitConfig;

public class Blob implements GitObject{
    DecompressorDTO decompressorDTO;
    @Override
    public DecompressorDTO getDecompressorDTO(){
        return decompressorDTO;
    }

    @Override
    public DecompressorDTO serializer(String sha) {
        try{
            return decompressorDTO=FileCompressorDecompressor.deCompressor(sha, JGitConfig.WORKTREE);
        }
        catch (Exception e){
            return null;
        }
    }
}
