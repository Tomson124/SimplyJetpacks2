package tomson124.simplyjetpacks.handlers;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.jetbrains.annotations.NotNull;
import tomson124.simplyjetpacks.SimplyJetpacks;
import tomson124.simplyjetpacks.compat.CuriosCompat;
import tomson124.simplyjetpacks.config.SimplyJetpacksConfig;
import tomson124.simplyjetpacks.item.JetpackVariants;
import tomson124.simplyjetpacks.model.JetpackModelLayers;

@EventBusSubscriber(value = Dist.CLIENT, modid = SimplyJetpacks.MODID)
public final class ClientSetupHandler {

    private ClientSetupHandler() {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Every jetpack shares one registered item, so the item model picks its texture from this
        // numeric property rather than from the item id.
        event.enqueueWork(() -> {
            ItemProperties.register(
                    RegistryHandler.JETPACK.get(),
                    JetpackVariants.PROPERTY_ID,
                    (stack, level, entity, seed) -> JetpackVariants.indexOf(stack));

            if (SimplyJetpacksConfig.isCuriosInstalled()) {
                CuriosCompat.initRenderers();
            }
        });
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        // Replaces the vanilla chestplate model with the jetpack model when worn in the chest slot.
        event.registerItem(new IClientItemExtensions() {
            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                return JetpackModelLayers.JETPACK_MODEL != null ? JetpackModelLayers.JETPACK_MODEL : original;
            }
        }, RegistryHandler.JETPACK.get());
    }
}
