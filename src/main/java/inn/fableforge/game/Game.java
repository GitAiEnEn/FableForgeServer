package inn.fableforge.game;

import inn.fableforge.ai.OpenAIClient;
import inn.fableforge.ai.OpenApiClientSession;
import inn.fableforge.entity.*;
import inn.fableforge.utils.TemplateUtils;
import inn.fableforge.web.App;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DM {

    public UserInput input =new UserInput();
    public AIOutput output ;

    private OpenAIClient client;

    public DM(OpenAIClient client) throws IOException, InterruptedException {
        this.session = client.getSession();
        init();
    }


    public void init() throws IOException, InterruptedException {
        Map<String, String> params = new HashMap<>();
        params.put("Input_Json", PromptEntity.generateFormatJson(UserInput.class));
        params.put("Input_prompt", PromptEntity.generatePromptDescription(App.LANGUAGE, UserInput.class));
        params.put("Output_Json", PromptEntity.generateFormatJson(AIOutput.class));
        params.put("Output_prompt", PromptEntity.generatePromptDescription(App.LANGUAGE, AIOutput.class));
        params.put("scenario", TemplateUtils.readFile(App.SCENARIO));
        String r = TemplateUtils.renderTemplate("prompt/"+App.LANGUAGE.name().toLowerCase()+"/prompt_dm.txt", params);
        session.init(r);
    }
}
