package mindustryX.bundles

import arc.util.Strings
import mindustryX.VarsX

internal object UiTextBundleRu : UiTextBundle {
    override fun mdtxReport(): String = "Сообщить о проблеме"
    override fun mdtxQqLink(): String = "Группа QQ"
    override fun modsRecommendTitle(): String = "[accent]MdtX[] — список рекомендуемых модов"
    override fun modsRecommendInfo(): String = "Подобранные моды"
    override fun modsRecommendLastUpdated(value: String): String = "Обновление списка рекомендаций: $value"
    override fun modsRecommendModName(value: String): String = "Мод: $value"
    override fun modsRecommendModAuthor(value: String): String = "Автор: $value"
    override fun modsRecommendModMinGameVersion(value: String): String = "Мин. поддерживаемая версия игры: $value"
    override fun modsRecommendModLastUpdated(value: String): String = "Последнее обновление: $value"
    override fun modsRecommendModStars(value: String): String = "Звёзды на GitHub: $value"
    override fun mdtxShareItem(name: String, stock: String, production: String): String = "$name: запас $stock, производство $production/с"
    override fun mdtxShareUnit(name: String, count: String, limit: Int): String = "$name: количество $count, лимит $limit"
    override fun itemSelectionHeight(value: Int): String = "$value строк"
    override fun itemSelectionWidth(value: Int): String = "$value столбцов"
    override fun javaWarnLog(javaVersion: String): String =
        "Версия Java $javaVersion слишком старая и не поддерживается. Используйте Java 17+ для запуска MindustryX."

    override fun javaWarnDialog(javaVersion: String): String =
        "Версия Java $javaVersion слишком старая и не поддерживается.\n[grey]Это предупреждение нельзя отключить; обновите Java."

    override fun windowTitle(version: String, enabledMods: Int, totalMods: Int, width: Int, height: Int): String =
        "MindustryX | Версия $version | модов включено $enabledMods/$totalMods | ${width}x$height"

    override fun currentVersion(version: String): String = "Текущая версия: $version"
    override fun newVersion(version: String): String = "[green]Найдена новая версия[]: $version"
    override fun loadMap(mapName: String): String = "Загрузка карты: $mapName"
    override fun introduction(description: String): String = "Описание: $description"
    override fun waveEvent(wave: Int, detail: String): String = "Волна: $wave | $detail"
    override fun exportHeader(version: String): String = "[MDTX-$version] Экспорт истории чата из игры"
    override fun exportMap(mapName: String, mode: String): String = "*** Текущая карта: $mapName (режим: $mode)\n"
    override fun currentWave(wave: Int): String = "*** Текущая волна: $wave"
    override fun exportCount(count: Int): String = "Успешно выбрано записей: $count:\n"
    override fun copiedMemory(value: Double): String = "[cyan]Память скопирована[white]\n $value"
    override fun copiedVariableNameHint(value: String): String = "Имя переменной скопировано\n$value"
    override fun copiedVariableAttributesHint(value: String): String = "Атрибуты переменной скопированы\n$value"
    override fun copiedPrintBufferHint(value: String): String = "Буфер вывода скопирован\n$value"
    override fun failedReadImage(error: Throwable): String = "Не удалось прочитать изображение, попробуйте другое\n${error.message ?: error}"
    override fun invalidBackgroundImage(path: String): String = "Некорректное фоновое изображение: $path"
    override fun savedBlueprint(name: String): String = "Схема сохранена: $name"
    override fun fpsLockOff(gameSpeed: Float): String = "Фиксация FPS выключена \nТекущая скорость игры: ${gameSpeed}x"
    override fun currentGameSpeed(gameSpeed: Float): String = "Текущая скорость игры: ${gameSpeed}x"
    override fun fpsLockEnabled(targetFps: Int): String = "Фиксация FPS включена \nТекущая фиксация FPS: $targetFps"
    override fun fpsLockCurrent(targetFps: Int): String = "Текущая фиксация FPS: $targetFps"
    override fun currentMap(mapName: String): String = "Текущая карта: $mapName"
    override fun worldProcessorSummary(processors: Int, instructions: Int, chars: Int): String =
        "На карте $processors мировых процессоров, $instructions строк инструкций и $chars символов."

