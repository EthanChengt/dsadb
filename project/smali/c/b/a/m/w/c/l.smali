.class public abstract Lc/b/a/m/w/c/l;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/w/c/l$e;,
        Lc/b/a/m/w/c/l$a;,
        Lc/b/a/m/w/c/l$d;,
        Lc/b/a/m/w/c/l$b;,
        Lc/b/a/m/w/c/l$c;
    }
.end annotation


# static fields
.field public static final a:Lc/b/a/m/w/c/l;

.field public static final b:Lc/b/a/m/w/c/l;

.field public static final c:Lc/b/a/m/w/c/l;

.field public static final d:Lc/b/a/m/w/c/l;

.field public static final e:Lc/b/a/m/w/c/l;

.field public static final f:Lc/b/a/m/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/n<",
            "Lc/b/a/m/w/c/l;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/b/a/m/w/c/l$c;

    invoke-direct {v0}, Lc/b/a/m/w/c/l$c;-><init>()V

    sput-object v0, Lc/b/a/m/w/c/l;->a:Lc/b/a/m/w/c/l;

    new-instance v0, Lc/b/a/m/w/c/l$a;

    invoke-direct {v0}, Lc/b/a/m/w/c/l$a;-><init>()V

    sput-object v0, Lc/b/a/m/w/c/l;->b:Lc/b/a/m/w/c/l;

    new-instance v0, Lc/b/a/m/w/c/l$b;

    invoke-direct {v0}, Lc/b/a/m/w/c/l$b;-><init>()V

    sput-object v0, Lc/b/a/m/w/c/l;->c:Lc/b/a/m/w/c/l;

    new-instance v1, Lc/b/a/m/w/c/l$d;

    invoke-direct {v1}, Lc/b/a/m/w/c/l$d;-><init>()V

    sput-object v1, Lc/b/a/m/w/c/l;->d:Lc/b/a/m/w/c/l;

    sput-object v0, Lc/b/a/m/w/c/l;->e:Lc/b/a/m/w/c/l;

    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy"

    invoke-static {v1, v0}, Lc/b/a/m/n;->a(Ljava/lang/String;Ljava/lang/Object;)Lc/b/a/m/n;

    move-result-object v0

    sput-object v0, Lc/b/a/m/w/c/l;->f:Lc/b/a/m/n;

    const/4 v0, 0x1

    sput-boolean v0, Lc/b/a/m/w/c/l;->g:Z

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a(IIII)Lc/b/a/m/w/c/l$e;
.end method

.method public abstract b(IIII)F
.end method
