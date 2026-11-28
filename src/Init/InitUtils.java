package Init;

import java.util.Objects;

public class InitUtils {

    public boolean reqCheck( String caller, String ...args){
        if(Objects.equals(caller, "init")){
            return args.length != 0 && args[0] != null;
        }
        return true;
    }

    public void init(String ... args){
        String [] arguments = args;
        String initString = "init";
        if(reqCheck(initString, args)){
            return;
        }
        if(initString.equals(args[0])){

        }
    }

    public


}
