package ObjectSerializerAndDesirializers;

import JGitConfig.JGitConfig;

public class GitObjectFactory {


    public static GitObject  generateDtoAndReturnSerializer(String sha){
        DecompressorDTO decompressorDTO = FileCompressorDecompressor.deCompressor(sha, JGitConfig.WORKTREE);
        return factory(decompressorDTO);
    }

    public static GitObject factory(DecompressorDTO dto){
        return switch (dto.getObjectType()) {
            case "tree" -> new GitTree();
            case "blob" -> new Blob();
            case "commit" -> new GitCommit();
            default -> null;
        };
    }
}
