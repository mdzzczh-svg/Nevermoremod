package nevermore.cards;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import nevermore.NEVERMORE_MOD;
import nevermore.helpers.ModHelper;

import basemod.abstracts.CustomCard;
import nevermore.powers.SoulPower;

import static nevermore.characters.SF.PlayerColorEnum.SF_COLOR;


public class SoulStrike extends CustomCard {
    public static final String ID = ModHelper.makePath("SoulStrike");
    private static final CardStrings CARD_STRINGS = CardCrawlGame.languagePack.getCardStrings(ID);

    private static final String NAME = CARD_STRINGS.NAME;
    private static final String IMG_PATH = "images/cards/SoulStrike.png";
    private static final int COST = 1;

    private static final String DESCRIPTION = CARD_STRINGS.DESCRIPTION;
    private static final CardType TYPE = CardType.ATTACK;
    private static final CardColor COLOR = SF_COLOR;
    private static final CardRarity RARITY = CardRarity.COMMON;
    private static final CardTarget TARGET = CardTarget.ENEMY;

    public SoulStrike() {
        super(ID, NAME, IMG_PATH, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.damage = this.baseDamage = 8 ;
        this.tags.add(CardTags.STRIKE);
    }
    private int calculateResonanceBonus() {
        SoulPower soulPower = (SoulPower) AbstractDungeon.player.getPower(SoulPower.POWER_ID);
        if (soulPower != null) {
            return soulPower.getSoulBonus();  // 获取灵魂共鸣加成
        }
        return 0;  // 如果没有SoulPower，返回0
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int resonanceBonus = calculateResonanceBonus();
        baseDamage = this.damage + resonanceBonus * 3;
        CardCrawlGame.sound.play("ATTACK_FAST");
        this.addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL)));
    }

    @Override
    public void upgrade() {
        if (!this.upgraded) {
            int resonanceBonus = calculateResonanceBonus();
            baseDamage = this.damage + 3 + resonanceBonus * 5;
        }
    }
    public CustomCard makeCopy() {
        return new SoulStrike();
    }
}
