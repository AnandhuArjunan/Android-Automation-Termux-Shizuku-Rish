package com.anandhu.shizuku.rish.automation;

import com.anandhu.AscriptVisitor;
import com.anandhu.shizuku.rish.automation.core.visitor.AscriptVisitorImpl;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.nio.file.Files;
import java.nio.file.Path;

import com.anandhu.AscriptLexer;
import com.anandhu.AscriptParser;
import com.anandhu.shizuku.rish.automation.core.ExecutionContext;

public class Main {
    public static void main(String[] args) throws Exception {
      String input = Files.readString(Path.of(args[0]));
        AscriptLexer lexer = new AscriptLexer(CharStreams.fromString(input));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        AscriptParser parser = new AscriptParser(tokens);
        ParseTree tree = parser.script();
        AscriptVisitor<ExecutionContext> ascriptVisitor = new AscriptVisitorImpl();
        ascriptVisitor.visit(tree);
    }

}