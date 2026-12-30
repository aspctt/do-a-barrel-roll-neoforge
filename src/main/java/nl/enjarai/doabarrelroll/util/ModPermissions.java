package nl.enjarai.doabarrelroll.util;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
//? if >=1.21.11 {
/*import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionLevel;
*///?}
//? if >=26.4
//import net.minecraft.server.permissions.PermissionSetSupplier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.server.permission.PermissionAPI;
import net.neoforged.neoforge.server.permission.events.PermissionGatherEvent;
import net.neoforged.neoforge.server.permission.nodes.PermissionDynamicContext;
import net.neoforged.neoforge.server.permission.nodes.PermissionDynamicContextKey;
import net.neoforged.neoforge.server.permission.nodes.PermissionNode;
import net.neoforged.neoforge.server.permission.nodes.PermissionTypes;
import nl.enjarai.doabarrelroll.DoABarrelRoll;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The NeoForge counterpart to the Fabric permissions API upstream uses.
 *
 * <p>Both nodes fall back to an operator level, which differs per call site, so
 * it is passed as dynamic context rather than baked into the node. With no
 * permission handler installed NeoForge returns the node default, which is that
 * same operator check, so an unconfigured server behaves exactly as before.
 */
@EventBusSubscriber(modid = DoABarrelRoll.MODID)
public class ModPermissions {
    public static final PermissionDynamicContextKey<Integer> DEFAULT_PERMISSION_LEVEL_CONTEXT = new PermissionDynamicContextKey<>(
            Integer.class, "default_permission_level", Objects::toString);

    public static final PermissionNode<Boolean> IGNORE_CONFIG_NODE = new PermissionNode<>(
            DoABarrelRoll.MODID, "ignore_config", PermissionTypes.BOOLEAN,
            ModPermissions::defaultResolve, DEFAULT_PERMISSION_LEVEL_CONTEXT);
    public static final PermissionNode<Boolean> CONFIGURE_NODE = new PermissionNode<>(
            DoABarrelRoll.MODID, "configure", PermissionTypes.BOOLEAN,
            ModPermissions::defaultResolve, DEFAULT_PERMISSION_LEVEL_CONTEXT);

    public static final List<PermissionNode<Boolean>> NODES = List.of(IGNORE_CONFIG_NODE, CONFIGURE_NODE);

    @SubscribeEvent
    public static void gatherPermissions(PermissionGatherEvent.Nodes event) {
        event.addNodes(NODES.toArray(new PermissionNode[0]));
    }

    public static boolean resolve(ServerPlayer player, String permission, int defaultPermissionLevel) {
        for (var node : NODES) {
            if (node.getNodeName().equals(permission)) {
                return PermissionAPI.getPermission(
                        player, node, DEFAULT_PERMISSION_LEVEL_CONTEXT.createContext(defaultPermissionLevel));
            }
        }
        return hasLevel(player, defaultPermissionLevel);
    }

    /**
     * Whether a player holds at least the given vanilla operator level.
     *
     * <p>1.21.11 replaced the integer level check with a permission set, so this is the only place
     * that has to know which of the two a target speaks. The levels themselves did not change.
     */
    public static boolean hasLevel(Player player, int level) {
        //? if <1.21.11 {
        return player.hasPermissions(level);
        //?} else
        //return player.permissions().hasPermission(new Permission.HasCommandLevel(PermissionLevel.byId(level)));
    }

    //? if >=26.4 {
    /*private static boolean hasLevel(PermissionSetSupplier target, int level) {
        return target.permissions().hasPermission(new Permission.HasCommandLevel(PermissionLevel.byId(level)));
    }
    *///?}

    /**
     * The operator check NeoForge falls back to when no permission handler decides the node.
     *
     * <p>From 26.4.1.4 it hands over whatever holds the permissions rather than the player. That can be
     * a command source with no player behind it, so only the permissions themselves are read.
     */
    private static boolean defaultResolve(
            //? if <26.4 {
            @Nullable ServerPlayer target,
            //?} else
            //@Nullable PermissionSetSupplier target,
            @Nullable UUID playerUUID, PermissionDynamicContext<?>... context) {
        if (target != null) {
            for (var key : context) {
                if (key.getDynamic() == DEFAULT_PERMISSION_LEVEL_CONTEXT) {
                    return hasLevel(target, (int) key.getValue());
                }
            }
        }
        return false;
    }
}
