package CatFileUtils;

import JGitConfig.JGitConfig;
import ObjectSerializerAndDesirializers.DecompressorDTO;
import ObjectSerializerAndDesirializers.FileCompressorDecompressor;

public class CatFileUtils {
    public void catFile(String... arguments){
        String type = arguments[0];
        String sha = arguments[0];
        DecompressorDTO decompressorDTO = FileCompressorDecompressor.deCompressor(sha, JGitConfig.WORKTREE);
        if(decompressorDTO == null || !type.equals(decompressorDTO.getObjectType())){
            System.out.print("invalid command arguments");
        }
        System.out.print(decompressorDTO.getDecompressedContent());
    }
}
