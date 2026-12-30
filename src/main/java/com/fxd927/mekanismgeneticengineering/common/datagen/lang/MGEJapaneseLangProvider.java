package com.fxd927.mekanismgeneticengineering.common.datagen.lang;

import com.fxd927.mekanismgeneticengineering.common.MGELang;
import com.fxd927.mekanismgeneticengineering.common.config.MGEConfigTranslations;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEItems;
import net.minecraft.data.PackOutput;

public class MGEJapaneseLangProvider extends MGELangProvider {
    public MGEJapaneseLangProvider(PackOutput output) {
        super(output, "ja_jp");
    }

    @Override
    protected void addTranslations() {
        addMachines();
        addFluids();
        addItems();
        addMisc();
        addConfigs();
        addChemicals();
    }

    private void addMachines() {
        addMachine(MGEBlocks.GENE_ANALYZER, "遺伝子解析装置");
        addMachine(MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, "構造修復合成機");
        addMachine(MGEBlocks.NUCLEAR_ACID_CENTRIFUGE, "核酸遠心分離機");
        addMachine(MGEBlocks.DROPS_REPRODUCER, "ドロップ生成機");
    }

    private void addFluids() {
        addFluid(MGEFluids.METHANE, "メタン", "メタン入りのバケツ");
        addFluid(MGEFluids.CHLOROFORM, "クロロホルム", "クロロホルム入りのバケツ");
        addFluid(MGEFluids.PHENOL, "フェノール", "フェノール入りのバケツ");
    }

    private void addItems() {
        add(MGEItems.COAL_TAR, "コールタール");
        add(MGEItems.SYRINGE, "注射器");
    }

    private void addMisc() {
        add(MGELang.MEKANISM_GENETIC_ENGINEERING, "Mekanism Genetic Engineering");
        add(MGELang.DESCRIPTION_GENE_ANALYSIS, "遺伝子解析装置は、DNAを分析して遺伝子を抽出する装置です。");
        add(MGELang.DESCRIPTION_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, "構造修復合成機は、最大3種類の遺伝子を組み合わせて、生き物のDNAを組み立て直す装置です。");
        add(MGELang.DESCRIPTION_NUCLEAR_ACID_CENTRIFUGE, "核酸遠心分離機は、フェノールとクロロホルムを使って、生き物の素材からDNAを取り出す装置です。");
        add(MGELang.DESCRIPTION_DROP_REPRODUCER, "ドロップ生成機は、生き物のDNAから、その生き物が落とすアイテムを作り出す装置です。一部のアイテムは確率でしか出ません。");
        add(MGELang.RECIPE_BOOK_TOGGLE_GENE_ANALYSIS, "遺伝子解析のレシピを表示");
        add(MGELang.RECIPE_BOOK_TOGGLE_STRUCTURAL_RESTORATION_SYNTHESIS, "構造修復合成のレシピを表示");
        add(MGELang.RECIPE_BOOK_TOGGLE_NUCLEAR_ACID_CENTRIFUGE, "核酸遠心分離のレシピを表示");
        add(MGELang.RECIPE_BOOK_TOGGLE_DROPS_REPRODUCTION, "ドロップ生成のレシピを表示");
    }

    private void addConfigs() {
        addConfig(MGEConfigTranslations.ENERGY_USAGE_GENE_ANALYZER, "遺伝子解析装置の消費電力", "遺伝子解析装置が1tickの処理に使うエネルギー。");
        addConfig(MGEConfigTranslations.ENERGY_USAGE_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, "構造修復合成機の消費電力", "構造修復合成機が1tickの処理に使うエネルギー。");
        addConfig(MGEConfigTranslations.ENERGY_USAGE_NUCLEAR_ACID_CENTRIFUGE, "核酸遠心分離機の消費電力", "核酸遠心分離機が1tickの処理に使うエネルギー。");
        addConfig(MGEConfigTranslations.ENERGY_USAGE_DROPS_REPRODUCER, "ドロップ生成機の消費電力", "ドロップ生成機が1tickの処理に使うエネルギー。");
    }