    override fun recording(path: String): String = "Запись: $path"
    override fun coordinateDistance(x: Int, y: Int, distance: Int): String = "$x,$y\nРасстояние: $distance"
    override fun atPlayer(playerName: String?): String = "<AT> пнул ${playerName ?: ""}[white], чтобы тот проверил сообщения."
    override fun atNoticeFrom(senderName: String): String = "[gold]Вас пнул [white]$senderName[gold]! Проверьте окно сообщений."
    override fun waveContains(ground: Int, air: Int): String = "Содержит (наземных x$ground, воздушных x$air):"
    override fun waveTitle(wave: Int): String = "Волна $wave"
    override fun waveEta(remainingWaves: Int, eta: String): String = "(через $remainingWaves волн, $eta)"
    override fun shieldCapacity(max: String, radius: String, recovery: String, cooldown: String): String =
        "[lightgray]${max} ёмкость щита[accent]~[]${radius} клеток[accent]~[]${recovery} восстановление[accent]~[]${cooldown}с перезарядка"

    override fun liquidExplode(total: String, liquidName: String, liquidEmoji: String, radius: String): String =
        "[lightgray]Всего ${total}${liquidName}${liquidEmoji}[accent]~[]радиус ${radius} клеток"

    override fun liquidRegen(absorb: String, liquidName: String, liquidEmoji: String, heal: String, maxHeal: String): String =
        "[lightgray]Каждая клетка поглощает ${absorb}/с${liquidName}${liquidEmoji}[accent]~[]лечит ${heal}/с[accent]~[]до ${maxHeal}/с"

    override fun lightning(probability: String, damage: String, length: String, speed: String): String =
        "[lightgray]Молния: шанс $probability[accent]~[]${damage} урона[accent]~[]длина $length, скорость ${speed}x"

    override fun durationTiles(seconds: String, tiles: String): String = "[lightgray]${seconds}с[accent]~[]${tiles} клеток"
    override fun refreshInterval(value: Int): String = "Интервал обновления $value"
    override fun zoomScale(scale: String): String = "Масштаб: x$scale"
    override fun teamRange(teamId: Int): String = "Команда: $teamId~${teamId + 9}"
    override fun copiedSuccessfully(text: String): String = "Скопировано: $text"
    override fun builtInDisplayName(name: String): String = "[Встроенный]$name"
    override fun playbackVersion(value: String): String = "Версия записи:$value"
    override fun replayCreationTime(value: String): String = "Время создания записи:$value"
    override fun serverIp(value: String): String = "IP сервера:$value"
    override fun playerName(value: String): String = "Имя игрока:$value"
    override fun packetCount(value: Int): String = "Пакетов:$value"
    override fun playbackLength(value: String): String = "Длительность записи:$value"
    override fun sizeWithDimensions(width: String, height: String): String = "Размер:$width\uE815$height"
    override fun tiles(value: Number): String = "$value клеток"
    override fun tilesOrOff(value: Int): String = if (value > 0) "$value клеток" else "Выкл"
    override fun percentOrOff(value: Int): String = if (value > 0) "$value%" else "Выкл"
    override fun hpOrAll(value: Int): String = if (value > 0) "$value[red]HP" else "Показывать все"
    override fun radarSpeedMode(value: Int): String = when (value) {
        0 -> "Выкл"
        30 -> "Мгновенно"
        else -> "[lightgray]x[white]" + Strings.autoFixed(value * 0.2f, 1) + " скорость сканирования"
    }

    override fun radarSizeMode(value: Int): String = if (value == 0) "Фиксированный размер" else "[lightgray]x[white]" + Strings.autoFixed(value * 0.1f, 1) + "x"

    override fun turretShowRangeMode(value: Int): String = when (value) {
        0 -> "Off"
        1 -> "Только по земле"
        2 -> "Только по воздуху"
        3 -> "Все"
        else -> ""
    }

    override fun unitWeaponRangeMode(value: Int): String = when (value) {
        0 -> "Off"
        30 -> "Всегда"
        else -> "$value tiles"
    }

    override fun unitTargetTypeMode(value: Int): String = when (value) {
        0 -> "Off"
        1 -> "Кольцо"
        2 -> "Атака"
        3 -> "Атака (без рамки)"
        4 -> "Кольцо+крест"
        5 -> "Крест"
        else -> value.toString()
    }

