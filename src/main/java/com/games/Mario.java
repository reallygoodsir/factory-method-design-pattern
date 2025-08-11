package com.games;

class Mario implements Game {
    private String name;

    public Mario(String name) {
        this.name = name;
    }

    @Override
    public void play() {
        System.out.println("algorithm play");
    }
}
