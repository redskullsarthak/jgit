package ObjectSerializerAndDesirializers;

public class DecompressorDTO {
    private final String objectType;
    private final String length;
    private final String decompressedContent;

    DecompressorDTO(String o, String l , String dc){
        this.decompressedContent=dc;
        this.length = l;
        this.objectType = o;
    }
    public String getObjectType(){
        return this.objectType;
    }
    public String getLength(){
        return this.length;
    }
    public String getDecompressedContent(){
        return this.decompressedContent;
    }
}
