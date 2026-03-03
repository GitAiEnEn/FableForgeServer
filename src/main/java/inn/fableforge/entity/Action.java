package inn.fableforge.entity;

import inn.fableforge.ai.Prompt;
import inn.fableforge.web.App;

import java.util.List;

public class Character implements PromptEntity{
    @Prompt(value = "name", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "【重要】唯一标识符，永远不会被修改",
                    eg = {"INN"}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "【Important】Unique identifier, never modified.",
                    eg = {"INN"})})
    private String name;

    @Prompt(value = "description", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "当前人物的状态，可决定剧情走向并且部分影响人物属性",
                    eg = {"INN目前中毒了，每回合都会掉HP"}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Current character state determines the plot direction and partially affects character attributes.",
                    eg = {"The INN is currently poisoned and loses HP every turn."})})
    private String description;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
