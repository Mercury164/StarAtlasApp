package com.example.staratlas
object SpaceObjects {

    data class SpaceObject(val name: String, val imageRes: Int)

    fun all(): List<SpaceObject> = listOf(
        SpaceObject("Луна", R.drawable.obj_01),
        SpaceObject("Марс", R.drawable.obj_02),
        SpaceObject("Юпитер", R.drawable.obj_03),
        SpaceObject("Сатурн", R.drawable.obj_04),
        SpaceObject("Венера", R.drawable.obj_05),
        SpaceObject("Меркурий", R.drawable.obj_06),
        SpaceObject("Нептун", R.drawable.obj_07),
        SpaceObject("Уран", R.drawable.obj_08),
        SpaceObject("Плутон", R.drawable.obj_09),
        SpaceObject("Солнце", R.drawable.obj_10),
        SpaceObject("Комета", R.drawable.obj_11),
        SpaceObject("Туманность", R.drawable.obj_12),
        SpaceObject("Галактика", R.drawable.obj_13),
        SpaceObject("Чёрная дыра", R.drawable.obj_14),
        SpaceObject("Астероид", R.drawable.obj_15),
        SpaceObject("Кольца Сатурна", R.drawable.obj_16),
        SpaceObject("Северное сияние", R.drawable.obj_17),
        SpaceObject("Созвездие Орион", R.drawable.obj_18),
        SpaceObject("Полярная звезда", R.drawable.obj_19),
        SpaceObject("Млечный Путь", R.drawable.obj_20),
    )
}
