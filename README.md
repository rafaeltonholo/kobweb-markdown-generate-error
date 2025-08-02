# Kobweb Markdown generation bug with multiple paragraphs

The issue happens whenever you use a Kobweb call inside a Markdown file that has multiple
paragraphs. The error message indicates that the Markdown parser is encountering a null value when
trying to access the column index of a source span.

Stack trace:

```
Execution failed for task ':site:kobwebxMarkdownConvert'.
> Cannot invoke "org.commonmark.node.SourceSpan.getColumnIndex()" because the return value of
"org.commonmark.parser.SourceLine.getSourceSpan()" is null


Caused by: java.lang.NullPointerException: Cannot invoke "org.commonmark.node.SourceSpan.getColumnIndex()" because the return value of "org.commonmark.parser.SourceLine.getSourceSpan()" is null
        at com.varabyte.kobwebx.gradle.markdown.ext.kobwebcall.KobwebCallBlockParser.closeBlock(KobwebCallBlockParser.kt:82)
        at org.commonmark.internal.DocumentParser.finalize(DocumentParser.java:545)
        at org.commonmark.internal.DocumentParser.closeBlockParsers(DocumentParser.java:531)
        at org.commonmark.internal.DocumentParser.parseLine(DocumentParser.java:218)
        at org.commonmark.internal.DocumentParser.parse(DocumentParser.java:131)
        at org.commonmark.parser.Parser.parse(Parser.java:78)
        at com.varabyte.kobwebx.gradle.markdown.util.NodeCache$get$1$3.apply(NodeCache.kt:67)
        at com.varabyte.kobwebx.gradle.markdown.util.NodeCache$get$1$3.apply(NodeCache.kt:66)
        at com.varabyte.kobwebx.gradle.markdown.util.NodeCache.get(NodeCache.kt:66)
        at com.varabyte.kobwebx.gradle.markdown.tasks.ConvertMarkdownTask$execute$1$1.invoke(ConvertMarkdownTask.kt:87)
        at com.varabyte.kobwebx.gradle.markdown.tasks.ConvertMarkdownTask$execute$1$1.invoke(ConvertMarkdownTask.kt:80)
        at com.varabyte.kobwebx.gradle.markdown.util.FileTreeUtilsKt$visitFiles$1.execute(FileTreeUtils.kt:12)
        at com.varabyte.kobwebx.gradle.markdown.util.FileTreeUtilsKt$visitFiles$1.execute(FileTreeUtils.kt:10)
        at org.gradle.api.internal.file.AbstractFileTree$4.visitFile(AbstractFileTree.java:131)
        at org.gradle.api.internal.file.collections.PathVisitor.visitFile(PathVisitor.java:88)
        at org.gradle.api.internal.file.collections.PathVisitor.visitFile(PathVisitor.java:38)
        at org.gradle.api.internal.file.collections.DefaultDirectoryWalker.walkDir(DefaultDirectoryWalker.java:44)
        at org.gradle.api.internal.file.collections.DirectoryFileTree.walkDir(DirectoryFileTree.java:150)
        at org.gradle.api.internal.file.collections.DirectoryFileTree.visitFrom(DirectoryFileTree.java:128)
        at org.gradle.api.internal.file.collections.DirectoryFileTree.visit(DirectoryFileTree.java:114)
        at org.gradle.api.internal.file.collections.FileTreeAdapter.visit(FileTreeAdapter.java:110)
        at org.gradle.api.internal.file.AbstractFileTree.visit(AbstractFileTree.java:123)
        at org.gradle.api.internal.file.CompositeFileTree.visit(CompositeFileTree.java:100)
        at com.varabyte.kobwebx.gradle.markdown.util.FileTreeUtilsKt.visitFiles(FileTreeUtils.kt:10)
        at com.varabyte.kobwebx.gradle.markdown.tasks.ConvertMarkdownTask.execute(ConvertMarkdownTask.kt:80)
```

To test this bug, navigate to the `site/src/jsMain/resources/markdown/markdown_bug.md` file and
remove the section "Doesn't work".

The compiler will start to compile correctly again. Adding back the section will cause the error to
reappear.
