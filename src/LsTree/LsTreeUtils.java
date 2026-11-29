package LsTree;

import JGitConfig.JGitConfig;
import ObjectSerializerAndDesirializers.*;

import java.util.List;
import java.util.Objects;

public class LsTreeUtils {

    public void walkTree (TreeLeafDTO dto , String ...args){
        List<TreeTuple> leafList = dto.getLeaves();
        for(TreeTuple nd : leafList){
            String path = nd.filePath;
            String mode = nd.mode;
            String sha = nd.sha;
            GitObject go = GitObjectFactory.generateDtoAndReturnSerializer(sha);
            if(Objects.equals(go.getType(), "blob")){
                blobFunctionExecutor(go.serializer(sha), path, args);
            }
            else{
                if(Objects.equals(go.getType(), "tree")){
                    walkTree(go.serializer(sha).getTreeStruct(), args);
                }
            }
        }
    }

    public void blobFunctionExecutor(DecompressorDTO dto, String path, String ...args){
        String [] arg = args;
        if(Objects.equals(args[0], "lstree")){
            print(dto, path);
        }
    }

    public void print(DecompressorDTO decompressorDTO, String path){
        System.out.println(path);
        System.out.print(decompressorDTO.getDecompressedContent());
    }

    public void lsTree(String originatingSha, String ... args){
        GitTree gitTree = new GitTree();
        TreeLeafDTO dto = gitTree.serializer(originatingSha).getTreeStruct();
        walkTree(dto, args);
    }
}
