 class DiceArt {

    // 🎲 Dice face constants
    public static final String diceOne =
        """
         *---------*
         |         |
         |    ●    |
         |         |
         *---------*
                     rolled: 1
        """;

    public static final String diceTwo =
            """
             *---------*
             | ●       |
             |         |
             |       ● |
             *---------*
              rolled: 2
            """;

    public static final String diceThree =
            """
             *---------*
             | ●       |
             |    ●    |
             |       ● |
             *---------*
              rolled: 3
            """;

    public static final String diceFour =
            """
             *---------*
             | ●     ● |
             |         |
             | ●     ● |
             *---------*
              rolled: 4
            """;

    public static final String diceFive =
            """
             *---------*
             | ●     ● |
             |    ●    |
             | ●     ● |
             *---------*
              rolled: 5
            """;

    public static final String diceSix =
            """
             *---------*
             | ●     ● |
             | ●     ● |
             | ●     ● |
             *---------*
              rolled: 6
            """;


    public static final String[]  diceDraw = {diceOne, diceTwo, diceThree, diceFour, diceFive, diceSix};

    public static String getDiceArt(int dice){
        return diceDraw[dice - 1];
    }
}
