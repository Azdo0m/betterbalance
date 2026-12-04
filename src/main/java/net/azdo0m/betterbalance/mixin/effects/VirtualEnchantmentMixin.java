package net.azdo0m.betterbalance.mixin.effects;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.azdo0m.betterbalance.effects.VirtualEnchantments;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.effects.EnchantmentAttributeEffect;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.function.BiConsumer;

// Injecte les enchantements virtuels (voir VirtualEnchantments) dans les lectures d'enchantements du jeu.
// L'enclume, la meule, l'infobulle et la brillance lisent le composant directement : ils ne voient pas le virtuel.
@Mixin(EnchantmentHelper.class)
public abstract class VirtualEnchantmentMixin {

    @ModifyReturnValue(method = "getItemEnchantmentLevel", at = @At("RETURN"))
    private static int betterbalance$virtualLevel(int level, Holder<Enchantment> enchantment, ItemInstance item) {
        return Math.max(level, VirtualEnchantments.levelOf(item.typeHolder().value(), enchantment));
    }

    // Effets d'attributs (Respiration, Agilite aquatique, Protection contre le feu...) et autres effets sans entite
    @ModifyExpressionValue(
            method = "runIterationOnItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/enchantment/EnchantmentHelper$EnchantmentVisitor;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getOrDefault(Lnet/minecraft/core/component/DataComponentType;Ljava/lang/Object;)Ljava/lang/Object;"))
    private static Object betterbalance$mergeVirtual(Object enchantments, @Local(argsOnly = true) ItemStack stack) {
        if (!VirtualEnchantments.hasAny(stack)) return enchantments;
        return VirtualEnchantments.merge(stack, (ItemEnchantments) enchantments, null);
    }

    // Effets lies a un emplacement d'equipement (Aura de feu a l'attaque, protection contre les degats...)
    @ModifyExpressionValue(
            method = "runIterationOnItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/enchantment/EnchantmentHelper$EnchantmentInSlotVisitor;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;get(Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;"))
    private static Object betterbalance$mergeVirtualInSlot(Object enchantments,
                                                           @Local(argsOnly = true) ItemStack stack,
                                                           @Local(argsOnly = true) LivingEntity entity) {
        if (!VirtualEnchantments.hasAny(stack)) return enchantments;
        return VirtualEnchantments.merge(stack, (ItemEnchantments) enchantments, entity.registryAccess());
    }

    // Armure de cheval : ses enchantements de bottes (vrais ou virtuels) s'appliquent depuis l'emplacement corps.
    // Effets lies a la position (Vitesse des ames, Semelles givrantes)
    @Inject(method = "runIterationOnItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/enchantment/EnchantmentHelper$EnchantmentInSlotVisitor;)V",
            at = @At("RETURN"))
    private static void betterbalance$mountArmorEffects(ItemStack stack, EquipmentSlot slot, LivingEntity entity,
                                                        EnchantmentHelper.EnchantmentInSlotVisitor visitor, CallbackInfo ci) {
        if (VirtualEnchantments.isHorseArmorInBody(stack, slot)) {
            EnchantmentHelper.runIterationOnItem(stack, VirtualEnchantments.MOUNT_EFFECT_SLOT, entity, (enchantment, level, item) -> {
                if (VirtualEnchantments.isFeetOnly(enchantment)) visitor.accept(enchantment, level, item);
            });
        }
    }

    // Attributs d'equipement (Agilite aquatique)
    @Inject(method = "forEachModifier(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;Ljava/util/function/BiConsumer;)V",
            at = @At("RETURN"))
    private static void betterbalance$mountArmorModifiers(ItemStack stack, EquipmentSlot slot,
                                                          BiConsumer<Holder<Attribute>, AttributeModifier> consumer, CallbackInfo ci) {
        if (VirtualEnchantments.isHorseArmorInBody(stack, slot)) {
            EnchantmentHelper.runIterationOnItem(stack, (enchantment, level) -> {
                if (!VirtualEnchantments.isFeetOnly(enchantment)) return;
                for (EnchantmentAttributeEffect effect : enchantment.value().getEffects(EnchantmentEffectComponents.ATTRIBUTES)) {
                    consumer.accept(effect.attribute(), effect.getModifier(level, VirtualEnchantments.MOUNT_EFFECT_SLOT));
                }
            });
        }
    }
}
