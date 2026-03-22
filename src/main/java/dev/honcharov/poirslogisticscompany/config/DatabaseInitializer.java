package dev.honcharov.poirslogisticscompany.config;

import dev.honcharov.poirslogisticscompany.entity.*;
import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import dev.honcharov.poirslogisticscompany.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DatabaseInitializer implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final WarehouseRepository warehouseRepository;
    private final TransportRepository transportRepository;
    private final RouteRepository routeRepository;
    private final ShipmentRepository shipmentRepository;

    @Override
    public void run(String... args) {
        initializeClients();
        initializeWarehouses();
        initializeTransports();
        initializeRoutes();
        initializeShipments();
    }

    private void initializeClients() {
        clientRepository.save(Client.builder()
                .email("ivan.petrenko@gmail.com")
                .firstName("Іван")
                .lastName("Петренко")
                .phoneNumber("+380501234567")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("olena.kovalenko@ukr.net")
                .firstName("Олена")
                .lastName("Коваленко")
                .phoneNumber("+380672345678")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("mykola.savchenko@gmail.com")
                .firstName("Микола")
                .lastName("Савченко")
                .phoneNumber("+380933456789")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("tetiana.bondarenko@yahoo.com")
                .firstName("Тетяна")
                .lastName("Бондаренко")
                .phoneNumber("+380504567890")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("andriy.shevchenko@meta.ua")
                .firstName("Андрій")
                .lastName("Шевченко")
                .phoneNumber("+380675678901")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("natalia.moroz@gmail.com")
                .firstName("Наталія")
                .lastName("Мороз")
                .phoneNumber("+380631234567")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("viktor.kravchuk@yahoo.com")
                .firstName("Віктор")
                .lastName("Кравчук")
                .phoneNumber("+380972345678")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("yulia.lysenko@ukr.net")
                .firstName("Юлія")
                .lastName("Лисенко")
                .phoneNumber("+380503456789")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("dmytro.tkachenko@gmail.com")
                .firstName("Дмитро")
                .lastName("Ткаченко")
                .phoneNumber("+380634567890")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("maryna.polishchuk@meta.ua")
                .firstName("Марина")
                .lastName("Поліщук")
                .phoneNumber("+380955678901")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("serhiy.rudenko@yahoo.com")
                .firstName("Сергій")
                .lastName("Руденко")
                .phoneNumber("+380506789012")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        clientRepository.save(Client.builder()
                .email("oksana.melnyk@gmail.com")
                .firstName("Оксана")
                .lastName("Мельник")
                .phoneNumber("+380677890123")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());
    }

    private void initializeWarehouses() {
        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.LVIV)
                .capacity(Map.of(
                        ShipmentType.LIGHT, 100,
                        ShipmentType.SMALL, 50,
                        ShipmentType.MEDIUM, 30
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.LVIV)
                .capacity(Map.of(
                        ShipmentType.SMALL, 80,
                        ShipmentType.MEDIUM, 40,
                        ShipmentType.LARGE, 20
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.LUTSK)
                .capacity(Map.of(
                        ShipmentType.SMALL, 40,
                        ShipmentType.MEDIUM, 20,
                        ShipmentType.LARGE, 10
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.KYIV)
                .capacity(Map.of(
                        ShipmentType.LIGHT, 200,
                        ShipmentType.SMALL, 100,
                        ShipmentType.MEDIUM, 50,
                        ShipmentType.LARGE, 20,
                        ShipmentType.PALLET, 15
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.KYIV)
                .capacity(Map.of(
                        ShipmentType.LIGHT, 150,
                        ShipmentType.SMALL, 80,
                        ShipmentType.MEDIUM, 60,
                        ShipmentType.LARGE, 25
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.KHARKIV)
                .capacity(Map.of(
                        ShipmentType.SMALL, 80,
                        ShipmentType.MEDIUM, 40,
                        ShipmentType.LARGE, 15,
                        ShipmentType.PALLET, 10
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.DNIPRO)
                .capacity(Map.of(
                        ShipmentType.MEDIUM, 60,
                        ShipmentType.LARGE, 25,
                        ShipmentType.PALLET, 12
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.ODESA)
                .capacity(Map.of(
                        ShipmentType.LIGHT, 150,
                        ShipmentType.SMALL, 70,
                        ShipmentType.LARGE, 30,
                        ShipmentType.PALLET, 20
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.ODESA)
                .capacity(Map.of(
                        ShipmentType.LIGHT, 120,
                        ShipmentType.SMALL, 60,
                        ShipmentType.MEDIUM, 35,
                        ShipmentType.LARGE, 15
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.ZAPORIZHIA)
                .capacity(Map.of(
                        ShipmentType.SMALL, 60,
                        ShipmentType.MEDIUM, 35,
                        ShipmentType.LARGE, 18
                ))
                .currentShipments(new ArrayList<>())
                .build());

        warehouseRepository.save(Warehouse.builder()
                .city(OperatedCities.POLTAVA)
                .capacity(Map.of(
                        ShipmentType.LIGHT, 80,
                        ShipmentType.SMALL, 45,
                        ShipmentType.MEDIUM, 25,
                        ShipmentType.LARGE, 12
                ))
                .currentShipments(new ArrayList<>())
                .build());
    }

    private void initializeTransports() {
        List<Warehouse> warehouses = warehouseRepository.findAll();

        transportRepository.save(Transport.builder()
                .registrationNumber("AA1234BB")
                .currentWarehouse(warehouses.get(0)) // Lviv Warehouse 1
                .loadCapacity(Map.of(
                        ShipmentType.LIGHT, 10,
                        ShipmentType.SMALL, 5
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());

        transportRepository.save(Transport.builder()
                .registrationNumber("BC5678KM")
                .currentWarehouse(warehouses.get(3)) // Kyiv Warehouse 1
                .loadCapacity(Map.of(
                        ShipmentType.SMALL, 15,
                        ShipmentType.MEDIUM, 3
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());

        transportRepository.save(Transport.builder()
                .registrationNumber("KA9012NO")
                .currentWarehouse(warehouses.get(5)) // Kharkiv
                .loadCapacity(Map.of(
                        ShipmentType.MEDIUM, 10,
                        ShipmentType.LARGE, 2
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());

        transportRepository.save(Transport.builder()
                .registrationNumber("OR3456TU")
                .currentWarehouse(warehouses.get(7)) // Odesa Warehouse 1
                .loadCapacity(Map.of(
                        ShipmentType.SMALL, 10,
                        ShipmentType.MEDIUM, 20,
                        ShipmentType.LARGE, 5
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());

        transportRepository.save(Transport.builder()
                .registrationNumber("HM7890FX")
                .currentWarehouse(warehouses.get(6)) // Dnipro
                .loadCapacity(Map.of(
                        ShipmentType.MEDIUM, 20,
                        ShipmentType.LARGE, 5,
                        ShipmentType.PALLET, 10
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());

        transportRepository.save(Transport.builder()
                .registrationNumber("AI2468BD")
                .currentWarehouse(warehouses.get(1)) // Lviv Warehouse 2
                .loadCapacity(Map.of(
                        ShipmentType.LIGHT, 15,
                        ShipmentType.SMALL, 8,
                        ShipmentType.MEDIUM, 4
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());

        transportRepository.save(Transport.builder()
                .registrationNumber("CE1357KN")
                .currentWarehouse(warehouses.get(4)) // Kyiv Warehouse 2
                .loadCapacity(Map.of(
                        ShipmentType.SMALL, 12,
                        ShipmentType.MEDIUM, 8,
                        ShipmentType.LARGE, 3
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());

        transportRepository.save(Transport.builder()
                .registrationNumber("PP8642MR")
                .currentWarehouse(warehouses.get(8)) // Odesa Warehouse 2
                .loadCapacity(Map.of(
                        ShipmentType.LIGHT, 20,
                        ShipmentType.SMALL, 10
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());

        transportRepository.save(Transport.builder()
                .registrationNumber("TX9753WQ")
                .currentWarehouse(warehouses.get(9)) // Zaporizhia
                .loadCapacity(Map.of(
                        ShipmentType.MEDIUM, 15,
                        ShipmentType.LARGE, 6,
                        ShipmentType.PALLET, 3
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());

        transportRepository.save(Transport.builder()
                .registrationNumber("LK5319HV")
                .currentWarehouse(warehouses.get(10)) // Poltava
                .loadCapacity(Map.of(
                        ShipmentType.LIGHT, 12,
                        ShipmentType.SMALL, 6,
                        ShipmentType.MEDIUM, 3
                ))
                .currentlyTransportedShipments(new ArrayList<>())
                .build());
    }

    private void initializeRoutes() {
        List<Warehouse> warehouses = warehouseRepository.findAll();

        // Route 1: Lviv -> Kyiv -> Kharkiv
        routeRepository.save(Route.builder()
                .stops(List.of(
                        new RouteStop(1, warehouses.get(0)), // Lviv
                        new RouteStop(2, warehouses.get(3)), // Kyiv
                        new RouteStop(3, warehouses.get(5))  // Kharkiv
                ))
                .build());

        // Route 2: Odesa -> Dnipro -> Zaporizhia
        routeRepository.save(Route.builder()
                .stops(List.of(
                        new RouteStop(1, warehouses.get(7)), // Odesa
                        new RouteStop(2, warehouses.get(6)), // Dnipro
                        new RouteStop(3, warehouses.get(9))  // Zaporizhia
                ))
                .build());

        // Route 3: Kyiv -> Poltava -> Kharkiv
        routeRepository.save(Route.builder()
                .stops(List.of(
                        new RouteStop(1, warehouses.get(3)),  // Kyiv
                        new RouteStop(2, warehouses.get(10)), // Poltava
                        new RouteStop(3, warehouses.get(5))   // Kharkiv
                ))
                .build());

        // Route 4: Lviv -> Lutsk
        routeRepository.save(Route.builder()
                .stops(List.of(
                        new RouteStop(1, warehouses.get(0)), // Lviv
                        new RouteStop(2, warehouses.get(2))  // Lutsk
                ))
                .build());

        // Route 5: Odesa -> Kyiv
        routeRepository.save(Route.builder()
                .stops(List.of(
                        new RouteStop(1, warehouses.get(7)), // Odesa
                        new RouteStop(2, warehouses.get(3))  // Kyiv
                ))
                .build());

        // Route 6: Kharkiv -> Dnipro -> Odesa
        routeRepository.save(Route.builder()
                .stops(List.of(
                        new RouteStop(1, warehouses.get(5)), // Kharkiv
                        new RouteStop(2, warehouses.get(6)), // Dnipro
                        new RouteStop(3, warehouses.get(7))  // Odesa
                ))
                .build());

        // Route 7: Lviv -> Kyiv
        routeRepository.save(Route.builder()
                .stops(List.of(
                        new RouteStop(1, warehouses.get(0)), // Lviv
                        new RouteStop(2, warehouses.get(4))  // Kyiv Warehouse 2
                ))
                .build());

        // Route 8: Poltava -> Zaporizhia
        routeRepository.save(Route.builder()
                .stops(List.of(
                        new RouteStop(1, warehouses.get(10)), // Poltava
                        new RouteStop(2, warehouses.get(9))   // Zaporizhia
                ))
                .build());
    }

    private void initializeShipments() {
        List<Client> clients = clientRepository.findAll();
        List<Warehouse> warehouses = warehouseRepository.findAll();
        List<Transport> transports = transportRepository.findAll();
        List<Route> routes = routeRepository.findAll();

        // CLOSED (delivered) shipments
        createClosedShipment(clients.get(0), clients.get(1), routes.get(0), ShipmentType.SMALL);
        createClosedShipment(clients.get(2), clients.get(3), routes.get(1), ShipmentType.MEDIUM);
        createClosedShipment(clients.get(4), clients.get(5), routes.get(4), ShipmentType.LIGHT);
        createClosedShipment(clients.get(6), clients.get(7), routes.get(6), ShipmentType.LARGE);

        // PENDING shipments (in warehouse)
        createPendingShipment(clients.get(1), clients.get(2), routes.get(0), warehouses.get(0), ShipmentType.SMALL);
        createPendingShipment(clients.get(3), clients.get(4), routes.get(1), warehouses.get(7), ShipmentType.LIGHT);
        createPendingShipment(clients.get(5), clients.get(6), routes.get(2), warehouses.get(3), ShipmentType.MEDIUM);

        // READY_FOR_TRANSIT shipments (in warehouse, ready to be picked up)
        createReadyForTransitShipment(clients.get(7), clients.get(8), routes.get(3), warehouses.get(0), ShipmentType.SMALL);
        createReadyForTransitShipment(clients.get(9), clients.get(10), routes.get(5), warehouses.get(5), ShipmentType.LARGE);

        // IN_TRANSIT shipments (in transport)
        createInTransitShipment(clients.get(0), clients.get(11), routes.get(0), transports.get(0), warehouses.get(3), ShipmentType.LIGHT);
        createInTransitShipment(clients.get(2), clients.get(4), routes.get(1), transports.get(3), warehouses.get(6), ShipmentType.MEDIUM);
        createInTransitShipment(clients.get(6), clients.get(8), routes.get(2), transports.get(2), warehouses.get(10), ShipmentType.SMALL);
        createInTransitShipment(clients.get(11), clients.get(9), routes.get(6), transports.get(1), warehouses.get(4), ShipmentType.LIGHT);

        // DELIVERED (but not yet closed)
        createDeliveredShipment(clients.get(10), clients.get(0), routes.get(7), warehouses.get(9), ShipmentType.MEDIUM);
        createDeliveredShipment(clients.get(8), clients.get(1), routes.get(4), warehouses.get(3), ShipmentType.SMALL);
    }

    private void createClosedShipment(Client sender, Client receiver, Route route, ShipmentType type) {
        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .sender(sender)
                .receiver(receiver)
                .route(route)
                .type(type)
                .shipmentStatus(ShipmentStatus.CLOSED)
                .currentWarehouse(null)
                .currentTransport(null)
                .nextWarehouse(null)
                .build();

        shipmentRepository.save(shipment);
        sender.getSentShipments().add(shipment);
        receiver.getReceivedShipments().add(shipment);
    }

    private void createPendingShipment(Client sender, Client receiver, Route route, Warehouse warehouse, ShipmentType type) {
        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .sender(sender)
                .receiver(receiver)
                .route(route)
                .type(type)
                .shipmentStatus(ShipmentStatus.PENDING)
                .currentWarehouse(warehouse)
                .currentTransport(null)
                .nextWarehouse(route.getStops().size() > 1 ? route.getStops().get(1).getWarehouse() : null)
                .build();

        shipmentRepository.save(shipment);
        warehouse.getCurrentShipments().add(shipment);
        sender.getSentShipments().add(shipment);
    }

    private void createReadyForTransitShipment(Client sender, Client receiver, Route route, Warehouse warehouse, ShipmentType type) {
        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .sender(sender)
                .receiver(receiver)
                .route(route)
                .type(type)
                .shipmentStatus(ShipmentStatus.READY_FOR_TRANSIT)
                .currentWarehouse(warehouse)
                .currentTransport(null)
                .nextWarehouse(route.getStops().size() > 1 ? route.getStops().get(1).getWarehouse() : null)
                .build();

        shipmentRepository.save(shipment);
        warehouse.getCurrentShipments().add(shipment);
        sender.getSentShipments().add(shipment);
    }

    private void createInTransitShipment(Client sender, Client receiver, Route route, Transport transport, Warehouse nextWarehouse, ShipmentType type) {
        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .sender(sender)
                .receiver(receiver)
                .route(route)
                .type(type)
                .shipmentStatus(ShipmentStatus.IN_TRANSIT)
                .currentWarehouse(null)
                .currentTransport(transport)
                .nextWarehouse(nextWarehouse)
                .build();

        shipmentRepository.save(shipment);
        transport.getCurrentlyTransportedShipments().add(shipment);
        sender.getSentShipments().add(shipment);
    }

    private void createDeliveredShipment(Client sender, Client receiver, Route route, Warehouse warehouse, ShipmentType type) {
        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .sender(sender)
                .receiver(receiver)
                .route(route)
                .type(type)
                .shipmentStatus(ShipmentStatus.DELIVERED)
                .currentWarehouse(warehouse)
                .currentTransport(null)
                .nextWarehouse(null)
                .build();

        shipmentRepository.save(shipment);
        warehouse.getCurrentShipments().add(shipment);
        sender.getSentShipments().add(shipment);
    }
}
