package org.example;

public class Renderer {

    public static void clear() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void menu() {
        System.out.println("""
                              _-o#&&*''''?d:>b\\_
                          _o/"`''  '',, dMF9MMMMMHo_
                       .o&#'        `"MbHMMMMMMMMMMMHo.
                     .o"" '         vodM*$&&HMMMMMMMMMM?.
                    ,'              $M&ood,~'`(&##MMMMMMH\\
                   /               ,MMMMMMM#b?#bobMMMMHMMML
                  &              ?MMMMMMMMMMMMMMMMM7MMM$R*Hk
                 ?$.            :MMMMMMMMMMMMMMMMMMM/HMMM|`*L
                |               |MMMMMMMMMMMMMMMMMMMMbMH'   T,
                $H#:            `*MMMMMMMMMMMMMMMMMMMMb#}'  `?
                ]MMH#             ""*""\""*#MMMMMMMMMMMMM'    -
                MMMMMb_                   |MMMMMMMMMMMP'     :
                HMMMMMMMHo                 `MMMMMMMMMT       .
                ?MMMMMMMMP                  9MMMMMMMM}       -
                -?MMMMMMM                  |MMMMMMMMM?,d-    '
                 :|MMMMMM-                 `MMMMMMMT .M|.   :
                  .9MMM[                    &MMMMM*' `'    .
                   :9MMk                    `MMM#"        -
                     &M}                     `          .-
                      `&.                             .
                        `~,   .                     ./
                            . _                  .-
                              '`--._,dd###pp=""'
                """);

        System.out.println( "Choose option: ");
        System.out.println("1| Start");
        System.out.println("2| Quit");
    }
    public void missionOptions() {
        System.out.println("Select mission:");
        System.out.println("1| Easy");
        System.out.println("2| Normal");
        System.out.println("3| Hard");
    }
    public void pirate(){
        System.out.println("""
                                 uuuuuuu
                             uu$$$$$$$$$$$uu
                          uu$$$$$$$$$$$$$$$$$uu
                         u$$$$$$$$$$$$$$$$$$$$$u
                        u$$$$$$$$$$$$$$$$$$$$$$$u
                       u$$$$$$$$$$$$$$$$$$$$$$$$$u
                       u$$$$$$$$$$$$$$$$$$$$$$$$$u
                       u$$$$$$"   "$$$"   "$$$$$$u
                       "$$$$"      u$u       $$$$"
                        $$$u       u$u       u$$$
                        $$$u      u$$$u      u$$$
                         "$$$$uu$$$   $$$uu$$$$"
                          "$$$$$$$"   "$$$$$$$"
                            u$$$$$$$u$$$$$$$u
                             u$"$"$"$"$"$"$u
                  uuu        $$u$ $ $ $ $u$$       uuu
                 u$$$$        $$$$$u$u$u$$$       u$$$$
                  $$$$$uu      "$$$$$$$$$"     uu$$$$$$
                u$$$$$$$$$$$uu    ""\"""    uuuu$$$$$$$$$$
                $$$$""\"$$$$$$$$$$uuu   uu$$$$$$$$$""\"$$$"
                 ""\"      ""$$$$$$$$$$$uu ""$""\"
                           uuuu ""$$$$$$$$$$uuu
                  u$$$uuu$$$$$$$$$uu ""$$$$$$$$$$$uuu$$$
                  $$$$$$$$$$""\""           ""$$$$$$$$$$$"
                   "$$$$$"                      ""$$$$""
                     $$$"                         $$$$"
                """);
    }
    public void dormamu(){
        System.out.println("""
                             \\                  /
                    _________))                ((__________
                   /.-------./\\\\    \\    /    //\\.--------.\\
                  //#######//##\\\\   ))  ((   //##\\\\########\\\\
                 //#######//###((  ((    ))  ))###\\\\########\\\\
                ((#######((#####\\\\  \\\\  //  //#####))########))
                 \\##' `###\\######\\\\  \\)(/  //######/####' `##/
                  )'    ``#)'  `##\\`->oo<-'/##'  `(#''     `(
                          (       ``\\`..'/''       )
                                     \\""(
                                      `- )
                                      / /
                                     ( /\\
                                     /\\| \\
                                    (  \\
                                        )
                                       /
                                      (
                                      `
                """);
    }
    public void kraken(){
        System.out.println("""
                                      ___
                                   .-'   `'.
                                  /         \\
                                  |         ;
                                  |         |           ___.--,
                         _.._     |0) ~ (0) |    _.---'`__.-( (_.
                  __.--'`_.. '.__.\\    '--. \\_.-' ,.--'`     `""`
                 ( ,.--'`   ',__ /./;   ;, '.__.'`    __
                 _`) )  .---.__.' / |   |\\   \\__..--""  ""\"--.,_
                `---' .'.''-._.-'`_./  /\\ '.  \\ _.-~~~````~~~-._`-.__.'
                      | |  .' _.-' |  |  \\  \\  '.               `~---`
                       \\ \\/ .'     \\  \\   '. '-._)
                        \\/ /        \\  \\    `=.__`~-.
                        / /\\         `) )    / / `"".`\\
                  , _.-'.'\\ \\        / /    ( (     / /
                   `--~`   ) )    .-'.'      '.'.  | (
                          (/`    ( (`          ) )  '-;
                           `      '-;         (-'⠀⠀⠀⠀⠀
                """);
    }
    public void corruption(){
        System.out.println("""
                                         __    _                                  \s
                                    _wr""        "-q__                            \s
                                 _dP                 9m_                          \s
                               _#P                     9#_                        \s
                              d#@                       9#m                       \s
                             d##                         ###                      \s
                            J###                         ###L                     \s
                            {###K                       J###K                     \s
                            ]####K      ___aaa___      J####F                     \s
                        __gmM######_  w#P""   ""9#m  _d#####Mmw__                 \s
                     _g##############mZ_         __g##############m_              \s
                   _d####M@PPPP@@M#######Mmp gm#########@@PPP9@M####m_            \s
                  a###""          ,Z"#####@" '######"#g          ""M##m           \s
                 J#@"             0L  "*##     ##@"  J#              *#K          \s
                 #"               `#    "_gmwgm_~    dF               `#_         \s
                7F                 "#_   ]#####F   _dK                 JE         \s
                ]                    *m__ ##### __g@"                   F         \s
                                       "PJ#####LP"                                \s
                 `                       0######_                      '          \s
                                       _0########_                                \s
                     .               _d#####^#####m__              ,              \s
                      "*w_________am#####P"   ~9#####mw_________w*"               \s
                          ""9@#####@M""           ""P@#####@M""                   \s
                """);
    }
}
