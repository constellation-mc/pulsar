package dev.zenfyr.pulsar.impl.mixins.client.creativetab;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.zenfyr.pulsar.impl.client.creativetab.CreativeModeTabExtensions;
import dev.zenfyr.pulsar.impl.client.creativetab.ItemTabButtonExtensions;
import net.minecraft.client.gui.components.ItemTabButton;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeModeInventoryScreenMixin
    extends AbstractContainerScreen<CreativeModeInventoryScreen.ItemPickerMenu> {

  public CreativeModeInventoryScreenMixin(
      CreativeModeInventoryScreen.ItemPickerMenu screenHandler,
      Inventory playerInventory,
      Component text) {
    super(screenHandler, playerInventory, text);
  }

  @ModifyExpressionValue(
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/components/ItemTabButton$Builder;build()Lnet/minecraft/client/gui/components/ItemTabButton;"),
      method = "init")
  private ItemTabButton pulsar$drawGroupIcon(
      ItemTabButton original, @Local(name = "tab") CreativeModeTab tab) {
    var icon = ((CreativeModeTabExtensions) tab).pulsar$getIconAnimation();
    if (icon != null) ((ItemTabButtonExtensions) original).pulsar$setCreativeTab(tab);
    return original;
  }
}