    override fun superUnitEffectMode(value: Int): String = when (value) {
        0 -> "Off"
        1 -> "Уникальный"
        2 -> "Все игроки"
        else -> value.toString()
    }

    override fun toggleState(label: String, state: String): String = "$label: $state"
    override fun shareSchematic(name: String, playerName: String?, requirements: String, powerInfo: String, link: String?, code: String): String = buildString {
        val who = playerName ?: ""
        val linkText = link ?: "x"
        appendLine("Это запись обмена из MDTX-${VarsX.version}")
        appendLine("Название схемы: $name")
        appendLine("Поделился: $who")
        appendLine("Стоимость схемы: $requirements")
        appendLine("Энергия: $powerInfo")
        appendLine("Ссылка на код схемы: $linkText")
        if (code.length < 3500) {
            append("Код схемы:\n").append(code)
        } else {
            append("Код схемы слишком длинный, откройте по ссылке")
        }
    }
    override fun kotlinModName(): String = "Стандартная библиотека Kotlin"
    override fun confirmDeleteFile(filename: String): String = "Удалить файл?\n$filename"
    override fun fileNotFound(filename: String): String = "Файл не найден: $filename" 

    override fun simple(key: String): String = zhToRu[key] ?: key
    override val labelsResFile: String get() = "labels_en"

