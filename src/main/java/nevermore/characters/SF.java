package nevermore.characters;

import basemod.abstracts.CustomPlayer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.evacipated.cardcrawl.modthespire.lib.SpireEnum;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.EnergyManager;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.cutscenes.CutscenePanel;
import com.megacrit.cardcrawl.events.city.Vampires;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.ScreenShake;
import com.megacrit.cardcrawl.localization.CharacterStrings;
import com.megacrit.cardcrawl.relics.Vajra;
import com.megacrit.cardcrawl.screens.CharSelectInfo;
import nevermore.cards.Defend;
import nevermore.cards.ShadowRuin;
import nevermore.cards.Strike;
import nevermore.relics.Necromastery;


import java.util.ArrayList;


import static nevermore.NEVERMORE_MOD.MY_COLOR;
import static nevermore.characters.SF.MyPlayerClassEnum.SF_CHARACTER;


public class SF extends CustomPlayer {
    private static final String MY_CHARACTER_SHOULDER_1 = "images/char/shoulder1.png";
    private static final String MY_CHARACTER_SHOULDER_2 = "images/char/shoulder2.png";
    private static final String CORPSE_IMAGE = "images/char/corpse.png";
    private static final String[] ORB_TEXTURES = new String[]{
            "images/UI/orb/layer5.png",
            "images/UI/orb/layer4.png",
            "images/UI/orb/layer3.png",
            "images/UI/orb/layer2.png",
            "images/UI/orb/layer1.png",
            "images/UI/orb/layer6.png",
            "images/UI/orb/layer5d.png",
            "images/UI/orb/layer4d.png",
            "images/UI/orb/layer3d.png",
            "images/UI/orb/layer2d.png",
            "images/UI/orb/layer1d.png"
    };

    private static final float[] LAYER_SPEED = new float[]{-40.0F, -32.0F, 20.0F, -20.0F, 0.0F, -10.0F, -8.0F, 5.0F, -5.0F, 0.0F};

    private static final CharacterStrings characterStrings = CardCrawlGame.languagePack.getCharacterString("nevermore:SF");

    public SF(String name) {
        super(name,SF_CHARACTER,ORB_TEXTURES,"images/UI/orb/vfx.png", LAYER_SPEED, null, null);


        this.dialogX = (this.drawX + 0.0F * Settings.scale);
        this.dialogY = (this.drawY + 150.0F * Settings.scale);



        this.initializeClass(
                "images/char/character.png",
                MY_CHARACTER_SHOULDER_2, MY_CHARACTER_SHOULDER_1,
                CORPSE_IMAGE,
                this.getLoadout(),
                0.0F, 0.0F,
                200.0F, 220.0F,
                new EnergyManager(3)
        );

    }


    public ArrayList<String> getStartingDeck() {
        ArrayList<String> retVal = new ArrayList<>();
        for(int x = 0; x<5; x++) {
            retVal.add(Strike.ID);
        }
        for(int x = 0; x<5; x++) {
            retVal.add(Defend.ID);
        }
        retVal.add(ShadowRuin.ID);
        return retVal;
    }


    public ArrayList<String> getStartingRelics() {
        ArrayList<String> retVal = new ArrayList<>();
        retVal.add(Necromastery.ID);
        return retVal;
    }

    public CharSelectInfo getLoadout() {
        return new CharSelectInfo(
                characterStrings.NAMES[0],
                characterStrings.TEXT[0],
                75,
                75,
                0,
                99,
                5,
                this,
                this.getStartingRelics(),
                this.getStartingDeck(),
                false
        );
    }


    @Override
    public String getTitle(PlayerClass playerClass) {
        return characterStrings.NAMES[0];
    }




    @Override
    public AbstractCard getStartCardForEvent() {
        return new Strike();
    }


    @Override
    public Color getCardTrailColor() {
        return MY_COLOR;
    }
    @Override
    public AbstractCard.CardColor getCardColor() {
        return PlayerColorEnum.SF_COLOR;
    }


    @Override
    public int getAscensionMaxHPLoss() {
        return 5;
    }


    @Override
    public BitmapFont getEnergyNumFont() {
        return FontHelper.energyNumFontBlue;
    }


    @Override
    public void doCharSelectScreenSelectEffect() {
        CardCrawlGame.screenShake.shake(ScreenShake.ShakeIntensity.MED, ScreenShake.ShakeDur.SHORT, false);
    }


    @Override
    public ArrayList<CutscenePanel> getCutscenePanels() {
        ArrayList<CutscenePanel> panels = new ArrayList<>();

        panels.add(new CutscenePanel("images/char/Victory1.png", "ATTACK_MAGIC_FAST_1"));
        panels.add(new CutscenePanel("images/char/Victory2.png"));
        panels.add(new CutscenePanel("images/char/Victory3.png"));
        return panels;
    }


    @Override
    public String getCustomModeCharacterButtonSoundKey() {
        return "ATTACK_HEAVY";
    }


    @Override
    public String getLocalizedCharacterName() {
        return characterStrings.NAMES[0];
    }


    @Override
    public AbstractPlayer newInstance() {
        return new SF(this.name);
    }


    @Override
    public String getSpireHeartText() {
        return characterStrings.TEXT[1];
    }


    @Override
    public Color getSlashAttackColor() {
        return MY_COLOR;
    }


    @Override
    public String getVampireText() {
        return Vampires.DESCRIPTIONS[0];
    }


    @Override
    public Color getCardRenderColor() {
        return MY_COLOR;
    }


    @Override
    public AbstractGameAction.AttackEffect[] getSpireHeartSlashEffect() {
        return new AbstractGameAction.AttackEffect[]{AbstractGameAction.AttackEffect.SLASH_HEAVY, AbstractGameAction.AttackEffect.FIRE, AbstractGameAction.AttackEffect.SLASH_DIAGONAL, AbstractGameAction.AttackEffect.SLASH_HEAVY, AbstractGameAction.AttackEffect.FIRE, AbstractGameAction.AttackEffect.SLASH_DIAGONAL};
    }

    public static class MyPlayerClassEnum {

        @SpireEnum
        public static AbstractPlayer.PlayerClass SF_CHARACTER;


    }
    public static class PlayerColorEnum {


        @SpireEnum
        public static AbstractCard.CardColor SF_COLOR;
    }


    public static class PlayerLibraryEnum {

        @SpireEnum
        public static CardLibrary.LibraryType SF_COLOR;

    }

}