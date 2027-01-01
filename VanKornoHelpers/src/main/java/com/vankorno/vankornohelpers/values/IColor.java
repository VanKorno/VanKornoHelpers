package com.vankorno.vankornohelpers.values;

public class IColor {
    public static final int
Transparent=0x00000000,
White=0xFFFFFFFF, WhiteTransp=0x80FFFFFF, WhiteText = 0xFFECECEC,
StandardBtnColor=0xFFE6E6E6,

Background = 0xFF151515,
Surface = 0xFF2F2F2F,
TextField = 0xFF353535,
TextFieldDark = 0xFF2A2A2A,
BlackSurfDisabled = 0x4D000000,
BlackSurfBorder = 0xFF5A5A5A,
BlackSurfBorderDisabled = 0x1AFFFFFF,


        // G L A S S
GlassGrey = 0x4DE6E6E6,
GlassBlack = 0x8C000000,
GlassViolet = 0x595E35B1,
GlassBlueDark = 0x59304FFE,
GlassBlueLight = 0x590479D6,
GlassMagenta = 0x59C909EA,
GlassPink = 0x59E41E67,
GlassRed = 0x59A82902,
GlassGreenDark = 0x59004D40,
GlassGreenLight = 0x597CB342,
GlassOlive = 0x59536815,
GlassBrown = 0x59815214,
GlassYellow = 0x59FFD416,
GlassOrange = 0x99E36A01,
//OldGlassOrange = 0x59FF4E22,
GlassAvocado = 0x59E8FD26,
GlassCyan = 0x5926FDB2,

Black = 0xFF000000, BlackT30=0x4D000000, BlackT90=0xE6000000,
Grey = 0xFF5A5A5A, GreyDark=0xFF1B1B1B, GreyText=0xFF4D4D4D,
Violet = 0xFF352652,
Blue = 0xFF25306C,
BlueLight = 0xFF153E5E,
Magenta = 0xFF5A1766,
Pink = 0xFF641E38,
Red = 0xFF4F2215,
Green = 0xFF142F2A,
GreenLight = 0xFF3F522B,
Olive = 0xFF31381B,
Brown = 0xFF41311B,
Yellow = 0xFF6C5D1C,
Orange = 0xFFD56706,
//OldOrange = 0xFF6C2F20,
Avocado = 0xFF656C21,
Cyan = 0xFF216C52

;
    
    public static final Integer[][]

GlassColors = {
    { GlassGrey, GlassYellow, GlassAvocado, GlassGreenLight, GlassCyan, GlassBlueDark, GlassPink, GlassOrange },
    { GlassBlack, GlassBrown, GlassOlive, GlassGreenDark, GlassBlueLight, GlassViolet, GlassMagenta, GlassRed }
},

PlainColors = {
    { Grey, Yellow, Avocado, GreenLight, Cyan, Blue, Pink, Orange },
    { Black, Brown, Olive, Green, BlueLight, Violet, Magenta, Red }
}
;
}
