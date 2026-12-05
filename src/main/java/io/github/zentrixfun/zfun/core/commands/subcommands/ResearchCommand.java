package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.bakedlibs.dough.common.PlayerList;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.api.researches.PlayerResearchTask;
import io.github.zentrixfun.zfun.api.researches.Research;
import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.Optional;
import java.util.function.UnaryOperator;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import io.github.zentrixfun.zfun.utils.FireworkUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

class ResearchCommand extends SubCommand {

    private static final String PLACEHOLDER_PLAYER = "%player%";
    private static final String PLACEHOLDER_RESEARCH = "%research%";

    @ParametersAreNonnullByDefault
    ResearchCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "research", false);
    }

    @Override
    protected String getDescription() {
        return "commands.research.description";
    }

    @Override
    public void onExecute(CommandSender sender, String[] args) {
        // Check if researching is even enabled
        if (!ZentrixFun.getConfigManager().isResearchingEnabled()) {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.researching-is-disabled");
            return;
        }

        if (args.length == 3) {
            if (!(sender instanceof Player) || sender.hasPermission("zentrixfun.cheat.researches")) {
                Optional<Player> player = PlayerList.findByName(args[1]);

                if (player.isPresent()) {
                    Player p = player.get();

                    // Getting the PlayerProfile async
                    PlayerProfile.get(p, profile -> {
                        if (args[2].equalsIgnoreCase("all")) {
                            researchAll(sender, profile, p);
                        } else if (args[2].equalsIgnoreCase("reset")) {
                            reset(profile, p);
                        } else {
                            giveResearch(sender, p, args[2]);
                        }
                    });
                } else {
                    ZentrixFun.getLocalization()
                            .sendMessage(
                                    sender,
                                    "messages.not-online",
                                    true,
                                    msg -> msg.replace(PLACEHOLDER_PLAYER, args[1]));
                }
            } else {
                ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
            }
        } else {
            ZentrixFun.getLocalization()
                    .sendMessage(
                            sender,
                            "messages.usage",
                            true,
                            msg -> msg.replace("%usage%", "/zf research <Player> <all/reset/Research>"));
        }
    }

    @ParametersAreNonnullByDefault
    private void giveResearch(CommandSender sender, Player p, String input) {
        Optional<Research> research = getResearchFromString(input);

        if (research.isPresent()) {
            research.get().unlock(p, true, player -> {
                UnaryOperator<String> variables = msg -> msg.replace(PLACEHOLDER_PLAYER, player.getName())
                        .replace(PLACEHOLDER_RESEARCH, research.get().getName(player));
                ZentrixFun.getLocalization().sendMessage(player, "messages.give-research", true, variables);
            });
        } else {
            ZentrixFun.getLocalization()
                    .sendMessage(
                            sender, "messages.invalid-research", true, msg -> msg.replace(PLACEHOLDER_RESEARCH, input));
        }
    }

    @ParametersAreNonnullByDefault
    private void researchAll(CommandSender sender, PlayerProfile profile, Player p) {
        for (Research res : ZentrixFun.getRegistry().getResearches()) {
            res.unlock(p, true, false, false);
        }

        ZentrixFun.getLocalization()
            .sendMessage(p, "messages.unlocked-all", true, msg -> msg);

        FireworkUtils.launchRandom(p, 1);

        ZentrixFun.getLocalization().sendMessage(sender, "messages.give-research-all", true,
            msg -> msg.replace(PLACEHOLDER_PLAYER, p.getName())
        );
    }

    @ParametersAreNonnullByDefault
    private void reset(PlayerProfile profile, Player p) {
        for (Research research : ZentrixFun.getRegistry().getResearches()) {
            profile.setResearched(research, false);
        }

        ZentrixFun.getLocalization()
                .sendMessage(p, "commands.research.reset", true, msg -> msg.replace(PLACEHOLDER_PLAYER, p.getName()));
    }

    @Nonnull
    private Optional<Research> getResearchFromString(@Nonnull String input) {
        if (!input.contains(":")) {
            return Optional.empty();
        }

        for (Research research : ZentrixFun.getRegistry().getResearches()) {
            if (research.getKey().toString().equalsIgnoreCase(input)) {
                return Optional.of(research);
            }
        }

        return Optional.empty();
    }
}
