.class public Lb/b/i/b0;
.super Landroid/widget/ToggleButton;
.source ""


# instance fields
.field public final b:Lb/b/i/y;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x101004b

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/ToggleButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Lb/b/i/y;

    invoke-direct {p1, p0}, Lb/b/i/y;-><init>(Landroid/widget/TextView;)V

    iput-object p1, p0, Lb/b/i/b0;->b:Lb/b/i/y;

    invoke-virtual {p1, p2, v0}, Lb/b/i/y;->e(Landroid/util/AttributeSet;I)V

    return-void
.end method
