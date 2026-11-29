package ObjectSerializerAndDesirializers;

import java.util.List;

public class TreeLeafDTO {
    public class node{
        String mode;
        String filePath;
        String hash;
    }

    private List<TreeTuple> leaves;

    public void setLeaves(List<TreeTuple> leaves) {
        this.leaves = leaves;
    }

    public List<TreeTuple> getLeaves() {
        return this.leaves;
    }
}
