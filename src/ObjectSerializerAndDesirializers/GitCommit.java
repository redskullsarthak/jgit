package ObjectSerializerAndDesirializers;

import JGitConfig.JGitConfig;

import java.util.Map;

public class GitCommit implements GitObject{

    private DecompressorDTO decompressorDTO;

    @Override
    public DecompressorDTO getDecompressorDTO(){
        return decompressorDTO;
    }

    @Override
    public String getType(){
        return "commit";
    }

    @Override
    public String customizeContent(Map<String, String> kvlm, String... args){
        String path = args[0];
        String content = JGitConfig.fileUtils.readFileContentAndConvertToString(path);
        String finalContent = FileCompressorDecompressor.kvlmWriter(kvlm) + content;
        String sha;
        try{
            sha = FileCompressorDecompressor.compressor(finalContent, JGitConfig.WORKTREE);
        }
        catch (Exception e){
            return null; // failure of read.
        }
        return sha;
    }

    @Override
    public DecompressorDTO serializer(String sha) {
        try{
            DecompressorDTO dto = FileCompressorDecompressor.deCompressor(sha, JGitConfig.WORKTREE);
            dto.setKvlm(FileCompressorDecompressor.kvlmParser(dto.getDecompressedContent()));
            decompressorDTO = dto;
            return dto;
        }
        catch (Exception e){
            return null;
        }
    }
}
