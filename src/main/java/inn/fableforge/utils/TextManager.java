package inn.fableforge.game;

import inn.fableforge.web.App;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class TextManager {

    private Map<String,String> maps;

    public String get(String key){
        return get(key);
    }

    private static Map<Class, TextManager> managers=new HashMap<>();

    public static TextManager load(Class clazz) {
        TextManager r = managers.getOrDefault(clazz,new TextManager());
        if(r.maps!=null){
            return r;
        }
        Map<String,String> textMap =new HashMap<>();
        Properties properties = new Properties();

        String path  = "/text/"+ App.LANGUAGE.name().toLowerCase()+"/"+clazz.getSimpleName()+".properties";
        try (InputStream is = TextManager.class.getResourceAsStream(path)) {
            if (is == null) {
                throw new RuntimeException("Cannot find resource: " + path);
            }

            // 指定 UTF-8 编码读取，防止中文乱码
            try (InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                properties.load(reader);

                // 将 Properties 中的键值对存入 Map
                for (String key : properties.stringPropertyNames()) {
                    textMap.put(key, properties.getProperty(key));
                }
            }
            r.maps = textMap;
        } catch (IOException e) {
            throw new RuntimeException("Failed to load resource: " + path, e);
        }
        return r;
    }


}
