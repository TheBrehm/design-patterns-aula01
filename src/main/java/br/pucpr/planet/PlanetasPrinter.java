package br.pucpr.planet;

import br.pucpr.user.Theme;

import java.util.ArrayList;
import java.util.Locale;

public class PlanetasPrinter {

    public void print(ArrayList<Planet> planets, boolean alignRight, Theme theme) {

        if (planets == null || planets.isEmpty()) {
            System.out.println("ERRO: Lista de planetas vazia ou nula.");
            return;
        }

        final var borderChar = theme.getBorderChar();
        final var BORDER_WIDTH = 86;

        var sb = new StringBuilder();

        sb.repeat(borderChar, BORDER_WIDTH).append("\n");

        sb.append(String.format(
                "| %-12s | %15s | %18s | %15s | %-10s |%n",
                "Nome",
                "Diâmetro",
                "Dist. sol (km)",
                "Dist. sol (ua)",
                "Tipo"
        ));

        sb.repeat(borderChar, BORDER_WIDTH).append("\n");

        for (var planet : planets) {

            if (planet == null) {
                continue;
            }

            double distanciaUa =
                    planet.sunDistanceKm() / 149_600_000.0;

            String diametro = String.format(
                    Locale.US,
                    "%,.1f",
                    planet.diameterKm()
            );

            String distanciaKm = String.format(
                    Locale.US,
                    "%,d",
                    planet.sunDistanceKm()
            );

            String distanciaUaFormatada = String.format(
                    Locale.US,
                    "%,.2f",
                    distanciaUa
            );

            String tipo = formatType(planet.type());

            sb.append(String.format(
                    "| %-12s | %15s | %18s | %15s | %-10s |%n",
                    planet.name(),
                    diametro,
                    distanciaKm,
                    distanciaUaFormatada,
                    tipo
            ));
        }

        sb.repeat(borderChar, BORDER_WIDTH).append("\n");

        if (alignRight) {
            var lines = sb.toString().split("\n");

            for (var line : lines) {
                System.out.println(" " + line);
            }
        } else {
            System.out.print(sb);
        }
    }

    private static String formatType(PlanetType type) {

        return switch (type) {
            case ROCK -> "Rochoso";
            case GAS -> "Gososo";
            case ICE -> "Gelado";
            case DWARF -> "Anão";
        };
    }
}