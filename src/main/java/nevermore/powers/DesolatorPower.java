package nevermore.powers;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import nevermore.helpers.ModHelper;

import static nevermore.characters.SF.PlayerColorEnum.SF_COLOR;

/**
 * AccuracyPower类：增强所有Shiv卡牌的伤害
 *
 * 该能力会增加所有Shiv卡牌的基础伤害，并且随着层数的增加，Shiv卡牌的伤害也会相应增加。
 */
public class DesolatorPower extends AbstractPower {
    // 定义Power的ID和名称
    public static final String POWER_ID = ModHelper.makePath("DesolatorPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID); // 从游戏系统读取本地化资源
    private static final String NAME = powerStrings.NAME; // 读取本地化的名字
    private static final String[] DESCRIPTION = powerStrings.DESCRIPTIONS; // 读取本地化的描述

    public DesolatorPower(AbstractCreature owner, int amt) {
        this.name = NAME;  // 设置Power名称
        this.ID = POWER_ID;  // 设置Power ID
        this.owner = owner;  // 设置Power的拥有者
        this.type = PowerType.BUFF;

        this.amount = 2;
        String path128 = "images/powers/desolator_32.png";
        String path48 = "images/powers/desolator_84.png";
        this.region128 = new TextureAtlas.AtlasRegion(ImageMaster.loadImage(path128), 0, 0, 84, 84);
        this.region48 = new TextureAtlas.AtlasRegion(ImageMaster.loadImage(path48), 0, 0, 32, 32);

        updateDescription();  // 更新Power描述
          // 加载图标
        updateExistingStrikes();  // 更新现有Shiv卡牌的伤害
    }
    private int calculateResonanceBonus() {
        SoulPower soulPower = (SoulPower) AbstractDungeon.player.getPower(SoulPower.POWER_ID);
        if (soulPower != null) {
            return soulPower.getSoulBonus();  // 获取灵魂共鸣加成
        }
        return 0;  // 如果没有SoulPower，返回0
    }
    /**
     * 更新Power的描述
     * 显示当前灵魂数值的描述
     */

    @Override
    public void updateDescription() {
        // 获取玩家的 SoulPower
        SoulPower soulPower = (SoulPower) AbstractDungeon.player.getPower(SoulPower.POWER_ID);

        // 获取灵魂共鸣加成
        int resonanceBonus = soulPower != null ? soulPower.getSoulBonus() : 0;

        // 更新描述
        this.description = DESCRIPTION[0] + this.amount + DESCRIPTION[1] + " 灵魂共鸣：" + resonanceBonus + "。";
    }


    /**
     * 叠加Power的层数
     *
     * @param stackAmount 增加的层数
     */
    public void stackPower(int stackAmount) {
        this.fontScale = 8.0F;  // 设置字体大小
        this.amount += stackAmount;  // 增加Power层数
        updateExistingStrikes();  // 更新现有Shiv卡牌的伤害
    }

    /**
     * 更新现有Shiv卡牌的伤害
     * 遍历玩家手牌、抽牌堆、弃牌堆和消耗堆，更新Shiv卡牌的伤害
     */

    private void updateExistingStrikes() {
        int resonanceBonus = calculateResonanceBonus();
        for (AbstractCard c : AbstractDungeon.player.hand.group) {
            if (c.hasTag(AbstractCard.CardTags.STRIKE)) {
                c.baseDamage = 6 + this.amount + resonanceBonus;  // 未升级的Shiv卡牌，基础伤害为4 + 当前层数
            } else {
                c.baseDamage = 9 + this.amount + resonanceBonus;// 升级后的Shiv卡牌，基础伤害为6 + 当前层数
            }

        }


        for (AbstractCard c : AbstractDungeon.player.drawPile.group) {
            if (c.hasTag(AbstractCard.CardTags.STRIKE)) {
                if (!c.upgraded) {
                    c.baseDamage = 6 + this.amount + resonanceBonus;  // 未升级的Shiv卡牌，基础伤害为4 + 当前层数
                } else {
                    c.baseDamage = 9 + this.amount + resonanceBonus;// 升级后的Shiv卡牌，基础伤害为6 + 当前层数
                }
            }
        }

        // 更新弃牌堆中的Shiv卡牌
        for (AbstractCard c : AbstractDungeon.player.discardPile.group) {
            if (c.hasTag(AbstractCard.CardTags.STRIKE)) {
                if (!c.upgraded) {
                    c.baseDamage = 6 + this.amount + resonanceBonus;  // 未升级的Shiv卡牌，基础伤害为4 + 当前层数
                } else {
                    c.baseDamage = 9 + this.amount + resonanceBonus;// 升级后的Shiv卡牌，基础伤害为6 + 当前层数
                }
            }
        }

        // 更新消耗堆中的Shiv卡牌
        for (AbstractCard c : AbstractDungeon.player.exhaustPile.group) {
            if (c.hasTag(AbstractCard.CardTags.STRIKE)) {
                if (!c.upgraded) {
                    c.baseDamage = 6 + this.amount + resonanceBonus;  // 未升级的Shiv卡牌，基础伤害为4 + 当前层数
                } else {
                    c.baseDamage = 9 + this.amount + resonanceBonus;// 升级后的Shiv卡牌，基础伤害为6 + 当前层数
                }
            }
        }
    }

    public void onDrawOrDiscard() {
        int resonanceBonus = calculateResonanceBonus();
        for (AbstractCard c : AbstractDungeon.player.hand.group) {
            if (c.hasTag(AbstractCard.CardTags.STRIKE)) {
                if (!c.upgraded) {
                    c.baseDamage = 6 + this.amount + resonanceBonus;  // 未升级的Shiv卡牌，基础伤害为4 + 当前层数
                } else {
                    c.baseDamage = 9 + this.amount + resonanceBonus;// 升级后的Shiv卡牌，基础伤害为6 + 当前层数
                }
            }
        }
    }
}
