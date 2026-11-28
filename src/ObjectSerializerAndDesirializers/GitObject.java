package ObjectSerializerAndDesirializers;

public interface GitObject {
    public DecompressorDTO serializer(String path);
    public String deSerializer(String path);
}
