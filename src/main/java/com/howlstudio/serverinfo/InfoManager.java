package com.howlstudio.serverinfo;
import com.hypixel.hytale.component.Ref; import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.nio.file.*; import java.util.*;
public class InfoManager {
    private final Path dataDir;
    private List<String> infoLines=new ArrayList<>();
    private List<String> rulesLines=new ArrayList<>();
    private List<String> helpLines=new ArrayList<>();
    public InfoManager(Path d){
        this.dataDir=d;try{Files.createDirectories(d);}catch(Exception e){}
        loadDefaults();load();
    }
    private void loadDefaults(){
        infoLines=new ArrayList<>(List.of("§6=== Server Info ===","§eWelcome to our Hytale server!","§fWebsite: §bexample.com","§fDiscord: §bdiscord.gg/example","§fMode: §aSurvival + PvP","§fMap reset: Every 30 days"));
        rulesLines=new ArrayList<>(List.of("§c=== Server Rules ===","§f1. No hacking or exploiting","§f2. Respect all players","§f3. No spamming or advertising","§f4. PvP is allowed outside spawn","§f5. Have fun!"));
        helpLines=new ArrayList<>(List.of("§a=== Help ===","§f/info §7— Server information","§f/rules §7— Server rules","§f/spawn §7— Return to spawn","§f/warp §7— Warp to locations","§f/shop §7— Browse server shop","§f/msg §7— Private message"));
    }
    private void load(){try{readFile("info.txt",infoLines);readFile("rules.txt",rulesLines);readFile("help.txt",helpLines);}catch(Exception e){}}
    private void readFile(String name,List<String> target){try{Path f=dataDir.resolve(name);if(Files.exists(f)){List<String>l=Files.readAllLines(f);if(!l.isEmpty()){target.clear();target.addAll(l);}}}catch(Exception e){}}
    private void sendPage(PlayerRef p,List<String> lines){for(String l:lines)p.sendMessage(Message.raw(l));}
    public AbstractPlayerCommand getInfoCommand(){return new AbstractPlayerCommand("info","Server information. /info"){@Override protected void execute(CommandContext c,Store<EntityStore> s,Ref<EntityStore> r,PlayerRef p,World w){sendPage(p,infoLines);}};}
    public AbstractPlayerCommand getRulesCommand(){return new AbstractPlayerCommand("rules","Server rules. /rules"){@Override protected void execute(CommandContext c,Store<EntityStore> s,Ref<EntityStore> r,PlayerRef p,World w){sendPage(p,rulesLines);}};}
    public AbstractPlayerCommand getHelpCommand(){return new AbstractPlayerCommand("help","Help menu. /help"){@Override protected void execute(CommandContext c,Store<EntityStore> s,Ref<EntityStore> r,PlayerRef p,World w){sendPage(p,helpLines);}};}
}
