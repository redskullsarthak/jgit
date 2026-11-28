import FileUtils.FileUtils;
import Init.InitUtils;

FileUtils fileUtils;
public static String worktree = System.getProperty("user.dir");
public static String gitPath = worktree + "/.jgit";
public static String gitObjPath = gitPath + "/objects";

void main(String [] args) {
    fileUtils = singleTon();
    if(args.length == 0){
        return;
    }
    if("init".equals(args[0])){
        String userPath = System.getProperty("user.dir");
        String [] finalargs = new String[2];
        finalargs[0] = "init";
        finalargs[1] = userPath;
        InitUtils.init(fileUtils, finalargs);
    }
}

FileUtils singleTon(){
    if(fileUtils == null){
        return new FileUtils();
    }
    return fileUtils;
}
