package inn.fableforge.game;

public abstract class Expection extends  RuntimeException{


    public Expection(String message){
        super(message);
    }


    public static class NotJson extends  RuntimeException {

    }

    public static class AINetwork extends  RuntimeException {

    }

}
