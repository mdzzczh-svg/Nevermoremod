package nevermore.relics;

import basemod.abstracts.CustomRelic;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.localization.RelicStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import nevermore.helpers.ModHelper;
import nevermore.powers.SoulPower;

public class Necromastery extends CustomRelic {
    public static final String ID = ModHelper.makePath("Necromastery");
    private static final RelicStrings RELIC_STRINGS = CardCrawlGame.languagePack.getRelicStrings(ID);
    private static final String NAME = RELIC_STRINGS.NAME;
    private static final RelicTier RARITY = RelicTier.STARTER;
    private static final LandingSound SOUND = LandingSound.MAGICAL;
    private static final String IMG = "images/relics/Necromastery.png";
    private static final String OUTLINE = "images/relics/outline/Necromastery_outline.png";

    public Necromastery() {
        super(ID, ImageMaster.loadImage(IMG), ImageMaster.loadImage(OUTLINE), RARITY, SOUND);
    }

    // 更新描述，显示保存的灵魂数值
    public String getUpdatedDescription() {
        if (AbstractDungeon.player != null) {
            return this.DESCRIPTIONS[0] + this.counter + this.DESCRIPTIONS[1];  // 显示保存的灵魂数值
        }
        return this.DESCRIPTIONS[0] + this.DESCRIPTIONS[1];
    }

    // 初始化描述
    private String setDescription() {
        return this.DESCRIPTIONS[0] + this.DESCRIPTIONS[1];
    }

    // 战斗开始时应用灵魂力量


    // 更新描述，不需要参数
    public void updateDescription() {
        this.description = setDescription();
        this.tips.clear();
        this.tips.add(new PowerTip(this.name, this.description));
        initializeTips();
    }

    // 当怪物死亡时应用灵魂力量
    public void onMonsterDeath(AbstractMonster m) {
        if (m.currentHealth == 0 && !AbstractDungeon.getMonsters().areMonstersBasicallyDead()) {
            flash();
            addToBot(new RelicAboveCreatureAction(m, this));
            addToBot(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player, new SoulPower(AbstractDungeon.player, 1), 1));
        }
    }

    // 战斗胜利时保存灵魂数值并更新计数器
    public void onVictory() {
        this.counter = AbstractDungeon.player.getPower(SoulPower.POWER_ID).amount;

    }

    // 战斗开始时应用灵魂数量
    public void atBattleStart() {
        flash();
        // 使用保存的灵魂数值来应用灵魂力量
        int savedSoulAmount = this.counter;
        // 在战斗开始时将保存的灵魂数量作为初始灵魂数值应用
        addToTop(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player, new SoulPower(AbstractDungeon.player, savedSoulAmount), savedSoulAmount));
        addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, this));
    }

    public AbstractRelic makeCopy() {
        return new Necromastery();
    }
}
