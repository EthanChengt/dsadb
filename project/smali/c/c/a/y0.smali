.class public final synthetic Lc/c/a/y0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/io/FileFilter;


# static fields
.field public static final synthetic a:Lc/c/a/y0;


# direct methods
.method public static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/c/a/y0;

    invoke-direct {v0}, Lc/c/a/y0;-><init>()V

    sput-object v0, Lc/c/a/y0;->a:Lc/c/a/y0;

    return-void
.end method

.method public synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/io/File;)Z
    .locals 1

    .line 1
    sget v0, Lcom/didjdk/adbhelper/FilePickerActivity;->B:I

    invoke-virtual {p1}, Ljava/io/File;->isHidden()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method
