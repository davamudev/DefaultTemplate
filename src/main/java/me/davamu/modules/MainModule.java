package me.davamu.modules;

import me.davamu.DefaultTemplate;
import me.davamu.commands.Internal.CommandLoader;
import me.davamu.commands.Internal.CommandTranslatorProvider;
import net.shibacraft.library.loader.SLLoader;


public class MainModule implements SLLoader {

    private final DefaultTemplate plugin;
    private CommandLoader commandLoader;

    public MainModule(DefaultTemplate plugin){
        this.plugin = plugin;
    }

    @Override
    public void load() {
        final CommandTranslatorProvider commandTranslatorProvider = new CommandTranslatorProvider();
        commandLoader = new CommandLoader(commandTranslatorProvider, this);
        commandLoader.load();

    }

    @Override
    public void unload() {

    }

    @Override
    public void reload() {
        commandLoader.reload();
    }

}
