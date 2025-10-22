import java.lang.Math;
import java.util.ArrayList;
public class Match {
    private int constantCode = 01102;
    private boolean isMatch;
    private int returnCode;
    private ArrayList<Integer> storeCodes;


    Match(){
        this.isMatch = false;
        this.returnCode = 0;
    }

    Match(int code){
        if(code == constantCode){
            this.isMatch = true;
            this.returnCode = Math.abs(constantCode - code);
            storeCodes.add(code);
        }
        else{
            this.isMatch = false;
            this.returnCode = constantCode;
        }
    }

    Match(ArrayList<Integer> multipleCodes){
        int max = multipleCodes.get(0);
        for(int i = 0; i < multipleCodes.size(); i++){
            if(multipleCodes.get(i) == constantCode){
                if(multipleCodes.get(i) > max){
                    max = multipleCodes.get(i);
                }
                storeCodes.add(multipleCodes.get(i));
            }
        }
        returnCode = max;
    }

    public void printMessage(){
        String message = "";
        if(isMatch){
            message = "You did not enter a code.";
        }
        else{
            message = "Your return code is " + returnCode;
        }
        System.out.println(message);

    }


}
