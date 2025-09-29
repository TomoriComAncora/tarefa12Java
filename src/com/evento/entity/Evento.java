package com.evento.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
  private String nome;
  private LocalDateTime dataHora;
  private DiasDaSemana diasDaSemana;

  public Evento(String nome, LocalDateTime dataHora, DiasDaSemana diasDaSemana) {
    this.nome = nome;
    this.dataHora = dataHora;
    this.diasDaSemana = diasDaSemana;
  }

  public void exibirEvento() {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    System.out.println(
        "O evento " + nome + ", " + diasDaSemana + "(" + dataHora.format(formatter) + ") " + "as "
            + dataHora.toLocalTime() + ";");
  }
}
