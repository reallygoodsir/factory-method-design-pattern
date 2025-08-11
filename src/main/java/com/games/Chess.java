package com.games;

class Chess implements Game {
    private final String id;

    public Chess(final String id) {
        this.id = id;
    }

    @Override
    public void play() {
        System.out.println("Start to play the chess game");
        System.out.println("added fix");
    }
}
