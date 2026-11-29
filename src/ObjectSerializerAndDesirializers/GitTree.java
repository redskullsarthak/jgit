package ObjectSerializerAndDesirializers;

import JGitConfig.JGitConfig;

public class GitTree implements GitObject {

    DecompressorDTO decompressorDTO = null;

    @Override
    public DecompressorDTO getDecompressorDTO(){
        return decompressorDTO;
    }

    @Override
    public String getType(){
      return "tree";
    }

    @Override
    public DecompressorDTO serializer(String sha) {
        try{
            DecompressorDTO dto = FileCompressorDecompressor.deCompressor(sha, JGitConfig.WORKTREE);
            dto.setTreeStruct(FileCompressorDecompressor.treeParser(dto.getDecompressedContent()));
            decompressorDTO = dto;
            return dto;
        }
        catch (Exception e){
            return null;
        }
    }
}
