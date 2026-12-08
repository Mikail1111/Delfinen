# Designklassediagram

```mermaid
classDiagram

class Main {
    +main(String[] args) void
}

class Controller {
    -UserInterface ui
    -SwimmingClub club
    -FileHandler fileHandler
    +start() void
    -createMember() void
    -registerPayment() void
    -saveData() void
    -registerTrainingResult() void
    -registerCompetitionResult() void
}

class UserInterface {
    -Scanner scanner
    -DateTimeFormatter dateFormatter
    +showMenu() void
    +readChoice() int
    +readName() String
    +readBirthDate() LocalDate
    +showMembers(List~Member~ members) void
}

class SwimmingClub {
    -List~Member~ members
    -int nextMemberId
    +getMembers() List~Member~
    +findMemberById(int id) Member
    +calculateTotalExpectedFees() int
    +registerPayment(int id) boolean
    +getMembersInArrears() List~Member~
    +getCompetitionTeam(boolean junior) List~Member~
    +getTopFive(Discipline discipline, boolean junior) List~Member~
}

class Member {
    -int memberId
    -String name
    -LocalDate birthDate
    -MembershipType membershipType
    -ActivityType activityType
    -List~Discipline~ disciplines
    -boolean paid
    -List~TrainingResult~ trainingResults
    -List~CompetitionResult~ competitionResults
    +getAge() int
    +isJunior() boolean
    +calculateFee() int
    +addTrainingResult(TrainingResult result) boolean
    +addCompetitionResult(CompetitionResult result) void
}

class TrainingResult {
    -Discipline discipline
    -LocalDate date
    -int time
}

class CompetitionResult {
    -String competitionName
    -LocalDate date
    -Discipline discipline
    -int placement
    -int time
}

class FileHandler {
    -Path memberFile
    -Path trainingFile
    -Path competitionFile
    +saveMembers(SwimmingClub club) void
    +loadMembers(SwimmingClub club) List~String~
    +saveResults(SwimmingClub club) void
    +loadResults(SwimmingClub club) List~String~
}

class SwimmingTime {
    +parse(String time) int$
    +format(int time) String$
}

class MembershipType {
    <<enumeration>>
    ACTIVE
    PASSIVE
}

class ActivityType {
    <<enumeration>>
    RECREATIONAL
    COMPETITIVE
    NONE
}

class Discipline {
    <<enumeration>>
    BUTTERFLY
    CRAWL
    BACKSTROKE
    BREASTSTROKE
}

Main ..> Controller
Controller --> UserInterface
Controller --> SwimmingClub
Controller --> FileHandler

SwimmingClub "1" *-- "0..*" Member
Member "1" *-- "0..*" TrainingResult
Member "1" *-- "0..*" CompetitionResult

Member --> MembershipType
Member --> ActivityType
Member --> "0..*" Discipline
TrainingResult --> Discipline
CompetitionResult --> Discipline

UserInterface ..> SwimmingTime
FileHandler ..> SwimmingClub
```

Diagrammet viser programmets klasser og deres vigtigste
attributter, metoder og relationer. Getters, setters og
enkelte hjælpemetoder er udeladt for at gøre diagrammet
mere overskueligt.