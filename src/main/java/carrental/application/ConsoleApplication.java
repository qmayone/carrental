package carrental.application;

import carrental.console.ConsoleUi;
import carrental.domain.repository.CarRepository;
import carrental.domain.repository.CustomerRepository;
import carrental.domain.repository.RentalRepository;
import carrental.domain.repository.ViolationRepository;
import carrental.domain.service.CarServise;
import carrental.domain.service.CustomerService;
import carrental.domain.service.RentalService;
import carrental.domain.service.ViolationService;
import carrental.infrastructure.InMemoryCarRepository;
import carrental.infrastructure.InMemoryCustomerRepository;
import carrental.infrastructure.InMemoryRentalRepository;
import carrental.infrastructure.InMemoryViolationRepository;

public class ConsoleApplication {
    public static void main(String[] args) {
        CarRepository carRepository = new InMemoryCarRepository();
        CustomerRepository customerRepository = new InMemoryCustomerRepository();
        RentalRepository rentalRepository = new InMemoryRentalRepository();
        ViolationRepository violationRepository = new InMemoryViolationRepository();

        CarServise carService = new CarServise(carRepository);
        CustomerService customerService = new CustomerService(customerRepository);
        RentalService rentalService = new RentalService(rentalRepository, carRepository, customerRepository);
        ViolationService violationService = new ViolationService(violationRepository, rentalRepository);

        ConsoleUi consoleUI = new ConsoleUi(carService, customerService, rentalService, violationService);
        consoleUI.start();
    }
}