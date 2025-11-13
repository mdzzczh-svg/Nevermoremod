package nevermore.systems;

import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import nevermore.powers.SoulPower;
import nevermore.relics.Necromastery;
/**
 * ✅ 灵魂系统 - 管理玩家的灵魂获取、消耗和存储
 */
public class SoulSystem {

    private static final int SOUL_NORMAL = 1;
    private static final int SOUL_ELITE = 3;
    private static final int SOUL_BOSS = 5;

    private static final int MIN_SOUL = 0;
    private static final int MAX_SOUL = 60;

    /**
     * ✅ 根据怪物类型获取灵魂数
     * @param monster 怪物对象
     * @return 应该获得的灵魂数量
     */
    public static int getSoulGainFromMonster(AbstractMonster monster) {
        if (monster == null) return 0;
        if (monster.halfDead) return 0;
        if (monster.hasPower("Minion")) return 0;

        switch (monster.type) {
            case BOSS:
                return SOUL_BOSS;
            case ELITE:
                return SOUL_ELITE;
            default:
                return SOUL_NORMAL;
        }
    }

    /**
     * ✅ 增加玩家灵魂
     * 由 PostUpdate Hook 调用
     * @param amount 要增加的灵魂数量
     */
    public static void addSoulToPlayer(int amount) {
        if (amount <= 0) return;
        if (!isInValidCombat()) return;
        if (AbstractDungeon.player == null) return;

        AbstractPower soulPower = AbstractDungeon.player.getPower(SoulPower.POWER_ID);
        if (soulPower != null) {
            int oldAmount = soulPower.amount;
            soulPower.stackPower(amount);
            soulPower.flash();

            System.out.println("[SoulSystem] Added " + amount + " souls ("
                    + oldAmount + " -> " + soulPower.amount + ")");
        } else {
            System.err.println("[SoulSystem] Warning: SoulPower not found on player!");
        }
    }

    /**
     * ✅ 消耗玩家灵魂
     * @param amount 要消耗的灵魂数量
     * @return 是否成功消耗
     */
    public static boolean consumeSoul(int amount) {
        if (amount <= 0) return false;
        if (AbstractDungeon.player == null) return false;

        AbstractPower soulPower = AbstractDungeon.player.getPower(SoulPower.POWER_ID);
        if (soulPower != null && soulPower.amount >= amount) {
            soulPower.reducePower(amount);
            soulPower.flash();
            System.out.println("[SoulSystem] Consumed " + amount + " souls");
            return true;
        }
        return false;
    }

    /**
     * ✅ 检查是否有足够的灵魂
     * @param amount 需要检查的灵魂数量
     * @return 是否有足够的灵魂
     */
    public static boolean hasSoul(int amount) {
        return getCurrentSoul() >= amount;
    }

    /**
     * ✅ 获取当前灵魂数
     * @return 当前灵魂数量
     */
    public static int getCurrentSoul() {
        if (AbstractDungeon.player == null) return 0;
        AbstractPower soulPower = AbstractDungeon.player.getPower(SoulPower.POWER_ID);
        return (soulPower != null) ? soulPower.amount : 0;
    }

    /**
     * ✅ 保存灵魂到遗物
     * 在战斗结束时调用
     */
    public static void saveSoulToRelic() {
        if (AbstractDungeon.player == null) return;

        AbstractRelic relic = AbstractDungeon.player.getRelic(Necromastery.ID);
        if (relic != null) {
            int currentSoul = getCurrentSoul();
            relic.counter = Math.max(MIN_SOUL, Math.min(currentSoul, MAX_SOUL));
            System.out.println("[SoulSystem] Saved " + relic.counter + " souls to relic");
        }
    }

    /**
     * ✅ 从遗物恢复灵魂
     * 在战斗开始时调用
     */
    public static void restoreSoulFromRelic() {
        if (AbstractDungeon.player == null) return;

        AbstractRelic relic = AbstractDungeon.player.getRelic(Necromastery.ID);
        if (relic != null && relic.counter > 0) {
            AbstractPower soulPower = AbstractDungeon.player.getPower(SoulPower.POWER_ID);
            if (soulPower != null) {
                soulPower.amount = Math.max(MIN_SOUL, Math.min(relic.counter, MAX_SOUL));
                System.out.println("[SoulSystem] Restored " + soulPower.amount + " souls from relic");
            }
        }
    }

    /**
     * ✅ 设置灵魂数量（用于测试或特殊情况）
     * @param amount 要设置的灵魂数量
     */
    public static void setSoul(int amount) {
        if (AbstractDungeon.player == null) return;

        AbstractPower soulPower = AbstractDungeon.player.getPower(SoulPower.POWER_ID);
        if (soulPower != null) {
            soulPower.amount = Math.max(MIN_SOUL, Math.min(amount, MAX_SOUL));
            soulPower.updateDescription();
        }
    }

    /**
     * ✅ 战斗状态验证
     * @return 是否在有效的战斗中
     */
    public static boolean isInValidCombat() {
        try {
            return AbstractDungeon.player != null
                    && AbstractDungeon.getCurrRoom() != null
                    && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT
                    && !AbstractDungeon.getCurrRoom().isBattleOver
                    && AbstractDungeon.getMonsters() != null
                    && !AbstractDungeon.getMonsters().areMonstersBasicallyDead();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * ✅ 获取最大灵魂数
     */
    public static int getMaxSoul() {
        return MAX_SOUL;
    }

    /**
     * ✅ 获取最小灵魂数
     */
    public static int getMinSoul() {
        return MIN_SOUL;
    }
}