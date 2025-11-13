package nevermore.cards;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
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


public class PowerOfDagon extends CustomCard {
    public static final String ID = ModHelper.makePath("PowerOfDagon");
    private static final CardStrings CARD_STRINGS = CardCrawlGame.languagePack.getCardStrings(ID);

    private static final String NAME = CARD_STRINGS.NAME;
    private static final String IMG_PATH = "images/cards/PowerOfDagon.png";
    private static final int COST = 2;

    private static final String DESCRIPTION = CARD_STRINGS.DESCRIPTION;
    private static final CardType TYPE = CardType.ATTACK;
    private static final CardColor COLOR = SF_COLOR;
    private static final CardRarity RARITY = CardRarity.COMMON;
    private static final CardTarget TARGET = CardTarget.ENEMY;

    public PowerOfDagon() {
        this(0);
    }

    public PowerOfDagon(int upgrades) {
        super(ID, NAME, IMG_PATH, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.damage = this.baseDamage = 15 ;
        this.magicNumber = this.baseMagicNumber =  2;

        this.timesUpgraded = upgrades;
        if (upgrades > 0) {
            this.name = NAME + "+" + upgrades;
            initializeTitle();
        }
    }
    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {

        addToBot(new DamageAction(
                m,
                new DamageInfo(p, this.damage, DamageInfo.DamageType.NORMAL),
                AbstractGameAction.AttackEffect.LIGHTNING
        ));
        addToBot(new HealAction(p, p, this.magicNumber));
    }
    public void upgrade() {

        upgradeDamage(5);
        upgradeDamage(5 + this.timesUpgraded);  // ★ 累计升级次数
        upgradeMagicNumber(1);

        this.timesUpgraded++;
        this.upgraded = true;

        this.name = NAME + "+" + this.timesUpgraded;
        initializeTitle();
    }


    public CustomCard makeCopy() {

        return new PowerOfDagon(this.timesUpgraded);
    }
}
