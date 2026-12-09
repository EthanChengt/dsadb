.class public Lc/c/a/a3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic b:[Ljava/lang/String;

.field public final synthetic c:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;[Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/a3;->c:Lcom/didjdk/adbhelper/ConnectActivity;

    iput-object p2, p0, Lc/c/a/a3;->b:[Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    iget-object p1, p0, Lc/c/a/a3;->b:[Ljava/lang/String;

    aget-object p1, p1, p2

    const-string p2, "\\("

    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    aget-object p1, p1, p2

    iget-object p2, p0, Lc/c/a/a3;->c:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 1
    iget-object p2, p2, Lcom/didjdk/adbhelper/ConnectActivity;->z:Landroid/widget/AutoCompleteTextView;

    .line 2
    invoke-virtual {p2, p1}, Landroid/widget/AutoCompleteTextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p2, p0, Lc/c/a/a3;->c:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 3
    iget-object p2, p2, Lcom/didjdk/adbhelper/ConnectActivity;->z:Landroid/widget/AutoCompleteTextView;

    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {p2, p1}, Landroid/widget/AutoCompleteTextView;->setSelection(I)V

    return-void
.end method
