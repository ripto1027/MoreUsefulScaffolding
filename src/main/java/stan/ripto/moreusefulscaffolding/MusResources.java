package stan.ripto.moreusefulscaffolding;

public enum MusResources {
    ENHANCED_SCAFFOLDING("enhanced_scaffolding"),
    ANCHORED_SCAFFOLDING("anchored_scaffolding");

    private final String name;

    MusResources(String name) {
        this.name = name;
    }

    public String normal() {
        return this.name;
    }

    public String top() {
        return this.name + "_top";
    }

    public String bottom() {
        return this.name + "_bottom";
    }

    public String side() {
        return this.name + "_side";
    }
}