    private val zhToRu = hashMapOf(
        "\n[white]分走了单位:" to "\n[white] забрал единицы:",
        "<永久状态>" to "<Постоянный статус>",
        "<瞬间状态>" to "<Временный статус>",
        ">> 雷达扫描中 <<" to ">> Сканирование радара <<",
        "ARC-AI设定器" to "ARC — настройка ИИ",
        "ARC-中央监控室" to "ARC — центр сообщений",
        "ARC-矿物统计" to "ARC — статистика руд",
        "Kotlin语言标准库" to "Стандартная библиотека Kotlin",
        "TIP: 所有包含处理器的蓝图" to "TIP: Все схемы, содержащие процессоры",
        "UI图标大全" to "Все иконки UI",
        "[accent]建速" to "[accent]Скор. стр-ва",
        "[acid]血量" to "[acid]ОЗ",
        "[cyan]标记模式,点击屏幕标记." to "[cyan]Режим меток: нажмите на экран, чтобы поставить метку.",
        "[cyan]移速" to "[cyan]Скор. движ.",
        "[green]点击屏幕返回" to "[green]Нажмите на экран, чтобы вернуться",
        "[green]点击屏幕采集坐标" to "[green]Нажмите на экран, чтобы взять координаты",
        "[orange]你被戳了一下，请注意查看信息框哦~" to "[orange]Вас пнули. Проверьте окно сообщений~",
        "[orange]已更新编辑的逻辑！" to "[orange]Отредактированная логика обновлена!",
        "[orange]生成的单位会飞起来" to "[orange]созданные единицы будут летать",
        "[orange]生成！" to "[orange]создано!",
        "[orange]警告：图片可能过大，请尝试压缩图片" to "[orange]Внимание: изображение слишком большое, попробуйте сжать его",
        "[purple]阻力" to "[purple]Сопротивление",
        "[red]伤害" to "[red]Урон",
        "[red]当前单位不可建筑" to "[red]Текущая единица не может строить",
        "[red]血量：" to "[red]ОЗ:",
        "[red]这是一个作弊功能[]\n快速跳转到目标波次(不刷兵)" to "[red]Это чит-функция[]\nБыстрый переход к целевой волне (без спавна врагов)",
        "[teal]装甲" to "[teal]Броня",
        "[violet]攻速" to "[violet]Скор. атаки",
        "[white]法" to "[white]С",
        "[yellow]建筑过多，避免卡顿，仅保留前1000个规划" to "[yellow]Слишком много построек, оставлены только первые 1000 планов во избежание лагов.",
        "[yellow]当前无权编辑，仅供查阅" to "[yellow]Нет прав на редактирование, только просмотр.",
        "[yellow]当前选中物品为空，请在物品栏选中建筑" to "[yellow]Ничего не выбрано; выберите блок в инвентаре.",
        "[yellow]护盾：" to "[yellow]Щит:",
        "[yellow]添加新指令前，请先保存编辑的指令" to "[yellow]Перед добавлением новой инструкции сохраните отредактированную.",
        "arc-图片转换器" to "ARC — конвертер изображений",
        "minerAI-矿物筛选器" to "ИИ добычи — фильтр руд",
        "ui大全" to "UI-инструменты",
        "一键装填" to "Автозаполнение",
        "上传失败，再重试一下？" to "Загрузка не удалась, попробовать ещё раз?",
        "丢下载荷" to "Сбросить груз",
        "中央监控室" to "Центр сообщений",
        "事件~波次" to "Событие~Волна",
        "事件~载入地图" to "Событие~Загрузка карты",
        "从蓝图中选择代码" to "Извлечь код из схемы",
        "你已是最新版本，不需要更新！" to "У вас уже последняя версия, обновление не требуется!",
        "保护AI" to "ИИ-защитник",
        "信" to "И",
        "信息板全显示" to "Показать все сообщения",
        "修复AI" to "ИИ-ремонтник",
        "像素画" to "Пиксель-арт",
        "允许的范围：2~9999" to "Допустимый диапазон: 2~9999",
        "克隆" to "Клонировать",
        "当前单位不能克隆：会生成非法单位并导致崩溃" to "Нельзя клонировать текущую единицу: это создаст недопустимую единицу и приведёт к вылету.",
        "全局检查" to "Глобальная проверка",
        "全部显示" to "Показать все",
        "关闭" to "Выкл",
        "兵" to "Ю",
        "兵种显示" to "Отображение единиц",
        "分享单位数量" to "Поделиться количеством единиц",
        "分享库存情况" to "Поделиться состоянием склада",
        "分享波次信息" to "Поделиться информацией о волне",
        "分享电力情况" to "Поделиться состоянием энергии",
        "分享者：" to "Поделился:",
        "创世神" to "Режим бога",
        "创建回放出错!" to "Ошибка создания повтора!",
        "前缀添加/t" to "Добавить префикс /t",
        "加载回放文件" to "Загрузить файл повтора",
        "单位工厂" to "Фабрика единиц",
        "单位工厂-X" to "Фабрика единиц-X",
        "单位：" to "Единица:",
        "原始大小" to "Исходный размер",
        "原版" to "Оригинал",
        "发布说明" to "Примечания к выпуску",
        "受不了，直接投降？" to "Сдаёмся?",
        "变动闪烁" to "Подсветка изменений",
        "变量变动闪烁" to "Подсветка при изменении переменной",
        "变量自动更新" to "Автообновление переменных",
        "只显示建筑状态" to "Показывать только состояние зданий",
        "同步一波" to "Синхронизировать волну",
        "名称" to "Название",
        "回放统计" to "Статистика повтора",
        "回放文件不存在" to "Файл повтора не найден",
        "回放管理器" to "Менеджер повторов",
        "时间线" to "Таймлайн",
        "位置" to "Позиция",
        "录制者" to "Записал",
        "创建时间" to "Создан",
        "类型" to "Тип",
        "次数" to "Кол-во",
        "字节" to "Байты",
        "停止回放" to "Остановить повтор",
        "输入无效" to "Неверный ввод",
        "跳转" to "Перейти",
        "跳转到(秒)" to "Перейти к (сек)",
        "加载外部回放" to "Загрузить внешний повтор",
        "搜索回放" to "Поиск повторов",
        "没有可管理的回放文件" to "Нет файлов повторов",
        "没有匹配的回放文件" to "Подходящих повторов нет",
        "读取回放头信息中..." to "Чтение заголовка повтора...",
        "无法读取回放头信息" to "Не удалось прочитать заголовок повтора",
        "修改时间" to "Изменён",
        "文件大小" to "Размер",
        "录制时间" to "Записано",
        "玩家" to "Игрок",
        "服务器" to "Сервер",
        "版本" to "Версия",
        "确认删除回放文件?" to "Удалить файл повтора?",
        "删除回放文件失败" to "Не удалось удалить файл повтора",
        "图标" to "Иконка",
        "在建造列表加入被摧毁建筑" to "Добавлять разрушенные здания в очередь строительства",
        "在目标点附近的这个范围内随机生成" to "Случайно создавать в этом радиусе около целевой точки",
        "地形蓝图" to "Схема ландшафта",
        "块" to "Б",
        "基础对比" to "Базовое",
        "填满核心的所有资源" to "Заполнить ядро всеми ресурсами",
        "墙" to "С",
        "墙体阴影显示" to "Тени стен",
        "子弹显示" to "Отображение снарядов",
        "导出" to "Экспорт",
        "导出聊天记录" to "Экспорт истории чата",
        "将时间流速加快到两倍" to "Ускорить время в 2 раза",
        "将时间流速放慢到一半" to "Замедлить время в 2 раза",
        "小地图显示" to "Миникарта",
        "已保存至剪贴板" to "Сохранено в буфер обмена",
        "已导出本条聊天记录" to "Эта запись чата скопирована",
        "已暂停" to "Пауза",
        "已移除逻辑视角锁定" to "Привязка камеры к логике снята",
        "已继续游戏" to "Игра продолжена",
        "帧率模拟" to "Симуляция FPS",
        "平方对比" to "Квадратичное",
        "序号" to "№",
        "建筑显示" to "Отображение зданий",
        "建筑：" to "Здания:",
        "建造区域" to "Зона строительства",
        "开关" to "Переключить",
        "开关自己队的无限火力" to "Переключить читы своей команды",
        "开启" to "Вкл",
        "弹" to "Сн",
        "强制助推" to "Принудительное ускорение",
        "强制跳波" to "Принудительный пропуск волн",
        "当前不可用的面板:" to "Сейчас недоступные панели:",
        "当前选定区域为空，请通过F规划区域" to "Выделенная область пуста. Спланируйте область клавишей F.",
        "录制出错!" to "Ошибка записи!",
        "录制结束" to "Запись завершена",
        "恢复原速" to "Вернуть обычную скорость",
        "恢复当前波次" to "Восстановить текущую волну",
        "战争迷雾" to "Туман войны",
        "打开发布页面" to "Открыть страницу релиза",
        "打开回放文件" to "Открыть файл повтора",
        "扫" to "Ск",
        "扫描模式" to "Режим сканирования",
        "指令" to "Команда",
        "指挥模式" to "Режим командования",
        "捡起载荷" to "Поднять груз",
        "携带物品:" to "Переносит предметы:",
        "放置/替换" to "Разместить/Заменить",
        "效" to "Эф",
        "无限制" to "Без ограничений",
        "无限火力" to "Читы",
        "显示名" to "Отображаемое имя",
        "显示并允许建造所有物品" to "Открыть и разрешить все блоки",
        "暂停建造" to "Приостановить строительство",
        "暂停时间" to "Остановить время",
        "暂停逻辑(游戏)运行" to "Приостановить логику (игру)",
        "暂存区" to "Буфер",
        "更多队伍选择" to "Больше команд",
        "更新编辑的逻辑" to "Обновить отредактированную логику",
        "最大储存聊天记录(过高可能导致卡顿)：" to "Максимум записей чата (слишком много может вызвать лаги):",
        "服务器信息" to "Сообщение сервера",
        "服务器信息版" to "Инфопанель сервера",
        "未加载回放!" to "Повтор не загружен!",
        "未输入指令" to "Команда не введена",
        "查找方块" to "Найти блоки",
        "查看录制信息" to "Информация о записи",
        "标记~坐标" to "Метка~Координаты",
        "标记~玩家" to "Метка~Игрок",
        "标记当前任务" to "Отметить задачу",
        "标记地图位置" to "Отметить точку на карте",
        "格" to "кл.",
        "检查更新失败，请稍后再试" to "Не удалось проверить обновления.\nПопробуйте позже.",
        "未找到适用于当前平台的更新包" to "Пакет обновления для текущей платформы не найден.",
        "正式版" to "Стабильные релизы",
        "沙漏：" to "Песочные часы:",
        "沙盒" to "Песочница",
        "法国军礼" to "Голосование за сдачу",
        "波次信息" to "Инфо о волне",
        "波次设定" to "Настройка волн",
        "消息(@js 开头为脚本)" to "Сообщение (@js в начале — скрипт)",
        "液体" to "Жидкости",
        "添加队伍" to "Добавить команду",
        "添加面板" to "Добавить панель",
        "清空" to "Очистить",
        "清空核心的所有资源" to "Очистить все ресурсы ядра",
        "版" to "В",
        "物品" to "Предметы",
        "特效大全" to "Все эффекты",
        "特效显示" to "Отображение эффектов",
        "玩家建造区" to "Зона строительства игроков",
        "生成位置:" to "Точка спавна:",
        "生成数量:" to "Количество:",
        "生成范围：" to "Радиус спавна:",
        "朝向" to "Направление:",
        "生成队伍:" to "Команда спавна:",
        "电力：" to "Энергия:",
        "画板" to "Холст",
        "画板++" to "Холст++",
        "瞬间完成" to "Мгновенно",
        "矿机AI" to "ИИ добычи",
        "矿物信息" to "Инфо о рудах",
        "矿物矿(地表/墙矿)" to "Руды (поверхность/стены)",
        "碰撞箱显示" to "Хитбоксы",
        "秒" to "сек",
        "移除逻辑锁定" to "Снять привязку логики",
        "箱" to "Х",
        "编辑器" to "Редактор",
        "缩放" to "Масштаб",
        "缩放: " to "Масштаб: ",
        "缩放:  " to "Масштаб:  ",
        "缩放后大小" to "Размер после масштабирования",
        "聊天" to "Чат",
        "消息超过聊天长度限制" to "Сообщение превышает лимит длины чата",
        "自动下载更新" to "Скачать и установить обновление",
        "自动保存为蓝图" to "Автоматически сохранять как схему",
        "自动刷新变量" to "Автоматически обновлять переменные",
        "自动攻击" to "Автоатака",
        "自动更新" to "Проверять обновления",
        "自杀" to "Самоуничтожение",
        "色调函数:" to "Режим оттенка:",
        "蓝图代码过长，请点击链接查看" to "Код схемы слишком длинный, откройте по ссылке",
        "蓝图代码链接：" to "Ссылка на код схемы:",
        "蓝图代码：\n" to "Код схемы:\n",
        "蓝图名：" to "Название схемы:",
        "蓝图造价：" to "Стоимость схемы:",
        "装载单位" to "Загрузить единицу",
        "装载建筑" to "Загрузить здание",
        "装载自己" to "Загрузить себя",
        "观" to "Н",
        "观察者模式" to "Режим наблюдателя",
        "规则：" to "Правила:",
        "视角脱离玩家" to "Отвязать камеру от игрока",
        "解禁" to "Разблокировать",
        "警告：该页功能主要供单机作图使用" to "Только для одиночного редактирования карт.",
        "设定查询波次" to "Задать целевую волну",
        "设置目标" to "Задать цель",
        "该波次没有敌人" to "В этой волне нет врагов",
        "请不要频繁标记!" to "Не ставьте метки слишком часто!",
        "读取回放失败!" to "Не удалось прочитать повтор!",
        "超出限制的聊天记录将在载入地图时清除" to "История чата сверх лимита будет очищена при загрузке карты",
        "路径" to "Путь",
        "进入传送带" to "Войти в конвейер",
        "选择代码" to "Выбрать код",
        "选择图片[white](png)" to "Выбрать изображение[white](png)",
        "选择并导入图片，可将其转成画板、像素画或是逻辑画" to "Выберите и импортируйте изображение, чтобы превратить его в холст, пиксель-арт или логическую картинку.",
        "选择范围" to "Диапазон выбора",
        "逻辑~公告" to "Логика~Объявление",
        "逻辑~通报" to "Логика~Уведомление",
        "逻辑画网站" to "Сайт для логических картинок",
        "逻辑辅助器[gold]X[]" to "Помощник логики[gold]X[]",
        "重建AI" to "ИИ-строитель",
        "重置" to "Сбросить",
        "重置所有链接" to "Сбросить все связи",
        "锁定" to "Закрепить",
        "锁定上个标记点" to "Перейти к последней метке",
        "队伍ID:" to "ID команды:",
        "队伍区域" to "Диапазон команд",
        "队伍选择器" to "Выбор команды",
        "队伍：" to "Команда:",
        "隐藏全部建筑" to "Скрыть все здания",
        "隐藏逻辑辅助器" to "Скрыть помощник логики",
        "集合" to "Сбор",
        "雷达开关" to "Переключатель радара",
        "雾" to "Т",
        "预览版(更新更快,新功能体验,BUG修复)" to "Предрелизные версии\n(чаще обновления, новые функции, исправления багов)",
        "颜色" to "Цвет",
        "飞行模式" to "Режим полёта",
    )
}
