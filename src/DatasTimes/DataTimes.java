package DatasTimes;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class DataTimes {

    public static void main(String[] args) {
        // Classes para Data-Hora LOCAL: LocalDate & LocalDateTime
        // Classes para Data-Hora GLOBAL: Instant
        // Classes para Duração: Duration
        // Outras: Zoneld & ChronoUnit
        // ---------------------------------

        // instanciando data e datahora com valor atual (local e global).
        LocalDate data1 = LocalDate.now();
        LocalDateTime dataHora = LocalDateTime.now();

        Instant data2 = Instant.now();
        System.out.println(data2);

        // instanciando data e datahora local
        LocalDate data3 = LocalDate.parse("2025-12-02");
        LocalDateTime data4 = LocalDateTime.parse("2025-12-02T05:00:35");
        System.out.println(data3);
        System.out.println(data4);

        // instanciando data-hora global
        Instant data5 = Instant.parse("2023-04-07T13:00:56Z");
        System.out.println(data5);

        //criando um formatador de data
        DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        // usando o formatador na instanciação e na saída
        LocalDateTime data6 = LocalDateTime.parse("07/04/2023 15:25", formatterData);
        System.out.println(data6.format(formatterData));

        // instanciando data apartir de valores isolados

        LocalDate data7 = LocalDate.of(2023, 04, 07);
        LocalDateTime data8 = LocalDateTime.of(2023, 04, 07, 15, 30);
        System.out.println(data8);

        // criando um formatador de data com conversão de fuso-horario

        DateTimeFormatter dateTimeFormatter2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault());
        System.out.println(dateTimeFormatter2.format(data2));

        // convertendo data global para data local

        Instant dataGlobal = Instant.now();
        LocalDateTime dataLocal = LocalDateTime.ofInstant(dataGlobal, ZoneId.systemDefault());
        System.out.println(dataLocal);

         // Calculos com data e hora (local)

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("Proxima semana:" + dateTime.plusDays(7));
        System.out.println("Semana anterior:" + dateTime.minusDays(7));

        // Calculos com data e hora (global)

        Instant dataTimeGlobal = Instant.now();
        System.out.println("Proxima semana " + dataTimeGlobal.plus(7, ChronoUnit.DAYS));
        System.out.println("Semana anterior" + dataTimeGlobal.minus(7, ChronoUnit.DAYS));

    }


}
