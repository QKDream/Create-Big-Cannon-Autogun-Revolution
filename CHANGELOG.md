# Changelog / 更新日志

## v3.0 — 2026-12-14

> v3.0 为正式版本号（2.8fix2 ~ 2.8fix6 为过程中的测试编号，内容与本版相同）；文件与存档完全兼容。后续改动统一使用 3.0.x 编号。

**English**
- 🔧 Fixed the client disconnect right after joining a world or server (`Internal Exception: NullPointerException ... "p_132520_" is null`). The client packet handlers injected at HEAD, i.e. before vanilla's `PacketUtils.ensureRunningOnSameThread(...)`, so they also ran on the netty thread while the client level was still null; both client mixins are removed, so the crash path no longer exists
- 🔧 SABLE ships: our projectiles are handed back to SABLE/vanilla (which wrap vanilla's `lerpTo` with `@WrapOperation` to convert sub-level-local ↔ world coordinates; the removed handlers bypassed that conversion). Behaviour is now identical to 2.8fix1, where those checks were dead code anyway
- 🔧 Four projectile checks work again: `EntityType#toShortString()` strips the namespace in 1.21.1, so `startsWith("cbcaddon:")` never matched and the 20 s self-destruct, the chunk-unload cleanup, the leaving-chunk cleanup and the SABLE render-rotation suppression were all silently dead. They now use the registry-key namespace
- 🔧 High-velocity rounds now work in cannons that only accept vanilla CBC ammunition (Create: Fire Control's Mianbao autocannon and similar): the "high velocity" marker moved onto the round, the gunpowder upgrade keeps the original cartridge item, and a narrowly gated `@Pseudo` mixin widens that adapter's hard-coded `createbigcannons` namespace whitelist for our filled cartridges only. Old high-velocity cartridges work there too
- ⚖️ High-velocity rounds now double **penetration** as well as muzzle velocity (Heavy Explosive doubles its final effective penetration). The marker is persistent; only the speed boost is one-shot on tick 0
- 🐛 Heavy Explosive rounds can be high velocity too, and the missing `cbcaddon:heavy_explosive_autocannon` entry was added to `ritchiesprojectilelib:precise_motion`
- 📝 README corrected (real penetration values, how to make high-velocity rounds, addon compatibility)
- 📝 Version bumped to 3.0

**中文**
- 🔧 修复进世界/进服务器立刻断线（`Internal Exception: NullPointerException ... "p_132520_" is null`）。客户端包处理注入在 HEAD，即原版 `PacketUtils.ensureRunningOnSameThread(...)` 之前，会在 Netty 线程上、客户端 level 仍为 null 时执行；两个客户端混入已删除，崩溃路径不复存在
- 🔧 SABLE 船上：弹体交回 SABLE/原版处理（SABLE 用 `@WrapOperation` 包住原版 `lerpTo` 做子关卡坐标换算，被删掉的处理器正是绕过了这套换算）。行为与 2.8fix1 一致，而那段判定当时本来就是死代码
- 🔧 四处弹体判定恢复生效：`EntityType#toShortString()` 在 1.21.1 会剥掉命名空间，`startsWith("cbcaddon:")` 恒为 false，导致 20 秒自毁、区块卸载清理、离开区块清理、SABLE 渲染旋转抑制全部静默失效。现统一改用注册表键命名空间
- 🔧 二倍速弹现在能装进只认原版 CBC 弹药的机炮（火控面包机炮等）：高速标记改记在弹头上，火药升级保留原弹壳物品，并加一个按火控是否存在门控的窄范围 `@Pseudo` 混入放宽其写死的 `createbigcannons` 命名空间白名单（只对本模组已装弹的弹壳）。老的高速弹壳同样可用
- ⚖️ 二倍速弹的**穿透也翻倍**（重爆弹按最终有效穿透翻倍）；标记改为持久，只有速度加成在第 0 tick 一次性应用
- 🐛 重爆弹支持二倍速；`ritchiesprojectilelib:precise_motion` 补上遗漏的 `cbcaddon:heavy_explosive_autocannon`
- 📝 README 数值订正（真实穿透值、高速弹两种做法、附属兼容说明）
- 📝 版本号提升至 3.0

**Русский**
- 🔧 Исправлено отключение сразу после входа в мир/на сервер (`Internal Exception: NullPointerException ... "p_132520_" is null`): клиентские обработчики пакетов были инжектированы в HEAD, то есть до `PacketUtils.ensureRunningOnSameThread(...)`, и выполнялись в потоке Netty при ещё пустом level. Оба клиентских миксина удалены
- 🔧 Корабли SABLE: снаряды снова обрабатываются SABLE/ванилью (SABLE оборачивает `lerpTo` через `@WrapOperation` для пересчёта координат подуровня; удалённые обработчики этот пересчёт обходили)
- 🔧 Снова работают четыре проверки: `EntityType#toShortString()` в 1.21.1 отбрасывает пространство имён, поэтому `startsWith("cbcaddon:")` никогда не совпадало — самоуничтожение через 20 с, очистка при выгрузке чанка, очистка при выходе за чанк и подавление поворота рендера SABLE молча не работали. Теперь используется пространство имён из ключа реестра
- 🔧 Высокоскоростные снаряды работают в орудиях, принимающих только ванильные патроны CBC (Mianbao из Create: Fire Control и подобные): флаг «высокая скорость» хранится на снаряде, рецепт с порохом сохраняет исходный патрон, а узкий `@Pseudo`-миксин расширяет зашитый белый список до нашего снаряжённого патрона. Старые патроны тоже подходят
- ⚖️ Высокоскоростные снаряды теперь удваивают и **бронепробитие** (тяжёлый фугасный — итоговое эффективное). Флаг постоянный, одноразово применяется только ускорение на 0-м тике
- 🐛 Тяжёлый фугасный снаряд поддерживает высокую скорость; в `precise_motion` добавлен пропущенный `cbcaddon:heavy_explosive_autocannon`
- 📝 README исправлен
- 📝 Версия повышена до 3.0

## v2.8fix5 — 2026-12-12

**English**
- ✨ The original `cbcaddon:high_velocity_autocannon_cartridge` can now be loaded into the Create: Fire Control Mianbao autocannon as well. A narrowly scoped `@Pseudo` mixin widens that adapter's hard-coded `createbigcannons` namespace whitelist, and only for our own *filled* cartridges; the ammo-box check now also accepts boxes whose contents are vanilla CBC, our filled cartridges, or empty. The mixin is gated by the mixin plugin on `create_fire_control` being loaded and uses `require = 0`, so it is skipped when Fire Control is absent or changes signature
- ⚖️ High-velocity rounds now double **penetration** too, not just muzzle velocity (`getBallisticProperties()` doubles `penetration` and leaves gravity/drag/toughness/deflection/durability mass untouched). Heavy Explosive rounds double their final effective penetration (base + distance bonus)
- 🛡 The high-velocity flag is now persistent; only the speed boost is consumed on tick 0, otherwise the marker would be gone by the time the shell hits something and the doubled penetration would never apply
- 📝 Version bumped to 2.8fix5

**中文**
- ✨ 老的高速弹壳（`cbcaddon:high_velocity_autocannon_cartridge`）现在也能直接装进火控面包炮。新增一个范围极窄的 `@Pseudo` 混入，放宽该适配层写死的 `createbigcannons` 命名空间白名单 —— 只对本模组"已装弹"的弹壳生效；弹药盒判定改为盒内是原版 CBC、本模组已装弹弹壳或空时放行。该混入由混入插件按 `create_fire_control` 是否加载门控，并带 `require = 0`，火控缺席或改签名时自动跳过
- ⚖️ 二倍速弹的**穿透也翻倍**，不再只翻速度（在 `getBallisticProperties()` 里把 `penetration` ×2，重力/阻力/韧性/跳弹/耐久质量都不动）。重爆弹按最终有效穿透（基础值 + 距离加成）翻倍
- 🛡 "高速"标记改为持久标记，只把速度加成保持为第 0 tick 一次性；否则撞击时标记已被清掉，2 倍穿透永远不生效
- 📝 版本号提升至 2.8fix5

**Русский**
- ✨ Старый `cbcaddon:high_velocity_autocannon_cartridge` теперь тоже заряжается в орудие Mianbao из Create: Fire Control. Узкий `@Pseudo`-миксин расширяет зашитый белый список по пространству имён `createbigcannons` — только для наших *снаряженных* патронов; проверка ящика теперь пропускает ящики с ванильными CBC-патронами, нашими снаряжёнными патронами или пустые. Миксин включается плагином только при наличии `create_fire_control` и использует `require = 0`
- ⚖️ Высокоскоростные снаряды теперь удваивают и **бронепробитие**, а не только скорость (`getBallisticProperties()` удваивает `penetration`, гравитация/сопротивление/прочность/рикошет не меняются). Тяжёлый фугасный снаряд удваивает итоговое эффективное пробитие
- 🛡 Флаг «высокая скорость» теперь постоянный, одноразово применяется только ускорение на 0-м тике
- 📝 Версия повышена до 2.8fix5

## v2.8fix4 — 2026-12-12

**English**
- 🐛 Fixed shells fired from SABLE ships flying visibly (and hitting) off the barrel axis. 2.8fix2 made the client packet handlers actually run, and they cancelled `handleMoveEntity`/`handleTeleportEntity`/`handleAddEntity` at HEAD and re-implemented `lerpTo` by hand - but SABLE wraps exactly that `lerpTo` call with `@WrapOperation` to convert between sub-level-local and world space, and the server sends sub-level-local movement packets for entities tracked by a ship. The shells were therefore interpolated in the wrong space; 2.8fix1 had no such symptom because those checks were dead code then. Both client mixins are removed, so SABLE/vanilla handle our projectiles exactly like CBC's own
- 🐛 Fixed high-velocity rounds being rejected by other CBC addons' cannons and ammo boxes. The Create: Fire Control adapter for the Mianbao autocannon hard-codes a namespace whitelist (`createbigcannons` only) for both the cartridge and the ammo box contents, so `cbcaddon:high_velocity_autocannon_cartridge` could never be loaded or fired. The "high velocity" flag now lives on the round itself (CUSTOM_DATA `high_velocity`, same style as `soul_fire`) and the gunpowder upgrade recipe keeps the original cartridge item, so a vanilla `createbigcannons:autocannon_cartridge` filled with our round and upgraded stays a CBC item and works in those cannons - at 2x speed
- 🐛 Heavy Explosive rounds can now be high velocity too (the cartridge's instanceof chain missed them)
- 🐛 Added the missing `cbcaddon:heavy_explosive_autocannon` entry to `ritchiesprojectilelib:precise_motion`
- 📝 Version bumped to 2.8fix4

**中文**
- 🐛 修复 SABLE 船上机炮发射的炮弹明显偏离炮口方向（而且是真偏）。2.8fix2 让客户端包处理真正生效后，它在 `handleMoveEntity`/`handleTeleportEntity`/`handleAddEntity` 的 HEAD 直接 cancel 并手写了一份 `lerpTo`；而 SABLE 正是用 `@WrapOperation` 包住那句 `lerpTo` 做"子关卡局部坐标↔世界坐标"换算的，服务端对被船体跟踪的实体也是按局部坐标发移动包。于是炮弹在错误的空间里插值，从炮口出来就是歪的；2.8fix1 没有这个症状，因为当时那段判定是死代码。现在两个客户端混入已删除，我们的弹体与 CBC 自带弹体走同一条 SABLE/原版路径
- 🐛 修复二倍速弹装不进其它附属机炮/弹药盒。`机械动力：先进火控` 的面包机炮适配层对弹壳和弹药盒内容都写死了 `createbigcannons` 命名空间白名单，`cbcaddon:high_velocity_autocannon_cartridge` 永远装不进去、也永远不发射。现在"二倍速"标记记在**弹头**上（CUSTOM_DATA 的 `high_velocity`，与 `soul_fire` 同一写法），火药升级配方保留原弹壳物品 —— 用 CBC 原版弹壳装我们的弹头再加火药升级，外层仍是 CBC 物品，火控面包炮可正常装盒/开火，速度仍为 2 倍
- 🐛 重爆弹现在也支持二倍速（之前高速弹壳的 instanceof 链漏了它）
- 🐛 `ritchiesprojectilelib:precise_motion` 补上遗漏的 `cbcaddon:heavy_explosive_autocannon`
- 📝 版本号提升至 2.8fix4

**Русский**
- 🐛 Исправлен вылет снарядов мимо оси ствола на кораблях SABLE. В 2.8fix2 клиентские обработчики пакетов начали реально работать и на HEAD отменяли `handleMoveEntity`/`handleTeleportEntity`/`handleAddEntity`, вручную повторяя `lerpTo` — но именно этот вызов SABLE оборачивает через `@WrapOperation`, чтобы пересчитывать координаты между локальным пространством подуровня и миром, а сервер присылает локальные координаты для сущностей, привязанных к кораблю. Снаряды интерполировались в неверном пространстве; в 2.8fix1 симптома не было, потому что эта проверка тогда не работала. Оба клиентских миксина удалены — наши снаряды обрабатываются так же, как снаряды самого CBC
- 🐛 Исправлен отказ приёма высокоскоростных снарядов чужими орудиями и ящиками боеприпасов. Адаптер Mianbao из Create: Fire Control жёстко требует пространство имён `createbigcannons` и для патрона, и для содержимого ящика, поэтому `cbcaddon:high_velocity_autocannon_cartridge` не принимался. Теперь флаг «высокая скорость» хранится на самом снаряде (CUSTOM_DATA `high_velocity`, как `soul_fire`), а рецепт с порохом сохраняет исходный патрон: ванильный `createbigcannons:autocannon_cartridge` с нашим снарядом остаётся предметом CBC и работает в этих орудиях с двойной скоростью
- 🐛 Тяжёлый фугасный снаряд теперь тоже поддерживает высокую скорость
- 🐛 В `ritchiesprojectilelib:precise_motion` добавлен пропущенный `cbcaddon:heavy_explosive_autocannon`
- 📝 Версия повышена до 2.8fix4

## v2.8fix3 — 2026-12-07

**English**
- 🐛 Fixed a kick/disconnect right after joining a world or server: `Internal Exception: java.lang.NullPointerException: Cannot invoke "net.minecraft.world.level.Level.getEntity(int)" because "p_132520_" is null`. The client packet handlers were injected at HEAD, i.e. before vanilla's `PacketUtils.ensureRunningOnSameThread(...)`, so they also ran on the netty thread while the client level was still null (the login packet had not been applied yet) and the exception tore the connection down. They now take over only when already on the client thread with a valid level and otherwise let vanilla re-dispatch the packet, which also stops a packet from being applied twice
- 🐛 Fixed four entity checks that never matched: `EntityType#toShortString()` strips the namespace in 1.21.1 (`entity.cbcaddon.apfsds_autocannon` → `apfsds_autocannon`), so `toShortString().startsWith("cbcaddon:")` was always false. The client spawn/move pose fix, the 20 s self-destruct, the chunk-unload cleanup and the SABLE render-rotation suppression were all silently dead; they now use the registry-key namespace, the same check the proximity fuze already used
- 🛡 Hardening: level/entity null checks in every handler; removed a `@Final` that did not match the real field
- 📝 Version bumped to 2.8fix3

**中文**
- 🐛 修复进存档/进服务器后立刻断线：`Internal Exception: java.lang.NullPointerException: Cannot invoke "net.minecraft.world.level.Level.getEntity(int)" because "p_132520_" is null`。客户端三个包处理注入在 HEAD，也就是原版 `PacketUtils.ensureRunningOnSameThread(...)` 之前，因此也会在 Netty 线程上执行，此时客户端 level 还没被登录包赋值（为 null），异常直接把连接打断。现在只有在"已在客户端线程且 level 有效"时才接管，否则原样放行让原版重新排包，同时也避免了同一个包被应用两次
- 🐛 修复四处从未生效的弹体判定：1.21.1 的 `EntityType#toShortString()` 会去掉命名空间（`entity.cbcaddon.apfsds_autocannon` → `apfsds_autocannon`），所以 `toShortString().startsWith("cbcaddon:")` 恒为 false。客户端出生点/移动插值还原、20 秒自毁、离开已加载区块清除、SABLE 渲染旋转抑制全都是静默死代码；现统一改为读注册表键的命名空间（与近炸引信同一套判定）
- 🛡 加固：每个处理器都加 level/entity 判空；去掉与实际字段不符的 `@Final`
- 📝 版本号提升至 2.8fix3

**Русский**
- 🐛 Исправлено отключение сразу после входа в мир/на сервер: `Internal Exception: java.lang.NullPointerException: Cannot invoke "net.minecraft.world.level.Level.getEntity(int)" because "p_132520_" is null`. Обработчики клиентских пакетов были инжектированы в HEAD, то есть до вызова `PacketUtils.ensureRunningOnSameThread(...)`, поэтому выполнялись ещё в потоке Netty, когда клиентский level ещё null (пакет входа не применён), и исключение рвало соединение. Теперь они срабатывают только в клиентском потоке при валидном level, иначе пакет обрабатывает ванильная логика заново — заодно пакет больше не применяется дважды
- 🐛 Исправлены четыре проверки сущностей, которые никогда не совпадали: в 1.21.1 `EntityType#toShortString()` отбрасывает пространство имён (`entity.cbcaddon.apfsds_autocannon` → `apfsds_autocannon`), поэтому `toShortString().startsWith("cbcaddon:")` всегда было false. Из-за этого молча не работали: коррекция позиции при спавне/движении, самоуничтожение через 20 с, очистка при выгрузке чанка и подавление поворота рендера SABLE. Теперь используется пространство имён из ключа реестра — та же проверка, что у взрывателя
- 🛡 Устойчивость: проверки на null для level/entity в каждом обработчике; убран неверный `@Final`
- 📝 Версия повышена до 2.8fix3

## v2.8fix1 — 2026-10-30

**English**
- 🔧 Fixed the Universal Proximity Fuze never air-bursting: the sensing radius was read straight from `DETONATION_DISTANCE`, which defaults to 1 — a 1-block radius amounts to "direct hit only", so the fuze behaved as if it were not installed. It now never drops below CBC's own proximity-fuze footprint (`proximityFuzeScale × proximityFuzeSpacing`, 7.5 blocks by default) while still honouring a larger player-set distance; if the CBC config cannot be read, the radius falls back to the same 7.5 blocks instead of collapsing to 1
- 🔧 Air-bursts now detonate **on the target** instead of on the shell's own flight path (previously up to `radius` blocks short of it), matching CBC's proximity fuze, so the warhead actually connects
- 🛡 Missile detection now runs first and uses only vanilla classes; the SABLE and Shaolib reflection branches come after it, so a reflection problem can never mask a missile again
- 🛡 Proximity detection no longer relies solely on CBC's `clipAndDamage() → onClip` path: every projectile tick runs a fallback sweep (de-duplicated per tick, no double detonation)
- 🔧 Fixed the fuze never triggering against SABLE structures. Two independent causes: the SABLE class probe only tried the thread-context `ClassLoader` and permanently gave up on failure (SABLE's companion maths jar is a nested `META-INF/jarjar` archive the context loader often cannot see), and structure lookup went through `ServerSubLevelContainer.getContainer`/`getAllSubLevels`, which returns nothing usable in some setups. The probe now tries context → own → SABLE's own loader → CBC's loader → system, and structure lookup goes through `Sable.HELPER.getAllIntersecting(...)` — the very entry CBC's own SABLE compat uses — so no container is needed at all (the container path is kept as a fallback)
- 🔧 The ship a shell was fired from is now excluded (`Sable.HELPER.getContaining` on the muzzle position), and a shell whose segment already starts inside a ship's box is not treated as "approaching". Before this, a deck-mounted autocannon detonated on its own ship at distance 0
- 🔧 Sub-levels whose bounding box is degenerate or implausibly large are ignored instead of producing bogus hits
- ⚖️ Shrapnel round: fragments 40 → 24, spread 0.15 → 0.24. CBC sends 20 block particles, one block-damage hit and one break sound **per fragment impact**, so 40 fragments in a tight cone landing on the same wall face meant roughly 800 particles and 40 hits within 1–2 ticks
- 🔧 Shrapnel round gained a one-shot detonation guard: with `deflection` 0.30 a grazing hit bounces, and every bounce used to burst a fresh full fragment cloud
- 📝 The fuze tooltip shows the effective sensing radius
- 📝 Version bumped to 2.8fix1

**中文**
- 🔧 修复通用近炸引信完全不空爆：感应半径此前直接取 `DETONATION_DISTANCE`，而它默认是 1 —— 1 格半径等于"只有直接命中才起爆"，引信看起来完全没装。现改为不低于 CBC 自带近炸引信的覆盖半宽（`proximityFuzeScale × proximityFuzeSpacing`，默认 7.5 格），玩家把距离调大时以玩家值为准；CBC 配置读不到时也退回同样的 7.5 格，不再退化成 1 格
- 🔧 空爆点改到**目标身上**（此前落在弹体航迹上，最多偏离目标 `radius` 格），与 CBC 自带引信一致，战斗部威力不再白扔
- 🛡 导弹判定提到最前，且只用原版类；SABLE 与 Shaolib 两条反射分支排在它后面，反射出问题也绝不会再屏蔽导弹
- 🛡 近炸判定不再只依赖 CBC 的 `clipAndDamage() → onClip` 链路：弹体每 tick 追加一次兜底扫描（同 tick 去重，不会重复起爆）
- 🔧 修复对 SABLE 结构完全不炸。两个独立成因：一是 SABLE 的类探测只试线程上下文 `ClassLoader`，失败就永久放弃（而 SABLE 的 companion 数学库是 `META-INF/jarjar` 里的嵌套 jar，上下文加载器经常看不见）；二是结构查询走 `ServerSubLevelContainer.getContainer`/`getAllSubLevels`，在部分环境下取不到东西。现在类探测按"上下文 → 本模组 → SABLE 自身 → CBC → 系统"依次尝试，结构查询改用 `Sable.HELPER.getAllIntersecting(...)` —— 正是 CBC 自己 SABLE 兼容层用的入口，不再需要容器（容器路径保留为兜底）
- 🔧 排除"开炮那条船"（用 `Sable.HELPER.getContaining` 判定炮口位置），并且本 tick 起点已经在船体盒内的炮弹不算"接近"。此前甲板上的机炮会以距离 0 对自己船近炸
- 🔧 包围盒退化或尺寸明显不像一条船的子关卡直接忽略，不再产生假命中
- ⚖️ 榴霰弹破片 40 → 24 枚、散布 0.15 → 0.24。CBC 对**每一个**破片落地都要发 20 个方块粒子 + 一次方块破坏 + 一次碎裂音效，40 枚密集锥打在同一个墙面上就是 1~2 tick 内约 800 个粒子、40 次破坏
- 🔧 榴霰弹补上一次性起爆闸：`deflection` 0.30 让掠射命中会弹跳，而此前每弹一次就会再爆一整团破片
- 📝 引信 tooltip 显示实际感应半径
- 📝 版本号提升至 2.8fix1

**Русский**
- 🔧 Исправлено отсутствие воздушного подрыва у универсального неконтактного взрывателя: радиус срабатывания брался напрямую из `DETONATION_DISTANCE` со значением по умолчанию 1 — радиус в 1 блок фактически означает «только прямое попадание», поэтому взрыватель вёл себя так, будто его нет. Теперь радиус не меньше зоны действия штатного взрывателя CBC (`proximityFuzeScale × proximityFuzeSpacing`, по умолчанию 7.5 блока), при этом большее значение, заданное игроком, по-прежнему учитывается; если конфиг CBC прочитать не удаётся, радиус откатывается к тем же 7.5 блока, а не к 1
- 🔧 Воздушный подрыв теперь происходит **на самой цели**, а не на траектории снаряда (раньше — до `radius` блоков до неё), как у штатного взрывателя CBC
- 🛡 Обнаружение ракет теперь выполняется первым и использует только классы ваниллы; ветки отражения для SABLE и Shaolib идут после, поэтому проблема с отражением больше не может скрыть ракету
- 🛡 Обнаружение цели больше не зависит только от цепочки CBC `clipAndDamage() → onClip`: каждый тик снаряда выполняется резервное сканирование (с дедупликацией за тик, без двойного подрыва)
- 🔧 Исправлено отсутствие срабатывания по конструкциям SABLE. Две независимые причины: определение классов SABLE пыталось использовать только контекстный `ClassLoader` потока и при неудаче сдавалось навсегда (математическая библиотека SABLE поставляется вложенным архивом `META-INF/jarjar`, который контекстный загрузчик часто не видит), а поиск конструкций шёл через `ServerSubLevelContainer.getContainer`/`getAllSubLevels`, что в ряде конфигураций ничего не возвращает. Теперь определение классов пробует контекстный → собственный → загрузчик самой SABLE → загрузчик CBC → системный, а поиск конструкций идёт через `Sable.HELPER.getAllIntersecting(...)` — тот самый вход, который использует собственная совместимость CBC с SABLE, поэтому контейнер больше не нужен (путь через контейнер оставлен как резервный)
- 🔧 Корабль, с которого был произведён выстрел, теперь исключается (`Sable.HELPER.getContaining` по позиции дульного среза), а снаряд, чей отрезок уже начинается внутри бокса корабля, не считается «приближающимся». Раньше орудие на палубе срабатывало по своему же кораблю на расстоянии 0
- 🔧 Под-уровни с вырожденным или неправдоподобно большим ограничивающим боксом игнорируются вместо ложных срабатываний
- ⚖️ Шрапнельный снаряд: осколков 40 → 24, разброс 0.15 → 0.24. CBC на **каждое** попадание осколка отправляет 20 частиц блока, одно повреждение блока и один звук разрушения, поэтому 40 осколков узким конусом в одну стену давали около 800 частиц и 40 попаданий за 1–2 тика
- 🔧 Шрапнельный снаряд получил защиту от повторного подрыва: из-за `deflection` 0.30 скользящее попадание даёт рикошет, и раньше каждый рикошет выбрасывал новое полное облако осколков
- 📝 В подсказке предмета показывается фактический радиус срабатывания
- 📝 Версия повышена до 2.8fix1

## v2.8 — 2026-09-28

**English**
- ⚖️ Balance: penetration raised for APFSDS (6 → 9), APHE (5 → 7), SAP (4 → 6) and Heavy Explosive Shell (4 → 6), with toughness and durability mass scaled to match, so the buff applies both with vanilla CBC ballistics and with CBC Terminal Ballistics
- 📝 In-game penetration tooltips updated to the new values
- 📝 Version bumped to 2.8

**中文**
- ⚖️ 平衡性调整：尾翼稳定脱壳穿甲弹（APFSDS）穿深 6 → 9、APHE 穿深 5 → 7、SAP 穿深 4 → 6、重爆弹穿深 4 → 6，韧性与耐久质量同步上调，无论是否安装《终端弹道学》都能生效
- 📝 游戏内穿深悬浮提示同步更新为新数值
- 📝 版本号提升至 2.8

**Русский**
- ⚖️ Баланс: бронепробитие повышено — APFSDS (6 → 9), APHE (5 → 7), SAP (4 → 6) и тяжёлый фугасный снаряд (4 → 6); прочность и масса снаряда масштабированы соответственно, поэтому усиление работает и с обычной баллистикой CBC, и с CBC Terminal Ballistics
- 📝 Подсказки бронепробития в игре обновлены под новые значения
- 📝 Версия повышена до 2.8

## v2.7fix2 — 2026-09-08

**English**
- 🔧 Universal Proximity Fuze now recognizes every Fire Control Eye missile (beam-riding, infrared, aircraft infrared, loitering munition and heavy air-defense) as a valid proximity target. Their `firecontrolcompat:*_tanshe` entity keys previously fell into the Mianbao branch and were filtered out, so the fuze never triggered against them

**中文**
- 🔧 通用近炸引信新增对火控之眼全部导弹（驾束导弹、红外导弹、机载红外导弹、巡飞弹、重型防空导弹）的近炸感应。此前它们的 `firecontrolcompat:*_tanshe` 实体键名会落入面包学分支并被筛除，导致引信对其完全不生效

**Русский**
- 🔧 Универсальный неконтактный взрыватель теперь распознаёт все ракеты Fire Control Eye (лучевые, инфракрасные, авиационные ИК, барражирующие боеприпасы и тяжёлые ЗУР) как цели. Их ключи `firecontrolcompat:*_tanshe` раньше попадали в ветку Mianbao и отбрасывались, поэтому взрыватель на них не срабатывал

## v2.7fix1 — 2026-09-03

**English**
- 🔧 Fixed a dedicated-server crash: the proximity fuze tooltip referenced the client-only `Minecraft` class from `appendHoverText`, which runs on both sides; the sneak check is now gated behind `FMLEnvironment.dist.isClient()` and delegates to a client-only helper, so servers never load client classes

**中文**
- 🔧 修复专用服务器崩溃：近炸引信的物品悬浮提示在两端都会执行，却直接引用了客户端专属的 `Minecraft` 类，导致服务器抛出 `NoClassDefFoundError`；潜行判定现改为 `FMLEnvironment.dist.isClient()` 环境守卫并委托给客户端专用工具类，服务器不再加载任何客户端类

**Русский**
- 🔧 Исправлен краш выделенного сервера: подсказка неконтактного взрывателя обращалась к клиентскому классу `Minecraft` из `appendHoverText`, который выполняется на обеих сторонах; проверка приседания теперь ограничена `FMLEnvironment.dist.isClient()` и делегирована клиентскому помощнику — сервер больше не загружает клиентские классы

## v2.7 — 2026-08-26

**English**
- 🆕 Universal Proximity Fuze now detonates against CBC Military Supplement munitions: the full torpedo family (short/medium/long-range, deepwater, highspeed, reductive, shrapnel and more), HE/APHE rockets (single, dual and loitering), depth charges, and HE/APHE bombs including bouncing bombs — anywhere along their flight path
- 🆕 Universal Proximity Fuze now detects TAOV Weapons' TAU and Hellfire missiles. These are not Minecraft entities but Shaolib non-entity projectiles, so the fuze integrates through a reflective soft dependency: TAOV not installed = zero impact on this mod; installed = in-flight TAU/Hellfire trigger detonation, and missiles embedded in SABLE ship structures are resolved to world coordinates. Detection uses swept segment-to-segment distance, so even high-speed crossing shots fuse reliably
- 🔧 Fixed: entity matching used `EntityType.toShortString()`, which on 1.21.1 strips the namespace — CBCMS torpedoes/depth charges were silently never recognized. Matching now reads canonical registry keys (`BuiltInRegistries.ENTITY_TYPE`), and the Vestalihy / Mianbao branches were rewritten on the same canonical-key basis to prevent the same class of bug
- 🔧 Shaolib reflective class loading now falls back across the thread context / own mod / system class loaders, reducing silent detection failures in different modpack environments

**中文**
- 🆕 通用近炸引信新增对《机械动力火炮：武器拓展》(CBC Military Supplement) 弹药的近炸感应，覆盖其全部弹药谱系：全系列鱼雷（短程/中程/长程/深水/高速/减速/梭鱼/榴霰等 30 余种）、HE/APHE 火箭弹（单发、双联与巡飞弹）、深水炸弹，以及 HE/APHE 航空炸弹与跳弹炸弹。目标飞行路径的任何一段进入引信感应半径即起爆
- 🆕 通用近炸引信新增对 TAOV Weapons 的 TAU 与地狱火导弹的近炸感应。这两种导弹并非 Minecraft 实体，而是 Shaolib 体系的非实体弹，因此采用反射软依赖接入：未安装 TAOV 时对本 mod 零影响；安装后飞行中的 TAU/地狱火会触发近炸，嵌入 SABLE 舰体结构的导弹会换算为世界坐标后参与判定。判定使用弹道扫掠（线段-线段最近距离），高速交错也能可靠起爆
- 🔧 修复 1.21.1 下实体类型匹配失效：`EntityType.toShortString()` 在该版本会剥掉命名空间，导致 CBCMS 鱼雷、深水炸弹等目标此前始终无法被识别。现改为读取注册表规范键名（`BuiltInRegistries.ENTITY_TYPE`）进行命名空间+名称双重匹配，vestalihy、面包学等既有兼容分支也一并按规范键名重写，杜绝同类问题
- 🔧 Shaolib 反射类加载增加多级回退（线程上下文 → 本模组 → 系统类加载器），降低不同整合包环境下的静默失效概率
- 📝 游戏内版本号提升至 2.7；简介页面同步更新引信兼容目标与可选前置说明

**Русский**
- 🆕 Универсальный неконтактный взрыватель теперь срабатывает по боеприпасам CBC Military Supplement: всему семейству торпед (ближние/средние/дальние, глубоководные, скоростные, редуктивные, шрапнельные и др.), ракетам HE/APHE (одиночным, спаренным и барражирующим), глубинным бомбам, а также авиабомбам HE/APHE и прыгающим бомбам — на любом участке траектории
- 🆕 Универсальный неконтактный взрыватель теперь обнаруживает ракеты TAU и Hellfire из TAOV Weapons. Это не сущности Minecraft, а не-сущностные снаряды Shaolib, поэтому интеграция выполнена через рефлексивную мягкую зависимость: без TAOV мод работает без изменений; с TAOV летящие TAU/Hellfire вызывают подрыв, а ракеты, встроенные в SABLE-конструкции, пересчитываются в мировые координаты. Используется заметание траектории (расстояние отрезок-отрезок), надёжно срабатывает даже на высоких скоростях
- 🔧 Исправлено сопоставление типов сущностей: в 1.21.1 `EntityType.toShortString()` отбрасывает пространство имён, из-за чего торпеды и глубинные бомбы CBCMS никогда не распознавались. Теперь используются канонические ключи реестра (`BuiltInRegistries.ENTITY_TYPE`); ветки Vestalihy и Mianbao переписаны на ту же основу
- 🔧 Рефлексивная загрузка классов Shaolib получила многоуровневый фолбэк загрузчиков (контекст потока → собственный → системный), снижая риск тихих отказов в разных сборках
- 📝 Внутриигровая версия повышена до 2.7; страница описания обновлена

## v2.6hotfix1 — 2026-08-23

**English**
- ⚖️ Balance fix: with CBC Terminal Ballistics installed the previous AP penetration nerfs had no effect — CTB's kinetic model is driven by projectile mass (CBC `durability_mass`), and our AP rounds carried 10–50× reference mass, swamping the JSON penetration values
- ⚖️ Rebalanced `durability_mass` to match the nerfed penetration design: APFSDS 100 → 5.0, SAP 30 → 3.5, APHE 25 → 3.5, Heavy Explosive 35 → 3.0 (reference: vanilla CBC AP = 2.0, CBCMW APDS = 3.5); under CTB the steel dart now lands at ~1.4× the CBCMW APDS energy
- 📝 Vanilla (no CTB) pass-through behavior is unchanged (still driven by penetration/toughness); only the previously absurd per-hit block damage scales down

**中文**
- ⚖️ 平衡修复：装有终端弹道学时，此前穿深削弱不生效——CTB 的动能模型以弹体质量（CBC 的 durability_mass）为能量来源，我方穿甲弹质量高达参考弹的 10~50 倍，淹没了 JSON 穿深削弱
- ⚖️ 将 durability_mass 调整到与削弱后穿深匹配：APFSDS 100→5.0、SAP 30→3.5、APHE 25→3.5、重爆弹 35→3.0（参考：原版 CBC AP=2.0，CBCMW APDS=3.5）；弹道学下钢针动能约为 CBCMW APDS 的 1.4 倍
- 📝 无弹道学时原版穿透判定不变（仍由穿深/韧性决定），仅修正了此前质量过大导致的超量方块破坏

**Русский**
- ⚖️ Баланс: при установленном CBC Terminal Ballistics прежние ослабления пробития не работали — кинетическая модель CTB использует массу снаряда (durability_mass из CBC) как источник энергии, а наши бронебойные снаряды имели массу в 10–50 раз больше эталона, полностью перекрывая ослабление из JSON
- ⚖️ durability_mass приведён в соответствие ослабленному пробитию: APFSDS 100 → 5.0, SAP 30 → 3.5, APHE 25 → 3.5, тяжёлый фугас 35 → 3.0 (эталоны: CBC AP = 2.0, CBCMW APDS = 3.5); под CTB кинетическая энергия стрелы ≈ 1.4× APDS из CBCMW
- 📝 Без CTB логика пробития ванили не изменилась (по-прежнему определяется пробитием/прочностью); скорректирован только избыточный урон блокам от ранее завышенной массы
## v2.6 — 2026-08-23

**English**
- 🆕 Self-destruct: cbcaddon projectiles that stay airborne for 20 seconds are silently discarded (no explosion, no debris)
- 🆕 Out-of-chunk cleanup: airborne projectiles are removed as soon as they leave loaded chunks, and airborne projectiles are discarded when their chunk unloads — frozen projectiles no longer linger or reappear
- 🔧 Fixed: the chunk-unload handler previously lived in the mixin package, which crashed mod construction (IllegalClassLoadError → chain-crash of the whole mod state); moved to a plain package

**中文**
- 🆕 自毁机制：本 mod 弹体飞行满 20 秒后静默消失（直接删除，不爆炸、无残骸）
- 🆕 区块外清理：飞行中飞出已加载区块立即删除；区块卸载时清除其中仍在飞行的弹体（不再冻结残留、不再随区块加载复现）
- 🔧 修复：区块卸载监听器此前位于 mixin 专属包，导致 mod 构造崩溃（IllegalClassLoadError → 全模组状态连锁崩溃）；已移至普通包

**Русский**
- 🆕 Самоликвидация: снаряды cbcaddon, находящиеся в полёте 20 секунд, бесшумно удаляются (без взрыва и обломков)
- 🆕 Очистка вне чанков: летящие снаряды удаляются сразу после выхода из загруженных чанков; при выгрузке чанка летящие снаряды в нём удаляются (не зависают и не появляются вновь)
- 🔧 Исправлено: обработчик выгрузки чанка находился в mixin-пакете, что ломало конструкцию мода (IllegalClassLoadError → каскадный сбой состояния всех модов); перенесён в обычный пакет
## v2.5hotfix5 — 2026-08-21

**English**
- 🔧 Fixed: Universal Proximity Fuze failed to detonate on mianbao missiles in multiplayer — added an explicit mianbaos_modernwarfare entity whitelist (missile / rocket / AGM / JDAM projectiles)
- 🎯 Proximity check upgraded from point-vs-segment to segment-vs-segment, rebuilding each missile's tick path from its own velocity — fast missiles no longer slip between ticks (tunneling)

**中文**
- 🔧 修复：多人下通用近炸引信无法被面包学导弹引爆 — 新增 mianbaos_modernwarfare 实体白名单（missile / rocket / agm_ / jdam 弹射物）
- 🎯 近炸判定由"点对线段"升级为"线段对线段"（按导弹自身速度重建本 tick 飞行路径），修复高速导弹两帧之间隧穿漏判

**Русский**
- 🔧 Исправлено: универсальный неконтактный взрыватель не срабатывал по ракетам mianbao в мультиплеере — добавлен явный белый список сущностей mianbaos_modernwarfare (missile / rocket / agm_ / jdam)
- 🎯 Проверка близости улучшена с «точка-отрезок» до «отрезок-отрезок» (путь ракеты за тик восстанавливается по её скорости) — быстрые ракеты больше не проскакивают между тиками
## v2.5hotfix4 — 2026-08-19

**English**
- ⚖️ Balance: nerfed all kinetic AP warheads in sync — APHE 10/5 → 5/2.5, SAP 8/4 → 4/2, Heavy Explosive 7/3 → 4/2 (still above the CBCMW 3/1 baseline)
- ⚖️ Balance: APFSDS steel dart penetration 120/60 → 6/3 with a small final callback (slightly stronger than CBCMW APDS 3/1)

**中文**
- ⚖️ 平衡：同步削弱动能穿甲弹头 — APHE 10/5 → 5/2.5，SAP 8/4 → 4/2，重爆弹 7/3 → 4/2（仍强于 CBCMW 3/1 基线）
- ⚖️ 平衡：钢针(APFSDS)穿深 120/60 下调至 6/3，末尾小幅回调，略强于 CBCMW APDS（3/1）

**Русский**
- ⚖️ Баланс: синхронно ослаблены кинетические бронебойные боеприпасы — APHE 10/5 → 5/2.5, SAP 8/4 → 4/2, тяжёлый фугас 7/3 → 4/2 (всё ещё выше базовой линии CBCMW 3/1)
- ⚖️ Баланс: APFSDS-стрела — пробитие 120/60 снижено до 6/3 с небольшим финальным откатом (немного сильнее APDS из CBCMW 3/1)

## v2.5hotfix2 — 2026-08-18

**English**
- 🔧 Fixed: projectiles visibly spinning/rotating in flight again — projectile orientation now resyncs to the actual velocity every tick (restored the orientation sync removed during the terminal-ballistics refactor)

**中文**
- 🔧 修复：炮弹再次出现旋转着飞出的视觉问题 — 弹体朝向每 tick 与真实速度方向同步（恢复终端弹道学重构中移除的朝向同步代码）

**Русский**
- 🔧 Исправлено: снаряды снова визуально вращались в полёте — ориентация снаряда теперь каждый тик синхронизируется с фактическим вектором скорости (восстановлена синхронизация, удалённая при рефакторинге терминальной баллистики)

## v2.5hotfix — 2026-08-18

**English**
- 🔧 Added an in-game item description for the Universal Proximity Fuze — the tooltip now always shows a function summary, hold Shift for the detonation distance

**中文**
- 🔧 通用近炸引信新增游戏内物品描述 — 提示栏常驻显示功能简介，按住 Shift 显示当前近炸距离

**Русский**
- 🔧 Добавлено игровое описание универсального неконтактного взрывателя — в подсказке всегда видно описание функции, Shift показывает радиус подрыва

## v2.5 — 2026-08-17

**English**
- 🆕 New: Universal Proximity Fuze — stackable; right-click opens CBC's fuze GUI to set the detonation distance; hold Shift to view the current distance
- 🎯 Proximity detonation against SABLE structures (sublevel bounds detection)
- 🚀 Proximity detonation against in-flight missiles — vestalihy PTUR / TOW / PTUR-Jet / Malytka, plus any entity whose type name contains "missile" or "rocket" (e.g. mianbao missiles)
- 🔧 Fixed: crash when opening the fuze distance GUI
- 🌐 Removed in-game en_us / ru_ru translations (Chinese only in-game); multilingual text is kept for the changelog

**中文**
- 🆕 新增：通用近炸引信 — 可堆叠，右键打开 CBC 同款调距界面设置近炸距离，按住 Shift 查看当前距离
- 🎯 对 SABLE 结构近炸（检测副等级结构边界盒）
- 🚀 对飞行中导弹近炸 — vestalihy 的 PTUR / TOW / PTUR-Jet / Malytka，以及类型名包含 missile / rocket 的实体（如面包学的导弹）
- 🔧 修复：打开引信调距界面闪退
- 🌐 移除游戏内 en_us / ru_ru 语言文件（游戏内仅中文），多语言仅用于日志

**Русский**
- 🆕 Новое: универсальный неконтактный взрыватель — стакается; ПКМ открывает меню радиуса подрыва (как у CBC), Shift показывает текущий радиус
- 🎯 Подрыв у SABLE-структур (по границам суб-уровней)
- 🚀 Подрыв у летящих ракет — vestalihy PTUR / TOW / PTUR-Jet / Malytka, а также сущности с "missile" / "rocket" в имени типа (например, ракеты mianbao)
- 🔧 Исправлено: вылет при открытии меню радиуса взрывателя
- 🌐 Убраны игровые переводы en_us / ru_ru (в игре только китайский); мультиязычность — только в журнале изменений

## v2.4 — 2026-08-16
- 🎨 美术2.0：全部弹头/装置贴图更新为 32×32 像素画 — APFSDS、APHE、SAP、榴霰弹、铝热剂弹头、多用途榴弹、低速破片榴弹、烟雾药水弹、重爆弹、灵魂火装置

## v2.3 — 2026-08-13
- ⚖️ 平衡：全系穿甲弹穿深进一步下调 — APFSDS 240/120 → 120/60；APHE 16/8 → 10/5；SAP 11/6 → 8/4；重爆弹 10/6 → 7/3（仍明显强于 CBCMW 3/1 基线），物品提示显示值同步更新
- 🆕 重爆弹：穿深随飞行距离增长 — 每飞行 4 格 +1 穿深（上限 +10），韧度每 8 格 +1（上限 +5），飞行 40 格达到峰值，与离膛加速机制同款封顶
- ⚖️ 平衡：APHE/SAP/重爆弹爆炸威力下调 — 对实体 6.0 → 4.5，对方块 4.0 → 3.0
- ⚖️ 平衡：铝热剂弹头方块挖掘概率 100% → 33%
- 🔧 修复：装药弹引爆后弹体立即移除，避免二次爆炸

## v2.2hotfix1 — 2026-08-13
- 🔧 修复：重爆弹命中后不爆炸（终端弹道学会判定为穿透导致打穿目标；现改为命中即引爆，无需引信）
- 🆕 重爆弹新增自带尾迹（火焰+烟雾粒子）
## v2.2 — 2026-08-13
- 🆕 新增重爆弹 — 离膛后持续加速至最高速度（5.0格/tick），命中后引发APHE式大威力爆炸，穿深18，支持高速机炮弹药
- 🆕 多功能榴弹重做为HEAT行为 — 继承CBC现代战争的HEAP破甲弹（小规模金属射流+锥形破片，威力/规模/穿甲较原版更小）
- 🆕 新增前置依赖：CBC Modern Warfare 0.0.6+
- 🔧 修复多语言文件JSON缺失逗号问题
## v2.1hotfix3 — 2026-08-12
- 🔧 修复：恢复所有弹头属性硬编码覆写(getProjectileMass/getBallisticProperties/getDamageProperties)，确保终端弹道学正确读取弹头质量、穿深、韧性数据
- 🔧 修复：APFSDS钢针穿深500/韧性250/质量100，APHE穿深28/韧性14/质量25，SAP穿深20/韧性10/质量30
- 🔧 所有弹头类型（APFSDS/APHE/SAP/榴霰弹/铝热剂/多用途/破片榴弹/烟雾药水弹/子弹药）均已添加属性覆写

## v2.1 — 2026-08-11
- 🆕 新增低速破片榴弹 — 8枚子弹药，碰撞5tick引爆，全向抛射，对生物巨量伤害，不可用于高速弹药
- 🆕 新增烟雾/药水弹 — 无药水时产生烟雾云团，合成滞留药水后产生药水云团，不可装灵魂火
- 🔧 修复：烟雾弹和破片榴弹被排除在灵魂火装置合成之外
- 🔧 修复：高速机炮弹药装配禁用破片榴弹
- 🔧 修复：创造物品栏mod消失问题（JAR缺少class文件）
- 🔧 修复：1.02版本中文内容乱码

## v2.0 — 2026-08-10
- ⚖️ 平衡：钢针(APFSDS)穿深 300→60，韧性 80→40，伤害 40→30
- ⚖️ 增强：灵魂火装置伤害 15%→25%，火焰范围 1格→3×3×3
- ~~引信控制器~~ — v1.09已删除
- ~~智能引信~~ — v1.09已删除

## v1.06 — 2026-08-10
- 🆕 新增多用途榴弹

## v1.05 — 2026-08-09
- 🆕 新增铝热剂弹头、灵魂火装置

## v1.04 — 2026-08-08
- 🆕 新增高速机炮弹药

## v1.03 — 2026-08-08
- 🔧 修复 APFSDS 穿深丢失

## v1.02 — 2026-08-08
- 🔧 修复：SAP和APHE出膛即爆、引信组装问题

## v1.01 — 2026-08-08
- 🔧 修复：弹射物丢失问题
- 机炮弹药命名格式：[弹射物：弹头名称]

## v1.00beta — 2026-08-07
- 🎉 初始版本
