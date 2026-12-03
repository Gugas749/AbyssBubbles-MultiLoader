package com.gugas749.abyssbubbles.commands;

import com.gugas749.abyssbubbles.Constants;
import com.gugas749.abyssbubbles.commands.SubRegisters.ABBubbleCommands;
import com.gugas749.abysscore.api.command.AbyssCommand;
import com.gugas749.abysscore.api.command.AbyssCommandRegistrar;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;

import java.util.List;

/**
 * Every AbyssBubbles command. The loader's RegisterCommandsEvent calls
 * {@code new ABModCommands().registerAll(event.getDispatcher())}.
 */
public class ABModCommands extends AbyssCommandRegistrar {

    @Override
    protected List<AbyssCommand> commands() {
        return List.of(ABBubbleCommands::register);
    }

    @Override
    public void registerAll(CommandDispatcher<CommandSourceStack> dispatcher) {
        Constants.LOG.info("[AbyssBubbles] Registering commands...");
        super.registerAll(dispatcher);
    }
}
