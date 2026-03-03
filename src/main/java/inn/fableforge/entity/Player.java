package inn.fableforge.entity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import inn.fableforge.ai.Prompt;
import inn.fableforge.web.App;

import java.lang.reflect.Field;
import java.util.List;

public class Character implements PromptEntity {

    @Prompt(value = "Player name", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "【重要】唯一标识符，永远不会被修改",
                    eg = {"INN"}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "【Important】Unique identifier, never modified.",
                    eg = {"INN"})})
    private String name;
    @Prompt(value = "Character Race", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                        desc = "基于种族推测玩家速度，最大HP,以及遇到事件的时候选项分支及其成功概率",
                        eg = {"人类,精灵,矮人"}),
            @Prompt.Desc(lang = App.Language.EN,
                         desc = "Infer the player's speed, maximum HP based on race, as well as the event choices and their success probabilities when encountering an event.",
                         eg = {"Human,Elf,Dwarf"})})
    private String race;
    @Prompt(value = "Character Class", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "基于职业决定攻击方式,法术施放难易程度，初始携带物品和武器,以及遇到事件的时候选项分支及其成功概率",
                    eg = {"法师,牧师,游侠，战士"}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Determine attack methods, spellcasting difficulty, starting items and weapons based on class, as well as event options and their success probabilities when encountering events.",
                    eg = {"Wizard,Cleric,Ranger,Fighter"})})
    private String class_;
    @Prompt(value = "level", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "基于战斗奖励决定升级,每次小型战斗成功，应该给给与0.1到0.3的数值奖励,每次大型战斗成功，应该给与0.3到1的数值奖励",
                    eg = {}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Level up is determined by combat rewards. For each successful small battle, a numerical reward of 0.1 to 0.3 should be given. For each successful large battle, a numerical reward of 0.3 to 1 should be given.",
                    eg = {})})
    private double level;
    @Prompt(value = "Inventory", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "物品栏，等级和职业决定容量",
                    eg = {"开锁工具","药剂"}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Inventory capacity is determined by level and class",
                    eg = {"Thieves' tools", "Potion"})})
    private List<String> inventory;
    @Prompt(value = "Spell slots", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "法术位，等级和职业决定容量",
                    eg = {}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "spell slots counts is determined by level and class",
                    eg = {""})})
    private List<String> spell;
    @Prompt(value = "Weapon", desc = {
            @Prompt.Desc(lang = App.Language.CN,
                    desc = "等级和职业决定武器是否可以从物品栏中装备",
                    eg = {}),
            @Prompt.Desc(lang = App.Language.EN,
                    desc = "Level and class determine whether a weapon can be equipped from the inventory",
                    eg = {""})})
    private List<String> weapon;

    public List<String> getInventory() {
        return inventory;
    }

    public void setInventory(List<String> inventory) {
        this.inventory = inventory;
    }

    public List<String> getWeapon() {
        return weapon;
    }

    public void setWeapon(List<String> weapon) {
        this.weapon = weapon;
    }

    public List<String> getSpell() {
        return spell;
    }

    public void setSpell(List<String> spell) {
        this.spell = spell;
    }

    public double getLevel() {
        return level;
    }

    public void setLevel(double level) {
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClass_() {
        return class_;
    }

    public void setClass_(String class_) {
        this.class_ = class_;
    }

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        this.race = race;
    }
}
