# WEG Asset Control

An academic Java console application simulating industrial asset management, developed by Group D at CentroWEG.

## Overview

The project explores how industrial teams can organize equipment, sectors, user permissions and maintenance-related information. It is an educational simulation, not an official production system.

## Implemented features

- User registration, editing, listing, deactivation and login.
- Role-based permissions and inactive-user restrictions.
- Sector registration, search, editing and deactivation.
- Asset registration, search by ID or asset code, editing, deactivation and filtering by status or sector.

## Roadmap

Sensor management, automatic and manual alerts, technician management, maintenance workflows and operational reports are planned features.

## Technology stack

Java, object-oriented programming, console interface, in-memory HashMap repositories and custom exceptions.

## Architecture

```mermaid
flowchart LR
    V[Console view] --> C[Controller]
    C --> S[Service]
    S --> R[Repository]
    R --> E[In-memory entities]
```

## Access roles

Administrator, supervisor, technician and operator. Permissions for planned modules are part of the intended design rather than verified implemented features.

## Getting started

```bash
git clone https://github.com/arthurSchgg/WegAssetControl-grupoD.git
cd WegAssetControl-grupoD
```

Open the project in a Java IDE with JDK 17 or newer and run `src/main/Main.java`. Review the source for local test-user configuration.

## Project structure

```text
src/main/
  Main.java
  entity/
  enums/
  repository/
  service/
  controller/
  view/
  exception/
```

## Planned sensor thresholds

| Sensor | Normal | Medium alert | Critical alert |
| --- | --- | --- | --- |
| Temperature | Up to 70 °C | 71–85 °C | Above 85 °C |
| Vibration | Up to 4.5 mm/s | 4.6–7.0 mm/s | Above 7.0 mm/s |
| Current | Up to 100 A | 101–130 A | Above 130 A |

These are educational project rules, not validated industrial safety thresholds.

## Team

- Arthur Miguel Schlichting
- Luiz Ghustavo Ortiz Barcelos
- Nathan Batista Da Silva
- Heitor Grabowski Klimkowski
- Joao Victor Junckes Ullmann

## Status

Academic project. Build and test execution have not been independently verified.
