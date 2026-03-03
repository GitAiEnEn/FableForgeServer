package inn.fableforge.web;

import inn.fableforge.ai.OpenAIClient;
import inn.fableforge.ai.OpenAIImageClient;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.Properties;

public class Config {

    public static  OpenAIClient openAIClient;
    public static   OpenAIImageClient openAIImageClient;

    public static void init() {
        // 1.5 OpenAI Endpoints
        Properties props = new Properties();
        File configFile = new File("config.properties");

        if (configFile.exists()) {
            try (FileInputStream fis = new FileInputStream(configFile)) {
                props.load(fis);

                String chatUrl = props.getProperty("openai.chat.url");
                String chatModel = props.getProperty("openai.chat.model");
                String chatKey = props.getProperty("openai.chat.key");

                String imageUrl = props.getProperty("openai.image.url");
                String imageModel = props.getProperty("openai.image.model");
                String imageKey = props.getProperty("openai.image.key");

                if (chatKey != null && !chatKey.equals("YOUR_OPENAI_API_KEY_HERE")) {
                     openAIClient = new OpenAIClient(chatUrl, chatModel, chatKey);
                }
                if (imageKey != null && !imageKey.equals("YOUR_OPENAI_API_KEY_HERE")) {
                     openAIImageClient = new OpenAIImageClient(imageUrl, imageModel, imageKey);

                }
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
