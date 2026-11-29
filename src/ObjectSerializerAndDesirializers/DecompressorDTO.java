package ObjectSerializerAndDesirializers;

import java.util.List;
import java.util.Map;

public class DecompressorDTO {
    private final String objectType;
    private final String length;
    private final String decompressedContent;
    private  Map<String, String> kvlm;
    private TreeLeafDTO treeStruct;

    DecompressorDTO(String o, String l , String dc){
        this.decompressedContent=dc;
        this.length = l;
        this.objectType = o;
        this.treeStruct = null;
        this.kvlm = null;
    }
    public void setKvlm(Map<String, String> kvlm){this.kvlm = kvlm;}
    public void setTreeStruct(TreeLeafDTO treeLeafDTO){this.treeStruct = treeLeafDTO;}
    public String getObjectType(){
        return this.objectType;
    }
    public String getLength(){
        return this.length;
    }
    public String getDecompressedContent(){
        return this.decompressedContent;
    }

    public Map<String, String> getKvlm() {
        return kvlm;
    }

    public TreeLeafDTO getTreeStruct() {
        return treeStruct;
    }
}
