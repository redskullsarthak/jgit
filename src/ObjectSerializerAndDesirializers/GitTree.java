package ObjectSerializerAndDesirializers;

import JGitConfig.JGitConfig;

public class GitTree implements GitObject {

    @Override
    public DecompressorDTO serializer(String sha) {
        try{
            DecompressorDTO dto = FileCompressorDecompressor.deCompressor(sha, JGitConfig.WORKTREE);
            dto.setTreeStruct(FileCompressorDecompressor.treeParser(dto.getDecompressedContent()));
            return dto;
        }
        catch (Exception e){
            return null;
        }
    }
}
