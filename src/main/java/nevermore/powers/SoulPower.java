package nevermore.powers;

import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import nevermore.helpers.ModHelper;

/**
 * ✅ SoulPower - 显示和管理灵魂层数
 * 不处理死亡检测逻辑（由NEVERMORE_MOD的PostUpdate处理）
 */
public class SoulPower extends AbstractPower {

    public static final String POWER_ID = ModHelper.makePath("SoulPower");
    private static final PowerStrings STRINGS = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);

    private static final int MAX_SOUL = 60;
    private static final int MIN_SOUL = 0;
    public static final int RESONANCE_THRESHOLD = 20;


    public SoulPower(AbstractCreature owner, int amount) {
        this.name = STRINGS.NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = Math.max(MIN_SOUL, Math.min(amount, MAX_SOUL));
        this.type = PowerType.BUFF;
        this.isTurnBased = false;  // 不会在回合结束时消失

        // 加载图标
        loadPowerImage();
        updateDescription();
    }


    private void loadPowerImage() {
        try {
            this.img = new Texture("images/powers/soul_32.png");
        } catch (Exception e) {
            System.err.println("[SoulPower] Failed to load power icon: " + e.getMessage());
            // 使用默认图标（如果加载失败）
        }
    }

    @Override
    public void stackPower(int stackAmount) {
        this.fontScale = 8.0F;
        this.amount += stackAmount;

        // 限制范围
        if (this.amount > MAX_SOUL) {
            this.amount = MAX_SOUL;
            System.out.println("[SoulPower] Reached maximum soul capacity: " + MAX_SOUL);
        }
        if (this.amount < MIN_SOUL) {
            this.amount = MIN_SOUL;
        }

        // ★★★★★ 关键新增：触发“获得灵魂事件” ★★★★★
        AbstractPower p = this.owner.getPower(SoulHungerPower.POWER_ID);
        if (p instanceof SoulHungerPower) {
            ((SoulHungerPower)p).onGainSoul(stackAmount);
        }

        updateDescription();
    }
    /**
     * ✅ 减少层数
     */
    @Override
    public void reducePower(int reduceAmount) {
        this.fontScale = 8.0F;
        this.amount -= reduceAmount;

        if (this.amount < MIN_SOUL) {
            this.amount = MIN_SOUL;
        }

        updateDescription();
    }

    /**
     * ✅ 更新描述
     */
    @Override
    public void updateDescription() {
        try {
            this.description = STRINGS.DESCRIPTIONS[0] + this.amount + STRINGS.DESCRIPTIONS[1];
        } catch (Exception e) {
            // 如果本地化字符串未正确加载，使用默认描述
            this.description = "当前拥有 " + this.amount + " 点灵魂。";
        }
    }
    public int getSoulBonus() {
        return this.amount / RESONANCE_THRESHOLD;  // 每20点灵魂增加1点加成
    }

    /**
     * ✅ 在回合开始时调用（可用于特殊效果）
     */
    @Override
    public void atStartOfTurn() {
        // 可以在这里添加每回合开始时的特殊效果
        // 例如：根据灵魂数量提供增益等
    }

    /**
     * ✅ 在回合结束时调用（可用于特殊效果）
     */
    @Override
    public void atEndOfTurn(boolean isPlayer) {
        // 可以在这里添加每回合结束时的特殊效果
    }


}