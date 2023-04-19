package me.davamu;

import lombok.Getter;
import me.davamu.lib.ManagerLib;
import me.davamu.modules.MainModule;
import org.bukkit.plugin.java.JavaPlugin;

public class DefaultTemplate extends JavaPlugin {

    @Getter
    private static DefaultTemplate plugin;
    private MainModule mainModule;

    @Override
    public void onLoad() {
        ManagerLib managerLib = new ManagerLib(this);
        managerLib.load();
    }

    @Override
    public void onEnable() {
        DefaultTemplate.plugin = this;

        mainModule = new MainModule(this);
        mainModule.load();

    }

    @Override
    public void onDisable() {
        mainModule.unload();
    }


}
