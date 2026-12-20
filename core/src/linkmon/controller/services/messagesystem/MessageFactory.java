package com.linkmon.controller.services.messagesystem;

import com.linkmon.controller.PlayerController;

/* JADX INFO: loaded from: classes.dex */
public class MessageFactory {
    public static ChatMessage getChatMessage(int chatId) {
        switch (chatId) {
            case -1:
                String[] strings = {"You really shouldn't tamper with the date and time.", "No rewards for 24 hours. Sorry."};
                ChatMessage message = new ChatMessage();
                message.characterId = 1;
                message.messages = strings;
                return message;
            case 0:
                String[] strings2 = {"Welcome to the world of Linkmon, trainer!", "Trainers raise their own Linkmons, and battle them against each other. You'll need to feed, clean and generally care for your Linkmon.", "First thing. I'll need to know your name."};
                ChatMessage message2 = new ChatMessage();
                message2.characterId = 1;
                message2.messages = strings2;
                return message2;
            case 1:
                String[] strings3 = {"Okay, " + PlayerController.playerName + ". Now I'll need you to select an egg.", "Here are the 3 eggs for you to choose from.", "Take your pick!"};
                ChatMessage message3 = new ChatMessage();
                message3.characterId = 1;
                message3.messages = strings3;
                return message3;
            case 2:
                String[] strings4 = {"Welcome " + PlayerController.playerName + ". Congratulations on the baby Linkmon you have there!", "I have a few pieces of advice to help get you started.", "If you look to the left of the screen, you will see a light bulb, some soap, and a special glove for patting.", "The light bulb turns the light on and off (obviously!), but the other two are draggable items.", "You can pat your Linkmon whenever you like, but the soap on has an effect when it is dirty.", "Your Linkmon will announce its needs via a thought bubble above its head. A picture of meat if it's hungry, soap if it's dirty, poop if it has pooped etc etc", "That's all for now. I'll chime in whenever you encounter a new menu from here on out.\n\nGood luck!"};
                ChatMessage message4 = new ChatMessage();
                message4.characterId = 1;
                message4.messages = strings4;
                return message4;
            case 3:
                String[] strings5 = {"Welcome to the Shop!", "What would you like to buy?"};
                ChatMessage message5 = new ChatMessage();
                message5.characterId = 1;
                message5.messages = strings5;
                return message5;
            case 4:
                String[] strings6 = {"Welcome to the Cryogenics Lab! Here you can save your current Linkmon for later use in battles.", "When you save your Linkmon, their current stats and moves are also saved. These cannot be edited after saving, so make sure you save with the right moves."};
                ChatMessage message6 = new ChatMessage();
                message6.characterId = 1;
                message6.messages = strings6;
                return message6;
            case 5:
                String[] strings7 = {"Welcome to the Cryogenics Lab!", "Looking to save a clone of your Linkmon?"};
                ChatMessage message7 = new ChatMessage();
                message7.characterId = 1;
                message7.messages = strings7;
                return message7;
            case 6:
                String[] strings8 = {"Welcome to Training!", "Here you can train your Linkmon for battles.", "You gain stat points every day, based on how well you've been treating your Linkmon."};
                ChatMessage message8 = new ChatMessage();
                message8.characterId = 1;
                message8.messages = strings8;
                return message8;
            case 7:
                String[] strings9 = {"Want to swap your moves? Look no further!"};
                ChatMessage message9 = new ChatMessage();
                message9.characterId = 1;
                message9.messages = strings9;
                return message9;
            case 8:
                String[] strings10 = {"Oh no! Your Linkmon has died :(\nPlease choose a new egg."};
                ChatMessage message10 = new ChatMessage();
                message10.characterId = 1;
                message10.messages = strings10;
                return message10;
            default:
                return null;
        }
    }
}
