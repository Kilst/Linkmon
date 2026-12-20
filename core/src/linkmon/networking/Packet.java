package com.linkmon.networking;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.aonevonebattle.OnlineBattleLinkmon;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Packet {
    private byte[] packet;
    public byte size;

    public Packet(OnlineBattleLinkmon linkmon) {
        this.packet = new BattleSetupPacket(linkmon.getId(), linkmon.getAttack(), linkmon.getDefense(), linkmon.getSpeed(), linkmon.getMove1(), linkmon.getMove2(), linkmon.getMove3(), linkmon.getHealth(), "Kilst").packet;
    }

    public Packet(int moveId, boolean b) {
        this.packet = new AttackPacket(moveId).packet;
    }

    public Packet(int id, int extra) {
        switch (id) {
            case 0:
                this.packet = new DisconnectPacket().packet;
                break;
            case 1:
                this.packet = new ConnectPacket().packet;
                break;
            case 3:
                this.packet = new AttackPacket(extra).packet;
                break;
            case 5:
                this.packet = new SearchOpponentsPacket().packet;
                break;
            case 6:
                this.packet = new MysteryGiftPacket().packet;
                break;
            case 9:
                this.packet = new CancelSearchPacket().packet;
                break;
            case 99:
                this.packet = new HeartBeatPacket().packet;
                break;
        }
    }

    public byte[] getPacketBytes() {
        return this.packet;
    }

    public static class HeartBeatPacket {
        public byte packetId = 99;
        public byte size = 2;
        public byte[] packet = new byte[2];

        public HeartBeatPacket() {
            this.packet[0] = this.packetId;
            this.packet[1] = this.size;
        }
    }

    public static class ConnectPacket {
        public byte packetId = 1;
        public byte size = 2;
        public byte[] packet = new byte[2];

        public ConnectPacket() {
            this.packet[0] = this.packetId;
            this.packet[1] = this.size;
        }
    }

    public static class CancelSearchPacket {
        public byte packetId = 9;
        public byte size = 2;
        public byte[] packet = new byte[2];

        public CancelSearchPacket() {
            this.packet[0] = this.packetId;
            this.packet[1] = this.size;
        }
    }

    public static class DisconnectPacket {
        public byte packetId = 0;
        public byte size = 2;
        public byte[] packet = new byte[2];

        public DisconnectPacket() {
            this.packet[0] = this.packetId;
            this.packet[1] = this.size;
        }
    }

    public static class MysteryGiftPacket {
        public byte packetId = 6;
        public byte size = 2;
        public byte[] packet = new byte[2];

        public MysteryGiftPacket() {
            this.packet[0] = this.packetId;
            this.packet[1] = this.size;
        }
    }

    public static class SearchOpponentsPacket {
        public byte packetId = 5;
        public byte size = 2;
        public byte[] packet = new byte[2];

        public SearchOpponentsPacket() {
            this.packet[0] = this.packetId;
            this.packet[1] = this.size;
        }
    }

    public static class BattleSetupPacket {
        public int attack;
        public int defense;
        public int health;
        public int linkmonId;
        public int move1Id;
        public int move2Id;
        public int move3Id;
        public String playerName;
        public byte size;
        public int speed;
        public byte packetId = 2;
        public byte[] packet = new byte[35];

        public BattleSetupPacket(int linkmonId, int attack, int defense, int speed, int move1Id, int move2Id, int move3Id, int health, String playerName) {
            this.size = (byte) 35;
            this.size = (byte) 35;
            this.linkmonId = linkmonId;
            this.attack = attack;
            this.defense = defense;
            this.speed = speed;
            this.move1Id = move1Id;
            this.move2Id = move2Id;
            this.move3Id = move3Id;
            this.health = health;
            this.playerName = playerName;
            this.packet[0] = this.packetId;
            this.packet[1] = 35;
            byte[] bytes = Packet.intToByteArray(this.linkmonId);
            this.packet[2] = bytes[3];
            this.packet[3] = bytes[2];
            this.packet[4] = bytes[1];
            this.packet[5] = bytes[0];
            byte[] bytes2 = Packet.intToByteArray(this.attack);
            this.packet[6] = bytes2[3];
            this.packet[7] = bytes2[2];
            this.packet[8] = bytes2[1];
            this.packet[9] = bytes2[0];
            byte[] bytes3 = Packet.intToByteArray(this.defense);
            this.packet[10] = bytes3[3];
            this.packet[11] = bytes3[2];
            this.packet[12] = bytes3[1];
            this.packet[13] = bytes3[0];
            byte[] bytes4 = Packet.intToByteArray(this.speed);
            this.packet[14] = bytes4[3];
            this.packet[15] = bytes4[2];
            this.packet[16] = bytes4[1];
            this.packet[17] = bytes4[0];
            byte[] bytes5 = Packet.intToByteArray(this.move1Id);
            this.packet[18] = bytes5[3];
            this.packet[19] = bytes5[2];
            this.packet[23] = bytes5[1];
            this.packet[21] = bytes5[0];
            byte[] bytes6 = Packet.intToByteArray(this.move2Id);
            this.packet[22] = bytes6[3];
            this.packet[23] = bytes6[2];
            this.packet[24] = bytes6[1];
            this.packet[25] = bytes6[0];
            byte[] bytes7 = Packet.intToByteArray(this.move3Id);
            this.packet[26] = bytes7[3];
            this.packet[27] = bytes7[2];
            this.packet[28] = bytes7[1];
            this.packet[29] = bytes7[0];
            byte[] bytes8 = Packet.intToByteArray(this.health);
            this.packet[30] = bytes8[3];
            this.packet[31] = bytes8[2];
            this.packet[32] = bytes8[1];
            this.packet[33] = bytes8[0];
            this.packet[34] = 0;
        }
    }

    public class AttackPacket {
        private int moveId;
        private byte packetId = 3;
        public byte size = 6;
        public byte[] packet = new byte[6];

        public AttackPacket(int moveId) {
            this.moveId = moveId;
            this.packet[0] = this.packetId;
            this.packet[1] = this.size;
            byte[] bytes = Packet.intToByteArray(this.moveId);
            this.packet[2] = bytes[3];
            this.packet[3] = bytes[2];
            this.packet[4] = bytes[1];
            this.packet[5] = bytes[0];
        }
    }

    public static int[] getRewardsFromPacket(byte[] packet) {
        byte[] bytes = {packet[2], packet[3], packet[4], packet[5]};
        bytes[0] = packet[6];
        bytes[1] = packet[7];
        bytes[2] = packet[8];
        bytes[3] = packet[9];
        bytes[0] = packet[10];
        bytes[1] = packet[11];
        bytes[2] = packet[12];
        bytes[3] = packet[13];
        bytes[0] = packet[14];
        bytes[1] = packet[15];
        bytes[2] = packet[16];
        bytes[3] = packet[17];
        bytes[0] = packet[18];
        bytes[1] = packet[19];
        bytes[2] = packet[20];
        bytes[3] = packet[21];
        int[] rewards = {byteArrayToInt(bytes), byteArrayToInt(bytes), byteArrayToInt(bytes), byteArrayToInt(bytes), byteArrayToInt(bytes)};
        return rewards;
    }

    public static int[] healthFromPacket(byte[] packet) {
        byte[] bytes = {packet[5], packet[4], packet[3], packet[2]};
        bytes[3] = packet[6];
        bytes[2] = packet[7];
        bytes[1] = packet[8];
        bytes[0] = packet[9];
        int[] health = {byteArrayToInt(bytes), byteArrayToInt(bytes)};
        return health;
    }

    public static int[] damageFromPacket(byte[] packet) {
        byte[] bytes = {packet[13], packet[12], packet[11], packet[10]};
        bytes[3] = packet[14];
        bytes[2] = packet[15];
        bytes[1] = packet[16];
        bytes[0] = packet[17];
        int[] damages = {byteArrayToInt(bytes), byteArrayToInt(bytes)};
        return damages;
    }

    public static int[] healingFromPacket(byte[] packet) {
        byte[] bytes = {packet[46], packet[45], packet[44], packet[43]};
        bytes[3] = packet[47];
        bytes[2] = packet[48];
        bytes[1] = packet[49];
        bytes[0] = packet[50];
        int[] healing = {byteArrayToInt(bytes), byteArrayToInt(bytes)};
        return healing;
    }

    public static int[] dodgeFromPacket(byte[] packet) {
        byte[] bytes = {packet[21], packet[20], packet[19], packet[18]};
        bytes[3] = packet[22];
        bytes[2] = packet[23];
        bytes[1] = packet[24];
        bytes[0] = packet[25];
        int[] dodges = {byteArrayToInt(bytes), byteArrayToInt(bytes)};
        return dodges;
    }

    public static int[] sleepFromPacket(byte[] packet) {
        int[] sleeps = {packet[26] & 255, packet[27] & 255};
        Gdx.app.log("Packet", "Player sleep: " + sleeps[0] + "  Opponent sleep: " + sleeps[1]);
        return sleeps;
    }

    public static int[] darknessFromPacket(byte[] packet) {
        int[] darkness = {packet[28] & 255, packet[29] & 255};
        return darkness;
    }

    public static int[] stunFromPacket(byte[] packet) {
        int[] stuns = {packet[30] & 255, packet[31] & 255};
        return stuns;
    }

    public static int[] energiesFromPacket(byte[] packet) {
        byte[] bytes = {packet[35], packet[34], packet[33], packet[32]};
        bytes[3] = packet[36];
        bytes[2] = packet[37];
        bytes[1] = packet[38];
        bytes[0] = packet[39];
        int[] energies = {byteArrayToInt(bytes), byteArrayToInt(bytes)};
        return energies;
    }

    public static byte firstFromPacket(byte[] packet) {
        byte first = packet[40];
        return first;
    }

    public static int[] movesFromPacket(byte[] packet) {
        Gdx.app.log("Packet", "Move1 ID: " + moves[0]);
        int[] moves = {packet[41] & 255, packet[42] & 255};
        Gdx.app.log("Packet", "Move2 ID: " + moves[1]);
        return moves;
    }

    public static OnlineBattleLinkmon linkmonFromPacket(byte[] packet) {
        byte[] bytes = {packet[5], packet[4], packet[3], packet[2]};
        int linkmonId = byteArrayToInt(bytes);
        bytes[3] = packet[6];
        bytes[2] = packet[7];
        bytes[1] = packet[8];
        bytes[0] = packet[9];
        int attack = byteArrayToInt(bytes);
        bytes[3] = packet[10];
        bytes[2] = packet[11];
        bytes[1] = packet[12];
        bytes[0] = packet[13];
        int defense = byteArrayToInt(bytes);
        bytes[3] = packet[14];
        bytes[2] = packet[15];
        bytes[1] = packet[16];
        bytes[0] = packet[17];
        int speed = byteArrayToInt(bytes);
        bytes[3] = packet[18];
        bytes[2] = packet[19];
        bytes[1] = packet[20];
        bytes[0] = packet[21];
        int move1Id = byteArrayToInt(bytes);
        bytes[3] = packet[22];
        bytes[2] = packet[23];
        bytes[1] = packet[24];
        bytes[0] = packet[25];
        int move2Id = byteArrayToInt(bytes);
        bytes[3] = packet[26];
        bytes[2] = packet[27];
        bytes[1] = packet[28];
        bytes[0] = packet[29];
        int move3Id = byteArrayToInt(bytes);
        bytes[3] = packet[30];
        bytes[2] = packet[31];
        bytes[1] = packet[32];
        bytes[0] = packet[33];
        int health = byteArrayToInt(bytes);
        return new OnlineBattleLinkmon(linkmonId, health, attack, defense, speed, move1Id, move2Id, move3Id, "Packet.java");
    }

    public static byte[] intToByteArray(int i) {
        return ByteBuffer.allocate(4).putInt(i).array();
    }

    public static int byteArrayToInt(byte[] bytes) {
        return ByteBuffer.wrap(bytes).getInt();
    }
}
