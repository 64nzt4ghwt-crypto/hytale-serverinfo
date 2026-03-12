package com.howlstudio.serverinfo;
import com.hypixel.hytale.server.core.command.system.CommandManager;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
/** ServerInfo — Configurable /info, /rules, /help, and /motd pages. JSON-based config. */
public final class ServerInfoPlugin extends JavaPlugin {
    private InfoManager mgr;
    public ServerInfoPlugin(JavaPluginInit init){super(init);}
    @Override protected void setup(){
        System.out.println("[ServerInfo] Loading...");
        mgr=new InfoManager(getDataDirectory());
        CommandManager cmd=CommandManager.get();
        cmd.register(mgr.getInfoCommand());
        cmd.register(mgr.getRulesCommand());
        cmd.register(mgr.getHelpCommand());
        System.out.println("[ServerInfo] Ready.");
    }
    @Override protected void shutdown(){System.out.println("[ServerInfo] Stopped.");}
}
