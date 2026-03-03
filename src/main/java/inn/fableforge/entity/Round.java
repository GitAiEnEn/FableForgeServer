package inn.fableforge.entity;

import inn.fableforge.ai.Prompt;
import inn.fableforge.web.App;

import java.util.List;

public class AiOutput implements PromptEntity{


    @Prompt(value = "your", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "你的叙述内容，包括场景描述、NPC对话、战斗结果等.如果是战斗中，描述战斗情况.如果是探索中，推进故事发展",
                    eg = {""}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Your narrative content, including scene descriptions, NPC dialogues, battle results, etc. If in combat mode, describe the battle situation. If in exploration mode, advance the story development",
                    eg = {""})})
    private String narrative;
    @Prompt(value = "player list", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "当前所有玩家的状态，可能需要你根据玩家的叙述调整玩家属性和更新玩家描述。如果是战斗中，需要计算并加减HP,战斗结束之后结算掉落物品和等级提升，更新玩家描述。如果是探索中，可能需要关注玩家状态，物品和装备的变化",
                    eg = {""}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "The current status of all players, you may need to adjust player attributes and update player descriptions based on the player's narrative. If in combat mode, you need to calculate and add/subtract HP, settle dropped items and level ups after the battle ends, and update player descriptions. If in exploration mode, you may need to pay attention to changes in player status, items, and equipment",
                    eg = {""})})
    private List<Player> players;

    @Prompt(value = "enemy list", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "所有存活的怪物列表,只在战斗模式下有用",
                    eg = {""}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "List of all living monsters, only useful in combat mode",
                    eg = {""})})
    private List<Enemy> enemies;

    @Prompt(value = "day count from game start", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "表示游戏进行到第几天了，玩家可以长休回复HP到MAX使得天书加1，小时数重置",
                    eg = {""}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Indicates the current day of the game. Players can take a long rest to restore HP to MAX, which increases the day count by 1 and resets the hours",
                    eg = {""})})
    private int day;
    @Prompt(value = "hour", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "小时数，默认值是8，表示早上八点，如果长休，除非有深夜剧情，默认8点开始活动。这个值不能超过24",
                    eg = {""}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Number of hours, default is 8, meaning 8 AM. If taking a long rest, unless there is late-night story content, activities start at 8 AM by default. This value cannot exceed 24",
                    eg = {""})})
    private int hour;

    @Prompt(value = "location", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "当前位置，决定之后会出现什么人物和剧情",
                    eg = {""}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Current location, determines what characters and story events will appear next",
                    eg = {""})})
    private String location;

    @Prompt(value = "NPC", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "玩家可以和NPC交互。注意，如果location切换NPC应该重置",
                    eg = {""}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Players can interact with NPCs. Note that if the location changes, NPCs should be reset",
                    eg = {""})})
    private List<Character> npc;

    @Prompt(value = "suggestion", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "你需要给玩家提供2~4个选项。但是玩家也可按照自己的方式行动",
                    eg = {""}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "You need to provide 2~4 options for the player. However, players can also act in their own way",
                    eg = {""})})
    private List<String> suggestion;



}
