package com.linkmon.helpers;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.view.ViewEvent;
import com.linkmon.eventmanager.view.ViewListener;

/* JADX INFO: loaded from: classes.dex */
public class HelpMessages implements ViewListener {
    private EventManager eManager;
    private boolean introMessage = false;
    private boolean sleepyMessage = false;
    private boolean poopMessage = false;
    private boolean evolveMessage = false;
    private boolean trainMessage = false;
    private boolean mistakeMessage = false;
    private boolean deathMessage = false;
    private boolean onlineMessage = false;
    private boolean buyMessage = false;
    private boolean feedMessage = false;
    private boolean hungryMessage = false;
    private boolean statsMessage = false;

    public HelpMessages(EventManager eManager) {
        this.eManager = eManager;
        this.eManager.addViewListener(this);
    }

    public void showIntroMessage() {
        if (!this.introMessage) {
            String[] strings = {"Welcome stranger! I'm Tinmon. I'll be here to help you out along the way. I'll try not to be too annoying, I promise. All of my help can be viewed again using the help button found in the top-right corner of your screen.", "For now, I'll explain the basics. You've been given an egg. It has hatched, and you are now looking after that little guy for me.", "I want you to make sure it is feed, its poops are cleaned, put to bed, and that you also train it.", "As you train, your Linkmon will evolve. You should aim to train if you want to compete online. The rewards are worth it!", "Good luck, and have fun!"};
        }
        this.introMessage = true;
    }

    private void showPoopMessage() {
        if (!this.poopMessage) {
            String[] messages = {"Hey!\nYour Linkmon has pooped. To clean the poop you have to tap on it. If you leave it too long, you will receive a care mistake. So get to it!"};
        }
        this.poopMessage = true;
    }

    private void showEvolveMessage() {
        if (!this.evolveMessage) {
            String[] messages = {"Your Linkmon has evolved! Congratulations!", "Since you Linkmon has evolved, it's stats have increased, it will take longer to get hungry, and it will poop less often."};
        }
        this.evolveMessage = true;
    }

    private void showHungryMessage() {
        if (!this.hungryMessage) {
            String[] messages = {"Your Linkmon is hungry. You will need to open the \"Feed\" menu and choose something to feed them."};
        }
        this.hungryMessage = true;
    }

    private void showSleepyMessage() {
        if (!this.sleepyMessage) {
            String[] messages = {"Your Linkmon is sleepy. If you don't put it to bed quick enough, or if you turn the light back on after putting it to bed, you will recieve a care mistake. The light switch is in the top left corner of your screen."};
        }
        this.sleepyMessage = true;
    }

    @Override // com.linkmon.eventmanager.view.ViewListener
    public void onNotify(ViewEvent event) {
        switch (event.eventId) {
            case 5:
                showSleepyMessage();
                break;
            case 8:
                showHungryMessage();
                break;
            case 9:
                showPoopMessage();
                break;
            case 15:
                showEvolveMessage();
                break;
        }
    }
}
