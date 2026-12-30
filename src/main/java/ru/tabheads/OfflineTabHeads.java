package ru.tabheads;

import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.event.EventHandler;
import me.neznamy.tab.api.event.plugin.TabLoadEvent;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.*;

public final class OfflineTabHeads extends JavaPlugin implements org.bukkit.event.Listener {
    private static final String KEY = "%offlinehead%";
    private final Map<UUID, String> cache = new java.util.concurrent.ConcurrentHashMap<>();
    private java.lang.reflect.Method scheduler, repeat;
    private final Map<UUID, Player> sessions = new java.util.concurrent.ConcurrentHashMap<>();
    private final EventHandler<TabLoadEvent> reload = event -> registerHead();
    private volatile boolean warned;
    private int refreshTicks;
    private int placeholderMs;
    private boolean fallback;

    private int interval(String key, int defaultValue, int minimum, int step) {
        int value = getConfig().getInt(key, defaultValue);
        if (value >= minimum && value % step == 0) return value;
        getLogger().warning("Invalid " + key + ", using " + defaultValue);
        return defaultValue;
    }

    @Override
    public void onEnable() {
        saveDefaultConfig();
        refreshTicks = interval("refresh-ticks", 40, 1, 1);
        placeholderMs = interval("placeholder-ms", 1000, 50, 50);
        fallback = getConfig().getBoolean("fallback-to-name", true);
        setupScheduler();
        getServer().getPluginManager().registerEvents(this, this);
        getServer().getOnlinePlayers().forEach(this::track);
        registerHead();
        TabAPI.getInstance().getEventBus().register(TabLoadEvent.class, reload);

    }

    private void registerHead() {
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder(KEY, placeholderMs,
            p -> p.isBedrockPlayer() ? "" : cache.getOrDefault(p.getUniqueId(), ""));
    }

    private void setupScheduler() {
        try {
            scheduler = org.bukkit.entity.Entity.class.getMethod("getScheduler");
            repeat = scheduler.getReturnType().getMethod("runAtFixedRate", org.bukkit.plugin.Plugin.class,
                java.util.function.Consumer.class, Runnable.class, long.class, long.class);
        } catch (NoSuchMethodException absent) {
            if (scheduler != null) throw new IllegalStateException(absent);
            getServer().getScheduler().runTaskTimer(this,
                () -> sessions.values().forEach(this::refresh), 1L, refreshTicks);
        }
        getLogger().info(scheduler == null ? "Bukkit scheduler" : "Per-player entity scheduler");
    }

    @org.bukkit.event.EventHandler
    public void join(org.bukkit.event.player.PlayerJoinEvent event) { track(event.getPlayer()); }

    @org.bukkit.event.EventHandler
    public void quit(org.bukkit.event.player.PlayerQuitEvent event) { forget(event.getPlayer()); }

    private synchronized void forget(Player p) {
        UUID id = p.getUniqueId();
        if (sessions.get(id) == p) {
            sessions.remove(id);
            cache.remove(id);
        }
    }

    private synchronized void track(Player p) {
        UUID id = p.getUniqueId();
        if (sessions.put(id, p) == p) return;
        cache.remove(id);
        if (scheduler == null) return;
        try {
            java.util.function.Consumer<Object> tick = ignored -> refresh(p);
            Runnable retired = () -> forget(p);
            if (repeat.invoke(scheduler.invoke(p), this, tick, retired, 1L, (long) refreshTicks) == null) forget(p);
        } catch (ReflectiveOperationException ex) {
            forget(p);
            throw new IllegalStateException(ex);
        }
    }

    private void refresh(Player p) {
        UUID id = p.getUniqueId();
        String tag;
        String name = fallback ? p.getName() : "";
        try {
            tag = Head.render(p.getPlayerProfile().getTextures().getSkin(), name);
        } catch (RuntimeException ex) {
            if (!warned) {
                warned = true;
                getLogger().warning("Profile read failed: " + ex);
            }
            tag = Head.render(null, name);
        }
        synchronized (this) {
            if (sessions.get(id) == p) cache.put(id, tag);
        }
    }
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length != 1) return false;
        Player p = getServer().getPlayerExact(args[0]);
        if (p == null) sender.sendMessage("Игрок не в сети.");
        else {
            String tag = cache.getOrDefault(p.getUniqueId(), "");
            sender.sendMessage(tag.isEmpty() ? "Нет данных для отображения головы." :
                tag.startsWith("<head_texture:") ? "Текстура профиля " + tag :
                "Текстура пока недоступна. Резервный тег по имени " + tag);
        }
        return true;
    }

    @Override
    public void onDisable() {
        synchronized (this) { sessions.clear(); cache.clear(); }
        TabAPI api = TabAPI.getInstance();
        if (api != null) {
            api.getEventBus().unregister(reload);
            api.getPlaceholderManager().unregisterPlaceholder(KEY);
        }
    }
}
