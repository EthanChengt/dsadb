.class public final synthetic Lc/c/a/x3/a0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/h0;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/a0;->b:Lc/c/a/x3/h0;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    iget-object v0, p0, Lc/c/a/x3/a0;->b:Lc/c/a/x3/h0;

    .line 1
    iput p2, v0, Lc/c/a/x3/h0;->X:I

    iget-object v1, v0, Lc/c/a/x3/h0;->n0:Landroid/widget/TextView;

    iget-object v0, v0, Lc/c/a/x3/h0;->w0:[Ljava/lang/String;

    aget-object p2, v0, p2

    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method
