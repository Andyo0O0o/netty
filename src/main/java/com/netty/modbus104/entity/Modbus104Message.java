package com.netty.modbus104.entity;

public class Modbus104Message {
    private byte startFlag;
    private byte length;
    private byte type;
    private byte checkCode;

    public Modbus104Message() {}

    public Modbus104Message(byte startFlag, byte length, byte type, byte checkCode) {
        this.startFlag = startFlag;
        this.length = length;
        this.type = type;
        this.checkCode = checkCode;
    }

    public byte getStartFlag() {
        return startFlag;
    }

    public void setStartFlag(byte startFlag) {
        this.startFlag = startFlag;
    }

    public byte getLength() {
        return length;
    }

    public void setLength(byte length) {
        this.length = length;
    }

    public byte getType() {
        return type;
    }

    public void setType(byte type) {
        this.type = type;
    }

    public byte getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(byte checkCode) {
        this.checkCode = checkCode;
    }

    @Override
    public String toString() {
        return "Modbus104Message{" +
                "startFlag=0x" + Integer.toHexString(startFlag & 0xFF) + "（十进制：" + (startFlag & 0xFF) + "）" +
                ", length=0x" + Integer.toHexString(length & 0xFF) + "（十进制：" + (length & 0xFF) + "）" +
                ", type=0x" + Integer.toHexString(type & 0xFF) + "（十进制：" + (type & 0xFF) + "）" +
                ", checkCode=0x" + Integer.toHexString(checkCode & 0xFF) + "（十进制：" + (checkCode & 0xFF) + "）" +
                '}';
    }
}