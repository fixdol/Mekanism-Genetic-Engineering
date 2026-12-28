# 26.4.1 / Mekanism 10.8 への移植メモ

## 動作環境
- Minecraft / NeoForge 26.4.1（26.4.1.7-beta 以上）
- Mekanism 26.4.1-10.8.0.89 以上（必須）
- JEI 32.5.0.18（任意）
- Java 25

## 大きく変わったところ
- **ケミカル**: 10.8 からデータパックの登録になった。Java には名前（ResourceKey）だけを置き、中身は
  `data/mekanismgeneticengineering/mekanism/chemical/*.json` にある。
- **レシピ**: 4つのレシピを「抽象クラス + Basic〜」の2段構えから1クラスずつにまとめた。
  レシピ本（機械 GUI の左側）用のカテゴリ・表示・`META-INF/enumextensions.json` を追加した。
- **機械**: 1.21.1 版で Mekanism からコピーしていた土台クラス（MGETileEntityProgressMachine、MGEInputRecipeCache、
  MGEChemicalTanksBuilder など）は、10.8 の Mekanism 版がそのまま使えるので削除した。
- **電力**: 10.8 でエネルギーの数値が 1/25 になった（200 → 8）。容量の設定は無くなり、自動で決まる。
  設定ファイルは `mge-machine-usage` だけ。
- **レシピの同期**: 10.8 からレシピは必要なものだけクライアントに送られるので、このmodのレシピを送る処理を追加した。
- **アセット**: 26.x の形に合わせた（`items/*.json` を追加、`neoforge_data` → `light_emission`、`render_type` を削除）。

## データ（src/generated/resources）
1.21.1 版の datagen の中身から作った JSON を最初から入れてある。
26.x では datagen の仕組みが大きく変わったので、今回はケミカルの datagen（`MGEChemicals.bootstrap`）だけ移植した。
レシピ・言語・ルートテーブルの datagen は、ビルドが通ってから移植する予定。

## 変えていない（はず）のもの
- レシピの中身、機械の GUI の配置、面の初期設定、モブ → DNA の対応、mob_dna の JSON の書き方