    private void addChemicals() {
        addChemical(MGEChemicals.METHANE, "メタン");
        addChemical(MGEChemicals.CHLOROFORM, "クロロホルム");
        addChemical(MGEChemicals.PHENOL, "フェノール");
        addChemical(MGEChemicals.ALLAY_DNA, "アレイのDNA");
        addChemical(MGEChemicals.ARMADILLO_DNA, "アルマジロのDNA");
        addChemical(MGEChemicals.AXOLOTL_DNA, "ウーパールーパーのDNA");
        addChemical(MGEChemicals.BAT_DNA, "コウモリのDNA");
        addChemical(MGEChemicals.BEE_DNA, "ミツバチのDNA");
        addChemical(MGEChemicals.BLAZE_DNA, "ブレイズのDNA");
        addChemical(MGEChemicals.BOGGED_DNA, "ボグドのDNA");
        addChemical(MGEChemicals.BREEZE_DNA, "ブリーズのDNA");
        addChemical(MGEChemicals.CAMEL_DNA, "ラクダのDNA");
        addChemical(MGEChemicals.CAMEL_HUSK_DNA, "ラクダハスクのDNA");
        addChemical(MGEChemicals.CAT_DNA, "ネコのDNA");
        addChemical(MGEChemicals.CAVE_SPIDER_DNA, "洞窟グモのDNA");
        addChemical(MGEChemicals.CHICKEN_DNA, "ニワトリのDNA");
        addChemical(MGEChemicals.COD_DNA, "タラのDNA");
        addChemical(MGEChemicals.COW_DNA, "ウシのDNA");
        addChemical(MGEChemicals.CREEPER_DNA, "クリーパーのDNA");
        addChemical(MGEChemicals.DOLPHIN_DNA, "イルカのDNA");
        addChemical(MGEChemicals.DONKEY_DNA, "ロバのDNA");
        addChemical(MGEChemicals.DROWNED_DNA, "ドラウンドのDNA");
        addChemical(MGEChemicals.ELDER_GUARDIAN_DNA, "エルダーガーディアンのDNA");
        addChemical(MGEChemicals.ENDER_DRAGON_DNA, "エンダードラゴンのDNA");
        addChemical(MGEChemicals.ENDERMAN_DNA, "エンダーマンのDNA");
        addChemical(MGEChemicals.ENDERMITE_DNA, "エンダーマイトのDNA");
        addChemical(MGEChemicals.EVOKER_DNA, "エヴォーカーのDNA");
        addChemical(MGEChemicals.FOX_DNA, "キツネのDNA");
        addChemical(MGEChemicals.FROG_DNA, "カエルのDNA");
        addChemical(MGEChemicals.FROSTBITE_DNA, "フロストバイトのDNA");
        addChemical(MGEChemicals.GHAST_DNA, "ガストのDNA");
        addChemical(MGEChemicals.GLOW_SQUID_DNA, "ヒカリイカのDNA");
        addChemical(MGEChemicals.GOAT_DNA, "ヤギのDNA");
        addChemical(MGEChemicals.GUARDIAN_DNA, "ガーディアンのDNA");
        addChemical(MGEChemicals.HAPPY_GHAST_DNA, "ハッピーガストのDNA");
        addChemical(MGEChemicals.HOGLIN_DNA, "ホグリンのDNA");
        addChemical(MGEChemicals.HORSE_DNA, "ウマのDNA");
        addChemical(MGEChemicals.HUSK_DNA, "ハスクのDNA");
        addChemical(MGEChemicals.LLAMA_DNA, "ラマのDNA");
        addChemical(MGEChemicals.MAGMA_CUBE_DNA, "マグマキューブのDNA");
        addChemical(MGEChemicals.MOOSHROOM_DNA, "ムーシュルームのDNA");
        addChemical(MGEChemicals.MULE_DNA, "ラバのDNA");
        addChemical(MGEChemicals.NAUTILUS_DNA, "オウムガイのDNA");
        addChemical(MGEChemicals.OCELOT_DNA, "ヤマネコのDNA");
        addChemical(MGEChemicals.PANDA_DNA, "パンダのDNA");
        addChemical(MGEChemicals.PARCHED_DNA, "パーチドのDNA");
        addChemical(MGEChemicals.PARROT_DNA, "オウムのDNA");
        addChemical(MGEChemicals.PHANTOM_DNA, "ファントムのDNA");
        addChemical(MGEChemicals.PIG_DNA, "ブタのDNA");
        addChemical(MGEChemicals.PIGLIN_DNA, "ピグリンのDNA");
        addChemical(MGEChemicals.PILLAGER_DNA, "ピリジャーのDNA");
        addChemical(MGEChemicals.POLAR_BEAR_DNA, "シロクマのDNA");
        addChemical(MGEChemicals.PUFFERFISH_DNA, "フグのDNA");
        addChemical(MGEChemicals.RABBIT_DNA, "ウサギのDNA");
        addChemical(MGEChemicals.RAVAGER_DNA, "ラヴェジャーのDNA");
        addChemical(MGEChemicals.SALMON_DNA, "サケのDNA");
        addChemical(MGEChemicals.SHEEP_DNA, "ヒツジのDNA");
        addChemical(MGEChemicals.SHULKER_DNA, "シュルカーのDNA");
        addChemical(MGEChemicals.SILVERFISH_DNA, "シルバーフィッシュのDNA");
        addChemical(MGEChemicals.SKELETON_DNA, "スケルトンのDNA");
        addChemical(MGEChemicals.SLIME_DNA, "スライムのDNA");
        addChemical(MGEChemicals.SNIFFER_DNA, "スニッファーのDNA");
        addChemical(MGEChemicals.SPIDER_DNA, "クモのDNA");
        addChemical(MGEChemicals.SQUID_DNA, "イカのDNA");
        addChemical(MGEChemicals.STRAY_DNA, "ストレイのDNA");
        addChemical(MGEChemicals.STRIDER_DNA, "ストライダーのDNA");
        addChemical(MGEChemicals.SULFUR_CUBE_DNA, "サルファーキューブのDNA");
        addChemical(MGEChemicals.TROPICAL_FISH_DNA, "熱帯魚のDNA");
        addChemical(MGEChemicals.TURTLE_DNA, "カメのDNA");
        addChemical(MGEChemicals.VEX_DNA, "ヴェックスのDNA");
        addChemical(MGEChemicals.VILLAGER_DNA, "村人のDNA");
        addChemical(MGEChemicals.VINDICATOR_DNA, "ヴィンディケーターのDNA");
        addChemical(MGEChemicals.WARDEN_DNA, "ウォーデンのDNA");
        addChemical(MGEChemicals.WITCH_DNA, "ウィッチのDNA");
        addChemical(MGEChemicals.WITHER_DNA, "ウィザーのDNA");
        addChemical(MGEChemicals.WITHER_SKELETON_DNA, "ウィザースケルトンのDNA");
        addChemical(MGEChemicals.WOLF_DNA, "オオカミのDNA");
        addChemical(MGEChemicals.ZOGLIN_DNA, "ゾグリンのDNA");
        addChemical(MGEChemicals.ZOMBIE_DNA, "ゾンビのDNA");
        addChemical(MGEChemicals.ZOMBIE_NAUTILUS_DNA, "ゾンビオウムガイのDNA");
        addChemical(MGEChemicals.ZOMBIE_VILLAGER_DNA, "ゾンビ村人のDNA");
        addChemical(MGEChemicals.ZOMBIFIED_PIGLIN_DNA, "ゾンビピグリンのDNA");
        addChemical(MGEChemicals.BUG_GENE, "虫の遺伝子");
        addChemical(MGEChemicals.COLD_RESISTANCE_GENE, "低温耐性の遺伝子");
        addChemical(MGEChemicals.COLORFUL_GENE, "多彩の遺伝子");
        addChemical(MGEChemicals.EVILNESS_GENE, "悪心の遺伝子");
        addChemical(MGEChemicals.FLIGHT_GENE, "飛行の遺伝子");
        addChemical(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, "汎環境性の遺伝子");
        addChemical(MGEChemicals.HARDNESS_GENE, "硬性の遺伝子");
        addChemical(MGEChemicals.HEARING_GENE, "聴覚の遺伝子");
        addChemical(MGEChemicals.HOT_RESISTANCE_GENE, "高温耐性の遺伝子");
        addChemical(MGEChemicals.INTELLIGENCE_GENE, "知能の遺伝子");
        addChemical(MGEChemicals.JUMPING_GENE, "跳躍の遺伝子");
        addChemical(MGEChemicals.MILK_PRODUCTION_GENE, "乳生産の遺伝子");
        addChemical(MGEChemicals.MULTIPLICATION_GENE, "増殖の遺伝子");
        addChemical(MGEChemicals.NIGHT_VISION_GENE, "暗視の遺伝子");
        addChemical(MGEChemicals.OVIPAROUS_GENE, "卵生の遺伝子");
        addChemical(MGEChemicals.SMELL_GENE, "嗅覚の遺伝子");
        addChemical(MGEChemicals.SOFT_BODY_GENE, "軟体の遺伝子");
        addChemical(MGEChemicals.SPATIAL_AWARENESS_GENE, "空間認識の遺伝子");
        addChemical(MGEChemicals.SPEED_GENE, "俊敏性の遺伝子");
        addChemical(MGEChemicals.TRANSPORTATION_GENE, "運搬の遺伝子");
        addChemical(MGEChemicals.THE_END_GENE, "果ての遺伝子");
        addChemical(MGEChemicals.UNDEAD_GENE, "アンデッドの遺伝子");
        addChemical(MGEChemicals.UNDERWATER_ADAPTATION_GENE, "水中適応の遺伝子");
        addChemical(MGEChemicals.USING_EFFECT_GENE, "エフェクト利用の遺伝子");
        addChemical(MGEChemicals.WITHER_GENE, "衰弱の遺伝子");
    }
}
