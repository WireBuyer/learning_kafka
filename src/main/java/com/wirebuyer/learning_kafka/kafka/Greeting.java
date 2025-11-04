package com.wirebuyer.learning_kafka.kafka;

public class Greeting {
    private String msg;
    private String name;

    // if you have a constructor with params there must be this empty one too. otherwise java will automatically
    // generate one
//    public Greeting() {
//    }
//
//    public Greeting(String msg, String name) {
//        this.msg = msg;
//        this.name = name;
//    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Greeting{" +
                "msg='" + msg + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}