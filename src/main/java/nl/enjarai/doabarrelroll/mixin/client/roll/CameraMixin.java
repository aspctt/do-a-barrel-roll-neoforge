package nl.enjarai.doabarrelroll.mixin.client.roll;

//? if <1.21.11
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
//? if <1.21.11 {
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.neoforged.neoforge.client.event.ViewportEvent;
//?}
import nl.enjarai.doabarrelroll.api.RollCamera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
//? if <1.21.11 {
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//?}

/**
 * Keeps the {@link RollCamera} API working, and on 1.21.1 stops other mods from
 * dropping the roll again.
 *
 * <p>Rolling itself is applied through NeoForge's camera angle event, which
 * feeds the same field this reads.
 *
 * <p>The priority is below the default of 1000 so that the roll is back before
 * other mods' own injections at the end of setup. Those may move the camera along
 * its rolled axes, or set an angle of their own that should win over this one.
 */
@Mixin(value = Camera.class, priority = 500)
public abstract class CameraMixin implements RollCamera {
    @Shadow public abstract float getRoll();

    @Override
    public float doABarrelRoll$getRoll() {
        return getRoll();
    }

    //? if <1.21.11 {
    @Shadow private float xRot;
    @Shadow private float yRot;

    @Shadow protected abstract void setRotation(float yRot, float xRot, float roll);

    /**
     * Puts back a roll that was dropped after the camera angle event set it.
     *
     * <p>Vanilla's setRotation takes only yaw and pitch, and NeoForge has it reset
     * the roll to 0. Figura calls it from inside setup for any avatar with a script,
     * which left the camera level while the horizon widget kept rolling.
     *
     * <p>Only 1.21.1 gets this, being the one version both mods are released for.
     */
    @Inject(method = "setup", at = @At("RETURN"))
    private void doABarrelRoll$restoreDroppedRoll(BlockGetter level, Entity entity, boolean detached, boolean reversed, float partialTick, CallbackInfo ci, @Local ViewportEvent.ComputeCameraAngles angles) {
        if (getRoll() != 0.0f || angles.getRoll() == 0.0f) return;
        // Vanilla levels the camera itself while lying in a bed, which is not a dropped roll
        if (!detached && entity instanceof LivingEntity living && living.isSleeping()) return;

        // The reversed third-person view looks back at the player, so NeoForge mirrors the roll there
        setRotation(yRot, xRot, detached && reversed ? -angles.getRoll() : angles.getRoll());
    }
    //?}
}
