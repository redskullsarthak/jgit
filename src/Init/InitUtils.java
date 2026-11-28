package Init;

import java.io.IOException;
import java.util.Objects;
import FileUtils.FileUtils;

public class InitUtils {


    public static boolean reqCheck( String caller, String ...args){
        if(Objects.equals(caller, "init")){
            return args.length != 0 && args[0] != null;
        }
        return true;
    }

    public static boolean init(FileUtils fu, String ... args){
        String [] arguments = args;
        String initString = "init";
        String iniFileContent = "jGit.ver 0";
        String iniFileContentFromFile = "";
        if(reqCheck(initString, args)){
            return false;
        }
        if(initString.equals(args[0])){
            String userPath = args[1];
            String fullPath = fu.jgit(userPath, null);
            String configsPath = fullPath + "/configs";
            byte [] content = fu.readFileContent(configsPath);
            if(content != null || content.length !=0) {
                String[] defContent = new String[2];
                StringBuilder accum = null;
                int prev = 0;
                for (byte b : content) {
                    char c = (char) b;
                    if (c == ' ') {
                        if (accum != null) {
                            defContent[prev++] = accum.toString();
                        }
                        accum = null;
                    } else {
                        if (accum == null) {
                            accum = new StringBuilder();
                        }
                        accum.append(c);
                    }
                }
                iniFileContentFromFile = defContent[0] + " " + defContent[1];
            }
            else{
                fu.createFile(configsPath);
                try {
                    iniFileContentFromFile = fu.writeToFile(configsPath, iniFileContent);
                } catch (IOException e) {
                    return false;
                }
            }
        }
        return Objects.equals(iniFileContentFromFile, iniFileContent);
    }

}
