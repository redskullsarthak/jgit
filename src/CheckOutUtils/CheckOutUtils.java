package CheckOutUtils;


import FileUtils.FileUtils;
import JGitConfig.JGitConfig;
import ObjectSerializerAndDesirializers.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * format : jGit checkout <commit> <directory>.
 * behaviour :
 * 1. if there is no such commit -> nothing will happen.
 * 2. if there is such a commit extract the tree. walkover that tree and instantiate the commit in the directory.
 * instantiation process :
 * 1. if the file is present and there is no delta . dont do anything.
 * 2. if the file is present and there is some delta apply that delta.
 * 3. if the file is not present create the file and write its contents in that directory.
 *
 * orginal git has a lot of safe guarding to not delete existing file data .
 * jGit is too simple to apply such guard rails.
 * */
public class CheckOutUtils {

    /**
     * recursively generate files if not already present.
     * */
    public void instantiateCommit(TreeLeafDTO treeLeafDTO, String directory){
        List<TreeTuple> treeTupleList = treeLeafDTO.getLeaves();
        for(TreeTuple treeTuple : treeTupleList){
            String mode = treeTuple.mode;
            String filePath = treeTuple.filePath;
            String sha = treeTuple.filePath;
            GitObject gitObject = GitObjectFactory.generateDtoAndReturnSerializer(sha);
            if(gitObject == null){
                continue;
            }
            String type = gitObject.getType();
            if(Objects.equals(type , "blob")){
                DecompressorDTO blobContent = gitObject.getDecompressorDTO();
                try {
                    applyDelta(filePath, blobContent, directory);
                }
                catch (Exception e){
                    System.out.println("error applying delta");
                    e.printStackTrace();
                }
            }
            else {
                instantiateCommit(gitObject.getDecompressorDTO().getTreeStruct(), directory);
            }
        }
    }


    public boolean checkOut(String commitSha, String ...args){
        GitObject gitCommit = GitObjectFactory.generateDtoAndReturnSerializer(commitSha);
        DecompressorDTO commitDecompressedDto = gitCommit.getDecompressorDTO();
        String directoryPath = args [1];
        if(!Objects.equals(commitDecompressedDto.getObjectType(), "commit")){
            return false;
        }
        Map<String, String> kvlm = commitDecompressedDto.getKvlm();
        String treeSha = kvlm.get("tree");
        if(treeSha == null){
            return false;
        }
        GitObject gitTree = GitObjectFactory.generateDtoAndReturnSerializer(treeSha);
        DecompressorDTO treeDecompressedDto = gitTree.getDecompressorDTO();
        if(!Objects.equals(treeDecompressedDto.getObjectType(), "tree")){
            return false;
        }
        TreeLeafDTO treeLeafDTO = treeDecompressedDto.getTreeStruct();
        instantiateCommit(treeLeafDTO, directoryPath);
        return true;
    }

    public void applyDelta(String filePath, DecompressorDTO decompressorDTO, String directory) throws IOException {
        if(!Objects.equals(decompressorDTO.getObjectType(), "blob")){
            return;
        }
        String prevContent = JGitConfig.fileUtils.readFileContentAndConvertToString(filePath);
        String newFileContent = JGitConfig.fileUtils.readFileContentAndConvertToString(filePath);
        if(Objects.equals(newFileContent, prevContent)){
            return;
        }
        if(!JGitConfig.fileUtils.dirCompare(filePath, directory)) return;
        JGitConfig.fileUtils.writeToFile(filePath, newFileContent);
    }
}
