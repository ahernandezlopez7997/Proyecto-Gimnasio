package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.dtos.AccesoRequestDTO;
import es.safareyes.gimnasio.dtos.AccesoResponseDTO;
import es.safareyes.gimnasio.dtos.AccesoSalidaDTO;
import es.safareyes.gimnasio.dtos.AforoActualDTO;

public interface IAccesoService {

//    Consultar el aforo actual y el maximo permitido
    AforoActualDTO consultarAforo();
//    Registra el intento de entrada a FitZone
    AccesoResponseDTO registrarEntrada(AccesoRequestDTO dto);
//    Registra el intento de salida de FitZone
    AccesoSalidaDTO registrarSalida(AccesoRequestDTO dto);
}
