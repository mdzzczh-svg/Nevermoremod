package nevermore.powers;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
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
public class SoulHungerPower extends AbstractPower {
    // 定义Power的ID和名称
    public static final String POWER_ID = ModHelper.makePath("SoulHungerPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID); // 从游戏系统读取本地化资源
    private static final String NAME = powerStrings.NAME; // 读取本地化的名字
    private static final String[] DESCRIPTION = powerStrings.DESCRIPTIONS; // 读取本地化的描述

    public SoulHungerPower(AbstractCreature owner, int amt) {
        this.name = NAME;  // 设置Power名称
        this.ID = POWER_ID;  // 设置Power ID
        this.owner = owner;  // 设置Power的拥有者
        this.type = PowerType.BUFF;

        this.amount = 2;
        String path128 = "images/powers/soul_hunger_32.png";
        String path48 = "images/powers/soul_hunger_84.png";
        this.region128 = new TextureAtlas.AtlasRegion(ImageMaster.loadImage(path128), 0, 0, 84, 84);
        this.region48 = new TextureAtlas.AtlasRegion(ImageMaster.loadImage(path48), 0, 0, 32, 32);
        updateDescription();


    }
    public void onGainPowerAction(){}


    @Override
    public void updateDescription() {
        SoulPower soulPower = (SoulPower) AbstractDungeon.player.getPower(SoulPower.POWER_ID);
        this.description = DESCRIPTION[0];
    }

    public void stackPower(int stackAmount) {
        this.fontScale = 8.0F;
        this.amount += stackAmount;

    }
    public void onGainSoul(int amountGained) {
        // 每获得一次灵魂，就抽牌
        flash();
        addToBot(new DrawCardAction(this.owner, 1));
    }




}

