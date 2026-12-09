.class public Lc/c/a/z2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/text/TextWatcher;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/z2;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    iget-object p1, p0, Lc/c/a/z2;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 1
    iget-boolean p2, p1, Lcom/didjdk/adbhelper/ConnectActivity;->u:Z

    if-eqz p2, :cond_0

    .line 2
    iget-object p1, p1, Lcom/didjdk/adbhelper/ConnectActivity;->z:Landroid/widget/AutoCompleteTextView;

    .line 3
    invoke-virtual {p1}, Landroid/widget/AutoCompleteTextView;->showDropDown()V

    :cond_0
    return-void
.end method
