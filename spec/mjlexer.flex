package rs.ac.bg.etf.pp1;
import java_cup.runtime.Symbol;

%%

%{

	private Symbol new_symbol(int type){
		return new Symbol(type, yyline+1,yycolumn);
	}
	
	private Symbol new_symbol(int type, Object value){
		return new Symbol(type, yyline+1,yycolumn, value);
	}


%}



%cup
%line
%column
%xstate COMMENT

%eofval{
	return new_symbol(sym.EOF);
%eofval}

%%

" "		{ }
"\b"	{ }
"\t"	{ }
"\r\n"	{ }
"\f"	{ }


"program"	{return new_symbol(sym.PROG, yytext());}
"const"		{return new_symbol(sym.CONST, yytext());}
"enum"		{return new_symbol(sym.ENUM, yytext());}
"class"		{return new_symbol(sym.CLASS, yytext());}
"abstract"	{return new_symbol(sym.ABSTRACT, yytext());}
"extends"	{return new_symbol(sym.EXTENDS, yytext());}
"print"		{return new_symbol(sym.PRINT, yytext());}
"void"		{return new_symbol(sym.VOID, yytext());}
"if"		{return new_symbol(sym.IF, yytext());}
"else"		{return new_symbol(sym.ELSE, yytext());}
"return"	{return new_symbol(sym.RETURN, yytext());}
"break"		{return new_symbol(sym.BREAK, yytext());}
"continue"	{return new_symbol(sym.CONTINUE, yytext());}
"read"		{return new_symbol(sym.READ, yytext());}
"switch"	{return new_symbol(sym.SWITCH, yytext());}
"case"		{return new_symbol(sym.CASE, yytext());}
"for"		{return new_symbol(sym.FOR, yytext());}
"new"		{return new_symbol(sym.NEW, yytext());}
"length"	{return new_symbol(sym.LENGTH, yytext());}
"true"		{return new_symbol(sym.BOOLCONST,new Integer(1));}
"false"		{return new_symbol(sym.BOOLCONST,new Integer(0));}

"+"			{return new_symbol(sym.PLUS, yytext());}
"-"			{return new_symbol(sym.MINUS, yytext());}
"\u2010"	{return new_symbol(sym.MINUS, yytext());}
"="			{return new_symbol(sym.EQUAL, yytext());}
";"			{return new_symbol(sym.SEMI, yytext());}
","			{return new_symbol(sym.COMMA, yytext());}
"("			{return new_symbol(sym.LPAREN, yytext());}
")"			{return new_symbol(sym.RPAREN, yytext());}
"{"			{return new_symbol(sym.LBRACE, yytext());}
"}"			{return new_symbol(sym.RBRACE, yytext());}
"["			{return new_symbol(sym.LBRACK, yytext());}
"]"			{return new_symbol(sym.RBRACK, yytext());}
"++"		{return new_symbol(sym.INC, yytext());}
"--"		{return new_symbol(sym.DEC, yytext());}
"||"		{return new_symbol(sym.OR, yytext());}
"&&"		{return new_symbol(sym.AND, yytext());}
"?"			{return new_symbol(sym.QMARK, yytext());}
":"			{return new_symbol(sym.COLON, yytext());}
"."			{return new_symbol(sym.POINT, yytext());}

"=="		{return new_symbol(sym.IS_EQUAL, yytext());}
"!="		{return new_symbol(sym.NOT_EQUAL, yytext());}
">="		{return new_symbol(sym.BIGGER_EQUAL, yytext());}
"<="		{return new_symbol(sym.LESS_EQUAL, yytext());}
">"			{return new_symbol(sym.BIGGER, yytext());}
"<"			{return new_symbol(sym.LESS, yytext());}

"*"			{return new_symbol(sym.MUL, yytext());}
"/"			{return new_symbol(sym.DIV, yytext());}
"%"			{return new_symbol(sym.MOD, yytext());}


\'([^\\'\n]|\\.)\' {return new_symbol(sym.CHARACTER,new Character(yytext().charAt(1)));}

"//"				{yybegin(COMMENT);}
<COMMENT> . 		{yybegin(COMMENT);}
<COMMENT> "\r\n"	{yybegin(YYINITIAL);}



[0-9]+							{return new_symbol(sym.NUMBER, new Integer(yytext()));}
([a-z]|[A-Z])[a-z|A-Z|0-9|_]*	{return new_symbol(sym.IDENT, yytext());}

.	{System.err.println("Leksicka greska ("+yytext()+") u liniji "+ (yyline+1));}