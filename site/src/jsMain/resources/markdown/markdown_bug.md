---
layout: .components.layouts.MarkdownLayout
title: Markdown with Multiple Paragraphs
---

# Markdown with Multiple Paragraphs and Kobweb Call bug

## Works
{{{ .components.widgets.CustomComponent
That works!
}}}


{{{ .components.widgets.CustomComponent
That works too!
* `layouts/`<br>
  Represents top-level organization for pages
* `sections/`<br>
  Areas of content that appear across multiple pages (such as nav bars and footers)
* `widgets/`<br>
  Home for low-level UI pieces that you can use around your site

}}}

## Doesn't work
As soon as you add a new paragraph, the Kobweb call stops working with the following error:

```
Execution failed for task ':site:kobwebxMarkdownConvert'.
> Cannot invoke "org.commonmark.node.SourceSpan.getColumnIndex()" because the return value of "org.commonmark.parser.SourceLine.getSourceSpan()" is null
```

{{{ .components.widgets.CustomComponent

That doesn't work.

* `layouts/`<br>
  Represents top-level organization for pages
* `sections/`<br>
  Areas of content that appear across multiple pages (such as nav bars and footers)
* `widgets/`<br>
  Home for low-level UI pieces that you can use around your site

}}}
