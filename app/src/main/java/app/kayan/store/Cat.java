package app.kayan.store;

public final class Cat {
    public final String slug;
    public final String name;
    public final String nameAr;
    public final int accent;
    public final int tint;
    public final String blurb;
    public final String blurbAr;

    Cat(String slug, String name, String nameAr, String accent, String tint, String blurb, String blurbAr) {
        this.slug = slug;
        this.name = name;
        this.nameAr = nameAr;
        this.accent = android.graphics.Color.parseColor(accent);
        this.tint = android.graphics.Color.parseColor(tint);
        this.blurb = blurb;
        this.blurbAr = blurbAr;
    }

    public String displayName() {
        return Lang.ar() && nameAr != null ? nameAr : name;
    }

    public String displayBlurb() {
        return Lang.ar() && blurbAr != null ? blurbAr : blurb;
    }

    public static final Cat[] ALL = {
            new Cat("electronics", "Electronics", "إلكترونيات", "#1f3a4d", "#e7ecf0",
                    "Sound, light and the small machines that earn a plug.", "صوت وإضاءة وأجهزة صغيرة تستحق الفيشة."),
            new Cat("fashion", "Fashion", "أزياء", "#7a2f2a", "#f0e4e2",
                    "Cloth and leather, cut once and worn for years.", "قماش وجلد، مقصوص مرة وملبوس سنين."),
            new Cat("home", "Home", "المنزل", "#6b5b3e", "#efe9dd",
                    "Quiet things for the rooms you actually sit in.", "أشياء هادية للغرف التي تجلس فيها فعلًا."),
            new Cat("kitchen", "Kitchen", "المطبخ", "#17332c", "#e3eae5",
                    "Tools for the daily work of feeding people.", "أدوات لعمل البيت اليومي في إطعام الناس."),
            new Cat("travel", "Travel", "السفر", "#8a5a1f", "#f2e8d9",
                    "Everything that survives being thrown into a car.", "كل ما يتحمل أن يُرمى في شنطة العربية."),
            new Cat("studio", "Studio", "الاستوديو", "#3a3550", "#e8e6ee",
                    "Paper, brass and a place to put the small things.", "ورق ونحاس ومكان للأشياء الصغيرة.")
    };

    public static Cat of(String slug) {
        for (Cat c : ALL) if (c.slug.equals(slug)) return c;
        return new Cat(slug == null ? "" : slug, slug == null ? "" : slug, slug, "#14120f", "#eeeeee", "", "");
    }
}
