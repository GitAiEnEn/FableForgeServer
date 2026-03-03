package inn.fableforge.game;

import inn.fableforge.ai.ClientManager;

import java.io.IOException;
import java.util.Scanner;

public class CreateCharacterTest {

    public static void main(String[] args) throws IOException, InterruptedException {
        ClientManager.init();
        CreateCharacter c =new CreateCharacter(ClientManager.openAIClient);
        Scanner s=new Scanner(System.in);
        String str;
        while((str = c.userInput(s.next()))!=null){
             System.out.println(str);
        }
        System.out.println(c.player.toJson());
    }
}
