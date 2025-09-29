import com.evento.entity.DiasDaSemana;
import com.evento.entity.Evento;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Tarefa {
  public static void main(String[] args) {
    ZoneId sp = ZoneId.of("America/Sao_Paulo");
    ZoneId gmt = ZoneId.of("UTC");
    LocalDateTime localDateTime = LocalDateTime.now();

    // Meu horário é de Mato Grosso do Sul, +4;

    Evento evento = new Evento("Jogo do Flamengo", localDateTime, DiasDaSemana.QUARTA);
    evento.exibirEvento();

    LocalDateTime novaData = localDateTime.plusDays(5);
    System.out.println("A nova data/hora: " + novaData);

    ZonedDateTime horaSp = novaData.atZone(sp);
    ZonedDateTime horaGMT = horaSp.withZoneSameInstant(gmt);

    System.out.println("Data/hora SP: " + horaSp);
    System.out.println("Data/hora GMT: " + horaGMT);
  }
}
