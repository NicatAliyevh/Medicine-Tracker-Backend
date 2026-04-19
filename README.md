src/main/java/az/medicine_tracker/
├── configuration/     # Security and Swagger config
├── controller/        # REST controllers (Auth, User, Admin, etc.)
├── handler/           # Global exception handler and custom exceptions
├── listener/          # Event listeners (e.g. notifications)
├── mapper/            # Entity ↔ DTO mappers
├── model/
│   ├── dto/request/   # Request DTOs
│   └── dto/response/  # Response DTOs
└── ...

src/main/resources/
├── application.yml          # App configuration
├── db/changelog/            # Liquibase migration scripts
└── templates/               # Thymeleaf email templates
