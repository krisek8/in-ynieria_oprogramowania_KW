package edu.io;

public class Player {
    private PlayerToken token;

    public void assignToken(PlayerToken token) {
        this.token = token;
    }

    public PlayerToken token() {
        return token;
    }
}
