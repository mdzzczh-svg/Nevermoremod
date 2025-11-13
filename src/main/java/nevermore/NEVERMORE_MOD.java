package nevermore;

import basemod.AutoAdd;
import basemod.BaseMod;
import basemod.abstracts.CustomRelic;
import basemod.interfaces.EditCardsSubscriber;
import basemod.interfaces.EditCharactersSubscriber;
import basemod.interfaces.EditRelicsSubscriber;
import basemod.interfaces.EditStringsSubscriber;
import com.badlogic.gdx.graphics.Color;
import com.evacipated.cardcrawl.modthespire.lib.SpireInitializer;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.localization.CharacterStrings;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.localization.RelicStrings;
import com.megacrit.cardcrawl.unlock.UnlockTracker;
import nevermore.characters.SF;
import static nevermore.characters.SF.PlayerLibraryEnum.SF_COLOR;
/**
 * ✅ 使用 PostUpdate 钩子检测怪物死亡（延迟检测版）
 */
@SpireInitializer
public class NEVERMORE_MOD implements
        EditCardsSubscriber,
        EditRelicsSubscriber,
        EditStringsSubscriber,
        EditCharactersSubscriber {

    private static final String MY_CHARACTER_BUTTON = "images/char/Character_Button.png";
    private static final String MY_CHARACTER_PORTRAIT = "images/char/Character_Portrait.png";
    private static final String BG_ATTACK_512 = "images/512/bg_attack_nevermore.png";
    private static final String BG_POWER_512 = "images/512/bg_power_nevermore.png";
    private static final String BG_SKILL_512 = "images/512/bg_skill_nevermore.png";
    private static final String small_orb = "images/char/small_orb_nevermore.png";
    private static final String BG_ATTACK_1024 = "images/1024/bg_attack_nevermore.png";
    private static final String BG_POWER_1024 = "images/1024/bg_power_nevermore.png";
    private static final String BG_SKILL_1024 = "images/1024/bg_skill_nevermore.png";
    private static final String big_orb = "images/char/cost_orb_nevermore.png";
    private static final String energy_orb = "images/char/cost_orb_nevermore.png";

    public static final Color MY_COLOR = new Color(79f / 255f, 185f / 255f, 9f / 255f, 1f);


    public NEVERMORE_MOD() {
        BaseMod.subscribe(this);
        BaseMod.addColor(SF.PlayerColorEnum.SF_COLOR, MY_COLOR, MY_COLOR, MY_COLOR,
                MY_COLOR, MY_COLOR, MY_COLOR, MY_COLOR,
                BG_ATTACK_512, BG_SKILL_512, BG_POWER_512,
                energy_orb,
                BG_ATTACK_1024, BG_SKILL_1024, BG_POWER_1024,
                big_orb, small_orb
        );
    }

    public static void initialize() {
        new NEVERMORE_MOD();
    }

    @Override
    public void receiveEditCards() {

        new AutoAdd("nevermore")
                .packageFilter("nevermore.cards")
                .setDefaultSeen(true)
                .cards();
    }

    @Override
    public void receiveEditRelics() {
        new AutoAdd("nevermore")
                .packageFilter("nevermore.relics")
                .any(CustomRelic.class, (info, relic) -> {
                    BaseMod.addRelicToCustomPool(relic, SF.PlayerColorEnum.SF_COLOR);
                    if (info.seen) UnlockTracker.markRelicAsSeen(relic.relicId);
                });
    }


    @Override
    public void receiveEditStrings() {
        BaseMod.loadCustomStringsFile(CardStrings.class, "localization/ZHS/cards.json");
        BaseMod.loadCustomStringsFile(CharacterStrings.class, "localization/ZHS/characters.json");
        BaseMod.loadCustomStringsFile(PowerStrings.class, "localization/ZHS/powers.json");
        BaseMod.loadCustomStringsFile(RelicStrings.class, "localization/ZHS/relics.json");
    }

    @Override
    public void receiveEditCharacters() {
        BaseMod.addCharacter(new SF(CardCrawlGame.playerName),
                MY_CHARACTER_BUTTON,
                MY_CHARACTER_PORTRAIT,
                SF.MyPlayerClassEnum.SF_CHARACTER);
    }
}

    // ============================ 核心逻辑 ============================



