package ObjectSerializerAndDesirializers;

import JGitConfig.JGitConfig;

import java.util.Map;

public class GitCommit implements GitObject{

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
            return dto;
        }
        catch (Exception e){
            return null;
        }
    }
}
