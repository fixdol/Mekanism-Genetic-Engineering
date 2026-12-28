package com.fxd927.mekanismgeneticengineering.common.item;

import com.fxd927.mekanismgeneticengineering.common.CustomMobDNALoader;
import com.fxd927.mekanismgeneticengineering.common.MobDNAMapping;
import java.util.Optional;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalResource;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.item.ItemGaugeDropper;
import mekanism.common.lib.transaction.TransactionHelper;
import mekanism.common.util.ItemAccessUtils;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/**
 * 注射器。モブを叩くとその DNA を 10mB 取る。中身の扱いはゲージドロッパーと同じ。
 */
public class Syringe extends ItemGaugeDropper {

    public static final int DNA_PER_HIT = 10;

    public Syringe(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.hurtEnemy(stack, target, attacker);
        Level level = attacker.level();
        if (level.isClientSide() || !(attacker instanceof Player)) {
            return;
        }
        EntityType<?> type = target.getType();
        ResourceKey<Chemical> dna = CustomMobDNALoader.getCustomDNA(type);
        if (dna == null) {
            dna = MobDNAMapping.getDNAForMob(type);
        }
        if (dna == null) {
            return;
        }
        //10.8 からケミカルはワールドごとの登録なので、ここで実物を取る。データパックに無いケミカルなら何もしない
        Optional<? extends Holder<Chemical>> chemical = level.registryAccess().get(dna);
        if (chemical.isEmpty()) {
            return;
        }
        //注射器は叩いた手（メインハンド）に持っている
        ResourceHandler<ChemicalResource> handler = Capabilities.CHEMICAL.getCapability(ItemAccessUtils.forEntitySlot(attacker, EquipmentSlot.MAINHAND));
        if (handler != null) {
            try (Transaction transaction = TransactionHelper.openTransactionSafe()) {
                handler.insert(ChemicalResource.of(chemical.get()), DNA_PER_HIT, transaction);
                transaction.commit();
            }
        }
    }
}
