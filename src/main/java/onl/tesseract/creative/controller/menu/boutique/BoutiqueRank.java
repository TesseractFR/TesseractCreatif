package onl.tesseract.creative.controller.menu.boutique;

import onl.tesseract.creative.domain.rank.PlayerRank;

public enum BoutiqueRank {
    APPRENTI(0, 0, PlayerRank.APPRENTI, "Apprenti"),
    CONCEPTEUR(100, 25, PlayerRank.CONCEPTEUR, "Concepteur"),
    CREATEUR(300, 19, PlayerRank.CREATEUR, "Créateur"),
    INGENIEUR(800, 17, PlayerRank.INGENIEUR, "Ingénieur"),
    BATISSEUR(2000, 12, PlayerRank.BATISSEUR, "Bâtisseur"),
    VIRTUOSE(3500, 12, PlayerRank.VIRTUOSE, "Virtuose"),
    ;

    private final int price;
    private final int hourPrice;
    private final PlayerRank playerRank;
    private final String strName;

    BoutiqueRank(int price, int hourPrice, PlayerRank playerRank, String strName) {
        this.price = price;
        this.hourPrice = hourPrice;
        this.playerRank = playerRank;
        this.strName = strName;
    }

    public int getPrice() {
        return price;
    }

    public int getHourPrice() {
        return hourPrice;
    }

    public PlayerRank getPlayerRank() {
        return playerRank;
    }

    public String getStrName() {
        return strName;
    }

    public static BoutiqueRank fromPlayerRank(PlayerRank playerRank) {
        for (BoutiqueRank item : values()) {
            if (item.playerRank == playerRank) {
                return item;
            }
        }
        throw new IllegalArgumentException("BoutiqueRank " + playerRank + " not supported");
    }
}
