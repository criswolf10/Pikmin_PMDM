package dam.pmdm.tarea2_lobo_jimenez_cristian

/**
 * Repositorio en memoria que proporciona la lista de Pikmin disponibles en la app.
 * Contiene 9 tipos (Piklopedia) y sirve como fuente de datos para el listado.
 */

object PikminRepository {


    /**
     * Obtiene la lista completa de Pikmin.
     *
     * @return Lista inmutable con los 9 Pikmin.
     */
    fun getPikminList(): List<Pikmin> {
        return listOf(
            Pikmin(R.string.pikmin_rojo, R.string.desc_rojo, R.drawable.pikmin_rojo),
            Pikmin(R.string.pikmin_azul, R.string.desc_azul, R.drawable.pikmin_azul),
            Pikmin(R.string.pikmin_amarillo, R.string.desc_amarillo, R.drawable.pikmin_amarillo),
            Pikmin(R.string.pikmin_morado, R.string.desc_morado, R.drawable.pikmin_morado),
            Pikmin(R.string.pikmin_blanco, R.string.desc_blanco, R.drawable.pikmin_blanco),
            Pikmin(R.string.pikmin_roca, R.string.desc_roca, R.drawable.pikmin_roca),
            Pikmin(R.string.pikmin_alado, R.string.desc_alado, R.drawable.pikmin_alado),
            Pikmin(R.string.pikmin_hielo, R.string.desc_hielo, R.drawable.pikmin_hielo),
            Pikmin(R.string.pikmin_brilante, R.string.desc_brilante, R.drawable.pikmin_brilante)
        )
    }


}