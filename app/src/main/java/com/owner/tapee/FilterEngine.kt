package com.owner.tapee

/**
 * Runtime state for the selected filter.
 *
 * Parameter values are normalized UI values (0..1). The original Tapee registry
 * metadata is kept in FilterCatalog; translating those source values into
 * renderer uniforms is a separate, effect-specific step.
 */
data class FilterRenderState(
    val filterId: String,
    val filterIndex: Int,
    val intensity: Float,
    val parameters: Map<String, Float>
)

class FilterEngine(
    initialFilterId: String = FilterCatalog.presets.firstOrNull()?.id.orEmpty()
) {
    private var activeFilterId: String =
        initialFilterId.takeIf { FilterCatalog.find(it) != null }
            ?: FilterCatalog.presets.firstOrNull()?.id.orEmpty()

    private var activeIntensity: Float = 1f
    private val parameterValues = mutableMapOf<String, Float>()

    @Synchronized
    fun selectFilter(filterId: String): Boolean {
        if (FilterCatalog.find(filterId) == null) return false
        activeFilterId = filterId
        return true
    }

    @Synchronized
    fun setIntensity(value: Float) {
        activeIntensity = value.coerceIn(0f, 1f)
    }

    /** Sets an individual filter control using a normalized value from 0 to 1. */
    @Synchronized
    fun setParameter(name: String, normalizedValue: Float): Boolean {
        val preset = FilterCatalog.find(activeFilterId) ?: return false
        if (preset.parameters.none { it.name == name }) return false
        parameterValues[name] = normalizedValue.coerceIn(0f, 1f)
        return true
    }

    @Synchronized
    fun parameterValue(name: String): Float? {
        val preset = FilterCatalog.find(activeFilterId) ?: return null
        if (preset.parameters.none { it.name == name }) return null
        return parameterValues[name] ?: 0.5f
    }

    @Synchronized
    fun snapshot(): FilterRenderState {
        val preset = FilterCatalog.find(activeFilterId)
        val values = preset?.parameters
            ?.associate { it.name to (parameterValues[it.name] ?: 0.5f) }
            .orEmpty()
        return FilterRenderState(
            filterId = activeFilterId,
            filterIndex = FilterCatalog.indexOf(activeFilterId).coerceAtLeast(0),
            intensity = activeIntensity,
            parameters = values
        )
    }
}
