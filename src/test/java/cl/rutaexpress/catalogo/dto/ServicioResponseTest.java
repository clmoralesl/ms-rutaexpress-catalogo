package cl.rutaexpress.catalogo.dto;

import cl.rutaexpress.catalogo.entity.ServicioCatalogo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ServicioResponseTest {

    @Test
    void fromEntityExponePlazos() {
        ServicioCatalogo entidad = BeanUtils.instantiateClass(ServicioCatalogo.class);
        ReflectionTestUtils.setField(entidad, "plazoMinDias", 1);
        ReflectionTestUtils.setField(entidad, "plazoMaxDias", 3);

        ServicioResponse respuesta = ServicioResponse.fromEntity(entidad);

        assertEquals(1, respuesta.plazoMinDias());
        assertEquals(3, respuesta.plazoMaxDias());
    }
}
