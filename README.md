# 🇷🇺 OfflineTabHeads

Плагин для отображения голов игроков в списке TAB и рядом с никнеймами над персонажами на Minecraft-серверах с `online-mode=false`.

Работает совместно с TAB и SkinsRestorer без установки дополнительных модов и ресурспаков на клиент.

| Список игроков TAB | Никнейм над персонажем |
|:---:|:---:|
| ![Голова игрока в TAB](.github/images/tab.png) | ![Голова рядом с ником над персонажем](.github/images/nametag.png) |

## Совместимость

| Параметр | Требования |
|---|---|
| Minecraft Java Edition | 1.21.11 – 26.4 |
| Ядра | Paper, Purpur, Spigot, Folia |
| Java | 21 / 25 |
| Обязательные зависимости | [TAB](https://modrinth.com/plugin/tab-was-taken) |
| Рекомендуемые зависимости | [SkinsRestorer](https://skinsrestorer.net/) |

## ⚙️ Настройка TAB

Добавьте плейсхолдер `%offlinehead%` в необходимые поля.

```yaml
_DEFAULT_:
  tabprefix: "%offlinehead%%luckperms-prefix%"
  tagprefix: "%offlinehead%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%"
  tagsuffix: "%luckperms-suffix%"
```

| Параметр | Расположение иконки |
|---|---|
| `tabprefix` | Перед ником в TAB |
| `tabsuffix` | После ника в TAB |
| `tagprefix` | Перед ником над персонажем |
| `tagsuffix` | После ника над персонажем |

## 💬 Команды и права

| Команда | Описание | Право |
|---|---|---|
| `/tabhead <игрок>` | Проверка текстуры игрока | `offlinetabheads.check` |

---

# 🇬🇧 OfflineTabHeads

A plugin that displays player heads in the TAB player list and next to overhead nametags on Minecraft servers running with `online-mode=false`.

Works alongside TAB and SkinsRestorer without requiring any additional client-side mods or resource packs.

| TAB Player List | Overhead Nametag |
|:---:|:---:|
| ![Player head in TAB](.github/images/tab.png) | ![Player head next to an overhead nametag](.github/images/nametag.png) |

## Compatibility

| Parameter | Requirements |
|---|---|
| Minecraft Java Edition | 1.21.11 – 26.4 |
| Server Software | Paper, Purpur, Spigot, Folia |
| Java | 21 / 25 |
| Required Dependencies | [TAB](https://modrinth.com/plugin/tab-was-taken) |
| Recommended Dependencies | [SkinsRestorer](https://skinsrestorer.net/) |

## ⚙️ TAB Configuration

Add the `%offlinehead%` placeholder to the desired fields.

```yaml
_DEFAULT_:
  tabprefix: "%offlinehead%%luckperms-prefix%"
  tagprefix: "%offlinehead%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%"
  tagsuffix: "%luckperms-suffix%"
```

| Parameter | Icon Position |
|---|---|
| `tabprefix` | Before the player's name in TAB |
| `tabsuffix` | After the player's name in TAB |
| `tagprefix` | Before the overhead nametag |
| `tagsuffix` | After the overhead nametag |

## 💬 Commands and Permissions

| Command | Description | Permission |
|---|---|---|
| `/tabhead <player>` | Check a player's skin texture | `offlinetabheads.check` |
