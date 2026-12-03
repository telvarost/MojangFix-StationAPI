/*
 * Copyright (C) 2022-2025 js6pak
 *
 * This file is part of MojangFixStationAPI.
 *
 * MojangFixStationAPI is free software: you can redistribute it and/or modify it under the terms of the
 * GNU Lesser General Public License as published by the Free Software Foundation, version 3.
 *
 * MojangFixStationAPI is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY;
 * without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License along with MojangFixStationAPI. If not, see <https://www.gnu.org/licenses/>.
 */

package pl.telvarost.mojangfixstationapi.client.gui.multiplayer;

public final class ServerAddress {
    public static final int DEFAULT_PORT = 25565;
    public static final int MAX_ADDRESS_LENGTH = 128;

    private final String host;
    private final int port;

    private ServerAddress(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public static ServerAddress parse(String address) {
        String input = address.trim();
        String[] parts = input.split(":");

        if (input.startsWith("[")) {
            int closingBracket = input.indexOf(']');
            if (closingBracket > 0) {
                String ipv6Host = input.substring(1, closingBracket);
                String remainder = input.substring(closingBracket + 1).trim();
                if (remainder.startsWith(":")) {
                    parts = new String[]{ipv6Host, remainder.substring(1)};
                } else {
                    parts = new String[]{ipv6Host};
                }
            }
        }

        if (parts.length > 2) {
            parts = new String[]{input};
        }

        String host = parts[0];
        int port = parts.length > 1 ? parsePort(parts[1]) : DEFAULT_PORT;
        return new ServerAddress(host, port);
    }

    private static int parsePort(String port) {
        try {
            return Integer.parseInt(port.trim());
        } catch (NumberFormatException e) {
            return DEFAULT_PORT;
        }
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }
}
