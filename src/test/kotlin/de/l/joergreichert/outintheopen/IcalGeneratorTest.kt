package de.l.joergreichert.outintheopen

import net.fortuna.ical4j.data.CalendarBuilder
import net.fortuna.ical4j.model.Calendar
import net.fortuna.ical4j.model.Recur
import net.fortuna.ical4j.model.component.CalendarComponent
import net.fortuna.ical4j.model.component.VEvent
import net.fortuna.ical4j.model.property.RRule
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import java.io.FileInputStream
import java.io.FileWriter
import java.math.BigDecimal
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.*
import kotlin.comparisons.compareBy
import kotlin.comparisons.thenComparator

class IcalGeneratorTest {

    data class Location(
        val online: Boolean = false,
        val name: String? = null,
        val street: String? = null,
        val houseNumber: String? = null,
        val city: String? = null,
        val zipCode: String? = null,
        val lat: Double? = null,
        val lon: Double? = null,
        val onlineLink: String? = null
    )

    data class Registration(
        val required: Boolean,
        val from: LocalDateTime? = null,
        val to: LocalDateTime? = null,
        val link: String? = null
    )

    data class Event(
        val category: String? = null,
        val from: LocalDateTime,
        val to: LocalDateTime,
        val location: Location,
        val registration: Registration? = null,
        val title: String,
        val link: String,
        val comments: List<String> = mutableListOf()
    )

    @Test
    @Disabled
    fun testGenerateJanuary2026IcsFromDataModel() {
        val events = createJanuary2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateFebruary2026IcsFromDataModel() {
        val events = createFebruary2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateMarch2026IcsFromDataModel() {
        val events = createMarch2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateApril2026IcsFromDataModel() {
        val events = createApril2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateMay2026IcsFromDataModel() {
        val events = createMay2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateJune2026IcsFromDataModel() {
        val events = createJune2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateJuly2026IcsFromDataModel() {
        val events = createJuly2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateAugust2026IcsFromDataModel() {
        val events = createAugust2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateSeptember2026IcsFromDataModel() {
        val events = createSeptember2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateOctober2026IcsFromDataModel() {
        val events = createOctober2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateNovember2026IcsFromDataModel() {
        val events = createNovember2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateDecember2026IcsFromDataModel() {
        val events = createDecember2026Events()
        val actual = events.sortedBy { it.from }.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateRecurrentIcsFromDataModel() {
        val events = recurrentEventsMap().entries.sortedBy { it.key }.map { it.value }
        val actual = events.joinToString("\n") { generateEventLink(it) }
        assertEquals(expected(), actual)
    }

    @Test
    @Disabled
    fun testGenerateCompleteYear2026IcsFromDataModel() {
        val events = mutableListOf<Event>()
        /*events.addAll(createJanuary2025Events())
        events.addAll(createFebruary2025Events())
        events.addAll(createMarch2025Events())
        events.addAll(createApril2025Events())
        events.addAll(createMay2025Events())
        events.addAll(createJune2025Events())
        events.addAll(createJuly2025Events())
        events.addAll(createAugust2025Events())
        events.addAll(createSeptember2025Events())
        events.addAll(createOctober2025Events())
        events.addAll(createNovember2025Events())
        events.addAll(createDecember2025Events())*/
        events.addAll(createJanuary2026Events())
        events.addAll(createFebruary2026Events())
        events.addAll(createMarch2026Events())
        events.addAll(createApril2026Events())
        events.addAll(createMay2026Events())
        events.addAll(createJune2026Events())
        events.addAll(createJuly2026Events())
        events.addAll(createAugust2026Events())
        events.addAll(createSeptember2026Events())
        events.addAll(createOctober2026Events())
        events.addAll(createNovember2026Events())
        events.addAll(createDecember2026Events())
        val df = DateTimeFormatter.ofPattern("YYYY-MM-dd HH:mm")
        val eventMap = events.groupBy { df.format(it.from) + "__" + it.title }.toMap()
        val distinctEvents = eventMap.keys.mapNotNull { key -> eventMap[key]?.firstOrNull() }
        val actual = distinctEvents.sortedBy { df.format(it.from) + "__" + it.title }
            .joinToString("\n") { generateEventLink(it) }
        FileWriter(System.getProperty("user.dir") + "/docs/ics/events.ics").use { out ->
            out.write(createIcsForMonth("Out In The Open", events))
        }
        assertEquals(expected(), actual)
    }

    private fun createIcsForMonth(monthTitle: String, events: List<Event>): String {
        val calendar = events.fold(
            Calendar().withDefaults().withProdId("-//${monthTitle}//iCal4j 1.0//EN")
        ) { cal, event -> cal.withComponent(createCalendarComponent(event)); cal }
        val calendarWithCodeforEvents = recurrentEvents()
            .fold(calendar) { cal, event -> cal.withComponent(event) }
        return calendarWithCodeforEvents.toString()
    }

    private fun createDecember2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 1, 9, 0, 0),
                to = LocalDateTime.of(2026, 12, 1, 13, 0, 0),
                location = Location(
                    name = "Humboldt-Universität zu Berlin, Hauptgebäude",
                    street = "Unter den Linden",
                    houseNumber = "6",
                    zipCode = "10117",
                    city = "Berlin",
                    lon = 13.392920199999999,
                    lat = 52.5183402
                ),
                title = "20. Netzwerktreffen Forschungsdatenmanagement Berlin-Brandenburg",
                link = "https://www.cms.hu-berlin.de/de/dl/dataman/news/netzwerktreffen-berlin-brandenburg"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 1, 10, 0, 0),
                to = LocalDateTime.of(2026, 12, 1, 11, 0, 0),
                location = Location(online = true),
                title = "Civic Coding Impuls-Café: Civic Policy Radar – KI-Einblicke vom Accelerator-Tandem",
                link = "https://caritas-digital.de/landing/termine/impuls-cafe-datenki-ki-monitoring-sozialpolitischer-debatten/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 1, 20, 0, 0),
                to = LocalDateTime.of(2026, 12, 1, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "162. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2026/11/162-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 2, 19, 31, 0),
                to = LocalDateTime.of(2026, 12, 2, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 2, 10, 0, 0),
                to = LocalDateTime.of(2026, 12, 2, 16, 45, 0),
                location = Location(
                    name = "Bibliotheca Albertina",
                    street = "Beethovenstraße",
                    houseNumber = "6",
                    zipCode = "04107",
                    city = "Leipzig",
                    online = false,
                    lon = 12.3682587,
                    lat = 51.3324928,
                ),
                title = "Digital Humanities Day Leipzig 2026",
                link = "https://fdhl.info/veranstaltungen/digital-humanities-day-leipzig/dhdl26/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 3, 11, 30, 0),
                to = LocalDateTime.of(2026, 12, 4, 14, 0, 0),
                location = Location(
                    name = "Meißnerhaus, Herzog August Bibliothek",
                    street = "Schloßplatz",
                    houseNumber = "2",
                    zipCode = "38304",
                    city = "Wolfenbüttel",
                    online = true,
                    lat = 52.1626483,
                    lon = 10.5323196
                ),
                title = "Ideen, Praxis, Wirkung: Digitale Editionen als Publikationen im Diamond Open Access",
                link = "https://diamond-open-access.de/workshop-digitale-editionen-im-diamond-open-access/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 3, 10, 0, 0),
                to = LocalDateTime.of(2026, 12, 3, 12, 0, 0),
                location = Location(online = true),
                title = "SODa Ausblick 2026-2028",
                link = "https://sammlungen.io/events/soda-ausblick-2026-2028"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 4, 10, 0, 0),
                to = LocalDateTime.of(2026, 12, 3, 18, 30, 0),
                location = Location(online = true),
                title = "DS2 Hackathon: Make the Pilot Data Make Sense",
                link = "https://www.dataspace2.eu/ds2hackathon"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 3, 11, 0, 0),
                to = LocalDateTime.of(2026, 12, 3, 12, 0, 0),
                location = Location(online = true),
                title = "openCode Connect Dezember 2026: KI-Objekterkennung – Open-Source-Software, die mehr kann",
                link = "https://www.zendis.de/en/newsroom/events/opencode-connect-dezember-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 3, 17, 0, 0),
                to = LocalDateTime.of(2026, 12, 3, 18, 30, 0),
                location = Location(online = true),
                title = "KI im Ehrenamt: KI-Nutzung vereinheitlichen – Leitlinien für die eigene Organisation entwickeln",
                link = "https://correlaid.org/veranstaltungen/ws-ki-5/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 3, 18, 0, 0),
                to = LocalDateTime.of(2026, 12, 3, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 4, 13, 0, 0),
                to = LocalDateTime.of(2026, 12, 4, 13, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Lunch & Learn zur digitalen Kunstgeschichte: Digitale Objektbiografien modellieren (Sarah Wagner)",
                link = "https://digitale-kunstgeschichte.de/aktuelles/lunch-and-learn-zur-digitalen-kunstgeschichte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 4, 12, 30, 0),
                to = LocalDateTime.of(2026, 12, 4, 13, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "51. Sitzung des IT-Planungsrat – Quick Summary",
                link = "https://negz.org/event/51-sitzung-des-it-planungsrat-quick-summary/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 4, 18, 30, 0),
                to = LocalDateTime.of(2026, 12, 4, 22, 0, 0),
                location = Location(
                    name = "Nicolaihaus Berlin",
                    street = "Brüderstraße",
                    houseNumber = "13",
                    zipCode = "10178",
                    city = "Berlin",
                    lat = 52.5141059,
                    lon = 13.4029433
                ),
                title = "\"Wiki Loves\" – Fotowettbewerbe – Gemeinsame Preisverleihung",
                link = "https://www.wikimedia.de/veranstaltungen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 4, 8, 45, 0),
                to = LocalDateTime.of(2026, 12, 4, 15, 0, 0),
                location = Location(
                    name = "Diakonie Deutschland – Evangelisches Werk für Diakonie und Entwicklung e.V.",
                    street = "Caroline-Michaelis-Str.",
                    houseNumber = "1",
                    zipCode = "10115",
                    city = "Berlin",
                    lat = 52.5317409,
                    lon = 13.3852838
                ),
                title = "Innovationskongress 2026 – Soziale Innovationen in Caritas und Diakonie",
                link = "https://vrk-akademie.de/veranstaltung/innovationskongress-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 6, 0, 0, 0),
                to = LocalDateTime.of(2026, 12, 6, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 8, 0, 0, 0),
                to = LocalDateTime.of(2026, 12, 8, 23, 59, 59),
                location = Location(
                    name = "Alte Nikolaischule",
                    city = "Leipzig",
                    lat = 51.3407867,
                    lon = 12.3783937
                ),
                title = "Museen: Digitalisierung, KI, Datenrechte",
                link = "https://museumsberatung-bayern.de/detail/29-10-2026_gespraechsreihe-des-netzwerks-koloniale-kontexte"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 9, 0, 0, 0),
                to = LocalDateTime.of(2026, 12, 9, 23, 59, 59),
                location = Location(online = true),
                title = "International Business Integrity and Anti-Corruption Conference 2026",
                link = "https://mastodon.social/@transparency_de/117637101224983374"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 10, 0, 0, 0),
                to = LocalDateTime.of(2026, 12, 10, 23, 59, 59),
                location = Location(online = true),
                title = "Webinarreihe: Mit Informationsfreiheit gegen autoritäre Politik",
                link = "https://fragdenstaat.de/veranstaltungen/mit-informationsfreiheit-gegen-autoritare-politik/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 11, 10, 0, 0),
                to = LocalDateTime.of(2026, 12, 11, 11, 15, 0),
                location = Location(online = true),
                title = "The EU AI Act in practice: from regulation to implementation",
                link = "https://data.europa.eu/en/news-events/events/eu-ai-act-practice-regulation-implementation"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 11, 10, 0, 0),
                to = LocalDateTime.of(2026, 12, 11, 12, 0, 0),
                location = Location(online = true),
                title = "Kostenlose Bilder und Co. zur legalen Nachnutzung finden und verwenden (CC-Lizenzen)",
                link = "https://blogs.fu-berlin.de/open-research-berlin/category/veranstaltungshinweise/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 11, 12, 0, 0),
                to = LocalDateTime.of(2026, 12, 11, 13, 0, 0),
                location = Location(online = true),
                title = "Publizieren ohne Paywall - open-access.network informiert",
                link = "https://www.mitforschen.org/veranstaltungen/digitale-mittagspause"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 16, 0, 0, 0),
                to = LocalDateTime.of(2026, 12, 16, 23, 59, 59),
                location = Location(online = true),
                title = "\"Be thou still there with me\" – Fachtag zur Archivierung digitaler und multimedialer Produktionen in den darstellenden Künsten",
                link = "https://www.performing-arts.eu/de/news/newsstream/savethedate-fachtag-archivierung-digitaler-multimedialer-produktionen-darstellende-k%C3%BCnste/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 17, 9, 15, 0),
                to = LocalDateTime.of(2026, 12, 17, 17, 0, 0),
                location = Location(
                    name = "Universitätsclub Bonn",
                    street = "Konviktstraße",
                    houseNumber = "9",
                    zipCode = "53113",
                    city = "Bonn",
                    online = true,
                    lat = 50.7353586,
                    lon = 7.1065031
                ),
                title = "Where2B - Die Open-Source-GIS-Konferenz",
                link = "https://where2b-conference.com"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 17, 19, 0, 0),
                to = LocalDateTime.of(2026, 12, 17, 21, 0, 0),
                location = Location(online = true),
                title = "Jugend editiert (online)",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 12, 27, 10, 30, 0),
                to = LocalDateTime.of(2026, 12, 30, 18, 30, 0),
                location = Location(
                    name = "Hamburg Messe",
                    street = "Messeplatz",
                    houseNumber = "1",
                    zipCode = "20357",
                    city = "Hamburg",
                    lat = 53.5631705,
                    lon = 9.9754858,
                    online = true
                ),
                title = "40C3",
                link = "https://fahrplan.events.ccc.de/congress/2026/fahrplan/"
            )
        )
        return events
    }

    private fun createNovember2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 1, 0, 0, 0),
                to = LocalDateTime.of(2026, 11, 1, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 1, 0, 0, 0),
                to = LocalDateTime.of(2026, 11, 30, 23, 59, 59),
                location = Location(
                    online = true
                ),
                title = "#30DayMapChallenge",
                link = "https://30daymapchallenge.com"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 2, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 3, 16, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Digital-Gipfel 2026",
                link = "https://bmds.bund.de/aktuelles/digital-gipfel"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 2, 18, 30, 0),
                to = LocalDateTime.of(2026, 11, 2, 20, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Open Source Talk mit Anja Voß",
                link = "https://d-64.org/veranstaltungen/open-source-talk-mit-anja-voss/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 2, 13, 0, 0),
                to = LocalDateTime.of(2026, 11, 2, 14, 0, 0),
                location = Location(online = true),
                title = "CorrelCompact: KI-Nutzung transparent machen - So geht es richtig.",
                link = "https://correlaid.org/veranstaltungen/cc26-ki-transparenz"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 2, 13, 0, 0),
                to = LocalDateTime.of(2026, 11, 3, 18, 0, 0),
                location = Location(
                    name = "GENO-Haus",
                    street = "Heilbronner Straße",
                    houseNumber = "41",
                    zipCode = "70191",
                    city = "Stuttgart",
                    lat = 48.7899339,
                    lon = 9.1800427,
                    online = true
                ),
                title = "KI-Woche des LfDI BW: Auf welche Frage ist KI die Antwort?",
                link = "https://www.baden-wuerttemberg.datenschutz.de/ki-woche-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 3, 9, 15, 0),
                to = LocalDateTime.of(2026, 11, 4, 16, 10, 0),
                location = Location(
                    name = "mighty Twice Hotel",
                    street = "Königsbrücker Straße",
                    houseNumber = "121A",
                    zipCode = "01099",
                    city = "Dresden",
                    online = false,
                    lat = 51.0787992,
                    lon = 13.7574176
                ),
                title = "ALASCA Summit 2026",
                link = "https://alasca.cloud/en/alasca-summit-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 3, 17, 0, 0),
                to = LocalDateTime.of(2026, 11, 3, 18, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Cloud-Ökosysteme: Jour Fixe des AK Cloud",
                link = "https://negz.org/event/cloud-oekosysteme-jour-fixe-des-ak-cloud/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 4, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 4, 11, 30, 0),
                location = Location(
                    online = true
                ),
                title = "23. Open-Data-Netzwerktreffen",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/das-kommunale-open-data-netzwerktreffen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 3, 17, 0, 0),
                to = LocalDateTime.of(2026, 11, 3, 19, 0, 0),
                location = Location(
                    name = "Innovationsraum PROJEKTOR",
                    street = "Kleppingstraße",
                    houseNumber = "28",
                    zipCode = "44135",
                    city = "Dortmund",
                    lon = 7.436139126216307,
                    lat = 46.94789265
                ),
                title = "Allianz Smart City Deep Dive - Smart & Souverän",
                link = "https://beteiligung.nrw.de/portal/dortmund/beteiligung/themen/1032803"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 3, 20, 0, 0),
                to = LocalDateTime.of(2026, 11, 3, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "161. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2026/10/161-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 5, 11, 0, 0),
                to = LocalDateTime.of(2026, 11, 5, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Daten, Systeme und Services die Mobilität gestalten",
                link = "https://nahtlos-unterwegs-im-oev.event.sbb.ch/#E402DA"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 5, 10, 30, 0),
                to = LocalDateTime.of(2026, 11, 5, 21, 0, 0),
                location = Location(
                    name = "silent green Kulturquartier",
                    street = "Gerichtstraße",
                    houseNumber = "35",
                    zipCode = "13347",
                    city = "Berlin",
                    lon = 13.366489999999999,
                    lat = 52.545685299999995
                ),
                title = "Digital Democracy Day 2026",
                link = "https://www.wikimedia.de/veranstaltungen/digital-democracy-day/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 5, 17, 0, 0),
                to = LocalDateTime.of(2026, 11, 5, 19, 0, 0),
                location = Location(
                    name = "Raum Oxford (04G01), Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117 ",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Citizen-Science-Projekt \"Italien in Berlin\" - Auftaktveranstaltung",
                link = "https://lab.sbb.berlin/italien-in-berlin/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 5, 18, 0, 0),
                to = LocalDateTime.of(2026, 11, 5, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 5, 19, 0, 0),
                to = LocalDateTime.of(2026, 11, 5, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "tech from below #18",
                link = "https://techfrombelow.de/treffen/2026-11-05/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 5, 19, 31, 0),
                to = LocalDateTime.of(2026, 11, 5, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 6, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 6, 11, 15, 0),
                location = Location(
                    online = true,
                ),
                title = "Open data, academia, and ethics: fact-checking and countering misinformation",
                link = "https://data.europa.eu/en/news-events/events/webinar-open-data-academia-and-ethics-fact-checking-and-countering"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 6, 13, 0, 0),
                to = LocalDateTime.of(2026, 11, 6, 13, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Lunch & Learn zur digitalen Kunstgeschichte: Mittelalterliche Glasmalerei inventarisieren – Methoden der digitalen Objekterschließung im Projekt Corpus Vitrearum Medii Aevi Deutschland (Stephanie Schüler)",
                link = "https://digitale-kunstgeschichte.de/aktuelles/lunch-and-learn-zur-digitalen-kunstgeschichte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 6, 9, 0, 0),
                to = LocalDateTime.of(2026, 11, 7, 16, 0, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "Wessen Wissen zählt?",
                link = "https://www.wikimedia.de/veranstaltungen/wessen-wissen-zaehlt/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 7, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 7, 19, 0, 0),
                location = Location(
                    name = "Impact Hub",
                    street = "Rollbergstraße",
                    houseNumber = "28a",
                    zipCode = "12053",
                    city = "Berlin",
                    online = false,
                    lat = 52.4791786,
                    lon = 13.4322498
                ),
                title = "Widerstand gegen Rechenzentren",
                link = "https://noderesist.de/wp-content/uploads/2026/09/2026-11-07_Einladung_Konferenz_Rechenzentren_GL_NoR.pdf"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 7, 9, 20, 0),
                to = LocalDateTime.of(2026, 11, 8, 16, 0, 0),
                location = Location(
                    name = "Faculty of Information Technology, Brno University of Technology",
                    street = "Božetěchova",
                    houseNumber = "1/2",
                    zipCode = "61266",
                    city = "Brno",
                    online = false,
                    lat = 49.2265202,
                    lon = 16.5970965
                ),
                title = "OpenAlt - Conference about open software and data, IT security, DIY, IoT and more",
                link = "https://www.openalt.cz/2026/en/"
            )
        )

        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 9, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 20, 21, 30, 0),
                location = Location(
                    name = "deutschlandweit",
                    online = true
                ),
                title = "Netzpolitik & Demokratie",
                link = "https://netzpolitische-bildung.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 9, 8, 45, 0),
                to = LocalDateTime.of(2026, 11, 9, 16, 45, 0),
                location = Location(
                    name = "Welle 7",
                    street = "Schanzenstrasse",
                    houseNumber = "5",
                    zipCode = "3008",
                    city = "Bern (Schweiz)",
                    lon = 7.436139126216307,
                    lat = 46.94789265
                ),
                title = "Linked Data Day 2026",
                link = "https://www.bfh.ch/de/aktuell/fachveranstaltungen/linked-data-day-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 9, 12, 0, 0),
                to = LocalDateTime.of(2026, 11, 9, 17, 0, 0),
                location = Location(
                    name = "Berliner Stadtmission",
                    street = "Lehrter Straße",
                    houseNumber = "68",
                    zipCode = "10557",
                    city = "Berlin",
                    lat = 52.5263666,
                    lon = 13.3634646
                ),
                title = "Transparenz + Chancen: Effizienzanforderungen für Rechenzentren",
                link = "https://www.umweltbundesamt.de/service/termine/transparenz-chancen-effizienzanforderungen-fuer"
            )
        )

        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 10, 18, 0, 0),
                to = LocalDateTime.of(2026, 11, 10, 20, 30, 0),
                location = Location(
                    name = "KIT spark",
                    street = "Kaiserstraße",
                    houseNumber = "24",
                    zipCode = "76133",
                    city = "Karlsruhe",
                    lat = 49.0094887,
                    lon = 8.4094179,
                ),
                title = "Daten für alle: Wie können wir digitale Souveränität fördern – und was hat das mit Klimaforschung und Gesundheit zu tun?",
                link = "https://social.kit.edu/@ITAS/117483159870399309"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 10, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 11, 11, 30, 0),
                location = Location(
                    name = "Palais in der Kulturbrauerei",
                    street = "Schönhauser Allee",
                    houseNumber = "36",
                    zipCode = "10435 ",
                    city = "Berlin",
                    lon = 13.4136682,
                    lat = 52.5394242,
                ),
                title = "Kommunale Klimakonferenz 2026",
                link = "https://difu.de/veranstaltungen/2026-11-10/kommunale-klimakonferenz-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 11, 20, 0, 0),
                to = LocalDateTime.of(2026, 11, 11, 21, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Open Transport Meetup: Vitor George - OSM for Cities",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 12, 9, 30, 0),
                to = LocalDateTime.of(2026, 11, 12, 22, 0, 0),
                location = Location(
                    name = "Palisa",
                    street = "Palisadenstraße",
                    houseNumber = "48",
                    zipCode = "10243",
                    city = "Berlin",
                    online = false,
                    lat = 52.5182037,
                    lon = 13.4399455
                ),
                title = "OSBA Connect 2026: Netzwerk-Event, Mitgliederversammlung & 15 Jahre OSBA",
                link = "https://osb-alliance.de/veranstaltungen/osba-connect-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 12, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 12, 21, 0, 0),
                location = Location(
                    name = "Urbane Praxis",
                    street = "Gerichtstraße",
                    houseNumber = "23",
                    zipCode = "13347",
                    city = "Berlin",
                    online = false,
                    lat = 52.5442434,
                    lon = 13.3724004
                ),
                title = "Meet Reset! Berlin: Reclaiming Europes Digital Commons",
                link = "https://www.eventbrite.com/e/meet-reset-berlin-reclaiming-europes-digital-commons-tickets-2003628596067?keep_tld=true"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 12, 0, 0, 0),
                to = LocalDateTime.of(2026, 11, 13, 23, 59, 59),
                location = Location(
                    online = true
                ),
                title = "Ubuntu Summit 26.10",
                link = "https://ubuntu.com/summit"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 13, 9, 30, 0),
                to = LocalDateTime.of(2026, 11, 14, 20, 0, 0),
                location = Location(
                    name = "Académie du Climat",
                    street = "Place Baudoyer",
                    houseNumber = "2",
                    zipCode = "75004",
                    city = "Paris (Frankreich)",
                    lat = 48.8561484,
                    lon = 2.3557819
                ),
                title = "Open Food Facts Days 2026",
                link = "https://connect.openfoodfacts.org/event/open-food-facts-days-2026-36/register"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 13, 11, 30, 0),
                to = LocalDateTime.of(2026, 11, 13, 23, 59, 59),
                location = Location(
                    name = "FORUM Factory Berlin",
                    street = "Besselstraße",
                    houseNumber = "13–14",
                    zipCode = "10969",
                    city = "Berlin",
                    lat = 52.5048312,
                    lon = 13.3940094
                ),
                title = "Wissen macht Gesellschaft – OpenRewi Community-Event 2026",
                link = "https://tickets.openrewi.org/OpenRewi/wmg2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 13, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 13, 16, 0, 0),
                location = Location(
                    name = "Zuse-Institut Berlin (Hörsaal im Rundbau)",
                    street = "Takustraße",
                    houseNumber = "7",
                    zipCode = "14195",
                    city = "Berlin",
                    lat = 52.4557415,
                    lon = 13.2979865,
                    online = true
                ),
                title = "digiS-Jahreskonferenz",
                link = "https://www.digis-berlin.de/veranstaltungen/digis-jahreskonferenzen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 18, 9, 0, 0),
                to = LocalDateTime.of(2026, 11, 18, 17, 0, 0),
                location = Location(
                    name = "Kongresszentrum",
                    street = "Papiermühlestrasse",
                    houseNumber = "50a",
                    zipCode = "3014",
                    city = "Bern (Schweiz)",
                    lat = 46.9596337,
                    lon = 7.4651349
                ),
                title = "DINAcon 2026 - Konferenz für digitale Nachhaltigkeit",
                link = "https://dinacon.ch"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 18, 9, 50, 0),
                to = LocalDateTime.of(2026, 11, 18, 17, 0, 0),
                location = Location(
                    name = "Publix",
                    street = "Hermannstraße",
                    houseNumber = "90",
                    zipCode = "12051",
                    city = "Berlin",
                    lat = 52.4710996,
                    lon = 13.4289811
                ),
                title = "Engaging Communities with Investigations & Evidence",
                link = "https://exposingtheinvisible.org/en/berlin-event-investigations-november-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 18, 13, 15, 0),
                to = LocalDateTime.of(2026, 11, 20, 15, 45, 0),
                location = Location(
                    name = "Café Moskau",
                    street = "Karl-Marx-Allee",
                    houseNumber = "34",
                    zipCode = "10178",
                    city = "Berlin",
                    lat = 52.5195432,
                    lon = 13.4224291
                ),
                title = "PartWiss 2026",
                link = "https://www.partizipation-wissenschaft.de/konferenz_2026_berlin/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 19, 9, 0, 0),
                to = LocalDateTime.of(2026, 11, 19, 13, 0, 0),
                location = Location(
                    online = true
                ),
                title = "CDL Online-BarCamp - Willkommen in Civic Data City",
                link = "https://correlaid.org/veranstaltungen/cdl-online-barcamp/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 19, 9, 30, 0),
                to = LocalDateTime.of(2026, 11, 19, 12, 30, 0),
                location = Location(
                    name = "Technologiestiftung Berlin - CityLAB",
                    street = "Platz der Luftbrücke",
                    houseNumber = "4",
                    zipCode = "12101",
                    city = "Berlin",
                    lat = 52.4838796,
                    lon = 13.3885778
                ),
                title = "Open Data meets Datenjournalismus",
                link = "https://www.linkedin.com/posts/daten-journalistinnen-aufgepasst-share-7518319369400193025-RRE4/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 19, 19, 0, 0),
                to = LocalDateTime.of(2026, 11, 19, 21, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert-online/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 20, 9, 0, 0),
                to = LocalDateTime.of(2026, 11, 20, 14, 30, 0),
                location = Location(
                    name = "Verkehrsverbund Rhein-Ruhr (VRR)",
                    street = "Augustastraße",
                    houseNumber = "1",
                    zipCode = "45879",
                    city = "Gelsenkirchen",
                    lat = 51.5075348,
                    lon = 7.1003379
                ),
                title = "3. DELFI Family & Friends Day",
                link = "https://www.delfi.de/de/aktuelles/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 20, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 20, 18, 0, 0),
                location = Location(
                    name = "it@M",
                    street = "Agnes-Pockels-Bogen",
                    houseNumber = "21",
                    zipCode = "80992",
                    city = "München",
                    lat = 48.1739667,
                    lon = 11.5354338
                ),
                title = "Public Service Lab Day 2026",
                link = "https://www.eventbrite.de/e/public-service-lab-day-2026-tickets-1990169713186"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 20, 18, 0, 0),
                to = LocalDateTime.of(2026, 11, 21, 22, 15, 0),
                location = Location(
                    name = "Audimax der Uni Lübeck",
                    street = "Mönkhofer Weg",
                    houseNumber = "245",
                    zipCode = "23562",
                    city = "Lübeck",
                    lat = 53.834257699999995,
                    lon = 10.700245036857034
                ),
                title = "Nights of Open Knowledge (NooK)",
                link = "https://2026.nook-luebeck.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 20, 19, 0, 0),
                to = LocalDateTime.of(2026, 11, 22, 22, 0, 0),
                location = Location(
                    name = "Hackquarter des Chaos Computer Club Frankfurt e.V.",
                    street = "Hohenstaufenstraße",
                    houseNumber = "8",
                    zipCode = "60327",
                    city = "Frankfurt am Main",
                    lon = 8.6565254,
                    lat = 50.1087657,
                ),
                title = "chaos.jetzt-Geekend #jetzt15",
                link = "https://chaos.jetzt/15/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 21, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 21, 16, 30, 0),
                registration = Registration(
                    required = true,
                    link = "https://oknrw.de/veranstaltungen/anmeldung/"
                ),
                location = Location(
                    name = "Bergische Volkshochschule",
                    street = "Auer Schulstraße",
                    houseNumber = "20",
                    zipCode = "42103",
                    city = "Wuppertal"
                ),
                title = "OKNRW–Barcamp 2026",
                link = "https://oknrw.de/veranstaltungen/offene-kommunen-nrw-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 24, 17, 0, 0),
                to = LocalDateTime.of(2026, 11, 24, 19, 0, 0),
                location = Location(
                    name = "Audimax der Technologiestiftung Berlin",
                    street = "Grunewaldstr.",
                    houseNumber = "61-62",
                    zipCode = "10825",
                    city = "Berlin"
                ),
                title = "WasserWerkstatt: SmartWater – Digitale Klimaanpassung zum Anfassen",
                link = "https://kompetenz-wasser.de/de/newsroom/veranstaltungen/wasserwerkstatt-smartwater"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 24, 19, 30, 0),
                to = LocalDateTime.of(2026, 11, 24, 21, 0, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://osmvideo.cloud68.co/user/chr-g7r-xz3"
                ),
                title = "OSM-Verkehrswende #80",
                link = "https://pad.lorenz.lu/verkehrswende-2026-11-24"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 25, 10, 0, 0),
                to = LocalDateTime.of(2026, 11, 25, 11, 15, 0),
                location = Location(
                    online = true
                ),
                title = "Corporate Digital Responsibility: Ökologische Verantwortung einer digitalisierten Leistungserstellung | Webinar 3",
                link = "https://www.globalcompact.de/veranstaltungen/termin/corporate-digital-responsibility-oekologische-verantwortung-einer-digitalisierten-leistungserstellung-webinar-3"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 25, 18, 0, 0),
                to = LocalDateTime.of(2026, 11, 25, 20, 0, 0),
                location = Location(
                    name = "UP42",
                    street = "Ohlauer Str.",
                    houseNumber = "43",
                    zipCode = "10999",
                    city = "Berlin",
                    lat = 52.4940768,
                    lon = 13.4293687,
                ),
                title = "Geomob Berlin",
                link = "https://thegeomob.com/post/nov-25th-2026-geomobber-details"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 26, 17, 0, 0),
                to = LocalDateTime.of(2026, 11, 26, 19, 0, 0),
                location = Location(
                    name = "Raum Oxford (04G01), Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117 ",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Citizen-Science-Projekt \"Italien in Berlin\" - Workshop",
                link = "https://lab.sbb.berlin/italien-in-berlin/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 11, 27, 11, 0, 0),
                to = LocalDateTime.of(2026, 11, 27, 17, 30, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "Prototype Fund Demo Day von Jahrgang 02",
                link = "https://www.prototypefund.de/events/demo-day-jahrgang-02"
            )
        )
        return events
    }

    private fun createOctober2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 1, 0, 0, 0),
                to = LocalDateTime.of(2026, 10, 31, 23, 59, 59),
                location = Location(
                    online = true
                ),
                title = "Hacktoberfest",
                link = "https://hacktoberfest.com"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 1, 0, 0, 0),
                to = LocalDateTime.of(2026, 10, 31, 23, 59, 59),
                location = Location(
                    online = true
                ),
                title = "#31DayOSMChallenge (Maptober)",
                link = "https://wiki.openstreetmap.org/wiki/31_Day_OSM_Challenge"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 1, 9, 0, 0),
                to = LocalDateTime.of(2026, 10, 1, 18, 0, 0),
                location = Location(
                    name = "Fraunhofer FOKUS",
                    street = "Kaiserin-Augusta-Allee",
                    houseNumber = "31",
                    zipCode = "10589",
                    city = "Berlin",
                    online = false,
                    lat = 52.525986,
                    lon = 13.3143654
                ),
                title = "Public Data – besser mit Behördendaten umgehen",
                link = "https://www.fokus.fraunhofer.de/de/dps/veranstaltungen/public-data-konferenz-III.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 1, 18, 0, 0),
                to = LocalDateTime.of(2026, 10, 1, 19, 0, 59),
                location = Location(
                    online = true
                ),
                title = "CDO-Talk: Neu gedacht und neu gemacht – Thüringens Roadmap zur datengetriebenen Verwaltung",
                link = "https://egovernment-podcast.com/event/cdo-talk-neu-gedacht-und-neu-gemacht-thueringens-roadmap-zur-datengetriebenen-verwaltung/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 1, 18, 0, 0),
                to = LocalDateTime.of(2026, 10, 1, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 1, 19, 31, 0),
                to = LocalDateTime.of(2026, 10, 1, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 2, 17, 30, 0),
                to = LocalDateTime.of(2026, 10, 4, 15, 0, 0),
                location = Location(
                    name = "betahaus",
                    street = "Eifflerstraße",
                    houseNumber = "43",
                    zipCode = "22769",
                    city = "Hamburg",
                    online = false,
                    lat = 53.5624945,
                    lon = 9.959711783355644
                ),
                title = "Jugend Hackt Hamburg",
                link = "https://jugendhackt.org/events/hamburg/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 2, 16, 0, 0),
                to = LocalDateTime.of(2026, 10, 4, 17, 0, 0),
                location = Location(
                    name = "Kultur Palast Harburg",
                    street = "Rieckhoffstraße",
                    houseNumber = "12",
                    zipCode = "21073",
                    city = "Hamburg",
                    lat = 53.4577701,
                    lon = 9.9859455
                ),
                title = "DIDAYS 2026 Hamburg",
                link = "https://didays.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 2, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 3, 20, 0, 0),
                location = Location(
                    name = "Kulturhaus Brotfabrik",
                    street = "Absberggasse",
                    houseNumber = "27/Stiege 3",
                    zipCode = "1100",
                    city = "Wien (Österreich)",
                    lat = 53.4577701,
                    lon = 9.9859455
                ),
                title = "re:publica Vienna",
                link = "https://vienna.re-publica.com/de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 4, 0, 0, 0),
                to = LocalDateTime.of(2026, 10, 4, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 5, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 5, 16, 45, 0),
                location = Location(
                    name = "Bibliotheca Albertina",
                    street = "Beethovenstraße",
                    houseNumber = "6",
                    zipCode = "04107",
                    city = "Leipzig",
                    online = false,
                    lon = 12.3682587,
                    lat = 51.3324928,
                ),
                title = "Open Science Forum Mitteldeutschland 2026: Open Science als Gestaltungsaufgabe – Forschungsbewertung und Infrastruktur für die Wissenschaftspraxis",
                link = "https://saxfdm.de/open-science-forum-mitteldeutschland-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 5, 14, 0, 0),
                to = LocalDateTime.of(2026, 10, 5, 15, 0, 0),
                location = Location(
                    name = "Raum Oxford (04G01), Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117 ",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Handschriftenbezogene Daten vernetzen und durchsuchen",
                link = "https://blog.sbb.berlin/termin/datencafe-5-10-26/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 5, 18, 0, 0),
                to = LocalDateTime.of(2026, 10, 5, 19, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Nicht neutral! #Zivilgesellschaft - Mythos Neutralitätsgebot für Vereine",
                link = "https://calendar.boell.de/de/event/nicht-neutral-2"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 6, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 6, 16, 0, 0),
                location = Location(
                    name = "deutschlandweit (siehe Karte bzw. Liste)"
                ),
                title = "Tag der offenen Rechenzentren (TdoRZ26)",
                link = "https://tdorz.de/liste/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 6, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 7, 18, 0, 0),
                location = Location(
                    name = "SBB Headquarters",
                    street = "Trüsselstrasse",
                    houseNumber = "2",
                    zipCode = "3014",
                    city = "Bern (Schweiz)",
                    lat = 46.9691344,
                    lon = 7.464247
                ),
                title = "Open Transport Hackdays",
                link = "https://open-transport.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 6, 17, 30, 0),
                to = LocalDateTime.of(2026, 10, 6, 20, 0, 0),
                location = Location(
                    name = "Hörsaal 2, Campus Poppelsdorf, Universität Bonn",
                    street = "Friedrich-Hirzebruch-Allee",
                    houseNumber = "5",
                    zipCode = "10179",
                    city = "Bonn",
                    online = true,
                    lat = 50.7265858,
                    lon = 7.0851258
                ),
                title = "Bonner Dialog für Cybersicherheit (BDCS)",
                link = "https://www.fkie.fraunhofer.de/de/Veranstaltungen/bonner-dialog-fuer-cybersicherheit.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 6, 20, 0, 0),
                to = LocalDateTime.of(2026, 10, 6, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "160. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2026/09/160-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 7, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 7, 15, 0, 0),
                location = Location(
                    name = "Kronprinzenpalais",
                    street = "Unter den Linden",
                    houseNumber = "3",
                    zipCode = "10117",
                    city = "Berlin",
                    online = false,
                    lat = 52.5171248,
                    lon = 13.3967695,
                ),
                title = "GovTalk 2026 – Das Netzwerkevent zum Digitalen Staat",
                link = "https://initiatived21.de/veranstaltungen/govtalk-2026-das-netzwerkevent-zum-digitalen-staat"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 8, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 9, 18, 0, 0),
                location = Location(
                    name = "SBB Headquarters",
                    street = "Hilfikerstrasse",
                    houseNumber = "1",
                    zipCode = "3014",
                    city = "Bern (Schweiz)",
                    lat = 46.9678201,
                    lon = 7.4631688
                ),
                title = "Open Transport Community Conference 2026",
                link = "https://open-transport.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 8, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 8, 20, 0, 0),
                location = Location(
                    name = "Rabryka",
                    street = "Conrad-Schiedt-Straße",
                    houseNumber = "23",
                    zipCode = "02826",
                    city = "Görlitz",
                    lat = 51.1549241,
                    lon = 14.9761158
                ),
                title = "Hackday4all Görlitz 2026",
                link = "https://jugendhackt.org/events/dresden/hackday-goerlitz-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 9, 16, 0, 0),
                to = LocalDateTime.of(2026, 10, 11, 14, 0, 0),
                location = Location(
                    name = "Stadthalle Kolpinghaus",
                    street = "Klingelstraße",
                    houseNumber = "14",
                    zipCode = "36088",
                    city = "Hünfeld",
                    lat = 46.9678201,
                    lon = 7.4631688
                ),
                title = "Mostly Harmless 2026",
                link = "https://mostly.harmless.world"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 10, 0, 0, 0),
                to = LocalDateTime.of(2026, 10, 25, 23, 59, 59),
                location = Location(
                    name = "Diverse Veranstaltungen bundesweit",
                ),
                title = "Code Week",
                link = "https://codeweek.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 10, 14, 0, 0),
                to = LocalDateTime.of(2026, 10, 11, 16, 10, 0),
                location = Location(
                    name = "Chaos Computer Club Chemnitz",
                    street = "Augustusburger Straße",
                    houseNumber = "102",
                    zipCode = "09126",
                    city = "Chemnitz",
                    online = false,
                    lat = 50.8306552,
                    lon = 12.9396711
                ),
                title = "Interfug",
                link = "https://interfug.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 10, 14, 30, 0),
                to = LocalDateTime.of(2026, 10, 10, 22, 0, 0),
                location = Location(
                    online = true,
                    name = "aquarium",
                    street = "Skalitzer Str.",
                    houseNumber = "6",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4165594,
                    lat = 52.4986179,
                ),
                title = "Alles für Alle: Vergesellschaftungstag in Berlin",
                link = "https://communia.de/alles-fuer-alle-vergesellschaftungstag-in-berlin/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 11, 11, 0, 0),
                to = LocalDateTime.of(2026, 10, 11, 18, 30, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Staat in die Zukunft Live - Das Barcamp trifft echtes Leben",
                link = "https://egovernment-podcast.com/event/staat-in-die-zukunft-live/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 13, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 15, 16, 15, 0),
                location = Location(
                    name = "hub27 | Messegelände Berlin",
                    street = "Jafféstraße",
                    houseNumber = "2 (Tor 25)",
                    zipCode = "14055",
                    city = "Berlin",
                    online = true,
                    lat = 52.502930023073986,
                    lon = 13.267570356733671,
                ),
                title = "Smart Country Convention (SCCON25)",
                link = "https://www.smartcountry.berlin/de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 14, 19, 0, 0),
                to = LocalDateTime.of(2026, 10, 14, 22, 30, 0),
                location = Location(
                    name = "Bayerische Landesvertretung",
                    street = "Behrenstraße",
                    houseNumber = "21/22",
                    zipCode = "10117",
                    city = "Berlin",
                    online = true,
                    lat = 52.5154544,
                    lon = 13.3875933
                ),
                title = "Digitale Souveränität: Freiheit durch Wahlfreiheit! Staatliche Handlungsfähigkeit und individuelle Selbstbestimmung in einer Welt digitaler Abhängigkeiten",
                link = "https://egovernment-podcast.com/event/digitale-souveraenitaet-freiheit-durch-wahlfreiheit-staatliche-handlungsfaehigkeit-und-individuelle-selbstbestimmung-in-einer-welt-digitaler-abhaengigkeiten/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 17, 11, 0, 0),
                to = LocalDateTime.of(2026, 10, 17, 19, 0, 0),
                location = Location(
                    name = "bitcircus101",
                    street = "Dorotheenstraße",
                    houseNumber = "101",
                    zipCode = "53113",
                    city = "Bonn",
                    online = false,
                    lat = 50.7405098,
                    lon = 7.0894147
                ),
                title = "Hack den Stadtrat: Mitmach-Tag zu offenen Ratsdaten und KI",
                link = "https://machdenstaat.de/blog/hack-den-stadtrat/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 17, 11, 0, 0),
                to = LocalDateTime.of(2026, 10, 18, 15, 0, 0),
                location = Location(
                    name = "Theater an der Parkaue",
                    street = "Parkaue",
                    houseNumber = "29",
                    zipCode = "10367",
                    city = "Berlin",
                    online = false,
                    lat = 52.516993,
                    lon = 13.4772031
                ),
                title = "Jugend hackt Congress",
                link = "https://jugendhackt.org/events/jugend-hackt-congress/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 17, 18, 0, 0),
                to = LocalDateTime.of(2026, 10, 23, 19, 50, 0),
                location = Location(
                    online = true
                ),
                title = "Wikidata Query Service Days 2026",
                link = "https://www.wikidata.org/wiki/Event:Query_Service_Days_2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 19, 0, 0, 0),
                to = LocalDateTime.of(2026, 10, 25, 23, 59, 59),
                location = Location(
                    name = "Diverse Veranstaltungen weltweit",
                ),
                title = "Open Access Week 2026: The Cost of Knowledge",
                link = "https://www.openaccessweek.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 19, 13, 0, 0),
                to = LocalDateTime.of(2026, 10, 19, 14, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Offen und fair Publizieren: Orte und Tools für digitales, nicht-kommerzielles Publizieren",
                link = "https://blogs.fu-berlin.de/open-research-berlin/2026/09/17/online-lunch-meeting-offen-und-fair-publizieren/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 20, 9, 0, 0),
                to = LocalDateTime.of(2026, 10, 20, 10, 0, 0),
                location = Location(
                    name = "Humboldt-Universität",
                    street = "Unter den Linden",
                    houseNumber = "6",
                    zipCode = "10117",
                    city = "Berlin",
                    online = false,
                    lat = 52.5183402,
                    lon = 13.3929202,
                ),
                title = "OpenRefine – Effiziente Datenbereinigung für das Forschungsdatenmanagement",
                link = "https://www.berlin-university-alliance.de/commitments/sharing-resources/shared-resources-center/CARDS-FDM/cards_events/2026-openrefine-aktionswoche.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 20, 13, 0, 0),
                to = LocalDateTime.of(2026, 10, 23, 18, 0, 0),
                location = Location(
                    name = "Scandic Triangeln",
                    street = "Triangeln",
                    houseNumber = "2",
                    zipCode = "200 10",
                    city = "Malmö (Schweden)",
                    online = false,
                    lat = 55.5964229,
                    lon = 13.001567
                ),
                title = "Matrix Conference",
                link = "https://conference.matrix.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 21, 9, 45, 0),
                to = LocalDateTime.of(2026, 10, 21, 16, 45, 0),
                location = Location(
                    name = "Museum für Kommunikation",
                    street = "Helvetiastrasse",
                    houseNumber = "16",
                    zipCode = "3000",
                    city = "Bern",
                    lon = 7.450246475410873,
                    lat = 46.94182655,
                    online = true
                ),
                title = "DaSCHCon 2026",
                link = "https://dasch.swiss/news/daschcon5"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 22, 9, 0, 0),
                to = LocalDateTime.of(2026, 10, 22, 16, 0, 0),
                location = Location(
                    online = true
                ),
                title = "FAIR und reproduzierbar: Tidy Data, Versionskontrolle & Wikidata in der Forschungspraxis",
                link = "https://www.berlin-university-alliance.de/commitments/sharing-resources/shared-resources-center/CARDS-FDM/cards_events/2026-10-FAIR-und-reproduzierbar.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 22, 11, 0, 0),
                to = LocalDateTime.of(2026, 10, 22, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect Oktober 2025 - Digitalisierung von Raumbuchungen und vielem mehr",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-oktober-2026-6113"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 22, 13, 25, 0),
                to = LocalDateTime.of(2026, 10, 23, 12, 30, 0),
                location = Location(
                    name = "VHS-Zentraum am Saarbrücker Schloss",
                    street = "Schlossplatz",
                    houseNumber = "1-15",
                    zipCode = "66119",
                    city = "Saarbrücken",
                    online = false,
                    lat = 49.2301252,
                    lon = 6.9925039
                ),
                title = "Sovereign Cloud Days 2026: Südwest Digital Track",
                link = "https://www.suedwestdigital.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 22, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 22, 17, 0, 0),
                location = Location(
                    name = "Quadriga Campus Berlin",
                    street = "Werderscher Markt",
                    houseNumber = "15",
                    zipCode = "10117",
                    city = "Berlin",
                    online = false,
                    lat = 52.5151022,
                    lon = 13.3970195
                ),
                title = "Standortvorteil Datenschutz – Souverän digital handeln",
                link = "https://stiftungdatenschutz.org/veranstaltungen/unsere-veranstaltungen-detailansicht/standortvorteil-datenschutz-souveraen-digital-handeln-727"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 24, 9, 15, 0),
                to = LocalDateTime.of(2026, 10, 25, 13, 0, 0),
                location = Location(
                    name = "htw saar Campus Alt-Saarbrücken",
                    street = "Goebenstraße",
                    houseNumber = "40",
                    zipCode = "66117",
                    city = "Saarbrücken",
                    online = false,
                    lat = 49.2353648,
                    lon = 6.9725602
                ),
                title = "Sovereign Cloud Days 2026: OpenInfra & CloudNative Days",
                link = "https://www.sovereign-cloud-days.eu/event/sovereign-cloud-days-2026-1/track"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 24, 10, 0, 0),
                to = LocalDateTime.of(2026, 10, 25, 18, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Berlin Hack Weekend Oktober 2026",
                link = "https://wiki.openstreetmap.org/wiki/Berlin_Hack_Weekend_Oktober_2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 30, 18, 0, 0),
                to = LocalDateTime.of(2026, 11, 1, 15, 0, 0),
                location = Location(
                    name = "Hochschule Heilbronn",
                    street = "Max-Planck-Straße",
                    houseNumber = "39",
                    zipCode = "74081",
                    city = "Heilbronn",
                    online = false,
                    lat = 49.122579599999995,
                    lon = 9.209932893491
                ),
                title = "Die Heilbronner Chaos Party -- DHCP 2026",
                link = "https://dhcp.cfhn.it"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 10, 30, 18, 0, 0),
                to = LocalDateTime.of(2026, 11, 1, 12, 0, 0),
                location = Location(
                    name = "Theater im Delphi Berlin",
                    street = "Gustav-Adolf-Str.",
                    houseNumber = "2",
                    zipCode = "13086",
                    city = "Berlin",
                    online = false,
                    lat = 52.5519035,
                    lon = 13.4311632
                ),
                title = "#FIfFKon42",
                link = "https://2026.fiffkon.de"
            )
        )
        val comparator = compareBy<Event> { it.from }.thenComparing { a, b -> compareValues(a.title, b.title) }
        return events.sortedWith(comparator).toMutableList()
    }

    private fun createSeptember2026Events(): List<Event> {
        // alle events durchgehen und cfp fristen einsammeln
        // 6. November 2026, denkmal Leipzig
        // 12.11.: https://opendata.ch/events/glamhack2026/
        // digiS-Jahreskonferenz, 27.11.2026, 10:00 bis 16:00
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 1, 20, 0, 0),
                to = LocalDateTime.of(2026, 9, 1, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "159. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2026/08/159-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 2, 17, 30, 0),
                to = LocalDateTime.of(2026, 9, 2, 19, 0, 0),
                location = Location(online = true),
                title = "FOSSGIS Vernetzungstreffen",
                link = "https://www.fossgis.de/wiki/Termine/Vernetzungstreffen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 2, 18, 0, 0),
                to = LocalDateTime.of(2026, 9, 2, 21, 0, 0),
                location = Location(
                    name = "IÖW | Institut für ökologische Wirtschaftsforschung GmbH",
                    street = "Potsdamer Straße",
                    houseNumber = "105",
                    zipCode = "10785",
                    city = "Berlin",
                    lat = 52.500126,
                    lon = 13.3640876,
                ),
                title = "Panel: Mehr Kreislaufläden als McDonalds - Wie können Reparieren, Teilen und Wiederverwenden zum Alltag werden?",
                link = "https://www.eventbrite.de/e/panel-mehr-kreislaufladen-als-mcdonalds-tickets-1997148029518"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 3, 9, 0, 0),
                to = LocalDateTime.of(2026, 9, 3, 13, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Forschungsdatenmanagement und Open Science in den qualitativen Sozialwissenschaften",
                link = "https://www.sociohub-fid.de/p/Veranstaltungen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 3, 9, 0, 0),
                to = LocalDateTime.of(2026, 9, 3, 14, 0, 0),
                location = Location(
                    name = "Festsaal im Roten Rathaus",
                    street = "Rathausstraße",
                    houseNumber = "15",
                    zipCode = "10178",
                    city = "Berlin",
                    online = false,
                    lat = 52.5182718,
                    lon = 13.407830899999999
                ),
                title = "Gemeinsam Digital: Berlin Jahreskonferenz 2026",
                link = "https://doo.net/veranstaltung/226951/buchung"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 3, 9, 0, 0),
                to = LocalDateTime.of(2026, 9, 3, 20, 0, 0),
                location = Location(
                    name = "Technische Hochschule Wildau",
                    street = "Hochschulring",
                    houseNumber = "1",
                    zipCode = "15745",
                    city = "Wildau",
                    lat = 52.3183828,
                    lon = 13.6303138
                ),
                title = "NEGZ-Herbsttagung 2026",
                link = "https://negz.org/event/negz-herbsttagung-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 3, 15, 0, 0),
                to = LocalDateTime.of(2026, 9, 6, 17, 0, 0),
                location = Location(
                    name = "WandelGut",
                    street = "Dorfstr.",
                    houseNumber = "17",
                    zipCode = "23909",
                    city = "Mechow",
                    lat = 53.7163442,
                    lon = 10.8093187
                ),
                title = "do.IT.local Barcamp",
                link = "https://local-it.org/barcamp2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 3, 18, 0, 0),
                to = LocalDateTime.of(2026, 9, 3, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 3, 19, 31, 0),
                to = LocalDateTime.of(2026, 9, 3, 20, 30, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 4, 9, 0, 0),
                to = LocalDateTime.of(2026, 9, 4, 13, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Forschungsdatenmanagement und Open Science in den qualitativen Sozialwissenschaften",
                link = "https://www.sociohub-fid.de/p/Veranstaltungen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 4, 12, 30, 0),
                to = LocalDateTime.of(2026, 9, 4, 13, 30, 0),
                location = Location(online = true),
                title = "Law as Code – Das digitale gesellschaftliche Betriebssystem für Gesetzgebung und Verwaltungsvollzug",
                link = "https://negz.org/event/law-as-code-das-digitale-gesellschaftliche-betriebssystem-fuer-gesetzgebung-und-verwaltungsvollzug/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 4, 12, 0, 0),
                to = LocalDateTime.of(2026, 9, 6, 12, 0, 0),
                location = Location(
                    name = "La Grange e.V.",
                    street = "Gingster Chaussee",
                    houseNumber = "6",
                    zipCode = "18528",
                    city = "Bergen auf Rügen",
                    lat = 54.424704,
                    lon = 13.415565
                ),
                title = "InselChaos 2026",
                link = "https://inselchaos.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 6, 0, 0, 0),
                to = LocalDateTime.of(2026, 9, 6, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 8, 14, 0, 0),
                to = LocalDateTime.of(2026, 9, 8, 15, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Replication Games: Advancing Reproducibility with Open and Restricted Access Data",
                link = "https://openeconomics.zbw.eu/coffee-lectures-on-open-science-education/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 9, 9, 30, 0),
                to = LocalDateTime.of(2026, 9, 9, 17, 0, 0),
                location = Location(
                    name = "MIZ Babelsberg",
                    street = "Stahnsdorfer Straße",
                    houseNumber = "107",
                    zipCode = "14482",
                    city = "Potsdam",
                    lat = 52.3912932,
                    lon = 13.122711
                ),
                title = "Inspiration Day 2026",
                link = "https://miz-babelsberg.de/veranstaltungen/kalender/details/inspiration-day-2026.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 9, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 9, 21, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Podiumsdiskussion: Was braucht die EUDI-Wallet für eine erfolgreiche Umsetzung?",
                link = "https://d-64.org/veranstaltungen/eudi-wallet/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 10, 14, 0, 0),
                to = LocalDateTime.of(2026, 9, 10, 15, 0, 0),
                location = Location(online = true),
                title = "OpenRail Community Meetup",
                link = "https://github.com/OpenRailAssociation/meetup/blob/main/README.md"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 10, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 10, 21, 0, 0),
                location = Location(
                    name = "tak village (Aufbau Haus)",
                    street = "Prinzenstraße",
                    houseNumber = "85",
                    zipCode = "10969",
                    city = "Berlin",
                    online = false,
                    lat = 52.5034467,
                    lon = 13.4099958
                ),
                title = "Daten sammeln gegen die Wohnungskrise",
                link = "https://www.mietup.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 10, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 10, 21, 0, 0),
                location = Location(
                    name = "Bibliothek am Mailänder Platz",
                    street = "Mailänder Platz",
                    houseNumber = "1",
                    zipCode = "70173",
                    city = "Stuttgart",
                    online = false,
                    lat = 48.790324,
                    lon = 9.183079
                ),
                title = "Videoüberwachung und KI - Bürgerrechte unter Druck",
                link = "https://www.cccs.de/events/202609-videoueberwachung-und-ki/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 11, 17, 30, 0),
                to = LocalDateTime.of(2026, 9, 12, 19, 0, 0),
                location = Location(
                    name = "NH Leipzig Messe",
                    street = "Fuggerstraße",
                    houseNumber = "2",
                    zipCode = "04158",
                    city = "Leipzig",
                    lat = 51.4025503,
                    lon = 12.3903304
                ),
                title = "9. DatenDialog in Leipzig",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/data-science/projektnachrichten/agenda"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 11, 13, 30, 0),
                to = LocalDateTime.of(2026, 9, 13, 15, 30, 0),
                location = Location(
                    name = "Piloty-Gebäude (S2|02), TU Darmstadt",
                    street = "Hochschulstraße",
                    houseNumber = "10",
                    zipCode = "64289",
                    city = "Darmstadt",
                    lat = 49.877509149999995,
                    lon = 8.654546299588523
                ),
                title = "Meta-Rhein-Main-Chaos-Days (MRMCD) 2026",
                link = "https://2026.mrmcd.net"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 11, 13, 0, 0),
                to = LocalDateTime.of(2026, 9, 11, 14, 30, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Wissen, was stimmt: Welche Bildungspolitik brauchen wir für mehr digitale Informationskompetenz?",
                link = "https://www.wikimedia.de/veranstaltungen/wissen-was-stimmt/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 11, 16, 0, 0),
                to = LocalDateTime.of(2026, 9, 13, 16, 0, 0),
                location = Location(
                    name = "Strandpavillon Solitüde",
                    street = "Ewoldtweg",
                    houseNumber = "",
                    zipCode = "24944",
                    city = "Flensburg",
                    online = true,
                    lat = 54.822356199999994,
                    lon = 9.489566
                ),
                title = "Hacks on the Beach 2026",
                link = "https://hotb.c3fl.de/de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 11, 19, 30, 0),
                to = LocalDateTime.of(2026, 9, 13, 16, 30, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "3. Berliner FediDay",
                link = "https://berlinfedi.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 14, 0, 0, 0),
                to = LocalDateTime.of(2026, 9, 20, 23, 59, 59),
                location = Location(
                    name = "verschiedene"
                ),
                title = "Woche der Klimaanpassung",
                link = "https://zentrum-klimaanpassung.de/wdka26/veranstaltungen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 16, 9, 30, 0),
                to = LocalDateTime.of(2026, 9, 17, 16, 0, 0),
                location = Location(
                    name = "IT Referat München",
                    street = "Agnes-Pockels-Bogen",
                    houseNumber = "33",
                    zipCode = "80992",
                    city = "München",
                    lat = 48.174042,
                    lon = 11.5336792
                ),
                title = "Consul Con 2026",
                link = "https://consuldemocracy.org/consul-con-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 16, 20, 0, 0),
                to = LocalDateTime.of(2026, 9, 16, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: SIRI for Norway - collecting and distributing SIRI data for all of Norway",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 17, 9, 0, 0),
                to = LocalDateTime.of(2026, 9, 17, 17, 0, 0),
                location = Location(
                    name = "Parksaal im Steigerwaldstadion",
                    street = "Mozartallee",
                    houseNumber = "3",
                    zipCode = "99096",
                    city = "Erfurt",
                    lat = 50.960161,
                    lon = 11.037283
                ),
                title = "Forum Open Source 2026",
                link = "https://www.bitkom.org/Forum-Open-Source-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 17, 14, 0, 0),
                to = LocalDateTime.of(2026, 9, 18, 18, 0, 0),
                location = Location(
                    name = "Erich-Brost-Institut für Internationalen Journalismus auf dem Campus Nord der TU Dortmund",
                    street = "Otto-Hahn-Straße",
                    houseNumber = "2",
                    zipCode = "44227",
                    city = "Dortmund",
                    lat = 51.491149199999995,
                    lon = 7.415581198534301
                ),
                title = "SciCAR 2026",
                link = "https://netzwerkrecherche.org/wir-vernetzen/scicar/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 17, 15, 0, 0),
                to = LocalDateTime.of(2026, 9, 19, 19, 0, 0),
                location = Location(
                    name = "Kitz - Kieler Innovations- und Technologiezentrum",
                    street = "Schauenburgerstr.",
                    houseNumber = "116",
                    zipCode = "24118",
                    city = "Kiel",
                    online = true,
                    lat = 54.33496,
                    lon = 10.1191301
                ),
                title = "Kieler Open Source und Linux Tage",
                link = "https://www.kieler-linuxtage.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 17, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 17, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "tech from below #17",
                link = "https://techfrombelow.de/treffen/2026-09-17/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 18, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 18, 11, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Das KLiVO-Portal stellt vor: Neues Tool für mehr Stadtgrün",
                link = "https://www.umweltbundesamt.de/service/termine/das-klivo-portal-stellt-vor-neues-tool-fuer-mehr"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 18, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 18, 12, 0, 0),
                location = Location(online = true),
                title = "OpenRefine für Einsteiger:innen. Daten bereinigen und anreichern (Teil 1)",
                link = "https://www.digis-berlin.de/veranstaltungen/workshops/#tab-tb_ec2a3b1-1"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 18, 16, 0, 0),
                to = LocalDateTime.of(2026, 9, 20, 17, 30, 0),
                location = Location(
                    name = "Zentralwerk",
                    street = "Riesaer Str.",
                    houseNumber = "32",
                    zipCode = "10179",
                    city = "Dresden",
                    online = false,
                    lat = 51.0810792,
                    lon = 13.728533899999999
                ),
                title = "Datenspuren 2026",
                link = "https://datenspuren.de/2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 18, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 18, 21, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Das Informationsfreiheitsgesetz als demokratisches Kontrollrecht – Erfolge, Bedrohungen und Perspektiven",
                link = "https://www.transparency.de/aktuelles/detail/article/informationsfreiheitsgesetz-als-demokratisches-kontrollrecht"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 19, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 20, 18, 0, 0),
                location = Location(
                    name = "CIC Berlin",
                    street = "Jordanstraße",
                    houseNumber = "2",
                    zipCode = "12435",
                    city = "Berlin",
                    lon = 13.4467526,
                    lat = 52.493831,
                ),
                title = "Nextcloud Community Conference 2026",
                link = "https://nextcloud.com/conference-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 21, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 21, 21, 0, 0),
                location = Location(
                    name = "Chaos Computer Club Berlin",
                    street = "Marienstraße",
                    houseNumber = "11",
                    zipCode = "10117",
                    city = "Berlin",
                    lat = 52.5219961,
                    lon = 13.3827546
                ),
                title = "Peter Thiel ante portas",
                link = "https://berlin.ccc.de/post/2026/08/28/peter-thiel-ante-portas/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 22, 9, 15, 0),
                to = LocalDateTime.of(2026, 9, 23, 15, 0, 0),
                location = Location(
                    name = "Dresden Flughafen",
                    street = "Wilhelmine-Reichard-Ring",
                    houseNumber = "1",
                    zipCode = "01187",
                    city = "Dresden",
                    online = true,
                    lat = 51.1246137,
                    lon = 13.766016
                ),
                title = "ITOF (IT- und Organisationsforum) – Die Zukunft der digitalen Verwaltung im Freistaat Sachsen gestalten",
                link = "https://www.itof.sachsen.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 22, 9, 15, 0),
                to = LocalDateTime.of(2026, 9, 22, 15, 30, 0),
                location = Location(
                    name = "Technischen Universität Dresden",
                    street = "Nöthnitzer Str.",
                    houseNumber = "46",
                    zipCode = "01187",
                    city = "Dresden",
                    online = true,
                    lat = 51.0254607,
                    lon = 13.723109
                ),
                title = "KIU-2026: 7. Workshop “Künstliche Intelligenz in der Umweltinformatik”",
                link = "https://www.umwelt-ki.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 22, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 22, 16, 30, 0),
                location = Location(
                    name = "Lichthof des BMUKN in Berlin",
                    street = "Stresemannstraße",
                    houseNumber = "128",
                    zipCode = "10117",
                    city = "Berlin",
                    lat = 52.5080337,
                    lon = 13.3785823
                ),
                title = "Green-IT-Fachtagung: Rechenzentren für eine nachhaltige Zukunft",
                link = "https://www.umweltbundesamt.de/service/termine/green-it-fachtagung-rechenzentren-fuer-eine"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 22, 18, 30, 0),
                to = LocalDateTime.of(2026, 9, 22, 21, 0, 0),
                location = Location(
                    name = "Impact Hub Dresden (Galerie)",
                    street = "Trompeterstraße",
                    houseNumber = "5",
                    zipCode = "01069",
                    city = "Dresden",
                    lat = 51.046278,
                    lon = 13.7348812
                ),
                title = "Digitaler Kolonialismus: Wie Tech-Konzerne und Großmächte die Welt unter sich aufteilen",
                link = "https://dearfuturedresden.de/festival2026/programm/digitaler-kolonialismus"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 22, 19, 30, 0),
                to = LocalDateTime.of(2026, 9, 22, 21, 0, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://osmvideo.cloud68.co/user/chr-g7r-xz3"
                ),
                title = "OSM-Verkehrswende #79",
                link = "https://osmcal.org/event/5137/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 23, 9, 15, 0),
                to = LocalDateTime.of(2026, 9, 24, 16, 0, 0),
                location = Location(
                    name = "Steintor-Campus",
                    street = "Adam-Kuckhoff-Str.",
                    houseNumber = "35",
                    zipCode = "06108",
                    city = "Halle (Saale)",
                    lat = 51.489045,
                    lon = 11.9732551
                ),
                title = "Open Source Hardware Konferenz (OSHOP) 2026",
                link = "https://www.oshop-network.de/konferenz-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 23, 15, 0, 0),
                to = LocalDateTime.of(2026, 9, 26, 12, 0, 0),
                location = Location(
                    name = "SRH University Berlin",
                    street = "Ernst-Reuter-Platz",
                    houseNumber = "10",
                    zipCode = "10587",
                    city = "Berlin",
                    lat = 52.51409,
                    lon = 13.3218409
                ),
                title = "Mitmacht 2026 x reCampaign",
                link = "https://www.faktor-d.org/mitmachen/mitmacht-festival/2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 24, 11, 0, 0),
                to = LocalDateTime.of(2026, 9, 24, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect September 2026: Auf Augenhöhe - Wie Open-Source-Stiftungen gemeinsame Entwicklung organisieren",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-september-2026-6068"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 24, 11, 0, 0),
                to = LocalDateTime.of(2026, 9, 24, 13, 30, 0),
                location = Location(
                    name = "Tegeler Stadtheide",
                    street = "Flughafen Tegel",
                    houseNumber = "1",
                    zipCode = "13405",
                    city = "Berlin",
                    online = false,
                    lat = 52.5497556,
                    lon = 13.2981119
                ),
                title = "Abschlussveranstaltung Summer School 2026",
                link = "https://citylab-berlin.org/veranstaltungen/citylab-summer-school-2026-abschlussveranstaltung/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 25, 9, 30, 0),
                to = LocalDateTime.of(2026, 9, 25, 17, 0, 0),
                location = Location(
                    name = "Bürgerhaus Weserterrassen",
                    street = "Osterdeich",
                    houseNumber = "70b",
                    zipCode = "28205",
                    city = "Bremen",
                    online = false,
                    lat = 53.0683808,
                    lon = 8.8321805
                ),
                title = "Barcamp Nahverkehr – Gemeinsam mehr bewegen",
                link = "https://einsteigen.jetzt/barcamp-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 25, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 25, 12, 0, 0),
                location = Location(online = true),
                title = "OpenRefine für Einsteiger:innen. Daten bereinigen und anreichern (Teil 2)",
                link = "https://www.digis-berlin.de/veranstaltungen/workshops/#tab-tb_ec2a3b1-1"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 25, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 27, 18, 0, 0),
                location = Location(
                    name = "RWTH Aachen Universität",
                    street = "Templergraben",
                    houseNumber = "55",
                    zipCode = "52062",
                    city = "Aachen",
                    lat = 50.7778344,
                    lon = 6.0774518
                ),
                title = "The postmarketOS and Alpine Linux Conference",
                link = "https://postmarketos.org/conference/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 25, 12, 0, 0),
                to = LocalDateTime.of(2026, 9, 25, 13, 0, 0),
                location = Location(
                    online = true
                ),
                title = "mitforschen - Projekte am Freitag #8",
                link = "https://www.mitforschen.org/veranstaltungen/digitale-mittagspause"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 25, 12, 0, 0),
                to = LocalDateTime.of(2026, 9, 27, 22, 0, 0),
                location = Location(
                    name = "Zentralgebäude | Gebäude 10, Hochschule für Technik und Wirtschaft des Saarlandes",
                    street = "Goebenstraße",
                    houseNumber = "40",
                    zipCode = "66117",
                    city = "Saarbrücken",
                    online = false,
                    lat = 49.2353666,
                    lon = 6.972559780056066
                ),
                title = "Mega Knowledgecamp 2026",
                link = "https://megakc.hacksaar.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 25, 18, 0, 0),
                to = LocalDateTime.of(2026, 9, 25, 20, 0, 0),
                location = Location(
                    name = "Bielefelder Hechelei",
                    street = "Ravensberger Park",
                    houseNumber = "6",
                    zipCode = "33607",
                    city = "Bielefeld",
                    lat = 52.0220235,
                    lon = 8.5436615,
                ),
                title = "BigBrotherAwards 2026",
                link = "https://bigbrotherawards.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 26, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 26, 18, 0, 0),
                location = Location(
                    name = "HTL Dornbirn",
                    street = "Höchsterstr.",
                    houseNumber = "73",
                    zipCode = "A-6851",
                    city = "Dornbirn",
                    online = false,
                    lat = 47.4138899,
                    lon = 9.7230888
                ),
                title = "GNU/LinuxDay in Vorarlberg",
                link = "https://www.linuxday.at"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 28, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 30, 13, 0, 0),
                location = Location(
                    name = "Johannes Kepler Universität Linz, Bibliothek",
                    street = "Altenberger Straße",
                    houseNumber = "69",
                    zipCode = "4040",
                    city = "Linz (Österreich)",
                    online = false,
                    lat = 48.3380094,
                    lon = 14.3211132
                ),
                title = "Open-Access-Tage 2026",
                link = "https://open-access-tage.de/open-access-tage-2026-linz"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 28, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 28, 17, 30, 0),
                location = Location(
                    name = "Museum für Naturkunde Berlin",
                    street = "Invalidenstraße",
                    houseNumber = "43",
                    zipCode = "10115",
                    city = "Berlin",
                    online = false,
                    lat = 52.5304903,
                    lon = 13.3791152
                ),
                title = "Campus Citizen Science: Künstliche Intelligenz",
                link = "https://www.mitforschen.org/campus-citizen-science-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 28, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 28, 21, 0, 0),
                location = Location(
                    name = "Conne Island",
                    street = "Koburger Straße",
                    houseNumber = "3",
                    zipCode = "04277",
                    city = "Leipzig",
                    online = false,
                    lat = 51.3023326,
                    lon = 12.3745323
                ),
                title = "Buchvorstellung: Digitale Solidarität",
                link = "https://www.rosalux.de/veranstaltung/es_detail/9TUN6/digitale-solidaritaet"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 30, 14, 0, 0),
                to = LocalDateTime.of(2026, 10, 2, 13, 30, 0),
                location = Location(
                    name = "Staatsbibliothek zu Berlin",
                    street = "Potsdamer Straße",
                    houseNumber = "33",
                    zipCode = "10785",
                    city = "Berlin",
                    lat = 52.5073702,
                    lon = 13.3708411
                ),
                title = "16. Konferenz Zugang gestalten: Geschichtspolitik und Erinnerung",
                link = "https://zugang-gestalten.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 16, 20, 0, 0),
                to = LocalDateTime.of(2026, 9, 16, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: Ilya Zverev - Offline GTFS Transit Routing for apps",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 9, 28, 10, 0, 0),
                to = LocalDateTime.of(2026, 9, 28, 17, 30, 0),
                location = Location(
                    name = "Museum für Naturkunde Berlin",
                    street = "Invalidenstraße",
                    houseNumber = "43",
                    zipCode = "10115",
                    city = "Berlin",
                    online = false,
                    lat = 52.5304903,
                    lon = 13.3791152
                ),
                title = "Campus Citizen Science: Künstliche Intelligenz",
                link = "https://www.mitforschen.org/campus-citizen-science-2026"
            )
        )
        val comparator = compareBy<Event> { it.from }.thenComparator({ a, b -> compareValues(a.title, b.title) })
        return events.sortedWith(comparator).toMutableList()
    }

    private fun createAugust2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 2, 0, 0, 0),
                to = LocalDateTime.of(2026, 8, 2, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 6, 18, 0, 0),
                to = LocalDateTime.of(2026, 8, 6, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 6, 19, 31, 0),
                to = LocalDateTime.of(2026, 8, 6, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 15, 9, 30, 0),
                to = LocalDateTime.of(2026, 8, 16, 17, 0, 0),
                location = Location(
                    name = "Hochschule Bonn-Rhein-Sieg",
                    street = "Grantham-Allee",
                    houseNumber = "20",
                    zipCode = "53757",
                    city = "Sankt Augustin",
                    lat = 50.779560200000006,
                    lon = 7.182170128730925
                ),
                title = "FrOSCon",
                link = "https://froscon.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 27, 12, 0, 0),
                to = LocalDateTime.of(2026, 8, 27, 12, 45, 0),
                location = Location(online = true),
                title = "Die demokratische Qualität von Debatten messbar machen? Espresso Doppio mit Mirko Lange vom Democracy Intelligence Score",
                link = "https://correlaid.org/veranstaltungen/cdl-espresso-aug"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 15, 10, 0, 0),
                to = LocalDateTime.of(2026, 8, 16, 17, 0, 0),
                location = Location(
                    name = "Hannover Congress Centrum (HCC)",
                    street = "Theodor-Heuss-Platz",
                    houseNumber = "1-3",
                    zipCode = "30175",
                    city = "Hannover",
                    lat = 52.37739626292196,
                    lon = 9.769216275667079
                ),
                title = "Maker Faire Hannover",
                link = "https://maker-faire.de/hannover/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 25, 19, 30, 0),
                to = LocalDateTime.of(2026, 8, 25, 21, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "OSM-Verkehrswende #78",
                link = "https://osmcal.org/event/5004/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 19, 9, 0, 0),
                to = LocalDateTime.of(2026, 8, 23, 18, 0, 0),
                location = Location(
                    name = "CZZ in Krebes, Vogtlandkreis",
                    street = "Burgsteinstraße",
                    houseNumber = "15A",
                    zipCode = "08538",
                    city = "Weischlitz",
                    lat = 50.4183869,
                    lon = 11.9903852
                ),
                title = "ChaosZeltZone 2026",
                link = "https://thereisno.camp"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 26, 10, 0, 0),
                to = LocalDateTime.of(2026, 8, 27, 15, 30, 0),
                location = Location(
                    name = "Hochschule Merseburg (Hauptgebäude)",
                    street = "Eberhard-Leibnitz-Straße",
                    houseNumber = "2",
                    zipCode = "06217",
                    city = "Merseburg",
                    lat = 51.3436547,
                    lon = 11.974483708704984
                ),
                title = "Merseburger Digitaltage 2026",
                link = "https://www.merseburger-digitaltage.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 13, 11, 0, 0),
                to = LocalDateTime.of(2026, 8, 13, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect August 2026: Digitale Souveränität messen - Vom Kriterienkatalog zur Anwendung",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-august-2026-5984"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 27, 18, 0, 0),
                to = LocalDateTime.of(2026, 8, 27, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Monsters of Law live: Wem gehören staatliche Geodaten? - Der Fall Drenger gegen Bayern",
                link = "https://www.wikimedia.de/veranstaltungen/monsters-of-law-live-wem-gehoeren-staatliche-geodaten/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 27, 15, 0, 0),
                to = LocalDateTime.of(2026, 8, 30, 17, 0, 0),
                location = Location(
                    name = "Schloss Ottenschlag und Apfelwiese",
                    street = "Schloßgasse",
                    houseNumber = "",
                    zipCode = "3631",
                    city = "Ottenschlag",
                    lat = 48.4252443,
                    lon = 15.2195449
                ),
                title = "Håck ma's Castle",
                link = "https://hack-mas.at/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 8, 31, 10, 0, 0),
                to = LocalDateTime.of(2026, 8, 31, 13, 0, 0),
                location = Location(online = true),
                title = "KI-assistierte Datenarbeit in GLAM-Einrichtungen",
                link = "https://openbiblio.social/@digiSberlin/117002711606896080"
            )
        )
        val comparator = compareBy<Event> { it.from }.thenComparator({ a, b -> compareValues(a.title, b.title) })
        return events.sortedWith(comparator).toMutableList()
    }

    private fun createJuly2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 5, 0, 0, 0),
                to = LocalDateTime.of(2026, 7, 5, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 3, 18, 0, 0),
                to = LocalDateTime.of(2026, 7, 3, 22, 0, 0),
                location = Location(
                    name = "temporärhaus",
                    street = "Augsburger Straße",
                    houseNumber = "23–25",
                    zipCode = "89231",
                    city = "Neu-Ulm",
                    lat = 52.49682315,
                    lon = 13.451555564938815
                ),
                title = "10 Jahre temporärhaus – kleine Feier!",
                link = "https://temporaerhaus.de/zehn-jahre-temporaerhaus-fuenfzehn-jahre-datalove-wir-feiern/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 7, 10, 0, 0),
                to = LocalDateTime.of(2026, 7, 7, 13, 0, 0),
                location = Location(
                    name = "Objekt-Labor im Gerlachbau (Haus 3), Campus Nord Humboldt-Universtität zu Berlin",
                    street = "Philippstraße",
                    houseNumber = "12/13",
                    zipCode = "10115",
                    city = "Berlin",
                    lat = 52.5271705,
                    lon = 13.3820286
                ),
                title = "Universitätssammungen, FAIR- und CARE-Prinzipien in der Wikipedia sichtbar machen: Edit-a-thon",
                link = "https://sammlungen.io/events/universitaetssammungen-fair-und-care-prinzipien-der-wikipedia-sichtbar-machen-edit-thon"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 6, 14, 0, 0),
                to = LocalDateTime.of(2026, 7, 6, 17, 0, 0),
                location = Location(
                    name = "Raum Oxford (04G01), Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117 ",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Datencafé: MultiSlavDict - Historische slawische Wörterbücher durchsuchen und auswerten",
                link = "https://lab.sbb.berlin/datencafe/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 21, 9, 0, 0),
                to = LocalDateTime.of(2026, 7, 25, 18, 0, 0),
                location = Location(
                    name = "Pfadfinderheim Welfenhof",
                    street = "III. Koppelweg",
                    houseNumber = "6",
                    zipCode = "38518",
                    city = "Gifhorn",
                    lat = 52.46289915,
                    lon = 10.604584416286588
                ),
                title = "Hacken Open Air 2026",
                link = "https://hackenopenair.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 7, 20, 0, 0),
                to = LocalDateTime.of(2026, 7, 7, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "158. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2026/06/158-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 2, 19, 31, 0),
                to = LocalDateTime.of(2026, 7, 2, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://discourse.bits-und-baeume.org/t/2026-07-02-online-community-treffen-19-31-uhr/1665"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 3, 18, 0, 0),
                to = LocalDateTime.of(2026, 7, 5, 20, 0, 0),
                location = Location(
                    name = "Aaccelerator",
                    street = "Blezingerstraße",
                    houseNumber = "15",
                    zipCode = "73430",
                    city = "Aalen",
                    lat = 48.8544329,
                    lon = 10.0906347
                ),
                title = "FAT26 - Learning the Alphabet with the Hackwerk",
                link = "https://hackwerk.fun/start"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 4, 10, 30, 0),
                to = LocalDateTime.of(2026, 7, 4, 20, 0, 0),
                location = Location(
                    name = "Universität Tübingen - Gebäude auf dem Sand",
                    street = "Sand",
                    houseNumber = "14",
                    zipCode = "72076",
                    city = "Tübingen",
                    lat = 48.534420,
                    lon = 9.071120
                ),
                title = "Tübix - Tübinger Linuxtag",
                link = "https://www.tuebix.org/2026/programm/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 2, 10, 0, 0),
                to = LocalDateTime.of(2026, 7, 5, 18, 30, 0),
                location = Location(
                    name = "Forum der Zukunft",
                    street = "Museumsinsel",
                    houseNumber = "1",
                    zipCode = "80538",
                    city = "München",
                    lat = 48.131401197649865,
                    lon = 11.585583531781538
                ),
                title = "Festival der Zukunft",
                link = "https://www.deutsches-museum.de/festival-der-zukunft"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 16, 11, 0, 0),
                to = LocalDateTime.of(2026, 7, 16, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect Juli 2026: IKT-Architekturrichtlinie Berlin",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-juli-2026-5957"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 8, 19, 0, 0),
                to = LocalDateTime.of(2026, 7, 8, 21, 15, 0),
                location = Location(
                    online = true
                ),
                title = "Moon first! - Weltraumkolonisierung und Technofaschismus",
                link = "https://domberg-akademie.de/veranstaltungen-detail/moon-first-weltraumkolonisierung-und-technofaschismus"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 22, 19, 0, 0),
                to = LocalDateTime.of(2026, 7, 22, 20, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Ein digitaler Fallschirm für die Demokratie",
                link = "https://domberg-akademie.de/veranstaltungen-detail/ein-digitaler-fallschirm-fuer-die-demokratie"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 17, 11, 0, 0),
                to = LocalDateTime.of(2026, 7, 18, 23, 0, 0),
                location = Location(
                    name = "Stadtteilzentrum Nordstadt -Bürgerschule-",
                    street = "Klaus-Müller-Kilian-Weg",
                    houseNumber = "2",
                    zipCode = "30167",
                    city = "Hannover",
                    lat = 52.3881169,
                    lon = 9.7179347,
                    online = true
                ),
                title = "Hackover 2026 - Die große Jubiläumsgala",
                link = "https://hackover.de/posts/2026/01/08/100-jahre-hackover/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 15, 14, 0, 0),
                to = LocalDateTime.of(2026, 7, 22, 1, 0, 0),
                location = Location(
                    name = "Hylkedam",
                    street = "Hylkedamvej",
                    houseNumber = "54",
                    zipCode = "5591",
                    city = "Gelsted (Dänemark)",
                    lat = 55.385601,
                    lon = 9.939074
                ),
                title = "Bornhack",
                link = "https://bornhack.dk/bornhack-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 9, 18, 0, 0),
                to = LocalDateTime.of(2026, 7, 12, 13, 30, 0),
                location = Location(
                    name = "Zeltplatz Messerschmidmühle",
                    street = "Messerschmidmühle",
                    houseNumber = "St 2127",
                    zipCode = "94157",
                    city = "Maresberg",
                    lat = 48.77162885652271,
                    lon = 13.457468561517288,

                ),
                title = "VVoid Camp 2026",
                link = "https://www.vvoid.camp"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 9, 18, 0, 0),
                to = LocalDateTime.of(2026, 7, 12, 16, 30, 0),
                location = Location(
                    name = "Campelse e.V.",
                    street = "Alte Försterei Borgsdorf",
                    houseNumber = "1",
                    zipCode = "14828",
                    city = "Görzke",
                    lat = 52.1409463,
                    lon = 12.3458805
                ),
                title = "Tech Utopia (FLINTA* only)",
                link = "https://local-it.org/barcamp2026/#techutopia"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 25, 12, 45, 0),
                to = LocalDateTime.of(2026, 7, 26, 17, 15, 0),
                location = Location(
                    name = "IPAI Foundation gGmbH",
                    street = "Im Zukunftspark",
                    houseNumber = "11/13",
                    zipCode = "74076",
                    city = "Heilbronn",
                    lat = 49.1557782,
                    lon = 9.207668
                ),
                title = "KI Festival 2026",
                link = "https://ipai-foundation.ai/ki-festival/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 28, 19, 30, 0),
                to = LocalDateTime.of(2026, 7, 28, 21, 0, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://osmvideo.cloud68.co/user/chr-g7r-xz3"
                ),
                title = "OSM-Verkehrswende #77",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup#Meetups"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 7, 14, 0, 0),
                to = LocalDateTime.of(2026, 7, 7, 15, 0, 0),
                location = Location(online = true),
                title = "Diskurs am Dienstag: Radverkehrsdaten und -planung in Barcelona - Von Zählstellen bis Citizen Science",
                link = "https://difu.de/veranstaltungen/2026-07-07/diskurs-am-dienstag-radverkehrsdaten-und-planung-in-barcelona"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 16, 19, 0, 0),
                to = LocalDateTime.of(2026, 7, 16, 21, 0, 0),
                location = Location(online = true),
                title = "Jugend editiert (online)",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert-online/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 8, 10, 0, 0),
                to = LocalDateTime.of(2026, 7, 8, 11, 30, 0),
                location = Location(online = true),
                title = "22. Open Data Netzwerktreffen",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/das-kommunale-open-data-netzwerktreffen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 6, 13, 0, 0),
                to = LocalDateTime.of(2026, 7, 6, 14, 0, 0),
                location = Location(online = true),
                title = "Von und mit Daten überzeugen: Datenstrategie in eurer Organisation umsetzen",
                link = "https://correlaid.org/veranstaltungen/cc26-datenstrategie"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 3, 13, 0, 0),
                to = LocalDateTime.of(2026, 7, 3, 13, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "artresearch.net. Wie vernetzen wir kunsthistorische Bildarchive? (Stefanie Schneider)",
                link = "https://digitale-kunstgeschichte.de/aktuelles/lunch-and-learn-zur-digitalen-kunstgeschichte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 9, 10, 0, 0),
                to = LocalDateTime.of(2026, 7, 9, 11, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "CC-Lizenzen nutzen und verstehen",
                link = "https://open-access.network/fortbilden/open-access-talk/oatalk-am-09-juli-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 7, 29, 14, 0, 0),
                to = LocalDateTime.of(2026, 7, 29, 15, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Die Top 5 Open Source Alternativen für den Büroalltag",
                link = "https://forschungsdaten-thueringen.de/veranstaltung/cl-open-source-de.html"
            )
        )
        val comparator = compareBy<Event> { it.from }.thenComparator({ a, b -> compareValues(a.title, b.title) })
        return events.sortedWith(comparator).toMutableList()
    }

    private fun createJune2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 2, 20, 0, 0),
                to = LocalDateTime.of(2026, 6, 2, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "157. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2026/05/157-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 18, 11, 0, 0),
                to = LocalDateTime.of(2026, 6, 18, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect Juni 2026: Offene Innovation durch Kooperation - Wie Schleswig-Holstein Wirtschaft und Öffentliche Verwaltung zusammenbringt",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-juni-2026-5805"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 10, 10, 0, 0),
                to = LocalDateTime.of(2026, 6, 11, 16, 0, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "Weizenbaum Conference 2026: Generative AI and Society - what is at stake?",
                link = "https://www.weizenbaum-conference.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 1, 10, 0, 0),
                to = LocalDateTime.of(2026, 6, 5, 12, 0, 0),
                location = Location(
                    name = "Neues Rathaus",
                    street = "Martin-Luther-Ring",
                    houseNumber = "4-6",
                    zipCode = "04109",
                    city = "Leipzig",
                    lon = 12.372519385027744,
                    lat = 51.3362747589957
                ),
                title = "Dataweek",
                link = "https://2026.dataweek.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 23, 19, 30, 0),
                to = LocalDateTime.of(2026, 6, 23, 21, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Verkehrswende-Meetup",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup/Meetup_2026-06-23"
            )
        )

        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 3, 9, 0, 0),
                to = LocalDateTime.of(2026, 6, 3, 20, 0, 0),
                location = Location(
                    name = "Umweltforum",
                    street = "Pufendorfstraße",
                    houseNumber = "11",
                    zipCode = "10249",
                    city = "Berlin",
                    lat = 52.520961,
                    lon = 13.4382144
                ),
                title = "CityLAB Sommerkonferenz 2026",
                link = "https://citylab-berlin.org/de/events/citylab-sommerkonferenz-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 18, 18, 0, 0),
                to = LocalDateTime.of(2026, 6, 18, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 13, 18, 0, 0),
                to = LocalDateTime.of(2026, 6, 13, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "tech from below",
                link = "https://www.wikimedia.de/veranstaltungen/tech-from-below/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 11, 17, 0, 0),
                to = LocalDateTime.of(2026, 6, 11, 18, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Wikimedia und Linked Open Data im GLAM-Bereich verankern",
                link = "https://www.wikimedia.de/veranstaltungen/wikimedia-und-linked-open-data-im-glam-bereich-verankern/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 26, 7, 0, 0),
                to = LocalDateTime.of(2026, 6, 26, 19, 0, 0),
                location = Location(
                    name = "an verschiedenen Orten",
                    online = true
                ),
                title = "Digitaltag 2026",
                link = "https://digitaltag.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 6, 14, 30, 0),
                to = LocalDateTime.of(2026, 6, 9, 17, 30, 0),
                location = Location(
                    name = "Kulturbrauerei",
                    street = "Schönhauser Allee",
                    houseNumber = "36-39",
                    zipCode = "10435",
                    city = "Berlin",
                    online = true,
                    lat = 52.5392251,
                    lon = 13.4136688
                ),
                title = "Berlin Buzzwords",
                link = "https://2026.berlinbuzzwords.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 26, 17, 0, 0),
                to = LocalDateTime.of(2026, 6, 26, 23, 59, 59),
                location = Location(
                    name = "Living Lab Dresden, Andreas Pfitzmann Bau, Raum: 1020",
                    street = "Nöthnitzer Str.",
                    houseNumber = "46",
                    zipCode = "01187",
                    city = "Dresden",
                    lat = 51.0254607,
                    lon = 13.723109
                ),
                title = "Dresden Science Night 2026",
                link = "https://scads.ai/event/lange-nacht-der-wissenschaften/dresden-science-night-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 1, 16, 0, 0),
                to = LocalDateTime.of(2026, 6, 1, 18, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Digitale Souveränität fängt in der Bildung an – Schluss mit der digitalen Kolonie",
                link = "https://ak-oss.gi.de/veranstaltung/information/digitale-souveraenitaet-faengt-in-der-bildung-an-schluss-mit-der-digitalen-kolonie"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 4, 19, 31, 0),
                to = LocalDateTime.of(2026, 6, 4, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bbb.tu-dresden.de/rooms/qje-7si-xu1-lul/join"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://discourse.bits-und-baeume.org/t/2026-06-04-online-community-treffen-19-31-uhr/1661"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 8, 19, 0, 0),
                to = LocalDateTime.of(2026, 6, 8, 22, 0, 0),
                location = Location(
                    name = "Mitten in Berlin (die genaue Location erhaltet Ihr nach Anmeldung)",
                    city = "Berlin",
                    lat = 52.5173885,
                    lon = 13.3951309
                ),
                title = "Public Sector and Friends in Berlin",
                link = "https://egovernment-podcast.com/event/public-sector-and-friends-in-berlin/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 16, 16, 0, 0),
                to = LocalDateTime.of(2026, 6, 16, 22, 0, 0),
                location = Location(
                    name = "Mitten in Leipzig (die genaue Location erhaltet Ihr nach Anmeldung)",
                    city = "Leipzig",
                    lat = 51.3406321,
                    lon = 12.3747329
                ),
                title = "Public Sector and Friends in Leipzig",
                link = "https://egovernment-podcast.com/event/public-sector-and-friends-in-leipzig/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 17, 18, 30, 0),
                to = LocalDateTime.of(2026, 6, 17, 22, 0, 0),
                location = Location(
                    name = "Mitten in Pfaffenhofen an der Ilm (die genaue Location erhaltet Ihr nach Anmeldung)",
                    city = "Pfaffenhofen an der Ilm",
                    lat = 48.5296743,
                    lon = 11.5084954
                ),
                title = "Public Sector and Friends in Pfaffenhofen an der Ilm",
                link = "https://egovernment-podcast.com/event/public-sector-and-friends-in-pfaffenhofen-an-der-ilm/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 10, 10, 0, 0),
                to = LocalDateTime.of(2026, 6, 10, 17, 30, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Barcamp Open Science 2026",
                link = "https://www.barcamp-open-science.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 19, 14, 0, 0),
                to = LocalDateTime.of(2026, 6, 21, 16, 0, 0),
                location = Location(
                    name = "Theater an der Parkaue",
                    street = "Parkaue",
                    houseNumber = "29",
                    zipCode = "10367",
                    city = "Berlin",
                    online = false,
                    lat = 52.516993,
                    lon = 13.4772031
                ),
                title = "Jugend Hackt Berlin",
                link = "https://anmeldung.alpaka.space/berlin/hackathon-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 11, 9, 0, 0),
                to = LocalDateTime.of(2026, 6, 11, 19, 0, 0),
                location = Location(
                    name = "Festsaal Kreuzberg",
                    street = "Am Flutgraben",
                    houseNumber = "2",
                    zipCode = "12435",
                    city = "Berlin",
                    lat = 52.49682315,
                    lon = 13.451555564938815,
                    online = true
                ),
                title = "Creative Bureaucracy Festival",
                link = "https://creativebureaucracy.org/de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 11, 11, 0, 0),
                to = LocalDateTime.of(2026, 6, 11, 12, 0, 0),
                location = Location(online = true),
                title = "Der EU AI Act: Einführung und Einordnung",
                link = "https://correlaid.org/veranstaltungen/cc26-eu-ai-act"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 17, 12, 0, 0),
                to = LocalDateTime.of(2026, 6, 17, 13, 0, 0),
                location = Location(online = true),
                title = "Infoveranstaltung zum DatenDialog am 11. und 12. September in Leipzig",
                link = "https://correlaid.org/veranstaltungen/dd-info-event"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 17, 19, 0, 0),
                to = LocalDateTime.of(2026, 6, 17, 21, 0, 0),
                location = Location(online = true),
                title = "Small is beautiful — using and adapting small language models",
                link = "https://correlaid.org/veranstaltungen/community_ws_SLM_june"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 18, 12, 0, 0),
                to = LocalDateTime.of(2026, 6, 18, 12, 30, 0),
                location = Location(online = true),
                title = "Overview of Civic Tech Trends and How LLMs Influence Sensemaking in Civic Tech",
                link = "https://correlaid.org/veranstaltungen/cdl_espresso_june"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 23, 9, 0, 0),
                to = LocalDateTime.of(2026, 6, 23, 10, 0, 0),
                location = Location(online = true),
                title = "Data Storytelling mit KI: Kleine Helfer, damit deine Daten überzeugen",
                link = "https://correlaid.org/veranstaltungen/ws-skala-campus-ki"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 11, 9, 0, 0),
                to = LocalDateTime.of(2026, 6, 11, 18, 30, 0),
                location = Location(
                    name = "Auditorium Friedrichstraße, Quartier 110",
                    street = "Friedrichstraße",
                    houseNumber = "180",
                    zipCode = "10117",
                    city = "Berlin",
                    online = false,
                    lat = 52.5127673,
                    lon = 13.3892817
                ),
                title = "Deutschland-Stack decoded: Verstehen, Fragen, Gestalten",
                link = "https://negz.org/event/fachtagung-deutschland-stack-decoded-verstehen-fragen-gestalten/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 5, 13, 0, 0),
                to = LocalDateTime.of(2026, 6, 5, 13, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Massenerschließung im Bildarchiv – Zwischen Analyse und Interpretation: KI-Einsatz in der Photothek des Zentralinstituts für Kunstgeschichte (Johannes Griebel, Georg Schelbert)",
                link = "https://digitale-kunstgeschichte.de/aktuelles/lunch-and-learn-zur-digitalen-kunstgeschichte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 26, 12, 0, 0),
                to = LocalDateTime.of(2026, 6, 26, 13, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Mach’s partizipativ! Strukturen für Partizipation in der Wissenschaft stärken",
                link = "https://www.mitforschen.org/veranstaltungen/digitale-mittagspause"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 12, 12, 30, 0),
                to = LocalDateTime.of(2026, 6, 12, 13, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Solid – Datensouveränität für Bürger:innen und Verwaltung",
                link = "https://negz.org/event/solid-datensouveraenitaet-fuer-buergerinnen-und-verwaltung/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 30, 13, 15, 0),
                to = LocalDateTime.of(2026, 6, 30, 14, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Der Forschungszugang nach Digital Services Act (DSA)",
                link = "https://blogs.fu-berlin.de/open-research-berlin/category/veranstaltungshinweise/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 18, 11, 0, 0),
                to = LocalDateTime.of(2026, 6, 19, 17, 15, 0),
                location = Location(
                    name = "Alte Münze",
                    street = "Am Krögel",
                    houseNumber = "2",
                    zipCode = "10179",
                    city = "Berlin",
                    lat = 52.5156534,
                    lon = 13.4089962
                ),
                title = "transform_D Summit 2026",
                link = "https://www.deutsche-stiftung-engagement-und-ehrenamt.de/summit-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 26, 12, 0, 0),
                to = LocalDateTime.of(2026, 6, 26, 12, 0, 0),
                location = Location(
                    name = "Burg Husen",
                    street = "Syburger Dorfstr.",
                    houseNumber = "135",
                    zipCode = "44265",
                    city = "Dortmund",
                    lat = 51.41896774541706,
                    lon = 7.505246300056001
                ),
                title = "Hack an der Ruhr 2026",
                link = "https://hadr.un-hack-bar.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 19, 12, 0, 0),
                to = LocalDateTime.of(2026, 6, 21, 12, 0, 0),
                location = Location(
                    name = "Chaostreff Dortmund e.V.",
                    street = "Braunschweiger Straße",
                    houseNumber = "22",
                    zipCode = "44145",
                    city = "Dortmund",
                    lat = 51.5276881,
                    lon = 7.4650028
                ),
                title = "DO_BYTE",
                link = "https://hadr.un-hack-bar.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 6, 10, 0, 0),
                to = LocalDateTime.of(2026, 6, 6, 20, 30, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Bits & Bäume Community Summit 2026",
                link = "https://www.fiff.de/termine/2026/bits-und-baeume-community-konferenz/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 10, 10, 0, 0),
                to = LocalDateTime.of(2026, 6, 10, 17, 30, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Barcamp Open Science",
                link = "https://www.barcamp-open-science.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 4, 14, 0, 0),
                to = LocalDateTime.of(2026, 6, 7, 14, 0, 0),
                location = Location(
                    name = "Zentrum für Kunst und Medien (ZKM)",
                    street = "Lorenzstr.",
                    houseNumber = "15",
                    zipCode = "76133",
                    city = "Karlsruhe",
                    lat = 49.0020695,
                    lon = 8.383668296343833
                ),
                title = "24. Gulaschprogrammiernacht (GPN)",
                link = "https://entropia.de/GPN24"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 7, 0, 0, 0),
                to = LocalDateTime.of(2026, 6, 7, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 11, 9, 30, 0),
                to = LocalDateTime.of(2026, 6, 11, 16, 30, 0),
                location = Location(
                    name = "Jederkann Galerie",
                    street = "Leipziger Platz",
                    houseNumber = "9",
                    zipCode = "99085",
                    city = "Erfurt",
                    lat = 50.9816626,
                    lon = 11.0426013
                ),
                title = "Civic Data Camp - Das Barcamp für Civic Data Explorer",
                link = "https://civic-data.de/barcamp/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 2, 9, 0, 0),
                to = LocalDateTime.of(2026, 6, 3, 18, 0, 0),
                location = Location(
                    name = "Hochschule für Technik und Wirtschaft Berlin (HTW Berlin) - Campus Wilhelminenhof, Gebäude H, Raum: H001",
                    street = "Wilhelminenhofstraße",
                    houseNumber = "75A",
                    zipCode = "12459",
                    city = "Berlin",
                    lat = 52.4572416,
                    lon = 13.5269397
                ),
                title = "15. BUIS-Tage 2026 - Nachhaltigkeit und Digitalisierung",
                link = "https://fa-ui.gi.de/veranstaltung/15-buis-tage-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 1, 16, 0, 0),
                to = LocalDateTime.of(2026, 6, 1, 18, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Digitale Souveränität fängt in der Bildung an – Schluss mit der digitalen Kolonie",
                link = "https://ak-oss.gi.de/veranstaltung/information/digitale-souveraenitaet-faengt-in-der-bildung-an-schluss-mit-der-digitalen-kolonie"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 6, 1, 9, 0, 0),
                to = LocalDateTime.of(2026, 6, 1, 18, 0, 0),
                location = Location(
                    name = "Lokschuppen Marburg",
                    street = "Rudolf-Bultmann-Straße",
                    houseNumber = "4h",
                    zipCode = "35039",
                    city = "Marburg",
                    lat = 50.8166665,
                    lon = 8.77844961800426
                ),
                title = "Kongress: Digitale Städte – Digitale Regionen",
                link = "https://digitales.hessen.de/ueber-uns/veranstaltungen/digitale-staedte-digitale-regionen-3"
            )
        )
        val comparator = compareBy<Event> { it.from }.thenComparator({ a, b -> compareValues(a.title, b.title) })
        return events.sortedWith(comparator).toMutableList()
    }

    private fun createMay2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 7, 10, 0, 0),
                to = LocalDateTime.of(2026, 5, 8, 13, 0, 0),
                location = Location(
                    name = "Universität Innsbruck",
                    street = "Herzog-Siegmund-Ufer",
                    houseNumber = "15",
                    zipCode = "14473",
                    city = "Innsbruck",
                    lat = 47.2652647,
                    lon = 11.3860528,
                ),
                title = "Wissen sichtbar machen mit Wikipedia",
                link = "https://www.uibk.ac.at/de/public-relations/wikipedia/tagung-wissen-sichtbar-machen-mit-wikipedia-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 23, 10, 0, 0),
                to = LocalDateTime.of(2026, 5, 24, 16, 0, 0),
                location = Location(
                    name = "freiLand Potsdam",
                    street = "Friedrich-Engels-Straße",
                    houseNumber = "22",
                    zipCode = "14473",
                    city = "Potsdam",
                    lat = 52.389451,
                    lon = 13.077794,
                ),
                title = "MaiSpace 2026",
                link = "https://cfp.ccc-p.org/maispace-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 22, 13, 37, 0),
                to = LocalDateTime.of(2026, 5, 25, 19, 23, 0),
                location = Location(
                    name = "µc3",
                    street = "Schleißheimer Str.",
                    houseNumber = "39",
                    zipCode = "80797",
                    city = "München",
                    lat = 48.153633,
                    lon = 11.5607605,
                ),
                title = "Aktiv Symposium München (ASM) 2026",
                link = "https://wiki.muc.ccc.de/asm:26:start"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 8, 16, 0, 0),
                to = LocalDateTime.of(2026, 5, 10, 18, 0, 0),
                location = Location(
                    name = "Kino Universum Backnang",
                    street = "Sulzbacher Str.",
                    houseNumber = "32",
                    zipCode = "71522",
                    city = "Backnang",
                    lat = 48.9486616,
                    lon = 9.434208,
                ),
                title = "FSCK 2026",
                link = "https://wiki.ctbk.de/FSCK2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 27, 19, 0, 0),
                to = LocalDateTime.of(2026, 5, 27, 20, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Community Workshop | Small is beautiful — using, adapting, and building small language models",
                link = "https://correlaid.org/veranstaltungen/community_ws_SLM_may"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 15, 15, 0, 0),
                to = LocalDateTime.of(2026, 5, 17, 17, 0, 0),
                location = Location(
                    name = "Westspitze Tübingen",
                    street = "Eisenbahnstraße",
                    houseNumber = "1",
                    zipCode = "72072",
                    city = "Tübingen",
                    lat = 48.51625024119991,
                    lon = 9.063219241258452,
                ),
                title = "Tübinger Tage der digitalen Freiheit",
                link = "https://tdf.cttue.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 6, 13, 0, 0),
                to = LocalDateTime.of(2026, 5, 6, 15, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Von Daten zu Wirkung – strategische Datennutzung in der Zivilgesellschaft",
                link = "https://app.guestoo.de/public/event/4275f12f-69b8-4a33-874f-e3f28e0daeb8?lang=de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 19, 10, 0, 0),
                to = LocalDateTime.of(2026, 5, 22, 17, 30, 0),
                location = Location(
                    name = "Estrel Congress Center",
                    street = "Sonnenallee",
                    houseNumber = "225",
                    zipCode = "12057",
                    city = "Berlin",
                    lat = 52.4736275,
                    lon = 13.4588496
                ),
                title = "BiblioCon 2026 Berlin",
                link = "https://2026.bibliocon.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 4, 18, 0, 0),
                to = LocalDateTime.of(2026, 5, 4, 20, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Ein Framework für digitale Nachhaltigkeit",
                link = "https://hm.edu/hochschule_muenchen/nachhaltigkeit_1/ringvorlesung_hm_lectures_for_future_1/ringvorlesung_hm_lectures_for_future.de.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 30, 9, 0, 0),
                to = LocalDateTime.of(2026, 5, 31, 16, 30, 0),
                location = Location(
                    name = "GO BE",
                    street = "Peterstraße",
                    houseNumber = "13",
                    zipCode = "02826",
                    city = "Görlitz",
                    lon = 14.9915592,
                    lat = 51.1573519,
                ),
                title = "Digitale Oberlausitz e.V. Hackathon 2026",
                link = "https://hackathon2026.digitale-oberlausitz.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 29, 12, 0, 0),
                to = LocalDateTime.of(2026, 5, 29, 13, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Citizen Science... und dann?",
                link = "https://www.mitforschen.org/veranstaltungen/digitale-mittagspause"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 5, 9, 30, 0),
                to = LocalDateTime.of(2026, 5, 5, 18, 0, 0),
                location = Location(
                    name = "Verkehrsmuseum Remise",
                    street = "Fruëthstraße",
                    houseNumber = "2",
                    zipCode = "1030",
                    city = "Wien",
                    lon = 16.40759761415302,
                    lat = 48.19650775,
                ),
                title = "Shared Mobility Rocks",
                link = "https://shared-mobility.rocks"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 21, 9, 0, 0),
                to = LocalDateTime.of(2026, 5, 21, 18, 0, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "SCS Summit 2026",
                link = "https://sovereigncloudstack.org/insights/scs-summit-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 4, 14, 0, 0),
                to = LocalDateTime.of(2026, 5, 4, 17, 0, 0),
                location = Location(
                    name = "Raum Oxford (04G01), Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117 ",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Datencafé: Mit Geodaten raumzeitliche Zusammenhänge erforschen",
                link = "https://lab.sbb.berlin/datencafe/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 3, 0, 0, 0),
                to = LocalDateTime.of(2026, 5, 3, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 4, 16, 0, 0),
                to = LocalDateTime.of(2026, 5, 4, 18, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Europas digitale Souveränität stärken: Auf dem Weg zu einer europäischen Web-Daten-Infrastruktur für Web Suche, Analytics und KI",
                link = "https://ak-oss.gi.de/veranstaltung/information/europas-digitale-souveraenitaet-staerken-auf-dem-weg-zu-einer-europaeischen-web-daten-infrastruktur-fuer-web-suche-analytics-und-ki"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 5, 16, 0, 0),
                to = LocalDateTime.of(2026, 5, 5, 17, 0, 0),
                location = Location(
                    name = "Amerika-Gedenkbibliothek | PopUp Saal",
                    street = "Blücherplatz",
                    houseNumber = "1",
                    zipCode = "10961",
                    city = "Berlin",
                    lat = 52.496567199999994,
                    lon = 13.3924936,
                ),
                title = "Einfach Wissen: Die Zukunft des offenen Wissens",
                link = "https://www.zlb.de/veranstaltungsuebersicht/einfach-wissen-die-zukunft-des-offenen-wissens/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 7, 19, 31, 0),
                to = LocalDateTime.of(2026, 5, 7, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 8, 13, 0, 0),
                to = LocalDateTime.of(2026, 5, 8, 13, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Cultural Heritage Data für die Forschung (Angela Dressen)",
                link = "https://digitale-kunstgeschichte.de/aktuelles/lunch-and-learn-zur-digitalen-kunstgeschichte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 28, 9, 0, 0),
                to = LocalDateTime.of(2026, 5, 28, 16, 0, 0),
                location = Location(
                    name = "Festsaal im Roten Rathaus",
                    street = "Rathausstraße",
                    houseNumber = "15",
                    zipCode = "10178",
                    city = "Berlin",
                    online = false,
                    lat = 52.5182718,
                    lon = 13.407830899999999
                ),
                title = "Berlin Open Data Day 2026",
                link = "https://sweapevent.com/b?p=berlinopendataday2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 8, 18, 0, 0),
                to = LocalDateTime.of(2026, 5, 10, 13, 0, 0),
                location = Location(
                    name = "Werkhof",
                    street = "Schaufelder Str.",
                    houseNumber = "11",
                    zipCode = "30167",
                    city = "Hannover",
                    lat = 52.388493350000005,
                    lon = 9.718957817670056
                ),
                title = "FemNetzCon 2026",
                link = "https://de.wikipedia.org/wiki/Wikipedia:WikiProjekt_FemNetz/FemNetzCon_2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 21, 11, 0, 0),
                to = LocalDateTime.of(2026, 5, 21, 12, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "openCode Connect Mai: REINVENT - Recherche und Inventur von Open-Source-Lösungen für die ländliche Daseinsvorsorge",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-mai-2026-5853"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 5, 20, 0, 0),
                to = LocalDateTime.of(2026, 5, 5, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "156. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 4, 16, 0, 0),
                to = LocalDateTime.of(2026, 5, 4, 18, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Europas digitale Souveränität stärken: Auf dem Weg zu einer europäischen Web-Daten-Infrastruktur für Web Suche, Analytics und KI",
                link = "https://ak-oss.gi.de/veranstaltung/information/europas-digitale-souveraenitaet-staerken-auf-dem-weg-zu-einer-europaeischen-web-daten-infrastruktur-fuer-web-suche-analytics-und-ki"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 5, 16, 30, 0),
                to = LocalDateTime.of(2026, 5, 5, 20, 0, 0),
                location = Location(
                    name = "Stadt Osnabrück - Dienststelle",
                    street = "Sedanstr.",
                    houseNumber = "109",
                    zipCode = "49076",
                    city = "Osnabrück",
                    lat = 52.288468099999996,
                    lon = 8.0125517
                ),
                title = "2. GovTech Hackathon - KickOff",
                link = "https://app.guestoo.de/public/event/a616383b-9d4a-46ea-b631-f420bfec1a0e?lang=de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 29, 10, 0, 0),
                to = LocalDateTime.of(2026, 5, 29, 16, 0, 0),
                location = Location(
                    name = "Fachhochschule für Verwaltung und Dienstleistung",
                    street = "Rehmkamp",
                    houseNumber = "10",
                    zipCode = "24161",
                    city = "Altenholz",
                    lat = 54.4020607,
                    lon = 10.133054099999999
                ),
                title = "Zukunftskompetenzen für den öffentlichen Dienst gemeinsam entwickeln",
                link = "https://negz.org/event/future-skills-lab-lernen-vernetzen-gestalten/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 22, 10, 0, 0),
                to = LocalDateTime.of(2026, 5, 22, 11, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Reusing energy data: working towards a smarter and greener Europe",
                link = "https://dataeuropaacademy.clickmeeting.com/webinar-reusing-energy-data-working-towards-a-smarter-and-greener-europe-/register"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 21, 0, 0, 0),
                to = LocalDateTime.of(2026, 5, 25, 23, 59, 59),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "Matrix Community Summit 2026",
                link = "https://matrix-community.events/conferences/2026-summit.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 7, 18, 0, 0),
                to = LocalDateTime.of(2026, 5, 7, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 7, 12, 30, 0),
                to = LocalDateTime.of(2026, 5, 7, 14, 0, 0),
                location = Location(
                    name = "Zentralbibliothek",
                    street = "Konrad-Adenauer-Platz",
                    houseNumber = "1",
                    zipCode = "40210",
                    city = "Düsseldorf",
                    lon = 6.7929365,
                    lat = 51.2221174,
                ),
                title = "Unsere Grundrechte im Internet - Wo sind sie bedroht und wie können wir sie schützen?",
                link = "https://www.wikimedia.de/veranstaltungen/unsere-grundrechte-im-internet/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 13, 14, 30, 0),
                to = LocalDateTime.of(2026, 5, 13, 16, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Ecosystem Development and Citizen-Centric Services",
                link = "https://egovernment-podcast.com/event/ecosystem-development-and-citizen-centric-services/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 13, 8, 30, 0),
                to = LocalDateTime.of(2026, 5, 13, 18, 0, 0),
                location = Location(
                    name = "Kontor Eventhalle",
                    street = "Hugo-John-Straße",
                    houseNumber = "8",
                    zipCode = "99086",
                    city = "Erfurt",
                    lon = 11.0369517,
                    lat = 51.0022646,
                ),
                title = "Mit künstlicher Intelligenz die Verwaltung von morgen gestalten",
                link = "https://egovernment-podcast.com/event/mit-kuenstlicher-intelligenz-die-verwaltung-von-morgen-gestalten/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 6, 16, 0, 0),
                to = LocalDateTime.of(2026, 5, 6, 18, 0, 0),
                location = Location(
                    name = "Retro Computing Lab",
                    street = "Emil-Hilb-Weg",
                    houseNumber = "23",
                    zipCode = "97074",
                    city = "Würzburg",
                    online = true,
                    lon = 9.970664099999999,
                    lat = 49.7861672,
                ),
                title = "Digitale Souveränität",
                link = "https://www.uni-wuerzburg.de/aktuelles/veranstaltungen/detail/news/digitale-souveraenitaet/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 9, 12, 0, 0),
                to = LocalDateTime.of(2026, 5, 9, 18, 0, 0),
                location = Location(
                    name = "Universität Potsdam: Campus II - Golm",
                    street = "Karl-Liebknecht-Straße",
                    houseNumber = "24-25",
                    zipCode = "14476",
                    city = "Potsdam",
                    lat = 52.4084412,
                    lon = 12.9761997
                ),
                title = "Potsdamer Tag der Wissenschaft",
                link = "https://potsdamertagderwissenschaften.de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 6, 12, 30, 0),
                to = LocalDateTime.of(2026, 5, 6, 13, 15, 0),
                location = Location(
                    online = true,
                ),
                title = "BMUKN Community Treff – Learn & Lunch: Praxisleitfäden zur Workshopreihe \"Sovereign, Sustainable. Digital.\"",
                link = "https://www.bundesumweltministerium.de/veranstaltung/bmukn-community-treff-learn-lunch-praxisleitfaeden-zur-workshopreihe-sovereign-sustainable-digital"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 19, 10, 0, 0),
                to = LocalDateTime.of(2026, 5, 19, 15, 15, 0),
                location = Location(
                    name = "Lichthof des BMUKN in Berlin",
                    street = "Stresemannstraße",
                    houseNumber = "128",
                    zipCode = "10117",
                    city = "Berlin",
                    lat = 52.5080337,
                    lon = 13.3785823
                ),
                title = "Netzwerkkonferenz",
                link = "https://www.neress.de/termine/neress-konferenzen/save-the-date-netzwerkkonferenz/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 5, 18, 9, 0, 0),
                to = LocalDateTime.of(2026, 5, 20, 17, 0, 0),
                location = Location(
                    name = "STATION Berlin",
                    street = "Luckenwalder Straße",
                    houseNumber = "4-6",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.49868925,
                    lon = 13.374857573182297
                ),
                title = "re:publica 26",
                link = "https://re-publica.com/de"
            )
        )
        val comparator = compareBy<Event> { it.from }.thenComparator({ a, b -> compareValues(a.title, b.title) })
        return events.sortedWith(comparator).toMutableList()
    }

    private fun createApril2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 3, 15, 0, 0),
                to = LocalDateTime.of(2026, 4, 6, 15, 30, 0),
                location = Location(
                    name = "Universität Koblenz",
                    street = "Universitätsstraße",
                    houseNumber = "1",
                    zipCode = "56070",
                    city = "Koblenz-Metternich",
                    lon = 7.558307699999999,
                    lat = 50.3635854,
                ),
                title = "Easterhegg 2026",
                link = "https://eh23.easterhegg.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 5, 0, 0, 0),
                to = LocalDateTime.of(2026, 4, 5, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 9, 11, 0, 0),
                to = LocalDateTime.of(2026, 4, 9, 12, 0, 0),
                location = Location(online = true),
                title = "CorrelCompact - Diskriminierung durch KI: Wie kommt das und was können wir dagegen tun?",
                link = "https://correlaid.org/veranstaltungen/cc26-diskriminierung"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 10, 14, 0, 0),
                to = LocalDateTime.of(2026, 4, 11, 14, 0, 0),
                location = Location(
                    name = "HPI Campus II",
                    street = "August-Bebel-Str.",
                    houseNumber = "88",
                    zipCode = "14482",
                    city = "Potsdam",
                    lon = 13.124569699999999,
                    lat = 52.392156199999995,
                ),
                title = "Hack HPI 2026 - Agriculture, Climate & Tech",
                link = "https://hackhpi.org"
            )
        )

        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 7, 20, 0, 0),
                to = LocalDateTime.of(2026, 4, 7, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true
                ),
                title = "155. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2026/04/155-netzpolitscher-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 9, 9, 0, 0),
                to = LocalDateTime.of(2026, 4, 9, 10, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Green-AI Hub-Workshop: Data Readiness für KI-Projekte",
                link = "https://www.z-u-g.org/veranstaltungen/green-ai-hub-workshop-data-readiness-fuer-ki-projekte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 10, 13, 0, 0),
                to = LocalDateTime.of(2026, 4, 11, 18, 30, 0),
                location = Location(
                    name = "TU Graz, Campus Inffeldgasse",
                    street = "Inffeldgasse",
                    houseNumber = "25",
                    zipCode = "8010",
                    city = "Graz (Österreich)",
                    lat = 47.057997199999996,
                    lon = 15.4609799
                ),
                title = "Grazer Linuxtage 2026",
                link = "https://www.linuxtage.at/de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 10, 15, 30, 0),
                to = LocalDateTime.of(2026, 4, 12, 16, 0, 0),
                location = Location(
                    name = "FMP1",
                    street = "Franz-Mehring-Platz",
                    houseNumber = "1",
                    zipCode = "10243",
                    city = "Berlin",
                    lat = 52.5128001,
                    lon = 13.4402215
                ),
                title = "Cables of Resistence",
                link = "https://cableresist.de/de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 12, 10, 0, 0),
                to = LocalDateTime.of(2026, 4, 12, 18, 30, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "OpenStreetMap Hack-Weekend Berlin",
                link = "https://www.wikimedia.de/veranstaltungen/openstreetmap-hackweekend-berlin-brandenburg/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 12, 14, 30, 0),
                to = LocalDateTime.of(2026, 4, 12, 17, 0, 0),
                location = Location(
                    name = "Amerika-Gedenkbibliothek",
                    street = "Blücherplatz",
                    houseNumber = "1",
                    zipCode = "10961",
                    city = "Berlin",
                    lat = 52.496567199999994,
                    lon = 13.3924936,
                ),
                title = "KI, was ist das eigentlich und welche Macht steckt dahinter",
                link = "https://pretix.eu/SUPERRR/kixbibliotheken/4891193/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 13, 10, 0, 0),
                to = LocalDateTime.of(2026, 4, 13, 12, 30, 0),
                location = Location(
                    online = true
                ),
                title = "What the Hype? Eine Einführung in die Grundlagen des maschinellen Lernens für Kulturerbeinstitutionen (Machine-Learning-Montag I)",
                link = "https://www.digis-berlin.de/veranstaltungen/workshops/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 13, 12, 0, 0),
                to = LocalDateTime.of(2026, 4, 13, 13, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Green Economy und KI – Webinar 1: Materialeinsparung in der Produktion durch KI",
                link = "https://www.z-u-g.org/veranstaltungen/green-economy-und-ki-webinar-1-materialeinsparung-in-der-produktion-durch-ki/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 13, 14, 0, 0),
                to = LocalDateTime.of(2026, 4, 13, 17, 0, 0),
                location = Location(
                    name = "Raum Oxford (04G01), Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117 ",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Datencafé: Qalamos - Globales Schrifterbe digital entdecken und visualisieren",
                link = "https://lab.sbb.berlin/datencafe/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 13, 17, 0, 0),
                to = LocalDateTime.of(2026, 4, 13, 21, 0, 0),
                location = Location(
                    name = "Weizenbaum-Institut",
                    street = "Hardenbergstr.",
                    houseNumber = "32",
                    zipCode = "10623",
                    city = "Berlin",
                    lon = 13.3292227,
                    lat = 52.5081411
                ),
                title = "Reclaim the Cloud! Contesting, Resisting and Reimagining Data Centers",
                link = "https://www.weizenbaum-institut.de/veranstaltungen/detailseite/reclaim-the-cloud-contesting-resisting-and-reimagining-data-centers/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 13, 18, 0, 0),
                to = LocalDateTime.of(2026, 4, 13, 21, 0, 0),
                location = Location(
                    online = true,
                    name = "TMF e.V.",
                    street = "Charlottenstraße",
                    houseNumber = "42",
                    zipCode = "10117",
                    city = "Berlin",
                    lon = 13.3903278,
                    lat = 52.5185963,
                ),
                title = "Health-IT Talk: MII-Update: 10 Jahre",
                link = "https://www.eventbrite.de/e/health-it-talk-mii-update-10-jahre-tickets-1984869050762"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 14, 9, 0, 0),
                to = LocalDateTime.of(2026, 4, 14, 9, 45, 0),
                location = Location(
                    online = true
                ),
                title = "Green-AI Hub-Workshop: Wie DPP und KI zirkuläre Entscheidungen ermöglichen",
                link = "https://www.z-u-g.org/veranstaltungen/green-ai-hub-workshop-wie-dpp-und-ki-zirkulaere-entscheidungen-ermoeglichen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 14, 18, 0, 0),
                to = LocalDateTime.of(2026, 4, 14, 19, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Demokratie unter Druck – zivilgesellschaftliche und wissenschaftliche Strukturen stärken",
                link = "https://www.weizenbaum-institut.de/veranstaltungen/detailseite/demokratie-unter-druck-zivilgesellschaftliche-und-wissenschaftliche-strukturen-staerken/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 15, 9, 0, 0),
                to = LocalDateTime.of(2026, 4, 17, 14, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Berliner Energietage 2026 (digital)",
                link = "https://www.energietage.de/kongress/gesamtprogramm.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 15, 14, 0, 0),
                to = LocalDateTime.of(2026, 4, 15, 16, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Gute Antworten aus KI-Tools holen – Prompt & Knowledge Engineering für die Migrationsarbeit",
                link = "https://civic-data.de/veranstaltung/gute-antworten-aus-ki-tools-holen-prompt-knowledge-engineering-fuer-die-migrationsarbeit/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 15, 16, 0, 0),
                to = LocalDateTime.of(2026, 4, 15, 17, 30, 0),
                location = Location(online = true),
                title = "Neue Ziele: Sitzung des AK Low Code",
                link = "https://negz.org/termin/neue-ziele-sitzung-des-ak-low-code/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 16, 19, 0, 0),
                to = LocalDateTime.of(2026, 4, 16, 22, 0, 0),
                location = Location(
                    name = "Karl der Grosse",
                    street = "Kirchgasse",
                    houseNumber = "14",
                    zipCode = "8001",
                    city = "Zürich (Schweiz)",
                    lat = 47.3697813,
                    lon = 8.5445846
                ),
                title = "Netzpolitischer Abend in Zürich",
                link = "https://www.digitale-gesellschaft.ch/event/netzpolitischer-abend-in-zuerich/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 17, 9, 0, 0),
                to = LocalDateTime.of(2026, 4, 17, 10, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Die FITKO stellt vor: So profitieren Sie von Deutscher Verwaltungscloud und neuem Marktplatz Deutschland Digital",
                link = "https://www.fitko.de/veranstaltung/detail/infoveranstaltung-die-fitko-stellt-vor-so-profitieren-sie-von-deutscher-verwaltungscloud-und-neuem-marktplatz-deutschland-digital"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 21, 10, 0, 0),
                to = LocalDateTime.of(2026, 4, 22, 20, 0, 0),
                location = Location(
                    name = "AXICA - Kongress- & Tagungszentrum",
                    street = "Pariser Platz",
                    houseNumber = "3",
                    zipCode = "10117",
                    city = "Berlin",
                    lat = 52.515378999999996,
                    lon = 13.3790482,
                ),
                title = "Sustainable Economy Summit 2026",
                link = "https://sustainable-economy-summit.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 21, 13, 0, 0),
                to = LocalDateTime.of(2026, 4, 21, 15, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Online-Workshop: Daten Visualisierung und Data Storytelling und wie Du mit Daten überzeugen kannst",
                link = "https://civic-data.de/veranstaltung/save-the-date-online-workshop-daten-visualisierung-und-storytelling/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 21, 18, 0, 0),
                to = LocalDateTime.of(2026, 4, 21, 20, 0, 0),
                location = Location(
                    name = "Weizenbaum-Institut",
                    street = "Hardenbergstr.",
                    houseNumber = "32",
                    zipCode = "10623",
                    city = "Berlin",
                    lon = 13.3292227,
                    lat = 52.5081411
                ),
                title = "Weizenbaum Report 2026: Politische Partizipation in Deutschland",
                link = "https://www.weizenbaum-institut.de/veranstaltungen/detailseite/weizenbaum-report-2026-politische-partizipation-in-deutschland/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 22, 9, 0, 0),
                to = LocalDateTime.of(2026, 4, 22, 16, 0, 0),
                location = Location(
                    name = "Design Offices Hamburg Hammerbrook",
                    street = "Sachsenstraße",
                    houseNumber = "20",
                    zipCode = "20097",
                    city = "Hamburg",
                    lat = 53.5467142,
                    lon = 10.0278086
                ),
                title = "5. Open Data Barcamp",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/5-open-data-barcamp-2026-einladungsseite"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 22, 10, 0, 0),
                to = LocalDateTime.of(2026, 4, 22, 16, 30, 0),
                location = Location(
                    name = "KOMED im Mediapark Köln",
                    street = "Im Mediapark",
                    houseNumber = "7",
                    zipCode = "50670",
                    city = "Köln",
                    lat = 50.9487249,
                    lon = 6.943300842058996
                ),
                title = "Barcamp kommunaler Klimaschutz 2026",
                link = "https://difu.de/veranstaltungen/2026-04-22/barcamp-kommunaler-klimaschutz-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 23, 8, 0, 0),
                to = LocalDateTime.of(2026, 4, 23, 20, 0, 0),
                location = Location(online = true),
                title = "Girls Day Online Events",
                link = "https://www.girls-day.de/aktuelles/girls-day/auf-einen-blick"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 23, 9, 0, 0),
                to = LocalDateTime.of(2026, 4, 23, 15, 0, 0),
                location = Location(
                    name = "Technologiestiftung Berlin",
                    street = "Grunewaldstraße",
                    houseNumber = "61-62",
                    zipCode = "12101",
                    city = "Berlin",
                    lat = 52.4886206,
                    lon = 13.34277
                ),
                title = "Girls' Day: Tech meets Teamwork: Hinter den Kulissen digitaler Projekt",
                link = "https://citylab-berlin.org/de/events/girls-day-tech-meets-teamwork-hinter-den-kulissen-digitaler-projekte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 23, 11, 0, 0),
                to = LocalDateTime.of(2026, 4, 23, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect April 2026 - Kiezbox 2.0: resiliente und bürgernahe Krisenkommunikation bei Stromausfällen",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-april-2026-5740"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 23, 12, 0, 0),
                to = LocalDateTime.of(2026, 4, 23, 12, 30, 0),
                location = Location(online = true),
                title = "Civic Data Lab Espresso Talk: Model Context Protocol (MCP) – Wie der neue Standard KI-Anwendungen mit Daten und Tools verbindet",
                link = "https://correlaid.org/veranstaltungen/espresso_mcp"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 23, 18, 0, 0),
                to = LocalDateTime.of(2026, 4, 23, 19, 30, 0),
                location = Location(online = true),
                title = "CDO-Talk: Digitalisieren reicht nicht – Warum Aufgaben hinterfragen Führungssache ist",
                link = "https://negz.org/termin/cdo-talk-digitalisieren-reicht-nicht/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 24, 12, 0, 0),
                to = LocalDateTime.of(2026, 4, 24, 13, 0, 0),
                location = Location(online = true),
                title = "mitforschen Projekte am Freitag",
                link = "https://www.mitforschen.org/veranstaltungen/digitale-mittagspause"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 25, 8, 45, 0),
                to = LocalDateTime.of(2026, 4, 25, 16, 0, 0),
                location = Location(
                    name = "LabSpace PHBern",
                    street = "Fabrikstrasse",
                    houseNumber = "8",
                    zipCode = "3012",
                    city = "Bern (Schweiz)",
                    lat = 46.9535363,
                    lon = 7.4230048
                ),
                title = "Open Education Day",
                link = "https://openeducationday.ch"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 27, 10, 0, 0),
                to = LocalDateTime.of(2026, 4, 27, 12, 30, 0),
                location = Location(
                    online = true
                ),
                title = "KI und Recht für Kulturerbe-Einrichtungen: Vortrag und Q&A (Machine-Learning-Montag II)",
                link = "https://www.digis-berlin.de/veranstaltungen/workshops/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 28, 19, 30, 0),
                to = LocalDateTime.of(2026, 4, 28, 21, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Verkehrswende-Meetup: Ciclomapa",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup/Meetup_2026-04-28"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 29, 13, 30, 0),
                to = LocalDateTime.of(2026, 4, 29, 18, 30, 0),
                location = Location(
                    name = "Weizenbaum-Institut",
                    street = "Hardenbergstr.",
                    houseNumber = "32",
                    zipCode = "10623",
                    city = "Berlin",
                    lon = 13.3292227,
                    lat = 52.5081411
                ),
                title = "Hype oder echter Mehrwert für Prozesse? Agentic AI im Prozessmanagement erfolgreich einsetzen",
                link = "https://www.weizenbaum-institut.de/veranstaltungen/detailseite/hype-oder-echter-mehrwert-fuer-prozesse-agentic-ai-im-prozessmanagement-erfolgreich-einsetzen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 29, 15, 0, 0),
                to = LocalDateTime.of(2026, 4, 29, 16, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Digitale Werkzeuge für den Natürlichen Klimaschutz",
                link = "https://www.z-u-g.org/veranstaltungen/digitale-werkzeuge-fuer-den-natuerlichen-klimaschutz-1/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 29, 18, 0, 0),
                to = LocalDateTime.of(2026, 4, 29, 21, 0, 0),
                location = Location(
                    name = "Technologiestiftung Berlin - CityLAB",
                    street = "Platz der Luftbrücke",
                    houseNumber = "4",
                    zipCode = "12101",
                    city = "Berlin",
                    lat = 52.4838796,
                    lon = 13.3885778
                ),
                title = "Maptime – Karten jenseits des Bildschirms",
                link = "https://citylab-berlin.org/de/events/maptime-karten-jenseits-des-bildschirms/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 4, 30, 9, 30, 0),
                to = LocalDateTime.of(2026, 4, 30, 12, 30, 0),
                location = Location(online = true),
                title = "Civic Data Lab Gemeinsam Machen: Wie kann Deployment mit wenig Mitteln und Ressourcen nachhaltig gelingen?",
                link = "https://correlaid.org/veranstaltungen/gemeinsam_machen_deployment"
            )
        )
        return events.sortedBy { it.from }.toMutableList()
    }

    private fun createMarch2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 1, 0, 0, 0),
                to = LocalDateTime.of(2026, 3, 1, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 2, 14, 0, 0),
                to = LocalDateTime.of(2026, 3, 2, 17, 0, 0),
                location = Location(
                    name = "Raum Oxford (04G01), Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117 ",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Datencafé: Automatische Texterkennung mit eScriptorium",
                link = "https://lab.sbb.berlin/datencafe/"
            )
        )

        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 11, 11, 0, 0),
                to = LocalDateTime.of(2026, 3, 11, 16, 0, 0),
                location = Location(online = true),
                title = "The Future of Open Data",
                link = "https://okfn.org/en/events/the-future-of-open-data/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 3, 14, 0, 0),
                to = LocalDateTime.of(2026, 3, 5, 17, 0, 0),
                location = Location(
                    name = "Messe Karlsruhe",
                    street = "Messeallee",
                    houseNumber = "1",
                    zipCode = "76287 ",
                    city = "Rheinstetten",
                    lon = 8.330416699999999,
                    lat = 48.9808646,
                ),
                title = "IT-TRANS – Die Internationale Fachmesse mit Kongressplattform für digitale Mobilität",
                link = "https://www.it-trans.org/de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 12, 14, 0, 0),
                to = LocalDateTime.of(2026, 3, 12, 15, 30, 0),
                location = Location(online = true),
                title = "Podiumsdiskussion: Wie sollte eine faire Finanzierung von Open Access aussehen?",
                link = "https://blogs.fu-berlin.de/open-research-berlin/2026/02/27/quo-vadis-faire-finanzierung-open-access/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 6, 14, 0, 0),
                to = LocalDateTime.of(2026, 3, 8, 14, 0, 0),
                location = Location(
                    name = "Institut für Ur- und Frühgeschichte, Christian-Albrechts-Universität, Raum 148 (PC-Labor)",
                    street = "Johanna-Mestorf-Straße",
                    houseNumber = "6",
                    zipCode = "24118 ",
                    city = "Kiel",
                    lon = 10.1243789,
                    lat = 54.3392203,
                ),
                title = "Archaeogaming Hackathon Kiel",
                link = "https://dikopa.net/2026/01/ankuendigung-archaeogaming-hackathon-kiel-6-8-3-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 3, 13, 0, 0),
                to = LocalDateTime.of(2026, 3, 3, 13, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Das Open Heritage Statement",
                link = "https://www.wikimedia.de/veranstaltungen/das-open-heritage-statement/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 6, 13, 0, 0),
                to = LocalDateTime.of(2026, 3, 6, 13, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "NFDI4Objects, Forschungsdateninfrastruktur für materielle Hinterlassenschaften aus Menschheits- und Umweltgeschichte (Anja Gerber)",
                link = "https://digitale-kunstgeschichte.de/aktuelles/lunch-and-learn-zur-digitalen-kunstgeschichte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 5, 10, 0, 0),
                to = LocalDateTime.of(2026, 3, 5, 14, 0, 0),
                location = Location(
                    name = "Offenen Kanal Flensburg",
                    street = "Sankt-Jürgen-Straße",
                    houseNumber = "95",
                    zipCode = "24937",
                    city = "Flensburg",
                    lon = 9.4422652,
                    lat = 54.7916207
                ),
                title = "Mit Offene Daten, Vorträge und Vernetzung",
                link = "https://opendataday-flensburg.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 6, 19, 0, 0),
                to = LocalDateTime.of(2026, 3, 8, 21, 0, 0),
                location = Location(
                    name = "WIR-Haus",
                    street = "Wilhelmstraße",
                    houseNumber = "189",
                    zipCode = "42489",
                    city = "Wülfrath",
                    lon = 4.436951259577029,
                    lat = 50.468529174564935
                ),
                title = "Hack im Pott",
                link = "https://hackimpott.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 7, 0, 0, 0),
                to = LocalDateTime.of(2026, 3, 13, 23, 59, 59),
                location = Location(online = true),
                title = "Open Data Day 2026",
                link = "https://opendataday.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 7, 10, 0, 0),
                to = LocalDateTime.of(2026, 3, 7, 18, 0, 0),
                location = Location(
                    name = "Offenen Kanal Flensburg",
                    street = "Sankt-Jürgen-Straße",
                    houseNumber = "95",
                    zipCode = "24937",
                    city = "Flensburg",
                    lon = 9.4422652,
                    lat = 54.7916207
                ),
                title = "Mit offenen Karten: Ein Hackathon mit Kartenanwendungen im Fokus",
                link = "https://opendataday-flensburg.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 1, 0, 0, 0),
                to = LocalDateTime.of(2026, 3, 8, 23, 59, 59),
                location = Location(online = true),
                title = "Open Data Day 2026",
                link = "https://opendataday.org/de/events/2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 12, 19, 0, 0),
                to = LocalDateTime.of(2026, 3, 12, 21, 0, 0),
                location = Location(
                    name = "Marstall | Lesesaal Patente & Normen, TIB – Technische Informationsbibliothek",
                    street = "Welfengarten",
                    houseNumber = "1a",
                    zipCode = "30167",
                    city = "Hannover",
                    lat = 52.38204415985828,
                    lon = 9.720253442585033
                ),
                title = "Datenatlas - Im Dickicht der digitalen Verwaltung",
                link = "https://technik-salon.de/2026/03/12/datenatlas.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 21, 9, 0, 0),
                to = LocalDateTime.of(2026, 3, 21, 16, 0, 0),
                location = Location(
                    name = "IT-Referat der Stadt München, Qubes Gebäude",
                    street = "Agnes-Pockels-Bogen",
                    houseNumber = "33",
                    zipCode = "80992",
                    city = "München",
                    lat = 48.17402935,
                    lon = 11.533678297485846
                ),
                title = "Open Data Day 2026 in München",
                link = "https://muenchen.digital/veranstaltungen/open-data-day-2026.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 3, 20, 0, 0),
                to = LocalDateTime.of(2026, 3, 3, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "154. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2026/02/154-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 11, 13, 0, 0),
                to = LocalDateTime.of(2026, 3, 12, 13, 15, 0),
                location = Location(
                    name = "Umweltbundesamt",
                    street = "Wörlitzer Platz",
                    houseNumber = "1",
                    zipCode = "06844",
                    city = "Dessau-Roßlau",
                    lat = 51.84250085,
                    lon = 12.239350592988522
                ),
                title = "From niche to centre: mainstreaming circular lifestyles in European cities",
                link = "https://www.umweltbundesamt.de/fachkonferenz-von-der-nische-ins-zentrum-zirkulaere"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 16, 10, 0, 0),
                to = LocalDateTime.of(2026, 3, 17, 17, 30, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "FOSS Backstage",
                link = "https://26.foss-backstage.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 5, 18, 0, 0),
                to = LocalDateTime.of(2026, 3, 5, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 5, 19, 31, 0),
                to = LocalDateTime.of(2026, 3, 5, 20, 30, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bbb.tu-dresden.de/rooms/qje-7si-xu1-lul/join"
                ),
                title = "Bits & Bäume Community Vernetzungstreffen",
                link = "https://discourse.bits-und-baeume.org/t/2025-03-06-online-community-treffen-19-31-uhr/1602"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 20, 17, 0, 0),
                to = LocalDateTime.of(2026, 3, 21, 18, 0, 0),
                location = Location(
                    name = "tba",
                    street = "",
                    houseNumber = "",
                    zipCode = "60311",
                    city = "Frankfurt/Main",
                    lat = 50.1106444,
                    lon = 8.6820917
                ),
                title = "Datendialog",
                link = "https://correlaid.org/veranstaltungen/datendialog-mar2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 28, 9, 0, 0),
                to = LocalDateTime.of(2026, 3, 29, 18, 0, 0),
                location = Location(
                    name = "Technische Universität Chemnitz, Zentrales Hörsaal- und Seminargebäude",
                    street = "Reichenhainer Straße",
                    houseNumber = "90",
                    zipCode = "09126",
                    city = "Chemnitz",
                    lat = 50.8135282,
                    lon = 12.92920661940131
                ),
                title = "Chemnitzer Linux-Tage",
                link = "https://chemnitzer.linux-tage.de/2026/de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 5, 11, 0, 0),
                to = LocalDateTime.of(2026, 3, 5, 12, 0, 0),
                location = Location(online = true),
                title = "CorrelCompact: Wirkungsbericht für die Tonne? Wirkungsdaten besser aufbereiten",
                link = "https://correlaid.org/veranstaltungen/cc26-wirkungsbericht"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 25, 9, 0, 0),
                to = LocalDateTime.of(2026, 3, 25, 14, 30, 0),
                location = Location(
                    name = "SBB CFF FFS – Hauptsitz, HS1",
                    street = "Hilfikerstrasse",
                    houseNumber = "1",
                    zipCode = "3014",
                    city = "Bern",
                    lat = 46.9678201,
                    lon = 7.4631688
                ),
                title = "opentransportdata.swiss Community Day",
                link = "https://opentransportdata.swiss/de/25-maerz-2026-opentransportdata-swiss-community-day/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 25, 10, 0, 0),
                to = LocalDateTime.of(2026, 3, 28, 16, 45, 0),
                location = Location(
                    name = "Zentrales Hörsaalgebäude (ZHG), Georg-August-Universität Göttingen",
                    street = "Platz der Göttinger Sieben",
                    houseNumber = "5",
                    zipCode = "37073",
                    city = "Göttingen",
                    lat = 51.54092,
                    lon = 9.93581
                ),
                title = "FOSSGIS",
                link = "https://fossgis-konferenz.de/2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 28, 10, 0, 0),
                to = LocalDateTime.of(2026, 3, 28, 23, 59, 59),
                location = Location(name = "diverse"),
                title = "Tag des offenen Hackspace",
                link = "https://md.ccc-mannheim.de/tdoh-spaces26"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 24, 19, 30, 0),
                to = LocalDateTime.of(2026, 3, 24, 21, 0, 0),
                location = Location(online = true),
                title = "Verkehrswende-Meetup",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup#Meetups"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 27, 15, 30, 0),
                to = LocalDateTime.of(2026, 3, 29, 14, 0, 0),
                location = Location(
                    name = "Museum Schnütgen",
                    street = "Cäcilienstraße",
                    houseNumber = "29–33",
                    zipCode = "50667",
                    city = "Köln",
                    lat = 50.9347912,
                    lon = 6.9516632
                ),
                title = "Art History Loves Wiki 2026",
                link = "https://de.wikipedia.org/wiki/Wikipedia:Art_History_Loves_Wiki"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 27, 16, 0, 0),
                to = LocalDateTime.of(2026, 3, 27, 19, 0, 0),
                location = Location(
                    name = "Freie Universität Berlin, Hörsaal 1a",
                    street = "Habelschwerdter Allee",
                    houseNumber = "45",
                    zipCode = "14195",
                    city = "Berlin",
                    lat = 52.451914599999995,
                    lon = 13.2882492
                ),
                title = "Abschlussveranstaltung Gesunde und gerechte Mobilität für alle in Berlin",
                link = "https://www.ioew.de/veranstaltung/gesunde-und-gerechte-mobilitaet-fuer-alle-in-berlin"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 27, 16, 0, 0),
                to = LocalDateTime.of(2026, 3, 27, 19, 0, 0),
                location = Location(
                    name = "Das Labor",
                    street = "Alleestraße",
                    houseNumber = "50",
                    zipCode = "44793",
                    city = "Bochum",
                    lat = 52.451914599999995,
                    lon = 13.2882492
                ),
                title = "spring(); break;",
                link = "https://wiki.das-labor.org/w/Veranstaltung/springbreak_2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 4, 20, 0, 0),
                to = LocalDateTime.of(2026, 3, 4, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: Organic Maps - Public Transport for everyone",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 3, 18, 20, 0, 0),
                to = LocalDateTime.of(2026, 3, 18, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: OpenTNF - a geopackage based INSPIRE DS TN data format for roadnetworks",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        return events
    }

    private fun createFebruary2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 31, 9, 0, 0),
                to = LocalDateTime.of(2026, 2, 1, 17, 0, 0),
                location = Location(
                    name = "Université libre de Bruxelles (ULB) Solbosch Campus",
                    street = "Avenue Franklin Roosevelt",
                    houseNumber = "50",
                    zipCode = "1050",
                    city = "Brüssel",
                    online = true,
                    onlineLink = "https://live.fosdem.org/",
                    lon = 4.436951259577029,
                    lat = 50.468529174564935
                ),
                title = "Free and Open Source Developers European Meeting (FOSDEM 2026)",
                link = "https://fosdem.org/2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 1, 0, 0, 0),
                to = LocalDateTime.of(2026, 2, 1, 23, 59, 59),
                location = Location(online = true),
                title = "Digital Independence Day",
                link = "https://di.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 2, 14, 0, 0),
                to = LocalDateTime.of(2026, 2, 2, 17, 0, 0),
                location = Location(
                    name = "Raum Oxford (04G01), Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117 ",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Datencafé: Daten mit Marimo explorieren",
                link = "https://lab.sbb.berlin/datencafe/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 4, 10, 0, 0),
                to = LocalDateTime.of(2026, 2, 4, 11, 30, 0),
                location = Location(online = true),
                title = "21. Open-Data-Netzwerktreffen: Mini-Barcamp zu Open Data",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/das-kommunale-open-data-netzwerktreffen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 3, 20, 0, 0),
                to = LocalDateTime.of(2026, 2, 3, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true
                ),
                title = "153. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2026/01/153-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 4, 20, 0, 0),
                to = LocalDateTime.of(2026, 2, 4, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: Mark Stosberg: Sidewalk Priority Toolkit",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 5, 9, 30, 0),
                to = LocalDateTime.of(2026, 2, 5, 12, 30, 0),
                location = Location(online = true),
                title = "Open Data Einführungsworkshop",
                link = "https://correlaid.org/veranstaltungen/workshop-open-data-3"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 5, 18, 0, 0),
                to = LocalDateTime.of(2026, 2, 5, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 5, 19, 31, 0),
                to = LocalDateTime.of(2026, 2, 5, 20, 30, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bbb.tu-dresden.de/rooms/qje-7si-xu1-lul/join"
                ),
                title = "Bits & Bäume Community Vernetzungstreffen",
                link = "https://discourse.bits-und-baeume.org/tag/vernetzungstreffen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 6, 9, 30, 0),
                to = LocalDateTime.of(2026, 2, 6, 17, 0, 0),
                location = Location(
                    name = "Ministerium für Umwelt, Naturschutz und Verkehr des Landes NRW",
                    street = "Emilie-Preyer-Platz",
                    houseNumber = "1",
                    zipCode = "40479",
                    city = "Düsseldorf",
                    lon = 6.7740108,
                    lat = 51.2352584,
                    online = true
                ),
                title = "Daten bewegen NRW - Von der Idee zur Lösung - Ideenwerkstatt für Natur, nachhaltige Mobilität und Klimaanpassung",
                link = "https://beteiligung.nrw.de/portal/MUNV/beteiligung/themen/1018275?zugangscode=gsUmnhnD"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 6, 13, 0, 0),
                to = LocalDateTime.of(2026, 2, 6, 13, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "KI-Trainingsdaten und ihre Bedeutung für die Kunstgeschichte (Sonnja Genia Riedl)",
                link = "https://digitale-kunstgeschichte.de/aktuelles/lunch-and-learn-zur-digitalen-kunstgeschichte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 9, 9, 0, 0),
                to = LocalDateTime.of(2026, 2, 13, 15, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "forschungsdaten.info Love Data Week 2026",
                link = "https://forschungsdaten.info/fdm-im-deutschsprachigen-raum/love-data-week-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 4, 18, 30, 0),
                to = LocalDateTime.of(2026, 2, 4, 20, 0, 0),
                location = Location(
                    name = "Berliner Landeszentrale für politische Bildung, Besuchszentrum",
                    street = "Hardenbergstr.",
                    houseNumber = "22–24",
                    zipCode = "10623",
                    city = "Berlin",
                    lon = 13.3302593,
                    lat = 52.5067651
                ),
                title = "Rainer Mühlhoff: Künstliche Intelligenz und der neue Faschismus",
                link = "https://www.weizenbaum-institut.de/veranstaltungen/detailseite/buchvorstellung-von-rainer-muehlhoff-kuenstliche-intelligenz-und-der-neue-faschismus/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 12, 14, 0, 0),
                to = LocalDateTime.of(2026, 2, 12, 15, 30, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Omnibus beyond Datenschutz: Welche Auswirkungen hat das Paket auf Open Data?",
                link = "https://www.wikimedia.de/veranstaltungen/networks-politics/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 13, 10, 0, 0),
                to = LocalDateTime.of(2026, 2, 13, 11, 30, 0),
                location = Location(online = true),
                title = "Observing our planet through data: Destination Earth",
                link = "https://dataeuropaacademy.clickmeeting.com/622855791/register"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 23, 14, 0, 0),
                to = LocalDateTime.of(2026, 2, 24, 15, 30, 0),
                location = Location(
                    name = "MEDIAN Hotel Hannover Lehrte",
                    street = "Zum Blauen See",
                    houseNumber = "3",
                    zipCode = "31275",
                    city = "Lehrte",
                    online = false,
                    lat = 52.3880356,
                    lon = 9.9696623
                ),
                title = "Zweite Tagung: Offene KI in der Schule",
                link = "https://www.wikimedia.de/veranstaltungen/zweite-tagung-offene-ki-in-der-schule/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 26, 19, 0, 0),
                to = LocalDateTime.of(2026, 2, 26, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "tech from below - 14. Treffen",
                link = "https://techfrombelow.de/2026-02-26/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 13, 18, 30, 0),
                to = LocalDateTime.of(2026, 2, 15, 15, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "7. FilmFrauen Berlinale-Edit-a-thon 2026",
                link = "https://www.wikimedia.de/veranstaltungen/7-filmfrauen-berlinale-edit-a-thon-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 18, 9, 30, 0),
                to = LocalDateTime.of(2026, 2, 18, 15, 30, 0),
                location = Location(
                    name = "Campus der Hochschule Anhalt in Dessau, Audimax",
                    street = "Bauhausstraße",
                    houseNumber = "5",
                    zipCode = "06846",
                    city = "Dessau-Roßlau",
                    online = false,
                    lat = 51.8397429,
                    lon = 12.2286707
                ),
                title = "17. Geofachtag: KI und Geoinformation",
                link = "https://geoobserver.de/2026/01/21/17-geofachtag-des-netzwerk-gis-programm-anmeldung/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 18, 20, 0, 0),
                to = LocalDateTime.of(2026, 2, 18, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: Theo: Bahnvorhersage",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 21, 18, 0, 0),
                to = LocalDateTime.of(2026, 2, 22, 21, 0, 0),
                location = Location(
                    name = "Geofabrik",
                    street = "Amalienstraße",
                    houseNumber = "44",
                    zipCode = "76133",
                    city = "Karlsruhe",
                    online = false,
                    lat = 49.009606,
                    lon = 8.3902072,
                ),
                title = "Karlsruhe Hack Weekend February 2026",
                link = "https://wiki.openstreetmap.org/wiki/Karlsruhe_Hack_Weekend_February_2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 10, 14, 0, 0),
                to = LocalDateTime.of(2026, 2, 10, 15, 0, 0),
                location = Location(online = true),
                title = "Informationsveranstaltung zur Secure Government Container Initiative (SGCI)",
                link = "https://opencode.de/de/aktuelles/events/informationsveranstaltung-zu-container-gov-de-5613"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 19, 12, 0, 0),
                to = LocalDateTime.of(2026, 2, 19, 12, 30, 0),
                location = Location(online = true),
                title = "Learn2RAG: RAG-Systeme einfach umsetzen – mit Alex Rudolph (DRK Rheinland-Pfalz)",
                link = "https://correlaid.org/veranstaltungen/espresso-rag"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 20, 19, 0, 0),
                to = LocalDateTime.of(2026, 2, 21, 22, 0, 0),
                location = Location(
                    name = "Rote Fabrik",
                    street = "Seestrasse",
                    houseNumber = "395",
                    zipCode = "8038",
                    city = "Zürich (Schweiz)",
                    lat = 47.3436842,
                    lon = 8.5357971,
                ),
                title = "Winterkongress der Digitalen Gesellschaft Schweiz",
                link = "https://winterkongress.ch/2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 25, 17, 0, 0),
                to = LocalDateTime.of(2026, 2, 25, 18, 0, 0),
                location = Location(online = true),
                title = "The Promise and Perils of Transparency and Openness",
                link = "https://opendivide.hypotheses.org/open-divide-2025-2026-speakers-and-topics#:~:text=February%202026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 26, 14, 0, 0),
                to = LocalDateTime.of(2026, 2, 26, 15, 30, 0),
                location = Location(online = true),
                title = "Magnifying Open Science: Dashboards",
                link = "https://blogs.fu-berlin.de/open-research-berlin/2025/12/18/save-the-date-for-online-event-series-magnifying-open-science/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 26, 18, 0, 0),
                to = LocalDateTime.of(2026, 2, 26, 19, 0, 0),
                location = Location(online = true),
                title = "CDO-Talk: Hitze sichtbar machen – Datenbasierte Entscheidungen für klimaresiliente Kommunen und Regionen",
                link = "https://negz.org/termin/cdo-talk-hitze-sichtbar-machen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 2, 27, 12, 0, 0),
                to = LocalDateTime.of(2026, 2, 27, 13, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "IQ Wasser: Artenvielfalt gemeinsam erforschen",
                link = "https://www.mitforschen.org/veranstaltungen/digitale-mittagspause"
            )
        )
        return events
    }

    private fun createJanuary2026Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 1, 19, 31, 0),
                to = LocalDateTime.of(2026, 1, 1, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 5, 14, 0, 0),
                to = LocalDateTime.of(2026, 1, 5, 17, 0, 0),
                location = Location(
                    name = "Raum Oxford (04G01), Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117 ",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Datencafé: Verknüpfte Daten in Kalliope mit Python analysieren",
                link = "https://lab.sbb.berlin/datencafe/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 9, 13, 0, 0),
                to = LocalDateTime.of(2026, 1, 9, 13, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Lunch & Learn zur digitalen Kunstgeschichte: Von der Information zum Wissen. Wie kommen wir von unseren relationalen Datenbanken zum Wissensgraphen. (Holger Simon)",
                link = "https://digitale-kunstgeschichte.de/aktuelles/lunch-and-learn-zur-digitalen-kunstgeschichte/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 9, 17, 0, 0),
                to = LocalDateTime.of(2026, 1, 9, 20, 0, 0),
                location = Location(
                    name = "Leerstand als Begegnungsraum",
                    street = "Friedrichstraße",
                    houseNumber = "5",
                    zipCode = "53111",
                    city = "Bonn",
                    lat = 50.73671151565779,
                    lon = 7.098767617408129
                ),
                title = "Kartierungsworkshop: Antiautoritäre Strategien kartieren",
                link = "https://flyinghigh-bonn.org/event/antiautoritare-strategien-kartieren"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 15, 9, 0, 0),
                to = LocalDateTime.of(2026, 1, 15, 18, 0, 0),
                location = Location(
                    name = "Wilhelm von Humboldt-Saal im Haus Unter den Linden der Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117",
                    city = "Berlin",
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Initiative News-Infographics-Analytics-Maps (NIAM 2025)",
                link = "https://news-infographics-analytics-maps.media"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 15, 9, 30, 0),
                to = LocalDateTime.of(2026, 1, 15, 12, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Open Data Einführungsworkshop",
                link = "https://correlaid.org/veranstaltungen/workshop-open-data-3?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 15, 10, 0, 0),
                to = LocalDateTime.of(2026, 1, 15, 10, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Heat Stress Maps – Webinar Invitation",
                link = "https://www.mundialis.de/en/heat-stress-maps-webinar-invitation/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 20, 16, 40, 0),
                to = LocalDateTime.of(2026, 1, 20, 18, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "How to Reduce LLM Hallucinations with Wikidata: Hands-On Fact-Checking Using MCP",
                link = "https://luma.com/7fs5v7os"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 20, 17, 30, 0),
                to = LocalDateTime.of(2026, 1, 20, 19, 0, 0),
                location = Location(
                    name = "Futurium",
                    street = "Alexanderufer",
                    houseNumber = "2",
                    zipCode = "10117",
                    city = "Berlin",
                    lon = 13.374344662701674,
                    lat = 52.524026192695686
                ),
                title = "Auftaktveranstaltung des Wissenschaftsjahres 2026 – Medizin der Zukunft",
                link = "https://www.wissenschaftsjahr.de/2026/veranstaltungen/auftaktveranstaltung"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 8, 18, 0, 0),
                to = LocalDateTime.of(2026, 1, 8, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 9, 16, 0, 0),
                to = LocalDateTime.of(2026, 1, 11, 14, 30, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Transitous Hack Weekend Berlin",
                link = "https://github.com/public-transport/transitous/wiki/Transitous-Hack-Weekend-Berlin,-January-2026"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 27, 19, 30, 0),
                to = LocalDateTime.of(2026, 1, 27, 21, 0, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://osmvideo.cloud68.co/user/chr-g7r-xz3"
                ),
                title = "OSM-Verkehrswende #71",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup/Meetup_2026-01-27"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 22, 18, 0, 0),
                to = LocalDateTime.of(2026, 1, 22, 19, 30, 0),
                location = Location(
                    name = "Campus Bonn",
                    street = "Gotenstr.",
                    houseNumber = "161",
                    zipCode = "53175",
                    city = "Bonn",
                    lon = 7.143035603072974,
                    lat = 50.69669867543533,
                    online = true
                ),
                title = "Ringvorlesung Digital Health: Innovative Forschungsprojekte",
                link = "https://www.fernuni-hagen.de/forschung/schwerpunkte/abd/forschung/digitalhealthcommunity/ringvorlesungdigitalheath.shtml"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 30, 9, 0, 0),
                to = LocalDateTime.of(2026, 1, 30, 18, 0, 0),
                location = Location(online = true),
                title = "EU Open Source Policy Summit 2026",
                link = "https://summit.openforumeurope.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 13, 17, 0, 0),
                to = LocalDateTime.of(2026, 1, 13, 18, 0, 0),
                location = Location(online = true),
                title = "Wo steht die Deutsche Verwaltungscloud (DVC)? – Jour Fixe des AK Cloud",
                link = "https://negz.org/termin/wo-steht-die-dvc-jour-fixe-des-ak-cloud/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 14, 17, 0, 0),
                to = LocalDateTime.of(2026, 1, 14, 18, 0, 0),
                location = Location(online = true),
                title = "AK EU: Erste Sitzung",
                link = "https://negz.org/termin/ak-eu-erste-sitzung/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 27, 9, 0, 0),
                to = LocalDateTime.of(2026, 1, 27, 17, 0, 0),
                location = Location(online = true),
                title = "Staat in die Zukunft 2026 Online-Barcamp",
                link = "https://negz.org/termin/staat-in-die-zukunft-2026/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 29, 9, 0, 0),
                to = LocalDateTime.of(2026, 1, 29, 17, 0, 0),
                location = Location(
                    name = "Campus Altenholz der Fachhochschule für Verwaltung und Dienstleistung",
                    street = "Rehmkamp",
                    houseNumber = "10",
                    zipCode = "24161",
                    city = "Altenholz",
                    lon = 10.133155359546947,
                    lat = 54.402051075067305
                ),
                title = "NEGZ Science Dialog: Lohnt sich Verwaltungsdigitalisierung?",
                link = "https://negz.org/termin/science-dialog-start-des-dialogprozesses/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 28, 17, 0, 0),
                to = LocalDateTime.of(2026, 1, 28, 18, 0, 0),
                location = Location(online = true),
                title = "Legitimizations and subversions of the Open: for an analysis of openwashing in scientific publishing",
                link = "https://opendivide.hypotheses.org/open-divide-2025-2026-speakers-and-topics#:~:text=January%2028"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2026, 1, 22, 11, 0, 0),
                to = LocalDateTime.of(2026, 1, 22, 12, 0, 0),
                location = Location(online = true),
                title = "openCode Connect Januar 2026: Das erste Open Source Sabbatical der Stadt München",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-januar-2026-5386"
            )
        )
        return events
    }

    private fun createDecember2025Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 2, 10, 0, 0),
                to = LocalDateTime.of(2025, 12, 2, 11, 30, 0),
                location = Location(online = true),
                title = "Umwege zu besseren LIDO-Daten. Workflows externer Normdatenanreicherung",
                link = "https://www.digis-berlin.de/workshop-umwege-zu-besseren-lido-daten-workflows-externer-normdatenanreicherung/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 2, 20, 0, 0),
                to = LocalDateTime.of(2025, 12, 2, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "152. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2025/11/152-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 3, 18, 0, 0),
                to = LocalDateTime.of(2025, 12, 3, 19, 30, 0),
                location = Location(
                    name = "Science Schaufenster",
                    street = "Waisenhausdamm",
                    houseNumber = "8",
                    zipCode = "38100",
                    city = "Braunschweig",
                    lat = 52.26147375,
                    lon = 10.524979345097172
                ),
                title = "Microbelix – Die mikrobielle Schatzkiste; Citizen-Science-Projekt zur mikrobiellen Artenvielfalt: Neue Bodenbakterien entdecken",
                link = "https://helmholtz.social/@Helmholtz_HZI/115621538485818267"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 4, 18, 0, 0),
                to = LocalDateTime.of(2025, 12, 4, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 4, 11, 0, 0),
                to = LocalDateTime.of(2025, 12, 4, 12, 0, 0),
                location = Location(online = true),
                title = "openCode Connect Dezember 2025: CIVITAS/CORE - Eine kommunale Open Source Entwicklung für die Digitale Souveränität",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-dezember-2025-5187"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 2, 13, 0, 0),
                to = LocalDateTime.of(2025, 12, 5, 13, 0, 0),
                location = Location(online = true),
                title = "Tage der Digitalisierung 2025 im Umweltressort",
                link = "https://www.umweltbundesamt.de/service/termine/tage-der-digitalisierung-2025-im-umweltressort"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 8, 18, 0, 0),
                to = LocalDateTime.of(2025, 12, 8, 19, 0, 0),
                location = Location(online = true),
                title = "Multi- und intermodales Routing als Grundlage für die Entwicklung und Umsetzung nachhaltiger Mobilitätskonzepte",
                link = "https://www.vcd.org/jetzt-unterstuetzen/vcd-veranstaltungsreihe-ein-thema-eine-stunde"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 9, 9, 15, 0),
                to = LocalDateTime.of(2025, 12, 9, 12, 15, 0),
                location = Location(
                    name = "Humboldt-Universität ",
                    street = "Unter den Linden",
                    houseNumber = "6",
                    zipCode = "10117",
                    city = "Berlin",
                    lon = 13.392920199999999,
                    lat = 52.5183402,
                ),
                title = "Open-Data-Seminar der Charité: Einführung in die Prinzipien und Verfahren des freien Zugänglichmachens und der Nachnutzung von Daten",
                link = "https://blogs.fu-berlin.de/open-research-berlin/category/veranstaltungshinweise/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 10, 18, 0, 0),
                to = LocalDateTime.of(2025, 12, 10, 20, 0, 0),
                location = Location(online = true),
                title = "Vernetzungstreffen des FOSSGIS e.V.",
                link = "https://mastodon.online/@FOSSGISeV/115564940257636108"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 10, 20, 0, 0),
                to = LocalDateTime.of(2025, 12, 10, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: On-Demand - General On-Demand Feed Specification (GOFS) & ODIN MP",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 11, 10, 0, 0),
                to = LocalDateTime.of(2025, 12, 11, 15, 15, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "Civic Coding-Pitch & Connect: Gemeinwohlorientierte KI trifft auf Praxis",
                link = "https://www.civic-coding.de/angebote/veranstaltungen/civic-coding-pitch-und-connect-2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 11, 10, 0, 0),
                to = LocalDateTime.of(2025, 12, 11, 11, 30, 0),
                location = Location(online = true),
                title = "Das Paradox der Offenheit – Der schmale Grat zwischen Open Science und wissenschaftlicher Integrität",
                link = "https://blogs.fu-berlin.de/open-research-berlin/category/veranstaltungshinweise/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 12, 12, 30, 0),
                to = LocalDateTime.of(2025, 12, 12, 13, 30, 0),
                location = Location(online = true),
                title = "48. Sitzung des IT-Planungsrat – Quick Summary",
                link = "https://negz.org/termin/48-sitzung-des-it-planungsrat-quick-summary/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 13, 20, 0, 0),
                to = LocalDateTime.of(2025, 12, 13, 21, 30, 0),
                location = Location(
                    name = "Blauer Engel Bar",
                    street = "Sankt-Johann-Gasse",
                    houseNumber = "4",
                    zipCode = "78462",
                    city = "Konstanz",
                    lat = 47.6641946,
                    lon = 9.1751287
                ),
                title = "Datenstammtisch Konstanz",
                link = "https://correlaid.org/veranstaltungen/lc-konstanz-meet-up-dec/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 16, 13, 0, 0),
                to = LocalDateTime.of(2025, 12, 16, 14, 0, 0),
                location = Location(online = true),
                title = "Shadow Libraries as Commons and the Future of Knowledge Preservation",
                link = "https://blogs.fu-berlin.de/open-research-berlin/category/veranstaltungshinweise/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 17, 17, 0, 0),
                to = LocalDateTime.of(2025, 12, 17, 18, 0, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: On-Demand - General On-Demand Feed Specification (GOFS) & ODIN MP",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 18, 9, 15, 0),
                to = LocalDateTime.of(2025, 12, 18, 17, 0, 0),
                location = Location(
                    name = "Universitätsclub Bonn",
                    street = "Konviktstraße",
                    houseNumber = "9",
                    zipCode = "53113",
                    city = "Bonn",
                    online = true,
                    lat = 50.7353586,
                    lon = 7.106503066292815
                ),
                title = "Where2B - Die Open-Source-GIS-Konferenz",
                link = "https://where2b-conference.com"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 12, 27, 10, 30, 0),
                to = LocalDateTime.of(2025, 12, 30, 18, 30, 0),
                location = Location(
                    name = "Congress Center Hamburg (CCH)",
                    street = "Congressplatz",
                    houseNumber = "1",
                    zipCode = "20355",
                    city = "Hamburg",
                    online = true
                ),
                title = "39C3",
                link = "https://fahrplan.events.ccc.de/congress/2025/fahrplan/"
            )
        )
        return events
    }

    private fun createNovember2025Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 10, 9, 30, 0),
                to = LocalDateTime.of(2025, 11, 11, 12, 30, 0),
                location = Location(
                    name = "Harnack-Haus",
                    street = "Ihnestraße",
                    houseNumber = "16-20",
                    zipCode = "14195",
                    city = "Berlin",
                    online = true,
                    lat = 52.4493924,
                    lon = 13.279086399999999
                ),
                title = "Open Science Days",
                link = "https://osip.mpdl.mpg.de/open-science-days/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 3, 9, 30, 0),
                to = LocalDateTime.of(2025, 11, 4, 13, 0, 0),
                location = Location(
                    name = "Deutsches Hygiene-Museum",
                    street = "Lingnerplatz",
                    houseNumber = "1",
                    zipCode = "01069",
                    city = "Dresden",
                    online = false,
                    lat = 51.0443875,
                    lon = 13.746802534414268
                ),
                title = "ALASCA Summit 2025",
                link = "https://alasca.cloud/en/alasca-summit-2025-schedule/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 28, 11, 0, 0),
                to = LocalDateTime.of(2025, 11, 28, 17, 30, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "Prototype Fund Demo Day von Jahrgang 01",
                link = "https://www.prototypefund.de/events/demo-day-jahrgang-01"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 13, 9, 0, 0),
                to = LocalDateTime.of(2025, 11, 14, 18, 30, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "ecoCompute 2025",
                link = "https://www.eco-compute.io/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 14, 10, 0, 0),
                to = LocalDateTime.of(2025, 11, 14, 16, 30, 0),
                location = Location(
                    name = "silent green Kulturquartier",
                    street = "Gerichtstraße",
                    houseNumber = "35",
                    zipCode = "13347",
                    city = "Berlin",
                    lon = 13.366489999999999,
                    lat = 52.545685299999995
                ),
                title = "Civic Data Lab Datenfestival",
                link = "https://civic-data.de/datenfestival/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 14, 18, 0, 0),
                to = LocalDateTime.of(2025, 11, 15, 22, 0, 0),
                location = Location(
                    name = "Audimax der Uni Lübeck",
                    street = "Mönkhofer Weg",
                    houseNumber = "245",
                    zipCode = "23562",
                    city = "Lübeck",
                    lat = 53.834257699999995,
                    lon = 10.700245036857034
                ),
                title = "Nights of Open Knowledge (NooK)",
                link = "https://2025.nook-luebeck.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 3, 14, 0, 0),
                to = LocalDateTime.of(2025, 11, 4, 19, 15, 0),
                location = Location(
                    name = "Landeszentrale für politische Bildung Baden-Württemberg",
                    street = "Lautenschlagerstraße",
                    houseNumber = "20",
                    zipCode = "70173",
                    city = "Stuttgart",
                    lat = 48.7815807,
                    lon = 9.1777775
                ),
                title = "KI-Woche des LfDI BW: wer/m nutzt KI?",
                link = "https://www.baden-wuerttemberg.datenschutz.de/ki-woche-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 14, 8, 45, 0),
                to = LocalDateTime.of(2025, 11, 15, 17, 0, 0),
                location = Location(
                    name = "Abertay University",
                    street = "Bellstreet",
                    houseNumber = "",
                    zipCode = "DD1 1HG",
                    city = "Dundee (Schottland)",
                    lat = 56.4630698,
                    lon = -2.9741600
                ),
                title = "State of the Map Europe 2025 Conference",
                link = "https://2025.stateofthemap.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 6, 9, 0, 0),
                to = LocalDateTime.of(2025, 11, 6, 16, 30, 0),
                location = Location(
                    online = true
                ),
                title = "PIAZZA 2025",
                link = "https://piazza-konferenz.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 13, 10, 0, 0),
                to = LocalDateTime.of(2025, 11, 13, 15, 30, 0),
                location = Location(
                    name = "Freie Universität Berlin - Zuse-Institut Berlin (ZIB)",
                    street = "Takustraße",
                    houseNumber = "9",
                    zipCode = "14195",
                    city = "Berlin",
                    lat = 52.4559809,
                    lon = 13.297162523268483,
                    online = true
                ),
                title = "digiS-Jahreskonferenz",
                link = "https://www.digis-berlin.de/veranstaltungen/digis-jahreskonferenzen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 14, 10, 0, 0),
                to = LocalDateTime.of(2025, 11, 14, 17, 0, 0),
                location = Location(
                    name = "Heimathafen im Alten Gericht",
                    street = "Gerichtsstraße",
                    houseNumber = "2",
                    zipCode = "14195",
                    city = "Wiesbaden",
                    lat = 50.0750287,
                    lon = 8.2377177
                ),
                title = "Public Service Lab Day 2025",
                link = "https://www.eventbrite.de/e/public-service-lab-day-2025-tickets-1447550435319"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 24, 10, 0, 0),
                to = LocalDateTime.of(2025, 11, 25, 14, 30, 0),
                location = Location(
                    name = "Industriemuseum Chemnitz",
                    street = "Zwickauer Straße",
                    houseNumber = "199",
                    zipCode = "09112",
                    city = "Chemnitz",
                    lat = 50.824076399999996,
                    lon = 12.900248099999999
                ),
                title = "Open Source Hardware Konferenz (OSHOP) 2025",
                link = "https://www.oshop-network.de/konferenz-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 10, 10, 0, 0),
                to = LocalDateTime.of(2025, 11, 14, 21, 30, 0),
                location = Location(
                    name = "deutschlandweit",
                    online = true
                ),
                title = "Netzpolitik & Demokratie",
                link = "https://netzpolitische-bildung.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 12, 14, 0, 0),
                to = LocalDateTime.of(2025, 11, 14, 15, 45, 0),
                location = Location(
                    name = "Leipziger KUBUS, Helmholtz-Zentrum für Umweltforschung – UFZ",
                    street = "Permoserstraße",
                    houseNumber = "15",
                    zipCode = "04318",
                    city = "Leipzig",
                    lat = 51.35164435,
                    lon = 12.432157379914006
                ),
                title = "PartWiss 2025",
                link = "https://www.partizipation-wissenschaft.de/konferenz_2025_leipzig/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 22, 10, 0, 0),
                to = LocalDateTime.of(2025, 11, 22, 16, 30, 0),
                registration = Registration(
                    required = true,
                    link = "https://oknrw.de/veranstaltungen/anmeldung/"
                ),
                location = Location(
                    name = "Bergische Volkshochschule",
                    street = "Auer Schulstraße",
                    houseNumber = "20",
                    zipCode = "42103",
                    city = "Wuppertal"
                ),
                title = "OKNRW–Barcamp 2025",
                link = "https://oknrw.de/veranstaltungen/offene-kommunen-nrw-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 14, 13, 0, 0),
                to = LocalDateTime.of(2025, 11, 16, 18, 0, 0),
                location = Location(
                    name = "Jugendzentrum Nord",
                    street = "Lintforter Straße",
                    houseNumber = "132",
                    city = "Moers",
                    zipCode = "47445",
                    lat = 51.4894376,
                    lon = 6.6069422,
                ),
                title = "Community Hackday",
                link = "https://pad.okfn.de/p/community-hackday25-11"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 10, 11, 30, 0),
                to = LocalDateTime.of(2025, 11, 10, 12, 30, 0),
                location = Location(online = true),
                title = "CorrelCompact: Programmieren mit Python in der Zivilgesellschaft - (Wann) Brauche ich das?",
                link = "https://correlaid.org/veranstaltungen/cc25-python"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 11, 16, 0, 0),
                to = LocalDateTime.of(2025, 11, 11, 18, 0, 0),
                location = Location(
                    name = "KI-Ideenwerkstatt für Umweltschutz",
                    street = "Rollbergstr.",
                    houseNumber = "28A",
                    zipCode = "12053",
                    city = "Berlin",
                    lat = 52.4790412,
                    lon = 13.4319106,
                ),
                title = "Offene Umweltdaten für Alle: Climate Helpdesk meets umwelt.info in der KI-Ideenwerkstatt",
                link = "https://www.ki-ideenwerkstatt.de/veranstaltungen/offene-umweltdaten-fuer-alle-climate-helpdesk-meets-umweltinfo-in-der-ki-ideenwerkstatt/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 4, 20, 0, 0),
                to = LocalDateTime.of(2025, 11, 4, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "151. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2025/10/151-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 6, 9, 0, 0),
                to = LocalDateTime.of(2025, 11, 6, 22, 0, 0),
                location = Location(
                    name = "Amplifier Berlin (Gebäude 12.5)",
                    street = "Gustav-Meyer-Allee",
                    houseNumber = "25",
                    zipCode = "13355",
                    city = "Berlin",
                    online = true,
                    lat = 52.5411598,
                    lon = 13.3869873
                ),
                title = "Digital Democracy Day 2025",
                link = "https://www.wikimedia.de/veranstaltungen/digital-democracy-day-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 6, 19, 0, 0),
                to = LocalDateTime.of(2025, 11, 6, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "tech from below #13",
                link = "https://techfrombelow.de/2025-11-06/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 25, 19, 30, 0),
                to = LocalDateTime.of(2025, 11, 25, 21, 0, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://osmvideo.cloud68.co/user/chr-g7r-xz3"
                ),
                title = "OSM-Verkehrswende #70",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup/Meetup_2025-11-25"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 7, 19, 0, 0),
                to = LocalDateTime.of(2025, 11, 9, 22, 0, 0),
                location = Location(
                    name = "Hackquarter des Chaos Computer Club Frankfurt e.V.",
                    street = "Hohenstaufenstraße",
                    houseNumber = "8",
                    zipCode = "60327",
                    city = "Frankfurt am Main",
                    lon = 8.6565254,
                    lat = 50.1087657,
                ),
                title = "chaos.jetzt-Geekend #jetzt11 – Netze stärken, Bande bilden",
                link = "https://events.ccc.de/2025/09/07/jetzt11-geekend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 13, 15, 30, 0),
                to = LocalDateTime.of(2025, 11, 13, 18, 30, 0),
                location = Location(
                    name = "Palisa",
                    street = "Palisadenstraße",
                    houseNumber = "48",
                    zipCode = "10243",
                    city = "Berlin",
                    online = false,
                    lat = 52.5182037,
                    lon = 13.4399455
                ),
                title = "OSBA Connect: Netzwerk-Event und Mitgliederversammlung",
                link = "https://pretix.eu/OSBA/osbaconnect2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 12, 17, 30, 0),
                to = LocalDateTime.of(2025, 11, 12, 21, 0, 0),
                location = Location(
                    name = "Technologiestiftung Berlin - CityLAB",
                    street = "Platz der Luftbrücke",
                    houseNumber = "4",
                    zipCode = "12101",
                    city = "Berlin",
                    lat = 52.4838796,
                    lon = 13.3885778
                ),
                title = "Maptime Berlin 2025",
                link = "https://doo.net/veranstaltung/199024/buchung"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 6, 17, 30, 0),
                to = LocalDateTime.of(2025, 11, 8, 13, 30, 0),
                location = Location(
                    name = "Baumhaus Projekt & Event Space",
                    street = "Gerichtstraße",
                    houseNumber = "23",
                    zipCode = "13347",
                    city = "Berlin",
                    lon = 13.3723665,
                    lat = 52.5442817
                ),
                title = "FragDenStaat Winter School",
                link = "https://fragdenstaat.de/aktionen/winterschool/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 4, 10, 0, 0),
                to = LocalDateTime.of(2025, 11, 4, 13, 0, 0),
                location = Location(online = true),
                title = "From Zero to SPARQL. Eine Einführung in die Abfrage von Wissensgraphen",
                link = "https://www.digis-berlin.de/workshop-am-04-11-25-from-zero-to-sparql-eine-einfuehrung-in-die-abfrage-von-wissensgraphen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 10, 9, 0, 0),
                to = LocalDateTime.of(2025, 11, 10, 16, 45, 0),
                location = Location(
                    name = "Welle 7",
                    street = "Schanzenstrasse",
                    houseNumber = "5",
                    zipCode = "3008",
                    city = "Bern (Schweiz)",
                    lon = 7.436139126216307,
                    lat = 46.94789265
                ),
                title = "Linked Data Day 2025",
                link = "https://www.bfh.ch/wirtschaft/de/aktuell/fachveranstaltungen/linked-data-day-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 26, 15, 0, 0),
                to = LocalDateTime.of(2025, 11, 26, 16, 30, 0),
                location = Location(
                    name = "Innovationsraum PROJEKTOR",
                    street = "Kleppingstraße",
                    houseNumber = "28",
                    zipCode = "44135",
                    city = "Dortmund",
                    lon = 7.436139126216307,
                    lat = 46.94789265
                ),
                title = "Allianz Smart City Deep Dive - Smart Data",
                link = "https://eveeno.com/187874199"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 10, 18, 0, 0),
                to = LocalDateTime.of(2025, 11, 10, 20, 0, 0),
                location = Location(
                    name = "Presseclub Concordia",
                    street = "Bankgasse",
                    houseNumber = "8",
                    zipCode = "1010",
                    city = "Wien (Österreich)",
                    lon = 16.3628968,
                    lat = 48.2102509,
                ),
                title = "Her mit den Daten: Informationsfreiheit in der Praxis – mit Ali Fegan (Schweden)",
                link = "https://concordia.at/her-mit-den-daten-informationsfreiheit-in-der-praxis-mit-ali-fegan-schweden/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 1, 0, 0, 0),
                to = LocalDateTime.of(2025, 11, 30, 23, 59, 59),
                location = Location(online = true),
                title = "30DayMapChallenge",
                link = "https://30daymapchallenge.com"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 27, 9, 0, 0),
                to = LocalDateTime.of(2025, 11, 27, 16, 20, 0),
                location = Location(
                    name = "Open Innovation City Büro",
                    street = "Alter Markt",
                    houseNumber = "13",
                    zipCode = "33602 ",
                    city = "Bielefeld",
                    lon = 8.532437827218935,
                    lat = 52.020761449999995,
                ),
                title = "Linked Open Data Barcamp Bielefeld",
                link = "https://foerderfunke.org/lod-barcamp-bielefeld"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 25, 14, 0, 0),
                to = LocalDateTime.of(2025, 11, 26, 13, 30, 0),
                location = Location(
                    name = "Tagungswerk",
                    street = "Lindenstraße",
                    houseNumber = "85",
                    zipCode = "10969 ",
                    city = "Berlin",
                    lon = 13.39545,
                    lat = 52.50396
                ),
                title = "Kommunale Klimakonferenz 2025",
                link = "https://difu.de/veranstaltungen/2025-11-25/kommunale-klimakonferenz-2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 11, 17, 0, 0),
                to = LocalDateTime.of(2025, 11, 11, 18, 30, 0),
                location = Location(online = true),
                title = "COP30 Event: Harnessing Digital for Environmental Sustainability",
                link = "https://www.umweltbundesamt.de/service/termine/cop30-event-harnessing-digital-for-environmental"
            )
        )
        return events
    }

    private fun createOctober2025Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 17, 9, 0, 0),
                to = LocalDateTime.of(2025, 10, 18, 18, 0, 0),
                location = Location(
                    name = "POTSDAM LAB, Wissenschaftsetage (4. OG)",
                    street = "Am Kanal",
                    houseNumber = "47",
                    zipCode = "14467",
                    city = "Potsdam",
                    online = false,
                    lat = 52.397026999999994,
                    lon = 13.0593427
                ),
                title = "Rad-Daten-Hackathon Potsdam",
                link = "https://mitgestalten.potsdam.de/de/raddatenhackathon"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 1, 0, 0, 0),
                to = LocalDateTime.of(2025, 10, 31, 23, 59, 59),
                location = Location(
                    online = true
                ),
                title = "Hacktoberfest",
                link = "https://hacktoberfest.com"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 6, 10, 0, 0),
                to = LocalDateTime.of(2025, 10, 6, 17, 30, 0),
                location = Location(
                    name = "Museum für Naturkunde Berlin",
                    street = "Invalidenstraße",
                    houseNumber = "43",
                    zipCode = "10115",
                    city = "Berlin",
                    online = false,
                    lat = 52.5304903,
                    lon = 13.3791152
                ),
                title = "Campus Citizen Science: Künstliche Intelligenz",
                link = "https://www.mitforschen.org/campus-citizen-science-2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 7, 9, 30, 0),
                to = LocalDateTime.of(2025, 10, 7, 12, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Open Data Einführungsworkshop",
                link = "https://correlaid.org/veranstaltungen/workshop-open-data-2?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 7, 10, 0, 0),
                to = LocalDateTime.of(2025, 10, 8, 16, 0, 0),
                location = Location(
                    name = "Staatsbibliothek zu Berlin",
                    street = "Potsdamer Str.",
                    houseNumber = "33",
                    zipCode = "10785",
                    city = "Berlin",
                    online = false,
                    lat = 52.5073702,
                    lon = 13.3708411
                ),
                title = "culture.explore(data) - An Open Cultural Data Hackathon",
                link = "https://lab.sbb.berlin/culture-explore-data/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 8, 9, 0, 0),
                to = LocalDateTime.of(2025, 10, 9, 17, 0, 0),
                location = Location(
                    name = "Steigenberger Hotel",
                    street = "Heiligengeistbrücke",
                    houseNumber = "4",
                    zipCode = "20459",
                    city = "Hamburg",
                    online = true,
                    lat = 53.5492048,
                    lon = 9.985633
                ),
                title = "Open Science Conference 2025",
                link = "https://www.open-science-conference.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 9, 12, 0, 0),
                to = LocalDateTime.of(2025, 10, 10, 13, 0, 0),
                location = Location(
                    name = "Universität Augsburg",
                    street = "Universitätsstraße",
                    houseNumber = "2",
                    zipCode = "86159",
                    city = "Augsburg",
                    online = true,
                    lat = 48.3364737,
                    lon = 10.8985237
                ),
                title = "Prompted Pasts? Visuelle Geschichtsdarstellungen zwischen Illustration und KI",
                link = "https://www.conferences.uni-hamburg.de/event/651/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 3, 18, 0, 0),
                to = LocalDateTime.of(2025, 10, 5, 17, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = false,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "2. Berliner Fediverse Tag",
                link = "https://berlinfedi.day"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 3, 16, 0, 0),
                to = LocalDateTime.of(2025, 10, 5, 16, 0, 0),
                location = Location(
                    name = "Fläche e.V., Prisma, Commons Kitchen Raum",
                    street = "Bahnhofstr.",
                    houseNumber = "14-18",
                    zipCode = "70372",
                    city = "Stuttgart",
                    online = false,
                    lat = 48.8024492,
                    lon = 9.2171569
                ),
                title = "Spätzlecoding Night",
                link = "https://eintopf.info/event/744a54eb-91b1-4ecc-81e5-a5e01a56edfe"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 2, 18, 0, 0),
                to = LocalDateTime.of(2025, 10, 2, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 2, 19, 31, 0),
                to = LocalDateTime.of(2025, 10, 2, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 3, 15, 0, 0),
                to = LocalDateTime.of(2025, 10, 5, 13, 15, 0),
                location = Location(
                    name = "Kongresshotel Potsdam",
                    street = "Am Luftschiffhafen",
                    houseNumber = "1",
                    zipCode = "14471",
                    city = "Potsdam",
                    lon = 13.014708212271788,
                    lat = 52.37615015,
                ),
                title = "WikiCon 2025",
                link = "https://de.wikipedia.org/wiki/Wikipedia:WikiCon_2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 14, 9, 0, 0),
                to = LocalDateTime.of(2025, 10, 15, 14, 0, 0),
                location = Location(
                    name = "ZBW – Leibniz-Informationszentrum Wirtschaft",
                    street = "Düsternbrooker Weg",
                    houseNumber = "120",
                    zipCode = "24105",
                    city = "Kiel",
                    lon = 10.156137023908022,
                    lat = 54.3382814,
                ),
                title = "EconData Workshop – Kiel",
                link = "https://www.berd-nfdi.de/berd-academy/econdata-workshop-kiel/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 22, 14, 0, 0),
                to = LocalDateTime.of(2025, 10, 24, 13, 0, 0),
                location = Location(
                    name = "Deutsche Nationalbibliothek",
                    street = "Deutscher Platz",
                    houseNumber = "1",
                    zipCode = "4103",
                    city = "Leipzig",
                    lon = 12.397179848614018,
                    lat = 51.32228265,
                ),
                title = "Zugang gestalten! Künstliche Intelligenz",
                link = "https://zugang-gestalten.org/konferenzen/2025-kuenstliche-intelligenz/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 15, 10, 0, 0),
                to = LocalDateTime.of(2025, 10, 15, 16, 30, 0),
                location = Location(
                    name = "Museum für Kommunikation",
                    street = "Helvetiastrasse",
                    houseNumber = "16",
                    zipCode = "3000",
                    city = "Bern",
                    lon = 7.450246475410873,
                    lat = 46.94182655,
                    online = true
                ),
                title = "DaSCHCon 2025",
                link = "https://www.dasch.swiss/post/daschcon-2025-cultural-institutions-in-the-digital-age-the-future-of-infrastructures"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 16, 11, 0, 0),
                to = LocalDateTime.of(2025, 10, 16, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect Oktober 2025 - Digitale Bildungsnachweise: Brücke zwischen Schule, Beruf und Weiterbildung",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-oktober-2025-5011"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 11, 10, 0, 0),
                to = LocalDateTime.of(2025, 10, 12, 18, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Berlin Hack Weekend Oktober 2025",
                link = "https://wiki.openstreetmap.org/wiki/Berlin_Hack_Weekend_Oktober_2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 22, 16, 0, 0),
                to = LocalDateTime.of(2025, 10, 22, 18, 0, 0),
                location = Location(
                    name = "Stadtbibliothek Karlsruhe, Lernstudio (1. OG)",
                    street = "Ständehausstraße",
                    houseNumber = "2",
                    zipCode = "76133",
                    city = "Karlsruhe",
                    online = false,
                    lat = 49.0088688,
                    lon = 8.4003289
                ),
                title = "CODE WEEK BW: Workshop: Daten, Coding & Visualisierung – mit Blick auf gesellschaftliche Lücken",
                link = "https://keepkarlsruheboring.org/event/code-week-workshop-daten-coding-and-visualisierung-mit-blick-auf-gesellschaftliche-lucken"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 21, 18, 30, 0),
                to = LocalDateTime.of(2025, 10, 21, 20, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Keep It Simple: Hosting Data Projects",
                link = "https://correlaid.org/veranstaltungen/cw-hosting?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 30, 14, 0, 0),
                to = LocalDateTime.of(2025, 10, 30, 15, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Statistik: Zwischen Mittelwert und Missverständnis",
                link = "https://correlaid.org/veranstaltungen/cc25-statistik?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 15, 13, 0, 0),
                to = LocalDateTime.of(2025, 10, 18, 18, 0, 0),
                location = Location(
                    name = "Kaleidoscoop",
                    street = "Rue de la Coopérative",
                    houseNumber = "5",
                    zipCode = "67000",
                    city = "Strasbourg",
                    online = false,
                    lat = 48.5745168,
                    lon = 7.7885117
                ),
                title = "Matrix Conference",
                link = "https://conference.matrix.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 11, 14, 0, 0),
                to = LocalDateTime.of(2025, 10, 12, 16, 10, 0),
                location = Location(
                    name = "Chaos Computer Club Chemnitz",
                    street = "Augustusburger Straße",
                    houseNumber = "102",
                    zipCode = "09126",
                    city = "Chemnitz",
                    online = false,
                    lat = 50.8306552,
                    lon = 12.9396711
                ),
                title = "Interfug",
                link = "https://interfug.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 17, 10, 0, 0),
                to = LocalDateTime.of(2025, 10, 18, 18, 0, 0),
                location = Location(
                    name = "ÖBB Open Innovation Factory",
                    street = "Lassallestraße",
                    houseNumber = "5",
                    zipCode = "1020",
                    city = "Wien",
                    online = false,
                    lat = 48.2214047,
                    lon = 16.3953563
                ),
                title = "Open Transport Community Conference",
                link = "https://open-transport.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 31, 18, 0, 0),
                to = LocalDateTime.of(2025, 11, 2, 15, 0, 0),
                location = Location(
                    name = "Hochschule Heilbronn",
                    street = "Max-Planck-Straße",
                    houseNumber = "39",
                    zipCode = "74081",
                    city = "Heilbronn",
                    online = false,
                    lat = 49.122579599999995,
                    lon = 9.209932893491
                ),
                title = "Die Heilbronner Chaos Party -- DHCP 2025",
                link = "https://dhcp.cfhn.it"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 31, 16, 0, 0),
                to = LocalDateTime.of(2025, 11, 2, 16, 0, 0),
                location = Location(
                    name = "Tagungshaus Kommune Niederkaufungen",
                    street = "Kirchweg",
                    houseNumber = "1",
                    zipCode = "34260",
                    city = "Kaufungen",
                    online = false,
                    lat = 51.28576725,
                    lon = 9.6020346
                ),
                title = "Hack the Difference",
                link = "https://www.aktion-agrar.de/hack-the-difference/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 6, 9, 0, 0),
                to = LocalDateTime.of(2025, 11, 6, 17, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "PIAZZA",
                link = "https://piazza-konferenz.de/piazza2025/konferenzprogramm/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 7, 10, 0, 0),
                to = LocalDateTime.of(2025, 11, 9, 14, 30, 0),
                location = Location(
                    name = "Neue Teefabrik",
                    street = "Hohenstaufenstraße",
                    houseNumber = "8",
                    zipCode = "60327",
                    city = "Frankfurt am Main",
                    online = false,
                    lat = 50.1087657,
                    lon = 8.6565254
                ),
                title = "#jetzt11 Geekend",
                link = "https://chaos.jetzt/articles/jetzt11.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 10, 9, 30, 0),
                to = LocalDateTime.of(2025, 11, 11, 12, 30, 0),
                location = Location(
                    name = "Harnack-Haus",
                    street = "Ihnestraße",
                    houseNumber = "16-20",
                    zipCode = "14195",
                    city = "Berlin",
                    online = true,
                    lat = 52.4493924,
                    lon = 13.279086399999999
                ),
                title = "Open Science Days",
                link = "https://osip.mpdl.mpg.de/open-science-days/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 11, 0, 0, 0),
                to = LocalDateTime.of(2025, 10, 26, 23, 59, 59),
                location = Location(
                    online = true,
                ),
                title = "CodeWeek",
                link = "https://codeweek.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 21, 10, 0, 0),
                to = LocalDateTime.of(2025, 10, 21, 11, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Online-Seminar: Datenbasiert in die Zukunft der urbanen Mobilität",
                link = "https://www.umweltbundesamt.de/service/termine/online-seminar-datenbasiert-in-die-zukunft-der"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 24, 9, 30, 0),
                to = LocalDateTime.of(2025, 10, 24, 17, 0, 0),
                location = Location(
                    name = "DIPF | Leibniz-Institut für Bildungsforschung und Bildungsinformation",
                    street = "Rostocker Str.",
                    houseNumber = "6",
                    zipCode = "60323",
                    city = "Frankfurt am Main",
                    online = false,
                    lat = 50.13107655,
                    lon = 8.66740880706304
                ),
                title = "OERinfo-Fachtag 2025: Bildungsinfrastrukturen, digital und offen",
                link = "https://www.dipf.de/de/dipf-aktuell/veranstaltungen-1/oerinfo-fachtag-2025-bildungsinfrastrukturen-digital-und-offen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 10, 12, 0, 0),
                to = LocalDateTime.of(2025, 10, 10, 13, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Bürger:innenforschung wirkt!? Einblicke in die Evaluation der BMFTR-Förderung",
                link = "https://www.mitforschen.org/veranstaltungen/digitale-mittagspause"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 10, 17, 30, 0),
                to = LocalDateTime.of(2025, 10, 12, 15, 0, 0),
                location = Location(
                    name = "betahaus",
                    street = "Eifflerstraße",
                    houseNumber = "43",
                    zipCode = "22769",
                    city = "Hamburg",
                    online = false,
                    lat = 53.5624945,
                    lon = 9.959711783355644
                ),
                title = "Jugend Hackt Hamburg",
                link = "https://jugendhackt.org/events/hamburg/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 10, 16, 0, 0),
                to = LocalDateTime.of(2025, 10, 12, 16, 30, 0),
                location = Location(
                    name = "Amerikahaus München",
                    street = "Karolinenplatz",
                    houseNumber = "3",
                    zipCode = "80333",
                    city = "München",
                    online = false,
                    lat = 48.1443541,
                    lon = 11.567905480822716
                ),
                title = "Jugend Hackt München",
                link = "https://jugendhackt.org/events/muenchen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 30, 14, 0, 0),
                to = LocalDateTime.of(2025, 10, 30, 19, 0, 0),
                location = Location(
                    name = "Theater an der Parkaue",
                    street = "Parkaue",
                    houseNumber = "29",
                    zipCode = "10367",
                    city = "Berlin",
                    online = false,
                    lat = 52.516993,
                    lon = 13.4772031
                ),
                title = "Jugend Hackt Berlin - Hackday",
                link = "https://jugendhackt.org/blog/hackday-in-berlin-am-30-10-25/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 31, 14, 0, 0),
                to = LocalDateTime.of(2025, 11, 2, 16, 0, 0),
                location = Location(
                    name = "Theater an der Parkaue",
                    street = "Parkaue",
                    houseNumber = "29",
                    zipCode = "10367",
                    city = "Berlin",
                    online = false,
                    lat = 52.516993,
                    lon = 13.4772031
                ),
                title = "Jugend Hackt Berlin",
                link = "https://jugendhackt.org/events/berlin/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 11, 3, 9, 30, 0),
                to = LocalDateTime.of(2025, 11, 4, 13, 0, 0),
                location = Location(
                    name = "Deutsches Hygiene-Museum",
                    street = "Lingnerplatz",
                    houseNumber = "1",
                    zipCode = "01069",
                    city = "Dresden",
                    online = false,
                    lat = 51.0443875,
                    lon = 13.746802534414268
                ),
                title = "ALASCA Summit 2025",
                link = "https://alasca.cloud/en/alasca-summit-2025-schedule/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 8, 13, 0, 0),
                to = LocalDateTime.of(2025, 10, 8, 14, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Der Data Act jenseits der DSGVO: Chancen, Risiken und Aufgaben für Unternehmen",
                link = "https://stiftungdatenschutz.org/veranstaltungen/unsere-veranstaltungen-detailansicht/dataact-jenseits-der-dsgvo-613"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 7, 20, 0, 0),
                to = LocalDateTime.of(2025, 10, 7, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "150. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2025/09/150-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 14, 17, 0, 0),
                to = LocalDateTime.of(2025, 10, 14, 18, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "FAQ-Sprechstunde zur Bewerbung beim Prototype Fund",
                link = "https://mastodon.social/@PrototypeFund/115309176484976415"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 16, 17, 0, 0),
                to = LocalDateTime.of(2025, 10, 16, 18, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "FLINTA*-exklusive FAQ-Sprechstunde zur Bewerbung beim Prototype Fund",
                link = "https://mastodon.social/@PrototypeFund/115309176484976415"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 10, 18, 0, 0, 0),
                to = LocalDateTime.of(2025, 10, 18, 23, 59, 59),
                location = Location(
                    online = true,
                ),
                title = "International Repair Day 2025: Software obsolescence",
                link = "https://openrepair.org/international-repair-day/"
            )
        )
        val comparator = compareBy<Event> { it.from }.thenComparing { a, b -> compareValues(a.title, b.title) }
        return events.sortedWith(comparator).toMutableList()
    }

    private fun createSeptember2025Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 2, 20, 0, 0),
                to = LocalDateTime.of(2025, 9, 2, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "149. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2025/08/149-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 4, 18, 0, 0),
                to = LocalDateTime.of(2025, 9, 4, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 4, 19, 0, 0),
                to = LocalDateTime.of(2025, 9, 4, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "tech from below #12",
                link = "https://techfrombelow.de/2025-09-04/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 4, 19, 31, 0),
                to = LocalDateTime.of(2025, 9, 4, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 5, 12, 0, 0),
                to = LocalDateTime.of(2025, 9, 7, 12, 0, 0),
                location = Location(
                    name = "La Grange e.V.",
                    street = "Gingster Chaussee",
                    houseNumber = "6",
                    zipCode = "18528",
                    city = "Bergen auf Rügen",
                    lat = 54.424704,
                    lon = 13.415565
                ),
                title = "InselChaos 2025",
                link = "https://inselchaos.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 5, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 6, 15, 0, 0),
                location = Location(
                    name = "Erich-Brost-Institut für Internationalen Journalismus auf dem Campus Nord der TU Dortmund",
                    street = "Otto-Hahn-Straße",
                    houseNumber = "2",
                    zipCode = "44227",
                    city = "Dortmund",
                    lat = 51.491149199999995,
                    lon = 7.415581198534301
                ),
                title = "SciCAR 2025",
                link = "https://netzwerkrecherche.org/wir-vernetzen/scicar/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 9, 19, 0, 0),
                to = LocalDateTime.of(2025, 9, 9, 20, 15, 0),
                location = Location(
                    online = true
                ),
                title = "Community Workshop: Ethische KI in der Praxis",
                link = "https://correlaid.org/veranstaltungen/cw-ethische-ki?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 11, 11, 0, 0),
                to = LocalDateTime.of(2025, 9, 11, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect September 2025: F13 erklärt - Der einfache Weg zur eigenen KI in der Verwaltung",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-september-2025-4867"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 12, 13, 30, 0),
                to = LocalDateTime.of(2025, 9, 14, 15, 30, 0),
                location = Location(
                    name = "Piloty-Gebäude (S2|02), TU Darmstadt",
                    street = "Hochschulstraße",
                    houseNumber = "10",
                    zipCode = "64289",
                    city = "Darmstadt",
                    lat = 49.877509149999995,
                    lon = 8.654546299588523
                ),
                title = "Meta-Rhein-Main-Chaos-Days (MRMCD) 2025",
                link = "https://2025.mrmcd.net/de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 12, 19, 0, 0),
                to = LocalDateTime.of(2025, 9, 12, 21, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Strategische Korruption und Desinformation: Gefahren und Gegenmaßnahmen",
                link = "https://www.transparency.de/aktuelles/detail/article/strategische-korruption-und-desinformation-gefahren-und-gegenmassnahmen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 12, 19, 0, 0),
                to = LocalDateTime.of(2025, 10, 4, 19, 0, 0),
                location = Location(
                    name = "Atelier Augarten",
                    street = "Scherzergasse",
                    houseNumber = "1A",
                    zipCode = "1020",
                    city = "Wien",
                    online = true,
                    lat = 48.22460035178826,
                    lon = 16.382200879595924
                ),
                title = "The Future of Demonstration: HOTHOUSE",
                link = "https://thefutureofdemonstration.net/hothouse/index.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 15, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 15, 15, 0, 0),
                location = Location(
                    name = "Bundesinnenministerium",
                    street = "Alt-Moabit",
                    houseNumber = "140",
                    zipCode = "10557",
                    city = "Berlin",
                    online = false,
                    lat = 52.521842299999996,
                    lon = 13.3631531
                ),
                title = "GovTalk 2025 – Das Netzwerkevent zum Digitalen Staat",
                link = "https://initiatived21.de/veranstaltungen/govtalk-2025-das-netzwerkevent-zum-digitalen-staat"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 15, 18, 0, 0),
                to = LocalDateTime.of(2025, 9, 15, 21, 0, 0),
                location = Location(
                    name = "Einstein Center Digital Future (ECDF)",
                    street = "Wilhelmstraße",
                    houseNumber = "67",
                    zipCode = "10117",
                    city = "Berlin",
                    online = false,
                    lat = 52.5183956,
                    lon = 13.3806021
                ),
                title = "Grundrechte im Digitalen: Was sie bedeuten und wie sie wirken",
                link = "https://www.wikimedia.de/veranstaltungen/grundrechte-im-digitalen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 16, 9, 0, 0),
                to = LocalDateTime.of(2025, 9, 16, 16, 0, 0),
                location = Location(
                    name = "Campus III - Griebnitzsee",
                    street = "August-Bebel-Straße",
                    houseNumber = "89",
                    zipCode = "14482",
                    city = "Potsdam",
                    online = true,
                    lat = 52.392745500000004,
                    lon = 13.127272747921463
                ),
                title = "KIU-2025: 6. Workshop “Künstliche Intelligenz in der Umweltinformatik”",
                link = "https://www.umwelt-ki.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 17, 9, 0, 0),
                to = LocalDateTime.of(2025, 9, 17, 14, 30, 0),
                location = Location(
                    name = "Festsaal im Roten Rathaus",
                    street = "Rathausstraße",
                    houseNumber = "15",
                    zipCode = "10178",
                    city = "Berlin",
                    online = false,
                    lat = 52.5182718,
                    lon = 13.407830899999999
                ),
                title = "Gemeinsam Digital: Berlin Jahreskonferenz 2025",
                link = "https://doo.net/veranstaltung/193078/buchung"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 17, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 19, 13, 0, 0),
                location = Location(
                    name = "Universität Konstanz",
                    street = "Universitätsstraße",
                    houseNumber = "10",
                    zipCode = "78464",
                    city = "Konstanz",
                    online = false,
                    lat = 47.6899569,
                    lon = 9.1882624
                ),
                title = "Open-Access-Tage 2025",
                link = "https://open-access-tage.de/open-access-tage-2025-konstanz"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 17, 14, 0, 0),
                to = LocalDateTime.of(2025, 9, 19, 15, 30, 0),
                location = Location(
                    name = "Campus III - Griebnitzsee",
                    street = "August-Bebel-Straße",
                    houseNumber = "89",
                    zipCode = "14482",
                    city = "Potsdam",
                    online = true,
                    lat = 52.392745500000004,
                    lon = 13.127272747921463
                ),
                title = "EnviroInfo 2025",
                link = "https://enviroinfo2025.gi.de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 17, 16, 0, 0),
                to = LocalDateTime.of(2025, 9, 20, 12, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Linnéstraße",
                    houseNumber = "5",
                    zipCode = "04103",
                    city = "Leipzig",
                    online = false,
                    lat = 51.3269462,
                    lon = 12.391724711133643
                ),
                title = "Junger Kongress Geografie 2025",
                link = "https://www.jkg2025.de/home"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 18, 15, 0, 0),
                to = LocalDateTime.of(2025, 9, 20, 19, 0, 0),
                location = Location(
                    name = "Kitz - Kieler Innovations- und Technologiezentrum",
                    street = "Schauenburgerstr.",
                    houseNumber = "116",
                    zipCode = "24118",
                    city = "Kiel",
                    online = true,
                    lat = 54.33496,
                    lon = 10.1191301
                ),
                title = "Kieler Open Source und Linux Tage",
                link = "https://www.kieler-linuxtage.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 18, 16, 0, 0),
                to = LocalDateTime.of(2025, 9, 18, 17, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Zwischen KI-Boom und Klimaziel",
                link = "https://www.civic-coding.de/angebote/veranstaltungen/zwischen-ki-boom-und-klimaziel-civic-coding-schlaglicht"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 18, 16, 0, 0),
                to = LocalDateTime.of(2025, 9, 18, 17, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Blühende digitale Landschaften? Wie kluge Förderpolitik gute Lösungen in die Fläche bringt",
                link = "https://events.teams.microsoft.com/event/f848eb22-bf50-44d1-8d02-887ef60c5fd8@a9262ca5-ebea-48ff-a515-7d6b2fd46eb8"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 19, 9, 0, 0),
                to = LocalDateTime.of(2025, 9, 19, 13, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "KIforGood-Barcamp",
                link = "https://kiforgood.de/barcamp/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 19, 16, 0, 0),
                to = LocalDateTime.of(2025, 9, 21, 17, 30, 0),
                location = Location(
                    name = "Zentralwerk",
                    street = "Riesaer Str.",
                    houseNumber = "32",
                    zipCode = "10179",
                    city = "Dresden",
                    online = false,
                    lat = 51.0810792,
                    lon = 13.728533899999999
                ),
                title = "Datenspuren 2025",
                link = "https://datenspuren.de/2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 19, 16, 0, 0),
                to = LocalDateTime.of(2025, 9, 21, 16, 0, 0),
                location = Location(
                    name = "Strandpavillon Solitüde",
                    street = "Ewoldtweg",
                    houseNumber = "",
                    zipCode = "24944",
                    city = "Flensburg",
                    online = true,
                    lat = 54.822356199999994,
                    lon = 9.489566
                ),
                title = "Hacks on the Beach 2025",
                link = "https://hotb.c3fl.de/de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 20, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 20, 17, 0, 0),
                location = Location(
                    name = "DGB-Haus",
                    street = "Bahnhofsplatz",
                    houseNumber = "22-28",
                    zipCode = "28195",
                    city = "Bremen",
                    online = false,
                    lat = 53.0810028,
                    lon = 8.8146464
                ),
                title = "6. Barcamp Nahverkehr – Gemeinsam mehr bewegen",
                link = "https://einsteigen.jetzt/barcamp-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 20, 12, 0, 0),
                to = LocalDateTime.of(2025, 9, 21, 22, 0, 0),
                location = Location(
                    name = "Zentralgebäude | Gebäude 10, Hochschule für Technik und Wirtschaft des Saarlandes",
                    street = "Goebenstraße",
                    houseNumber = "40",
                    zipCode = "66117",
                    city = "Saarbrücken",
                    online = false,
                    lat = 49.2353666,
                    lon = 6.972559780056066
                ),
                title = "Mega Knowledgecamp 2025",
                link = "https://megakc.hacksaar.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 20, 16, 0, 0),
                to = LocalDateTime.of(2025, 9, 20, 18, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "KI in grün? Perspektiven für eine nachhaltige KI in Baden-Württemberg, Deutschland und Europa",
                link = "https://calendar.boell.de/de/event/gruene-ki"
            )
        )


        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 23, 19, 30, 0),
                to = LocalDateTime.of(2025, 9, 23, 21, 0, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://osmvideo.cloud68.co/user/chr-g7r-xz3"
                ),
                title = "OSM-Verkehrswende #70",
                link = "https://osmcal.org/event/3980/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 24, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 24, 22, 0, 0),
                location = Location(
                    name = "Palisa",
                    street = "Palisadenstraße",
                    houseNumber = "48",
                    zipCode = "10243",
                    city = "Berlin",
                    online = false,
                    lat = 52.5182037,
                    lon = 13.4399455
                ),
                title = "SCS Summit 2025",
                link = "https://sovereigncloudstack.org/de/summit2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 24, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 26, 12, 30, 0),
                location = Location(
                    name = "Universität Rostock, Hauptgebäude",
                    street = "Universitätsplatz",
                    houseNumber = "1",
                    zipCode = "18055",
                    city = "Rostock",
                    online = false,
                    lat = 54.0880573,
                    lon = 12.133285355477032
                ),
                title = "FORGE 2025 - Forschungsdaten in den Geisteswissenschaften",
                link = "https://www.forge25.uni-rostock.de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 24, 14, 0, 0),
                to = LocalDateTime.of(2025, 9, 26, 14, 30, 0),
                location = Location(
                    name = "Akademie der Wissenschaften und der Literatur",
                    street = "Geschwister-Scholl-Str.",
                    houseNumber = "2",
                    zipCode = "55131",
                    city = "Mainz",
                    online = false,
                    lat = 49.976606,
                    lon = 8.2712129
                ),
                title = "Culture Community Plenary 5",
                link = "https://nfdi4culture.de/events/details/culture-community-plenary-5-in-mainz.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 25, 9, 0, 0),
                to = LocalDateTime.of(2025, 9, 25, 18, 30, 0),
                location = Location(
                    name = "Fraunhofer FOKUS",
                    street = "Kaiserin-Augusta-Allee",
                    houseNumber = "31",
                    zipCode = "10589",
                    city = "Berlin",
                    online = false,
                    lat = 52.525986,
                    lon = 13.3143654
                ),
                title = "Public Data – besser mit Behördendaten umgehen",
                link = "https://www.fokus.fraunhofer.de/de/dps/veranstaltungen/public-data-konferenz-II.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 25, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 25, 13, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Bits & Bäume NRW – in die Bildung",
                link = "https://www.eine-welt-netz-nrw.de/bits-und-baeume-nrw/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 26, 14, 0, 0),
                to = LocalDateTime.of(2025, 9, 26, 16, 0, 0),
                location = Location(
                    name = "ZK/U Berlin – Zentrum für Kunst und Urbanistik",
                    street = "Siemensstraße",
                    houseNumber = "27",
                    zipCode = "10551",
                    city = "Berlin",
                    online = false,
                    lat = 52.533893199999994,
                    lon = 13.336529299999999
                ),
                title = "Abschlussveranstaltung Summer School 2025: Stadt.Wald.Labor – Digitale Perspektiven auf ökologische Räume",
                link = "https://citylab-berlin.org/de/events/summer-school-2025-stadt-wald-labor-digitale-perspektiven-auf-oekologische-raeume/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 27, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 27, 18, 0, 0),
                location = Location(
                    name = "HTL Dornbirn",
                    street = "Höchsterstr.",
                    houseNumber = "73",
                    zipCode = "A-6851",
                    city = "Dornbirn",
                    online = false,
                    lat = 47.4138899,
                    lon = 9.7230888
                ),
                title = "GNU/LinuxDay in Vorarlberg",
                link = "https://www.linuxday.at"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 29, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 29, 17, 0, 0),
                location = Location(
                    name = "Look 21",
                    street = "Türlenstraße",
                    houseNumber = "2",
                    zipCode = "70191",
                    city = "Stuttgart",
                    online = false,
                    lat = 48.7909182,
                    lon = 9.1804684
                ),
                title = "digitalMobil25",
                link = "https://vm.baden-wuerttemberg.de/de/service/veranstaltungen/anmeldungen/anmeldung-digitalmobil-2025"
            )
        )
        //
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 30, 9, 0, 0),
                to = LocalDateTime.of(2025, 10, 1, 14, 15, 0),
                location = Location(
                    name = "Museums der Arbeit",
                    street = "Wiesendamm",
                    houseNumber = "3",
                    zipCode = "22305",
                    city = "Hamburg",
                    online = true,
                    lat = 53.585902399999995,
                    lon = 10.0456261,
                ),
                title = "TINCON 2025 Hamburg",
                link = "https://tincon.org/event/hamburg25"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 30, 10, 0, 0),
                to = LocalDateTime.of(2025, 10, 2, 16, 15, 0),
                location = Location(
                    name = "hub27 | Messegelände Berlin",
                    street = "Jafféstraße",
                    houseNumber = "2 (Tor 25)",
                    zipCode = "14055",
                    city = "Berlin",
                    online = true,
                    lat = 52.502930023073986,
                    lon = 13.267570356733671,
                ),
                title = "Smart Country Convention (SCCON25)",
                link = "https://www.smartcountry.berlin/de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 30, 14, 0, 0),
                to = LocalDateTime.of(2025, 9, 30, 15, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Wissenschaftliche Datenbanken im Wandel – Qualität, Offenheit & KI im Fokus",
                link = "https://www.tib.eu/de/termine/detail/wissenschaftliche-datenbanken-im-wandel-qualitaet-offenheit-ki-im-fokus"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 30, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 30, 11, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Mini-Barcamp zu Open Data",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/das-kommunale-open-data-netzwerktreffen#c267994"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 27, 10, 0, 0),
                to = LocalDateTime.of(2025, 9, 28, 18, 0, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "Nextcloud Community Conference 2025",
                link = "https://nextcloud.com/conference-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 9, 16, 9, 0, 0),
                to = LocalDateTime.of(2025, 9, 19, 16, 0, 0),
                location = Location(
                    name = "Campus III - Griebnitzsee",
                    street = "August-Bebel-Straße",
                    houseNumber = "89",
                    zipCode = "14482",
                    city = "Potsdam",
                    online = true,
                    lat = 52.392745500000004,
                    lon = 13.127272747921463
                ),
                title = "Informatik Festival 2025",
                link = "https://informatik2025.gi.de/index.php"
            )
        )
        val comparator = compareBy<Event> { it.from }.thenComparing { a, b -> compareValues(a.title, b.title) }
        return events.sortedWith(comparator).toMutableList()
    }

    private fun createAugust2025Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 5, 20, 0, 0),
                to = LocalDateTime.of(2025, 8, 5, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "Netzpolitisches Grillen",
                link = "https://digitalegesellschaft.de/2025/07/netzpolitisches-grillen-2/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 7, 18, 0, 0),
                to = LocalDateTime.of(2025, 8, 7, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 7, 19, 31, 0),
                to = LocalDateTime.of(2025, 8, 7, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 9, 14, 0, 0),
                to = LocalDateTime.of(2025, 8, 9, 18, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "Linux install Party - endof10",
                link = "https://c-base.org/calendar/#view=month&date=2025-08-01&event=5cff058c-d236-40b3-8116-bdc374fcb34a"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 13, 18, 0, 0),
                to = LocalDateTime.of(2025, 8, 13, 19, 0, 0),
                location = Location(online = true),
                title = "Datawrapper maps: Deep dive",
                link = "https://streamyard.com/watch/y55ugdhB6uqE"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 15, 16, 0, 0),
                to = LocalDateTime.of(2025, 8, 17, 16, 0, 0),
                location = Location(
                    name = "Bitwäscherei",
                    street = "Neue Hard",
                    houseNumber = "12",
                    zipCode = "8005",
                    city = "Zürich (Schweiz)",
                    lon = 8.5204024,
                    lat = 47.3870316,
                ),
                title = "Jugend hackt Zürich 2025",
                link = "https://anmeldung.jugendhackt.org/schweiz/jhzh2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 16, 9, 30, 0),
                to = LocalDateTime.of(2025, 8, 17, 17, 0, 0),
                location = Location(
                    name = "Hochschule Bonn-Rhein-Sieg",
                    street = "Grantham-Allee",
                    houseNumber = "20",
                    zipCode = "53757",
                    city = "Sankt Augustin",
                    lat = 50.779560200000006,
                    lon = 7.182170128730925
                ),
                title = "FrOSCon",
                link = "https://froscon.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 21, 14, 30, 0),
                to = LocalDateTime.of(2025, 8, 21, 16, 30, 0),
                location = Location(online = true),
                title = "Teil 4 der Workshopreihe Sovereign. Sustainable. Digital.: Wie grün ist unsere Cloud? Nachhaltige Infrastruktur, Rechenzentren",
                link = "https://www.bundesumweltministerium.de/veranstaltung/bmukn-community-nachhaltige-digitalisierung-teil-4-der-workshopreihe-sovereign-sustainable-digital"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 21, 12, 0, 0),
                to = LocalDateTime.of(2025, 8, 21, 12, 30, 0),
                location = Location(online = true),
                title = "CDL Espresso Talk | Quereinstieg in Data Science: Von der Soziologie zu Daten für die Zivilgesellschaft",
                link = "https://correlaid.org/veranstaltungen/espresso_quereinstieg_datascience?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 21, 15, 0, 0),
                to = LocalDateTime.of(2025, 8, 25, 12, 0, 0),
                location = Location(
                    name = "Jugendzeltplatz Bonn",
                    street = "Venner Str.",
                    houseNumber = "54",
                    zipCode = "53177",
                    city = "Bonn",
                    lat = 50.681084,
                    lon = 7.133399
                ),
                title = "Hack and Sun",
                link = "https://teckids.org/blog/2025/03/hacknsun/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 23, 10, 0, 0),
                to = LocalDateTime.of(2025, 8, 24, 17, 0, 0),
                location = Location(
                    name = "Hannover Congress Centrum (HCC)",
                    street = "Theodor-Heuss-Platz",
                    houseNumber = "1-3",
                    zipCode = "30175",
                    city = "Hannover",
                    lat = 52.37739626292196,
                    lon = 9.769216275667079
                ),
                title = "Maker Faire Hannover",
                link = "https://maker-faire.de/hannover/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 25, 18, 0, 0),
                to = LocalDateTime.of(2025, 8, 31, 22, 0, 0),
                location = Location(
                    name = "LABOR e.V. Hackspace Bochum",
                    street = "Alleestraße",
                    houseNumber = "50",
                    zipCode = "44793",
                    city = "Bochum",
                    lat = 51.4809426,
                    lon = 7.2086028
                ),
                title = "20 Jahre Labor",
                link = "https://wiki.das-labor.org/w/20_jahre_labor"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 26, 11, 30, 0),
                to = LocalDateTime.of(2025, 8, 26, 12, 30, 0),
                location = Location(online = true),
                title = "CorrelCompact | Open Data für Non-Profits: Schätze finden und nutzen",
                link = "https://correlaid.org/veranstaltungen/cc25-opendata?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 26, 10, 0, 0),
                to = LocalDateTime.of(2025, 8, 26, 11, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "SCS-Standards in der Praxis: Von der Umsetzung zur Zertifizierung",
                link = "https://events.sovereigncloudstack.org/webinar/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 26, 18, 0, 0),
                to = LocalDateTime.of(2025, 8, 26, 19, 0, 0),
                location = Location(online = true),
                title = "Getting started with Datawrapper",
                link = "https://streamyard.com/watch/W5dzprKiUXGT"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 26, 19, 30, 0),
                to = LocalDateTime.of(2025, 8, 26, 21, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "OSM Radinfra-Mapathon #3",
                link = "https://osmcal.org/event/3842/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 27, 9, 0, 0),
                to = LocalDateTime.of(2025, 8, 31, 18, 0, 0),
                location = Location(
                    name = "Zeltplatz Gunzenberg an der Talsperre Pöhl",
                    street = "Hauptstraße",
                    houseNumber = "38",
                    zipCode = "08543",
                    city = "Pöhl",
                    lat = 50.53879295,
                    lon = 12.185235895847025
                ),
                title = "thereisno.camp",
                link = "https://thereisno.camp"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 27, 10, 0, 0),
                to = LocalDateTime.of(2025, 8, 28, 15, 30, 0),
                location = Location(
                    name = "Hochschule Merseburg (Hauptgebäude)",
                    street = "Eberhard-Leibnitz-Straße",
                    houseNumber = "2",
                    zipCode = "06217",
                    city = "Merseburg",
                    lat = 51.3436547,
                    lon = 11.974483708704984
                ),
                title = "Merseburger Digitaltage 2025",
                link = "https://www.merseburger-digitaltage.de/de/startseite-mdt.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 28, 11, 0, 0),
                to = LocalDateTime.of(2025, 8, 28, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect August 2025: Sovereign Cloud Stack – Die Basis für Digitale Souveränität in der Cloud",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-august-2025-4785"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 8, 28, 12, 0, 0),
                to = LocalDateTime.of(2025, 8, 31, 12, 0, 0),
                location = Location(
                    name = "Jugendraum",
                    street = "K",
                    houseNumber = "61",
                    zipCode = "56459",
                    city = "Todtenberg, Rotenhain, Westerburg",
                    lat = 50.60378,
                    lon = 7.88126
                ),
                title = "WAMP - Das Camp im Westerwald",
                link = "https://thereisno.camp"
            )
        )
        return events
    }

    private fun createJuly2025Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 1, 9, 0, 0),
                to = LocalDateTime.of(2025, 7, 5, 18, 0, 0),
                location = Location(
                    name = "Pfadfinderheim Welfenhof",
                    street = "III. Koppelweg",
                    houseNumber = "6",
                    zipCode = "38518",
                    city = "Gifhorn",
                    lat = 52.46289915,
                    lon = 10.604584416286588
                ),
                title = "Hacken Open Air 2::25",
                link = "https://hackenopenair.de/index.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 1, 9, 31, 0),
                to = LocalDateTime.of(2025, 7, 1, 10, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Open Data trifft Open Learning: Mit OER zur Datenkompetenz in der Verwaltungswissenschaft",
                link = "https://gi.de/veranstaltung/open-data-trifft-open-learning"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 1, 10, 0, 0),
                to = LocalDateTime.of(2025, 7, 1, 16, 30, 0),
                location = Location(
                    name = "Startplatz Köln",
                    street = "Im Mediapark",
                    houseNumber = "5",
                    zipCode = "50670",
                    city = "Köln",
                    lat = 50.9486808,
                    lon = 6.9447581
                ),
                title = "Klimaaktiv-Event – Barcamp kommunaler Klimaschutz",
                link = "https://difu.de/veranstaltungen/2025-07-01/klimaaktiv-event-barcamp-kommunaler-klimaschutz"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 1, 20, 0, 0),
                to = LocalDateTime.of(2025, 7, 1, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "148. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2025/06/148-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 1, 10, 0, 0),
                to = LocalDateTime.of(2025, 7, 1, 18, 0, 0),
                location = Location(
                    name = "IHK Nürnberg für Mittelfranken",
                    street = "Hauptmarkt",
                    houseNumber = "25",
                    zipCode = "90403",
                    city = "Nürnberg",
                    lat = 49.45459912324225,
                    lon = 11.076739083649812
                ),
                title = "Ein Tag der digitalen Souveränität: Impulse, Use Cases und Diskussionen zur Bedeutung von Open Source für den digitalen Staat",
                link = "https://egovernment-podcast.com/event/ein-tag-zur-digitalen-souveraenitaet/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 3, 14, 0, 0),
                to = LocalDateTime.of(2025, 7, 3, 14, 45, 0),
                location = Location(
                    online = true
                ),
                title = "Wissen kompakt um 2 – openDesk: Auch für Kommunalverwaltungen?!",
                link = "https://egovernment-podcast.com/event/wissen-kompakt-um-2-opendesk-auch-fuer-kommunalverwaltungen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 3, 14, 0, 0),
                to = LocalDateTime.of(2025, 7, 3, 18, 0, 0),
                location = Location(
                    name = "Bürgerhaus Bennohaus",
                    street = "Bennostraße",
                    houseNumber = "5",
                    zipCode = "48155",
                    city = "Münster",
                    lat = 51.95370355787202,
                    lon = 7.653066354481723
                ),
                title = "Open Data für Kulturveranstaltungen",
                link = "https://www.eventbrite.de/e/open-data-fur-kulturveranstaltungen-registrierung-1241916438499"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 3, 19, 31, 0),
                to = LocalDateTime.of(2025, 7, 3, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bits-und-baeume.org/bbb/community"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 4, 9, 15, 0),
                to = LocalDateTime.of(2025, 7, 6, 17, 30, 0),
                location = Location(
                    name = "Kulturhaus Eidelstedt",
                    street = "Alte Elbgaustraße",
                    houseNumber = "12",
                    zipCode = "22523",
                    city = "Hamburg",
                    lat = 53.6073818,
                    lon = 9.9032184
                ),
                title = "Chaos Feminist Convention",
                link = "https://events.haecksen.org/cfc25/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 4, 17, 30, 0),
                to = LocalDateTime.of(2025, 7, 6, 12, 0, 0),
                location = Location(
                    name = "Jugendherberge Otto-Moericke-Turm Konstanz",
                    street = "Zur Allmannshöhe",
                    houseNumber = "16",
                    zipCode = "78464",
                    city = "Konstanz",
                    lat = 47.6871632,
                    lon = 9.2033462
                ),
                title = "CorrelCon 2025 + 10 Jahre CorrelAid",
                link = "https://correlaid.org/veranstaltungen/correlcon2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 4, 16, 0, 0),
                to = LocalDateTime.of(2025, 7, 6, 18, 0, 0),
                location = Location(
                    name = "Aaccelerator",
                    street = "Blezingerstraße",
                    houseNumber = "15",
                    zipCode = "73430",
                    city = "Aalen",
                    lat = 48.8544329,
                    lon = 10.0906347
                ),
                title = "FAT25 - Always watching",
                link = "https://hackwerk.fun/start"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 5, 9, 30, 0),
                to = LocalDateTime.of(2025, 7, 5, 20, 0, 0),
                location = Location(
                    name = "Universität Tübingen - Gebäude auf dem Sand",
                    street = "Sand",
                    houseNumber = "1",
                    zipCode = "72076",
                    city = "Tübingen",
                    lat = 48.534420,
                    lon = 9.071120
                ),
                title = "Tübix - Tübinger Linuxtag",
                link = "https://www.tuebix.org/2025/programm/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 5, 10, 0, 0),
                to = LocalDateTime.of(2025, 7, 6, 18, 30, 0),
                location = Location(
                    name = "Forum der Zukunft",
                    street = "Museumsinsel",
                    houseNumber = "1",
                    zipCode = "80538",
                    city = "München",
                    lat = 48.131401197649865,
                    lon = 11.585583531781538
                ),
                title = "Festival der Zukunft",
                link = "https://www.1e9.community/festival-der-zukunft/2025/deutsch"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 5, 14, 0, 0),
                to = LocalDateTime.of(2025, 7, 5, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "Wege ins Fediverse – Gemeinsam ins freie soziale Netzwerk",
                link = "https://bits-und-baeume.org/termine/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 8, 11, 0, 0),
                to = LocalDateTime.of(2025, 7, 8, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Die FITKO stellt vor: BayKommun, DigitalMarkt & BayKoNet – Erfolgreicher digitaler Rollout in Bayern",
                link = "https://egovernment-podcast.com/event/infoveranstaltung-die-fitko-stellt-vor-baykommun-digitalmarkt-baykonet-erfolgreicher-digitaler-rollout-in-bayern/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 8, 10, 30, 0),
                to = LocalDateTime.of(2025, 7, 9, 19, 30, 0),
                location = Location(
                    online = true
                ),
                title = "The Tech We People Online Summit",
                link = "https://okfn.org/en/events/the-tech-people-want-online-summit/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 9, 13, 30, 0),
                to = LocalDateTime.of(2025, 7, 9, 21, 0, 0),
                location = Location(
                    name = "ProjectTogether gGmbH",
                    street = "Karl-Liebknecht-Straße",
                    houseNumber = "34",
                    zipCode = "10178",
                    city = "Berlin",
                    online = true,
                    lat = 52.525793499485445,
                    lon = 13.415033412619891,
                ),
                title = "Zweite bundesweite Werkstatt der Mutigen",
                link = "https://egovernment-podcast.com/event/zweite-bundesweite-werkstatt-der-mutigen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 9, 16, 0, 0),
                to = LocalDateTime.of(2025, 7, 9, 18, 0, 0),
                location = Location(
                    name = "Pöge Haus",
                    street = "Hedwigstraße",
                    houseNumber = "20",
                    zipCode = "04315",
                    city = "Leipzig",
                    lat = 51.34755700691633,
                    lon = 12.403512220789537
                ),
                title = "Digitalpolitischer Bits & Bäume-Sommerabend",
                link = "https://bits-und-baeume.org/posts/sommerabend_2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 9, 20, 0, 0),
                to = LocalDateTime.of(2025, 7, 9, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: Holger Bruch - Deutschlandweiter GTFS Feed aus DELFI NeTEx Daten",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 10, 11, 0, 0),
                to = LocalDateTime.of(2025, 7, 10, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect Juli 2025: GA-Lotse – Zukunftsfähige Verwaltungsdigitalisierung für Gesundheitsämter",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-juli-2025-4564"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 11, 12, 30, 0),
                to = LocalDateTime.of(2025, 7, 11, 17, 30, 0),
                location = Location(
                    name = "Bundestag, Marie-Elisabeth-Lüders-Haus",
                    street = "Adele-Schreiber-Krieger-Straße",
                    houseNumber = "1",
                    zipCode = "10117",
                    city = "Berlin",
                    lat = 52.5201606,
                    lon = 13.378282843021069
                ),
                title = "(Selbst-)Verteidigung der Zivilgesellschaft",
                link = "https://www.dielinkebt.de/service/termine/detail/konferenz-zur-verteidigung-der-zivilgesellschaft/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 11, 15, 0, 0),
                to = LocalDateTime.of(2025, 7, 13, 14, 30, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Transitous Hack Weekend",
                link = "https://github.com/public-transport/transitous/wiki/Transitous-Hack-Weekend-Berlin,-July-2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 11, 18, 0, 0),
                to = LocalDateTime.of(2025, 7, 11, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 15, 16, 0, 0),
                to = LocalDateTime.of(2025, 7, 15, 17, 30, 0),
                location = Location(online = true),
                title = "energieXchange | Bürger:innenenergie – Power to the People ",
                link = "https://qlee.idloom.events/energieXchange-B%C3%BCrgerenergie"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 16, 15, 30, 0),
                to = LocalDateTime.of(2025, 7, 16, 17, 0, 0),
                location = Location(
                    online = true
                ),
                title = "strg+c[ut]: Bürgerdaten für digitale Zwillinge – Chancen und Perspektiven",
                link = "https://egovernment-podcast.com/event/strgcut-buergerdaten-fuer-digitale-zwillinge-chancen-und-perspektiven/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 16, 14, 0, 0),
                to = LocalDateTime.of(2025, 7, 23, 1, 0, 0),
                location = Location(
                    name = "Hylkedam",
                    street = "Hylkedamvej",
                    houseNumber = "54",
                    zipCode = "5591",
                    city = "Gelsted (Dänemark)",
                    lat = 55.385601,
                    lon = 9.939074
                ),
                title = "Bornhack",
                link = "https://bornhack.dk/bornhack-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 17, 10, 0, 0),
                to = LocalDateTime.of(2025, 7, 17, 11, 0, 0),
                location = Location(online = true),
                title = "Nutzung von freien Geodaten zur Parkraumanalyse",
                link = "https://www.mundialis.de/effiziente-parkraumanalyse-mit-freien-geodaten-einladung-zum-webinar/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 17, 18, 0, 0),
                to = LocalDateTime.of(2025, 7, 20, 13, 30, 0),
                location = Location(
                    name = "Zeltplatz Messerschmidmühle",
                    street = "Messerschmidmühle",
                    houseNumber = "St 2127",
                    zipCode = "94157",
                    city = "Maresberg",
                    lat = 48.77162885652271,
                    lon = 13.457468561517288,

                ),
                title = "VVoid Camp 2025",
                link = "https://www.vvoid.camp"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 19, 10, 0, 0),
                to = LocalDateTime.of(2025, 7, 20, 12, 0, 0),
                location = Location(
                    name = "Burg Husen",
                    street = "Syburger Dorfstr.",
                    houseNumber = "135",
                    zipCode = "44265",
                    city = "Dortmund",
                    lat = 51.41896774541706,
                    lon = 7.505246300056001
                ),
                title = "Hack an der Ruhr 2025",
                link = "https://hadr.un-hack-bar.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 21, 17, 0, 0),
                to = LocalDateTime.of(2025, 7, 21, 18, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Community Workshop: Open Data? Challenge Accepted!",
                link = "https://correlaid.org/veranstaltungen/cw-opendata?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 22, 19, 30, 0),
                to = LocalDateTime.of(2025, 7, 22, 21, 0, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://osmvideo.cloud68.co/user/chr-g7r-xz3"
                ),
                title = "OSM-Verkehrswende #69",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup/Meetup_2025-07-22"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 24, 13, 0, 0),
                to = LocalDateTime.of(2025, 7, 27, 20, 0, 0),
                location = Location(
                    name = "Jugendcamp des See-Campingplatz",
                    street = "Seestraße",
                    houseNumber = "11",
                    zipCode = "63533",
                    city = "Mainhausen",
                    lat = 50.022455,
                    lon = 9.016447
                ),
                title = "SeeZeit 2025",
                link = "https://ccc-ffm.de/2025/05/seezeit/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 25, 9, 30, 0),
                to = LocalDateTime.of(2025, 7, 25, 12, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Open Data Einführungsworkshop",
                link = "https://correlaid.org/veranstaltungen/workshop-open-data-1?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 26, 13, 0, 0),
                to = LocalDateTime.of(2025, 7, 27, 13, 0, 0),
                location = Location(
                    name = "Westspitze Tübingen",
                    street = "Eisenbahnstraße",
                    houseNumber = "1",
                    zipCode = "72072",
                    city = "Tübingen",
                    lat = 48.51625024119991,
                    lon = 9.063219241258452,
                ),
                title = "Tübinger Tage der digitalen Freiheit",
                link = "https://tdf.cttue.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 7, 29, 11, 30, 0),
                to = LocalDateTime.of(2025, 7, 29, 12, 30, 0),
                location = Location(
                    online = true
                ),
                title = "CorrelCompact | Data Storytelling: Daten sprechen lassen!",
                link = "https://correlaid.org/veranstaltungen/correlcompact-storytelling-29-7?viewType=list"
            )
        )
        return events
    }

    private fun createJune2025Events(): List<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 3, 20, 0, 0),
                to = LocalDateTime.of(2025, 6, 3, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "147. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2025/05/147-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 5, 11, 0, 0),
                to = LocalDateTime.of(2025, 6, 5, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect Juni 2025: Umweltdaten transparent machen – das bietet die App UmweltNAVI",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-juni-2025-4475"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 4, 10, 0, 0),
                to = LocalDateTime.of(2025, 6, 5, 16, 0, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "Weizenbaum Conference 2025: Empowering People in Online Spaces",
                link = "https://www.weizenbaum-conference.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 10, 10, 0, 0),
                to = LocalDateTime.of(2025, 6, 13, 22, 0, 0),
                location = Location(
                    name = "Neues Rathaus",
                    street = "Martin-Luther-Ring",
                    houseNumber = "4-6",
                    zipCode = "04109",
                    city = "Leipzig",
                    lon = 12.372519385027744,
                    lat = 51.3362747589957
                ),
                title = "Dataweek",
                link = "https://2025.dataweek.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 12, 10, 30, 0),
                to = LocalDateTime.of(2025, 6, 12, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Linked Data im Mobilitätskontext: NOVA-Daten als Open Data nutzen",
                link = "https://linked-open-data.event.sbb.ch"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 4, 13, 0, 0),
                to = LocalDateTime.of(2025, 6, 4, 14, 0, 0),
                location = Location(
                    online = true
                ),
                title = "GIS@Lunch-Webinar: Open Data-Angebot des BKG",
                link = "https://www.gdi-suedhessen.de/gislunch-webinar-open-data-angebot-des-bkg/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 7, 10, 0, 0),
                to = LocalDateTime.of(2025, 6, 7, 17, 0, 0),
                location = Location(
                    name = "Lehngericht Augustusburg",
                    street = "Markt",
                    houseNumber = "14",
                    zipCode = "09573",
                    city = "Augustusburg",
                    online = true,
                    lat = 50.814184600000004,
                    lon = 13.099928202926208
                ),
                title = "Kartenwerkstatt Augustusburg",
                link = "https://www.aufweiterflur.org/event-details/kartenwerkstatt-mit-openstreetmap"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 24, 19, 30, 0),
                to = LocalDateTime.of(2025, 6, 24, 21, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "OSM Radinfra-Mapathon #2",
                link = "https://osmcal.org/event/3692/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 19, 14, 0, 0),
                to = LocalDateTime.of(2025, 6, 22, 14, 0, 0),
                location = Location(
                    name = "Zentrum für Kunst und Medien (ZKM)",
                    street = "Lorenzstr.",
                    houseNumber = "15",
                    zipCode = "76133",
                    city = "Karlsruhe",
                    lat = 49.0020695,
                    lon = 8.383668296343833
                ),
                title = "23. Gulaschprogrammiernacht (GPN)",
                link = "https://entropia.de/GPN23"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 18, 9, 0, 0),
                to = LocalDateTime.of(2025, 6, 18, 22, 0, 0),
                location = Location(
                    name = "Umweltforum",
                    street = "Pufendorfstraße",
                    houseNumber = "11",
                    zipCode = "10249",
                    city = "Berlin",
                    lat = 52.520961,
                    lon = 13.4382144
                ),
                title = "CityLAB Sommerkonferenz 2025",
                link = "https://citylab-berlin.org/de/events/citylab-sommerkonferenz-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 27, 9, 0, 0),
                to = LocalDateTime.of(2025, 6, 28, 19, 0, 0),
                location = Location(
                    name = "farm (Shedhalle)",
                    street = "Bücklestraße",
                    houseNumber = "3",
                    zipCode = "78467",
                    city = "Konstanz",
                    lat = 47.676813100000004,
                    lon = 9.169326478244056
                ),
                title = "Hack and Harvest Hackathon",
                link = "https://correlaid.org/veranstaltungen/hack-and-harvest-2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 16, 11, 0, 0),
                to = LocalDateTime.of(2025, 6, 16, 16, 0, 0),
                location = Location(
                    name = "MEDIAN Hotel Hannover Lehrte",
                    street = "Zum Blauen See",
                    houseNumber = "3",
                    zipCode = "31275",
                    city = "Lehrte",
                    lat = 52.3880356,
                    lon = 9.9696623
                ),
                title = "Offene KI in der Schule",
                link = "https://www.wikimedia.de/veranstaltungen/offene-ki-in-der-schule/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 5, 18, 0, 0),
                to = LocalDateTime.of(2025, 6, 5, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 13, 18, 0, 0),
                to = LocalDateTime.of(2025, 6, 13, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Populismus, Desinformation und Manipulation: Wie retten wir valides Wissen im Netz?",
                link = "https://www.wikimedia.de/veranstaltungen/populismus-desinformation-und-manipulation/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 27, 7, 0, 0),
                to = LocalDateTime.of(2025, 6, 27, 19, 0, 0),
                location = Location(
                    name = "an verschiedenen Orten",
                    online = true
                ),
                title = "Digitaltag 2025",
                link = "https://digitaltag.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 5, 10, 0, 0),
                to = LocalDateTime.of(2025, 6, 5, 16, 0, 0),
                location = Location(
                    name = "ecos work spaces",
                    street = "Gottorpstraße",
                    houseNumber = "8",
                    zipCode = "26122",
                    city = "Oldenburg",
                    lat = 53.1420309,
                    lon = 8.217251048461254
                ),
                title = "14. Betrieblichen Umweltinformationssystem-(BUIS)-Tage: Smarte und Nachhaltige Infrastrukturen",
                link = "https://buis-tage25.vlba.net"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 11, 18, 0, 0),
                to = LocalDateTime.of(2025, 6, 11, 19, 0, 0),
                location = Location(
                    online = true
                ),
                title = "STEM GIrls 2025: Green IT: Wie kann ich meinen Beitrag zu einer nachhaltigen IT leisten?",
                link = "https://junge.gi.de/veranstaltung/green-it-wie-kann-ich-meinen-beitrag-zu-einer-nachhaltigen-it-leisten"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 15, 14, 30, 0),
                to = LocalDateTime.of(2025, 6, 17, 17, 30, 0),
                location = Location(
                    name = "Kulturbrauerei",
                    street = "Schönhauser Allee",
                    houseNumber = "36-39",
                    zipCode = "10435",
                    city = "Berlin",
                    online = true,
                    lat = 52.5392251,
                    lon = 13.4136688
                ),
                title = "Berlin Buzzwords",
                link = "https://2025.berlinbuzzwords.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 20, 17, 0, 0),
                to = LocalDateTime.of(2025, 6, 20, 22, 0, 0),
                location = Location(
                    name = "ScaDS.AI Dresden/Leipzig",
                    street = "Humboldtstr.",
                    houseNumber = "25",
                    zipCode = "04105",
                    city = "Leipzig",
                    lat = 51.3466504,
                    lon = 12.3740462
                ),
                title = "Lange Nacht der Wissenschaften am ScaDS.AI Dresden/Leipzig",
                link = "https://scads.ai/event/lange-nacht-der-wissenschaften/long-night-of-science-leipzig-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 19, 13, 0, 0),
                to = LocalDateTime.of(2025, 6, 20, 16, 0, 0),
                location = Location(
                    name = "Brandenburg Museum für Zukunft, Gegenwart und Geschichte",
                    street = "Am Neuen Markt",
                    houseNumber = "9",
                    zipCode = "14467",
                    city = "Potsdam",
                    lat = 52.3959751,
                    lon = 13.0566354
                ),
                title = "QUADRIGA Jahrestagung 2025 und Barcamp \"Data Literacy\"",
                link = "https://www.quadriga-dk.de/de/quadriga-jahresveranstaltung-2025/call"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 23, 16, 0, 0),
                to = LocalDateTime.of(2025, 6, 23, 18, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Over the fence: Digitale Souveränität und Open Source in Europa",
                link = "https://ak-oss.gi.de/veranstaltung/detail/over-the-fence-digitale-souveraenitaet-und-open-source-in-europa"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 5, 19, 31, 0),
                to = LocalDateTime.of(2025, 6, 5, 19, 31, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bbb.tu-dresden.de/rooms/qje-7si-xu1-lul/join"
                ),
                title = "Bits und Bäume Community Treffen",
                link = "https://discourse.bits-und-baeume.org/t/2025-06-05-online-community-treffen-19-31-uhr/1625"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 26, 10, 30, 0),
                to = LocalDateTime.of(2025, 6, 26, 12, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Digital Souverän – Jetzt erst recht",
                link = "https://www.digitaler-staat.online/events/digitalsouveraen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 19, 18, 0, 0),
                to = LocalDateTime.of(2025, 6, 19, 22, 0, 0),
                location = Location(
                    name = "Mitten in Hamburg (die genaue Location erhaltet Ihr nach Anmeldung)",
                    city = "Hamburg",
                    lat = 53.550341,
                    lon = 10.000654
                ),
                title = "Public Sector & Friends // Hamburg",
                link = "https://egovernment-podcast.com/event/govtech-goes-public-sector-friends-hamburg-volume-3-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 18, 10, 0, 0),
                to = LocalDateTime.of(2025, 6, 18, 17, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Barcamp Open Science",
                link = "https://www.barcamp-open-science.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 25, 20, 0, 0),
                to = LocalDateTime.of(2025, 6, 25, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: Michael Lorenzen (VBB) - DELFI GTFS-RT",
                link = "https://hackmd.okfn.de/opentransportmeetup"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 14, 14, 0, 0),
                to = LocalDateTime.of(2025, 6, 14, 18, 0, 0),
                location = Location(
                    name = "KI-Ideenwerkstatt für Umweltschutz",
                    street = "Rollbergstr.",
                    houseNumber = "28A",
                    zipCode = "12053",
                    city = "Berlin",
                    lat = 52.4790412,
                    lon = 13.4319106,
                ),
                title = "KI-Ideenwerkstatt beim Langen Tag der StadtNatur",
                link = "https://www.ki-ideenwerkstatt.de/veranstaltungen/ki-ideenwerkstatt-beim-langen-tag-der-stadtnatur/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 18, 10, 0, 0),
                to = LocalDateTime.of(2025, 6, 18, 12, 0, 0),
                location = Location(
                    name = "Museum für Naturkunde Berlin,",
                    street = "Invalidenstraße",
                    houseNumber = "43",
                    zipCode = "10115",
                    city = "Berlin",
                    online = true,
                    lat = 52.5304903,
                    lon = 13.3791152
                ),
                title = "KI trifft Biodiversitätsforschung: Datengewinnung aus Sammlungsetiketten",
                link = "https://www.ki-ideenwerkstatt.de/veranstaltungen/ki-trifft-biodiversitaetsforschung-datengewinnung-aus-sammlungsetiketten/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 6, 15, 0, 0),
                to = LocalDateTime.of(2025, 6, 8, 17, 0, 0),
                location = Location(
                    name = "Jugendhaus Riedberg",
                    street = "Friedrich-Dessauer-Straße",
                    houseNumber = "4-6",
                    zipCode = "60438",
                    city = "Frankfurt am Main",
                    lat = 50.1786142,
                    lon = 8.625099866085272
                ),
                title = "Jugend Hackt Frankfurt",
                link = "https://jugendhackt.org/events/frankfurt/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 5, 9, 0, 0),
                to = LocalDateTime.of(2025, 6, 5, 19, 0, 0),
                location = Location(
                    name = "Festsaal Kreuzberg",
                    street = "Am Flutgraben",
                    houseNumber = "2",
                    zipCode = "12435",
                    city = "Berlin",
                    lat = 52.49682315,
                    lon = 13.451555564938815,
                    online = true
                ),
                title = "Creative Bureaucracy Festival",
                link = "https://creativebureaucracy.org/de/festival"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 11, 10, 0, 0),
                to = LocalDateTime.of(2025, 6, 11, 14, 0, 0),
                location = Location(
                    name = "Bundesministerium für Umwelt, Klimaschutz, Naturschutz und nukleare Sicherheit (BMUKN)",
                    street = "Stresemannstraße",
                    houseNumber = "128",
                    zipCode = "10117",
                    city = "Berlin",
                    lat = 52.50802195,
                    lon = 13.378533577137322
                ),
                title = "Green-IT-Fachtagung \"Open Source und Blauer Engel Software\"",
                link = "https://www.umweltbundesamt.de/service/termine/green-it-fachtagung-open-source-blauer-engel"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 16, 19, 0, 0),
                to = LocalDateTime.of(2025, 6, 16, 22, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Code for Berlin",
                link = "https://www.meetup.com/ok-lab-berlin/events/307800527/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 13, 15, 30, 0),
                to = LocalDateTime.of(2025, 6, 13, 22, 0, 0),
                location = Location(
                    name = "Neues Rathaus",
                    street = "Martin-Luther-Ring",
                    houseNumber = "4-6",
                    zipCode = "04109",
                    city = "Leipzig",
                    lon = 12.372519385027744,
                    lat = 51.3362747589957
                ),
                title = "Jugend hackt Hackday: Sensorik fürs Wohnzimmer",
                link = "https://anmeldung.jugendhackt.org/leipzig/data-week-25/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 6, 17, 10, 0, 0),
                to = LocalDateTime.of(2025, 6, 17, 11, 30, 0),
                location = Location(online = true),
                title = "18. Open Data Netzwerktreffen",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/das-kommunale-open-data-netzwerktreffen"
            )
        )
        return events
    }

    private fun createMay2025Events(): MutableList<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 16, 9, 0, 0),
                to = LocalDateTime.of(2025, 5, 16, 16, 0, 0),
                location = Location(
                    name = "ALICE Rooftop & Garden",
                    street = "Kantstraße",
                    houseNumber = "17",
                    zipCode = "10623",
                    city = "Berlin",
                    lat = 52.5060665,
                    lon = 13.3245821
                ),
                title = "Berlin Open Data Day 2025",
                link = "https://daten.berlin.de/artikel/berlin-open-data-day-2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 9, 11, 0, 0),
                to = LocalDateTime.of(2025, 5, 9, 12, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Open Access handgemacht – die Entwicklung des Journal Kommunikation@Gesellschaft, ein Modell für andere?",
                link = "https://blog.adlr.link/2025/04/17/online-workshop-reihe-fid-media-bites-startet/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 12, 15, 0, 0),
                to = LocalDateTime.of(2025, 5, 12, 16, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "COMMUNIA Salon: Unfair licensing practices",
                link = "https://communia-association.org/event/communia-salon-unfair-licensing-practices/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 12, 10, 0, 0),
                to = LocalDateTime.of(2025, 5, 12, 12, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Vernetzungsforum: Institutionelle Repositorien und Forschungsdaten",
                link = "https://www.ibi.hu-berlin.de/de/forschung/infomanagement/events/prooarde-forschungsdaten/vernetzungsforum-institutionelle-repositorien-und-forschungsdaten"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 15, 16, 0, 0),
                to = LocalDateTime.of(2025, 5, 15, 17, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Open Access meets KI",
                link = "https://enable-oa.org/news/open-access-meets-ki"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 23, 14, 0, 0),
                to = LocalDateTime.of(2025, 5, 23, 15, 40, 0),
                location = Location(
                    online = true,
                ),
                title = "Open Access as a Business Model: Practical Insights and Disciplinary Comparisons",
                link = "https://events.gwdg.de/event/1077/overview"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 22, 9, 30, 0),
                to = LocalDateTime.of(2025, 5, 22, 16, 30, 0),
                location = Location(
                    name = "Internationales Caritas-Zentrum Sülz",
                    street = "Zülpicher Str.",
                    houseNumber = "273b",
                    zipCode = "50937",
                    city = "Köln",
                    lat = 50.92206535,
                    lon = 6.922585712580955
                ),
                title = "Civic Data Camp - Das Barcamp für Civic Data Explorer",
                link = "https://civic-data.de/barcamp/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 8, 11, 0, 0),
                to = LocalDateTime.of(2025, 5, 8, 12, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "openCode Connect Mai: Connected Urban Twins – Das Energiewende-Dashboard als Erfolgsbeispiel interkommunaler Kooperation",
                link = "https://egovernment-podcast.com/event/opencode-connect-mai-connected-urban-twins-das-energiewende-dashboard-als-erfolgsbeispiel-interkommunaler-kooperation/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 6, 20, 0, 0),
                to = LocalDateTime.of(2025, 5, 6, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true,
                    lat = 52.5129735,
                    lon = 13.4201313
                ),
                title = "146. Netzpolitischer Abend – Digitalpolitische Aspekte des Koalitionsvertrages",
                link = "https://digitalegesellschaft.de/2025/04/146-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 23, 16, 0, 0),
                to = LocalDateTime.of(2025, 5, 25, 23, 59, 0),
                location = Location(
                    name = "dezentrale e.V.",
                    street = "Eisenbahnstraße",
                    houseNumber = "9 (Hinterhaus)",
                    zipCode = "04315",
                    online = true,
                    lat = 51.346432,
                    lon = 12.3962347
                ),
                title = "jetzt9 Geekend",
                link = "https://tickets.chaos.jetzt/jetzt9/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 21, 12, 30, 0),
                to = LocalDateTime.of(2025, 5, 22, 14, 30, 0),
                location = Location(
                    name = "Hochschule Merseburg",
                    street = "Eberhard-Leibnitz-Straße",
                    houseNumber = "2",
                    zipCode = "06217",
                    city = "Merseburg",
                    online = true,
                ),
                title = "Umweltinformationssysteme 2025",
                link = "https://fa-ui.gi.de/veranstaltung/umweltinformationssysteme-2025-gesellschaftliche-transformation-durch-umweltinformationssysteme-digitale-innovationen-fuer-eine-nachhaltige-zukunft"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 19, 16, 0, 0),
                to = LocalDateTime.of(2025, 5, 19, 18, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Intelligente Zukunft: Open Source KI und Ethik im Fokus",
                link = "https://ak-oss.gi.de/veranstaltung/detail/intelligente-zukunft-open-source-ki-und-ethik-im-fokus"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 14, 12, 0, 0),
                to = LocalDateTime.of(2025, 5, 14, 13, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "KI in Digital Health",
                link = "https://fg-digital-health.gi.de/veranstaltung/themensalon-digital-health-zum-thema-ki-in-digital-health-stand-der-technik-herausforderungen-und-potenziale-anhand-von-beispielen-aus-forschung-und-praxis"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 16, 10, 0, 0),
                to = LocalDateTime.of(2025, 5, 16, 11, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Open judicial data, AI, and transparency in the digital age",
                link = "https://dataeuropaacademy.clickmeeting.com/webinar-open-judicial-data-ai-and-transparency-in-the-digital-age-/register"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 13, 10, 0, 0),
                to = LocalDateTime.of(2025, 5, 15, 12, 45, 0),
                location = Location(
                    online = true,
                ),
                title = "Interoperable Europe Academy Seasonal School",
                link = "https://interoperable-europe.ec.europa.eu/collection/interoperable-europe-academy/event/seasonal-school-2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 6, 10, 0, 0),
                to = LocalDateTime.of(2025, 5, 6, 11, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "The value of EU vocabularies for data spaces",
                link = "https://op.europa.eu/en/web/endorse/follow-up-events"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 16, 19, 0, 0),
                to = LocalDateTime.of(2025, 5, 18, 13, 0, 0),
                location = Location(
                    name = "Linuxhotel",
                    street = "Antonienallee",
                    houseNumber = "3",
                    zipCode = "45279",
                    city = "Essen",
                    lat = 51.43071555,
                    lon = 7.112465469856769
                ),
                title = "FOSSGIS-OSM-Communitytreffen im Linuxhotel",
                link = "https://www.fossgis.de/wiki/FOSSGIS_OSM_Communitytreffen_2025_Nummer_23"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 15, 19, 0, 0),
                to = LocalDateTime.of(2025, 5, 15, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "tech from below #11",
                link = "https://www.wikimedia.de/veranstaltungen/tech-from-below-11/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 8, 18, 0, 0),
                to = LocalDateTime.of(2025, 5, 8, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert-3/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 27, 9, 30, 0),
                to = LocalDateTime.of(2025, 5, 27, 13, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Biobasierte Kunststoffe - Praxisworkshop",
                link = "https://www.dbfz.de/praxisworkshop-biobasierte-kunststoffe/start"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 18, 11, 0, 0),
                to = LocalDateTime.of(2025, 5, 18, 18, 0, 0),
                location = Location(
                    name = "Am Karlsruher Schloss und stadtweit",
                    street = "Schlossbezirk",
                    houseNumber = "1",
                    zipCode = "76131",
                    city = "Karlsruhe",
                    lat = 49.0135248,
                    lon = 8.40435918703854
                ),
                title = "Underständ the Länd (im Rahmen vom Wissenschaftsfestival EFFEKTE)",
                link = "https://ok-lab-karlsruhe.de/projekte/effekte25/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 8, 11, 0, 0),
                to = LocalDateTime.of(2025, 5, 8, 12, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Eins für Alle: Das Energiewende-Dashboard als Erfolgsbeispiel interkommunaler Kooperation",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-mai-2025-3399"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 7, 9, 30, 0),
                to = LocalDateTime.of(2025, 5, 7, 16, 30, 0),
                location = Location(
                    name = "Leopoldina",
                    street = "Jägerberg",
                    houseNumber = "1",
                    zipCode = "06108",
                    city = "Halle (Saale)",
                    online = true,
                ),
                title = "KEDi Convention",
                link = "https://www.kedi-dena.de/veranstaltungen/kedi-convention-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 10, 13, 0, 0),
                to = LocalDateTime.of(2025, 5, 10, 19, 0, 0),
                location = Location(
                    name = "Max-Planck-Campus",
                    street = "Am Mühlenberg",
                    houseNumber = "1",
                    zipCode = "14476",
                    city = "Potsdam",
                    lat = 52.41562675,
                    lon = 12.970000479384487
                ),
                title = "Potsdamer Tag der Wissenschaft",
                link = "https://potsdamertagderwissenschaften.de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 5, 9, 15, 0),
                to = LocalDateTime.of(2025, 5, 7, 17, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Energietage 2025",
                link = "https://www.energietage.de/kongress/gesamtprogramm.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 5, 18, 0, 0),
                to = LocalDateTime.of(2025, 5, 7, 16, 0, 0),
                location = Location(
                    name = "Kongresszentrum Konzerthaus Freiburg",
                    street = "Konrad-Adenauer-Platz",
                    houseNumber = "1",
                    zipCode = "79098",
                    city = "Freiburg",
                    lon = 7.842418268753468,
                    lat = 47.995716099999996,
                ),
                title = "2. ÖPNV-Zukunftskongress 2025",
                link = "https://www.zukunftsnetzwerk-oepnv.de/aktuelles/veranstaltungen/2-oepnv-zukunftskongress-2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 6, 14, 30, 0),
                to = LocalDateTime.of(2025, 5, 6, 16, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Teil 1 der Workshopreihe Sovereign. Sustainable. Digital.: Das Fediverse und seine sozialen Medien",
                link = "https://www.bmuv.de/veranstaltung/teil-1-der-workshopreihe-sovereign-sustainable-digital-das-fediverse-und-seine-sozialen-medien"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 10, 11, 0, 0),
                to = LocalDateTime.of(2025, 5, 10, 19, 0, 0),
                location = Location(
                    name = "Einstein Center Digital Future (ECDF)",
                    street = "Wilhelmstraße",
                    houseNumber = "67",
                    zipCode = "10117",
                    city = "Berlin",
                    online = false,
                    lat = 52.5183956,
                    lon = 13.3806021
                ),
                title = "Beyond Education: Die Bildungskonferenz von Jugend hackt",
                link = "https://okfn.de/blog/2025/04/beyond-education-die-bildungskonferenz-von-jugend-hackt/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 9, 17, 0, 0),
                to = LocalDateTime.of(2025, 5, 11, 15, 45, 0),
                location = Location(
                    name = "Universität Erfurt",
                    street = "Nordhäuser Str.",
                    houseNumber = "63",
                    zipCode = "99089",
                    city = "Erfurt",
                    online = false,
                    lat = 50.9909272,
                    lon = 11.009547426126073
                ),
                title = "CORRECTIV.Lokal Konferenz 2025",
                link = "https://correctiv.org/lokal/konferenz/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 8, 18, 30, 0),
                to = LocalDateTime.of(2025, 5, 24, 21, 15, 0),
                location = Location(
                    name = "Impact Hub",
                    street = "Trompeterstraße",
                    houseNumber = "5",
                    zipCode = "01069",
                    city = "Dresden",
                    online = false,
                    lat = 51.046278,
                    lon = 13.7348812
                ),
                title = "Dear Future – Dresdner Nachhaltigkeitsfestival",
                link = "https://dearfuturedresden.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 22, 10, 0, 0),
                to = LocalDateTime.of(2025, 5, 22, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Wikidata für Kulturerbeeinrichtungen",
                link = "https://www.digis-berlin.de/veranstaltungen/workshops/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 26, 12, 30, 0),
                to = LocalDateTime.of(2025, 5, 28, 17, 0, 0),
                location = Location(
                    name = "STATION Berlin",
                    street = "Luckenwalder Straße",
                    houseNumber = "4-6",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.49868925,
                    lon = 13.374857573182297
                ),
                title = "re:publica 25",
                link = "https://re-publica.com/de/news/save-date-republica-25-26-28-mai-2025-station-berlin"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 16, 14, 0, 0),
                to = LocalDateTime.of(2025, 5, 16, 15, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Against the Odds: How to Collect Social Media Data",
                link = "https://nfdi4culture.de/news/against-the-odds-how-to-collect-social-media-data.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 5, 12, 18, 0, 0),
                to = LocalDateTime.of(2025, 5, 12, 20, 0, 0),
                location = Location(
                    name = "Presseclub Concordia",
                    street = "Bankgasse",
                    houseNumber = "8",
                    zipCode = "A-1010",
                    city = "Wien (Österreich)",
                    online = true,
                    lat = 48.2102509,
                    lon = 16.3628968
                ),
                title = "Her mit den Daten: Informationsfreiheit in der Praxis. Unter Druck – Erfahrungen aus Ungarn mit Direkt36.hu",
                link = "https://concordia.at/her-mit-den-daten-informationsfreiheit-in-der-praxis-unter-druck-erfahrungen-aus-ungarn-mit-direkt36-hu/"
            )
        )
        val comparator = compareBy<Event> { it.from }.thenComparator({ a, b -> compareValues(a.title, b.title) })
        return events.sortedWith(comparator).toMutableList()
    }

    private fun createApril2025Events(): MutableList<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 1, 20, 0, 0),
                to = LocalDateTime.of(2025, 4, 1, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true
                ),
                title = "145. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2025/03/145-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 3, 8, 0, 0),
                to = LocalDateTime.of(2025, 4, 3, 14, 0, 0),
                location = Location(online = true),
                title = "Girls Day Online Events",
                link = "https://www.girls-day.de/Radar?lat=0&lon=0&locality=&keywords=programmieren&sortBy=&sortDesc=false&page=1&pageSize=30&radius=20&gkz=&initiativeId=0&categoryIds=&minimumFreePlaces=1&maximumFreePlaces=-1&minimumParticipantsAge=0&onlySubscribable=false&onlyAccessible=false&onlyEmbedded=false&onlyVirtual=true&onlyNonvirtual=false&organizerId=0&freePlaces=mindestens+1&locationType=digital+%2F+vom+Rechner+aus&warmStart=true&for=event"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 3, 8, 0, 0),
                to = LocalDateTime.of(2025, 4, 3, 12, 30, 0),
                location = Location(
                    name = "Freie Universität Berlin - Zuse-Institut Berlin (ZIB)",
                    street = "Takustraße",
                    houseNumber = "9",
                    zipCode = "14195",
                    city = "Berlin",
                    lat = 52.4559809,
                    lon = 13.297162523268483
                ),
                title = "Girls Day am ZIB",
                link = "https://www.zib.de/event/girlsday-am-zib-sei-dabei"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 3, 10, 0, 0),
                to = LocalDateTime.of(2025, 4, 3, 18, 30, 0),
                location = Location(
                    name = "Technologiestiftung Berlin - CityLAB",
                    street = "Platz der Luftbrücke",
                    houseNumber = "4",
                    zipCode = "12101",
                    city = "Berlin",
                    lat = 52.4838796,
                    lon = 13.3885778
                ),
                title = "Girls Day 2025 im CityLAB – Zukunftsjobs mit Daten!",
                link = "https://citylab-berlin.org/de/events/zukunftstag-2025-im-citylab-tauche-ein-in-die-welt-der-daten/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 4, 9, 30, 0),
                to = LocalDateTime.of(2025, 4, 5, 18, 30, 0),
                location = Location(
                    name = "Rathaus Moers",
                    street = "Rathausplatz",
                    houseNumber = "1",
                    zipCode = "47441",
                    city = "Moers",
                    lat = 51.4532487,
                    lon = 6.626686
                ),
                title = "10 Jahre Hackday Moers",
                link = "https://www.moers.de/veranstaltungen/hackday-2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 4, 18, 0, 0),
                to = LocalDateTime.of(2025, 4, 6, 13, 0, 0),
                location = Location(
                    name = "temporärhaus",
                    street = "Augsburger Straße",
                    houseNumber = "23–25",
                    zipCode = "89231",
                    city = "Neu-Ulm",
                    lat = 52.49682315,
                    lon = 13.451555564938815
                ),
                title = "FemNetzCon 2025",
                link = "https://de.wikipedia.org/wiki/Wikipedia:WikiProjekt_FemNetz/FemNetzCon_2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 7, 14, 0, 0),
                to = LocalDateTime.of(2025, 4, 7, 15, 0, 0),
                location = Location(online = true),
                title = "CorrelCompact: Data Storytelling - Daten sprechen lassen!",
                link = "https://www.correlaid.org/veranstaltungen/correlcompact-storytelling-25-1"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 8, 9, 0, 0),
                to = LocalDateTime.of(2025, 4, 8, 12, 0, 0),
                location = Location(online = true),
                title = "AI Impact - KI und Nachhaltigkeit",
                link = "https://www.erwachsenenbildung-ekhn.de/programm/kw/bereich/kursdetails/kurs/2025-D-033/kursname/Online%20AI%20Impact%20-%20KI%20und%20Nachhaltigkeit/kategorie-id/5/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 8, 11, 0, 0),
                to = LocalDateTime.of(2025, 4, 8, 12, 0, 0),
                location = Location(online = true),
                title = "Ope Parl Data: Public Meeting #4",
                link = "https://opendata.ch/de/events/open-parl-data-public-meeting-4/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 9, 9, 0, 0),
                to = LocalDateTime.of(2025, 4, 9, 16, 0, 0),
                location = Location(
                    name = "Kaisersaal",
                    street = "Futterstraße",
                    houseNumber = "15/16",
                    zipCode = "99084",
                    city = "Erfurt",
                    lat = 50.97936970000001,
                    lon = 11.033602232239485,
                ),
                title = "4. Open Data Barcamp 2025",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/4-open-data-barcamp-2025-einladungsseite"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 9, 9, 30, 0),
                to = LocalDateTime.of(2025, 4, 9, 11, 0, 0),
                location = Location(online = true),
                title = "KI in Pflege und Betreuung am Beispiel von CareMates",
                link = "https://www.charta28.de/kommunikationsorte/ki-in-der-sozialwirtschaft"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 9, 12, 30, 0),
                to = LocalDateTime.of(2025, 4, 9, 15, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Einsatz und Anwendung kontrollierter Vokabulare und Normdaten",
                link = "https://www.digis-berlin.de/workshop-kontrollierte-vokabulare/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 9, 14, 30, 0),
                to = LocalDateTime.of(2025, 4, 9, 17, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "Sovereign. Sustainable. Digital.: Digitale Souveränität nachhaltig stärken",
                link = "https://www.bmuv.de/veranstaltung/auftaktveranstaltung-der-workshopreihe-sovereign-sustainable-digital-digitale-souveraenitaet-nachhaltig-staerken"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 9, 17, 30, 0),
                to = LocalDateTime.of(2025, 4, 9, 20, 30, 0),
                location = Location(
                    name = "KI-Ideenwerkstatt für Umweltschutz",
                    street = "Rollbergstr.",
                    houseNumber = "28A",
                    zipCode = "12053",
                    city = "Berlin",
                    lat = 52.4790412,
                    lon = 13.4319106,
                ),
                title = "Rethink Recycling: KI in der Praxis",
                link = "https://www.ki-ideenwerkstatt.de/veranstaltungen/themenabend-rethink-recycling-ki-in-der-praxis/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 9, 20, 0, 0),
                to = LocalDateTime.of(2025, 4, 9, 21, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Wir verteidigen die Informationsfreiheit",
                link = "https://europe-calling.de/webinar/informationsfreiheit/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 10, 9, 30, 0),
                to = LocalDateTime.of(2025, 4, 10, 18, 30, 0),
                location = Location(
                    name = "Weizenbaum-Institut",
                    street = "Hardenbergstr.",
                    houseNumber = "32",
                    zipCode = "10623",
                    city = "Berlin",
                    lon = 13.3292227,
                    lat = 52.5081411
                ),
                title = "Who Owns Free Knowledge? Examining Power, Platformization, and the Promise of the Commons",
                link = "https://www.weizenbaum-institut.de/conference-who-owns-free-knowledge/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 10, 8, 30, 0),
                to = LocalDateTime.of(2025, 4, 11, 15, 0, 0),
                location = Location(
                    name = "Park Hyatt Wien",
                    street = "Am Hof",
                    houseNumber = "2",
                    zipCode = "1010",
                    city = "Wien",
                    lon = 16.3679689,
                    lat = 48.210653,
                ),
                title = "Data Excellence Konferenz 2025",
                link = "https://www.adv.at/events/adv-data-excellence-konferenz-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 11, 16, 0, 0),
                to = LocalDateTime.of(2025, 4, 13, 15, 0, 0),
                location = Location(
                    name = "TU Dresden – Fakultät Informatik, Andreas-Pfitzmann-Bau",
                    street = "Nöthnitzer Str.",
                    houseNumber = "46",
                    zipCode = "01187",
                    city = "Dresden",
                    lon = 13.723108960907332,
                    lat = 51.02546065,
                ),
                title = "Jugend Hackt Dresden",
                link = "https://jugendhackt.org/events/dresden/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 14, 16, 0, 0),
                to = LocalDateTime.of(2025, 4, 14, 18, 0, 0),
                location = Location(
                    online = true
                ),
                title = "Unabhängig im digitalen Zeitalter: Digitale Souveränität durch Open Source",
                link = "https://ak-oss.gi.de/veranstaltung/information/unabhaengig-im-digitalen-zeitalter-digitale-souveraenitaet-durch-open-source"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 14, 18, 0, 0),
                to = LocalDateTime.of(2025, 4, 14, 21, 0, 0),
                location = Location(
                    online = true,
                    name = "TMF e.V.",
                    street = "Charlottenstraße",
                    houseNumber = "42",
                    zipCode = "10117",
                    city = "Berlin",
                    lon = 13.3903278,
                    lat = 52.5185963,
                ),
                title = "Health IT-Talk April: Bürgerzentrierte Gesundheitsdaten",
                link = "https://www.eventbrite.de/e/health-it-talk-april-burgerzentrierte-gesundheitsdaten-tickets-1299431708219"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 14, 19, 0, 0),
                to = LocalDateTime.of(2025, 4, 14, 22, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Code for Berlin",
                link = "https://www.meetup.com/ok-lab-berlin/events/306775584/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 14, 19, 0, 0),
                to = LocalDateTime.of(2025, 4, 14, 22, 0, 0),
                location = Location(
                    name = "Lichtspiel / Kinemathek",
                    street = "Sandrainstrasse",
                    houseNumber = "3",
                    zipCode = "3007",
                    city = "Bern",
                    lon = 7.4421399,
                    lat = 46.9404989,
                ),
                title = "Netzpolitischer Abend zu Digitale Integrität",
                link = "https://www.digitale-gesellschaft.ch/event/netzpolitischer-abend-zu-digitale-integritaet/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 16, 12, 30, 0),
                to = LocalDateTime.of(2025, 4, 16, 13, 30, 0),
                location = Location(
                    online = true,
                ),
                title = "Mit App und Citizen Science zur besseren, individuellen Allergievorhersage",
                link = "https://www.technologiestiftung-berlin.de/veranstaltungen/soup-science-pollen-im-anflug"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 17, 11, 0, 0),
                to = LocalDateTime.of(2025, 4, 17, 12, 0, 0),
                location = Location(
                    online = true
                ),
                title = "openCode Connect April 2025: Das KERN Design-System – der Open-Source-Baukasten für barrierefreie und intuitive Verwaltungsleistungen",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-april-2025-2702"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 18, 15, 0, 0),
                to = LocalDateTime.of(2025, 4, 21, 15, 30, 0),
                location = Location(
                    name = "Kampnagel",
                    street = "Jarrestraße",
                    houseNumber = "20",
                    zipCode = "22303",
                    city = "Hamburg",
                    lon = 10.02217216661041,
                    lat = 53.5833009,
                ),
                title = "Easterhegg 2025",
                link = "https://eh22.easterhegg.eu"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 23, 19, 0, 0),
                to = LocalDateTime.of(2025, 4, 23, 22, 0, 0),
                location = Location(
                    name = "Hackquarter des Chaos Computer Club Frankfurt e.V.",
                    street = "Hohenstaufenstraße",
                    houseNumber = "8",
                    zipCode = "60327",
                    city = "Frankfurt am Main",
                    lon = 8.6565254,
                    lat = 50.1087657,
                ),
                title = "Erste Heimautomatisierung User Group",
                link = "https://ccc-ffm.de/2025/04/mi-23-04-19-uhr-erste-heimautomatisierung-user-group/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 26, 14, 0, 0),
                to = LocalDateTime.of(2025, 4, 26, 16, 0, 0),
                location = Location(
                    online = true,
                    name = "101LAB",
                    street = "Skalitzer Str.",
                    houseNumber = "100",
                    zipCode = "10997",
                    city = "Berlin",
                    lon = 13.428466,
                    lat = 52.4997077,
                ),
                title = "Großer Kickoff zur 101cloud Genossenschaftsgründung",
                link = "https://101lab.it/101cloud/geno.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 29, 12, 30, 0),
                to = LocalDateTime.of(2025, 4, 29, 15, 30, 0),
                location = Location(
                    online = true
                ),
                title = "Gemeinsam Machen 4 | Chatbot, LLM, RAG oder doch klassisches Wiki?",
                link = "https://app.guestoo.de/public/event/8fcfd801-ba78-4893-b009-101485852f5d?lang=de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 4, 29, 19, 30, 0),
                to = LocalDateTime.of(2025, 4, 29, 21, 30, 0),
                location = Location(
                    online = true
                ),
                title = "OSM Radinfra-Mapping-Abend",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup#Meetups"
            )
        )
        return events.sortedBy { it.from }.toMutableList()
    }

    private fun createMarch2025Events(): MutableList<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 1, 0, 0, 0),
                to = LocalDateTime.of(2025, 3, 8, 23, 59, 59),
                location = Location(online = true),
                title = "Open Data Day 2025",
                link = "https://opendataday.org/de/events/2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 1, 9, 0, 0),
                to = LocalDateTime.of(2025, 3, 1, 16, 0, 0),
                location = Location(
                    name = "IT-Referat der Stadt München, Qubes Gebäude",
                    street = "Agnes-Pockels-Bogen",
                    houseNumber = "33",
                    zipCode = "80992",
                    city = "München",
                    lat = 48.17402935,
                    lon = 11.533678297485846
                ),
                title = "Open Data Day 2025 in München",
                link = "https://muenchen.digital/veranstaltungen/open-data-day-2025.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 1, 10, 0, 0),
                to = LocalDateTime.of(2025, 3, 1, 21, 0, 0),
                location = Location(
                    name = "Aktivitetshuset",
                    street = "Norderstraße",
                    houseNumber = "49",
                    zipCode = "24939",
                    city = "Flensburg",
                    lon = 9.431249601609665,
                    lat = 54.791591785985844
                ),
                title = "Open Data Day Flensburg 2025",
                link = "https://opendataday-flensburg.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 3, 11, 0, 0),
                to = LocalDateTime.of(2025, 3, 3, 17, 30, 0),
                location = Location(
                    name = "bUm – Raum für solidarisches Miteinander",
                    street = "Paul-Lincke-Ufer",
                    houseNumber = "21",
                    zipCode = "10999",
                    city = "Berlin",
                    lon = 13.4296611,
                    lat = 52.4937932
                ),
                title = "Prototype Fund: Demo Day der Förderrunde 16",
                link = "https://prototypefund.de/demo-day/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 4, 20, 0, 0),
                to = LocalDateTime.of(2025, 3, 4, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true
                ),
                title = "144. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2025/02/144-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 5, 9, 0, 0),
                to = LocalDateTime.of(2025, 3, 5, 15, 0, 0),
                location = Location(
                    name = "FH Technikum Wien",
                    street = "Höchstädtplatz",
                    houseNumber = "6",
                    zipCode = "1200",
                    city = "Wien",
                    lon = 16.3774409,
                    lat = 48.2391664
                ),
                title = "Open Data Expo 2025",
                link = "https://digitales.wien.gv.at/open-data-expo-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 5, 18, 0, 0),
                to = LocalDateTime.of(2025, 3, 5, 19, 30, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Künstliche Intelligenz und Urheberrecht",
                link = "https://www.wikimedia.de/veranstaltungen/monsters-of-law-kuenstliche-intelligenz-und-urheberrecht/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 6, 14, 0, 0),
                to = LocalDateTime.of(2025, 3, 6, 16, 0, 0),
                location = Location(online = true),
                title = "Einführung in die digitale Erschließung",
                link = "https://www.digis-berlin.de/einfuehrung-in-die-digitale-erschliessung-am-6-3/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 6, 18, 0, 0),
                to = LocalDateTime.of(2025, 3, 6, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 6, 17, 30, 0),
                to = LocalDateTime.of(2025, 3, 6, 21, 0, 0),
                location = Location(
                    name = "Weizenbaum-Institut",
                    street = "Hardenbergstr.",
                    houseNumber = "32",
                    zipCode = "10623",
                    city = "Berlin",
                    lon = 13.3292227,
                    lat = 52.5081411
                ),
                title = "Bits & Bäume Policy Lab - Digitale Souveränität für eine wehrhafte Demokratie",
                link = "https://www.weizenbaum-institut.de/news/detail/bits-baeume-policy-lab-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 6, 19, 31, 0),
                to = LocalDateTime.of(2025, 3, 6, 20, 30, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bbb.tu-dresden.de/rooms/qje-7si-xu1-lul/join"
                ),
                title = "Bits & Bäume Community Vernetzungstreffen",
                link = "https://discourse.bits-und-baeume.org/t/2025-03-06-online-community-treffen-19-31-uhr/1602"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 7, 19, 0, 0),
                to = LocalDateTime.of(2025, 3, 9, 21, 0, 0),
                location = Location(
                    name = "Jugendzentrum Nord (JuNo)",
                    street = "Lintforter Straße",
                    houseNumber = "132",
                    zipCode = "47445",
                    city = "Moers",
                    online = false,
                    lat = 51.489544949999996,
                    lon = 6.607030129498574,
                ),
                title = "Community-Hackday: Starke Frauen, Brot und Rosen",
                link = "https://osmcal.org/event/3436/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 10, 19, 0, 0),
                to = LocalDateTime.of(2025, 3, 10, 22, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Code for Berlin",
                link = "https://www.meetup.com/ok-lab-berlin/events/306493396/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 11, 9, 0, 0),
                to = LocalDateTime.of(2025, 3, 13, 16, 0, 0),
                location = Location(
                    name = "Charlemagne Building",
                    street = "Rue de la Loi - Wetstraat",
                    houseNumber = "170",
                    zipCode = "1040",
                    city = "Brüssel",
                    lon = 4.3802985,
                    lat = 50.8433926,
                ),
                title = "New Techniques and Technologies for official Statistics (NTTS)",
                link = "https://cros.ec.europa.eu/ntts2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 11, 17, 0, 0),
                to = LocalDateTime.of(2025, 3, 11, 19, 0, 0),
                location = Location(
                    name = "SCADS.AI Dresden/Leipzig",
                    street = "Humboldtstr.",
                    houseNumber = "25",
                    zipCode = "04105",
                    city = "Leipzig",
                    online = false,
                    lat = 51.3466504,
                    lon = 12.3740462,
                ),
                title = "Interactive Meetup: AI Insights and Workshop on local LLMs",
                link = "https://scads.ai/event/meetup/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 11, 18, 0, 0),
                to = LocalDateTime.of(2025, 3, 11, 19, 30, 0),
                location = Location(online = true),
                title = "ChatGPT: Wie veränderst du die Wissenschaft?",
                link = "https://www.weizenbaum-institut.de/veranstaltungen/detailseite/chatgpt-wie-veraenderst-du-die-wissenschaft/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 12, 17, 30, 0),
                to = LocalDateTime.of(2025, 3, 12, 19, 0, 0),
                location = Location(online = true),
                title = "Künstliche Intelligenz im freiwilligen sozialen Engagement",
                link = "https://www.charta28.de/kommunikationsorte/ki-in-der-sozialwirtschaft"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 13, 11, 0, 0),
                to = LocalDateTime.of(2025, 3, 13, 16, 30, 0),
                location = Location(
                    name = "Deutscher Sparkassen- und Giroverband",
                    street = " Charlottenstraße",
                    houseNumber = "47",
                    zipCode = "10117",
                    city = "Berlin",
                    lat = 52.5160623,
                    lon = 13.3906284
                ),
                title = "#D21talk – Digitale Gesellschaft 2030: Gerechtigkeit, Teilhabe und Verantwortung",
                link = "https://initiatived21.de/veranstaltungen/d21talk-digitale-gesellschaft-2030-gerechtigkeit-teilhabe-und-verantwortung"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 13, 11, 30, 0),
                to = LocalDateTime.of(2025, 3, 13, 12, 30, 0),
                location = Location(online = true),
                title = "CorrelCompact: KI-Kickstart - Grundlagen und Chancen für Non-Profits",
                link = "https://www.correlaid.org/veranstaltungen/correlcompact-ki-25-1"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 13, 16, 0, 0),
                to = LocalDateTime.of(2025, 3, 13, 17, 0, 0),
                location = Location(online = true),
                title = "Civic Coding-Forum: Ethischer KI-Einsatz - Erfolgsmodelle aus der Praxis",
                link = "https://forum-ethischer-ki-einsatz.anmeldung-events.de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 14, 17, 0, 0),
                to = LocalDateTime.of(2025, 3, 15, 20, 0, 0),
                location = Location(
                    name = "House of Living Labs, FZI | Forschungszentrum Informatik Karlsruhe",
                    street = "Haid-und-Neu-Straße",
                    houseNumber = "10-14",
                    zipCode = "76131",
                    city = "Karlsruhe",
                    lat = 49.012037649999996,
                    lon = 8.424695475549498
                ),
                title = "Open Data HackDays 2025 in Karlsruhe",
                link = "https://karlsruhe.digital/2025/02/open-data-hackdays-karlsruhe/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 14, 17, 0, 0),
                to = LocalDateTime.of(2025, 3, 15, 18, 0, 0),
                location = Location(
                    name = "Bertelsmann Stiftung Berlin",
                    street = "Werderscher Markt",
                    houseNumber = "6",
                    zipCode = "10117",
                    city = "Berlin",
                    lat = 52.5158087,
                    lon = 13.3979948
                ),
                title = "Datendialog",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/data-science/projektnachrichten/agenda-datendialog"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 19, 10, 0, 0),
                to = LocalDateTime.of(2025, 3, 19, 13, 0, 0),
                location = Location(
                    name = "KI-Servicezentrum Berlin-Brandenburg am HPI, Raum: HE.52",
                    street = "Prof.-Dr.-Helmert-Straße",
                    houseNumber = "2-3",
                    zipCode = "14482",
                    city = "Potsdam",
                    lat = 52.3933919,
                    lon = 13.13156397679563
                ),
                title = "KI-Workshop Lokales Retrieval-Augmented-Generation-System: Effizientes Abfragen von Informationen aus Dokumenten",
                link = "https://www.eventbrite.de/e/effizientes-abfragen-von-informationen-aus-dokumenten-tickets-1219326160369"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 20, 11, 0, 0),
                to = LocalDateTime.of(2025, 3, 20, 12, 0, 0),
                location = Location(online = true),
                title = "openCode Connect März 2025",
                link = "https://opencode.de/de/aktuelles/opencode-connect-am-27-02-2520"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 21, 10, 0, 0),
                to = LocalDateTime.of(2025, 3, 22, 17, 0, 0),
                location = Location(
                    name = "Landwirtschaftliches Zentrum Liebegg",
                    street = "Liebegg",
                    houseNumber = "1",
                    zipCode = "5722",
                    city = "Gränichen (Aargau, Schweiz)",
                    lat = 47.3397455,
                    lon = 8.119092826447094
                ),
                title = "Open Farming Hackdays",
                link = "https://www.farming-hackdays.ch"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 21, 10, 0, 0),
                to = LocalDateTime.of(2025, 3, 22, 17, 0, 0),
                location = Location(
                    name = "Aula Schulhaus Bleicherain",
                    street = "Angelrainstrasse",
                    houseNumber = "19",
                    zipCode = "5600",
                    city = "Lenzburg (Aargau, Schweiz)",
                    lat = 47.3867937,
                    lon = 8.17474378762245
                ),
                title = "Smart Regio Lab Lenzburg Seetal 2025",
                link = "https://opendata.ch/de/events/smart-regio-lab-lenzburg-seetal-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 22, 9, 0, 0),
                to = LocalDateTime.of(2025, 3, 23, 18, 0, 0),
                location = Location(
                    name = "Technische Universität Chemnitz",
                    street = "Straße der Nationen",
                    houseNumber = "62",
                    zipCode = "09111",
                    city = "Chemnitz",
                    lat = 50.813566,
                    lon = 12.929715
                ),
                title = "Chemnitzer Linux-Tage",
                link = "https://chemnitzer.linux-tage.de/2025/de"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 25, 11, 30, 0),
                to = LocalDateTime.of(2025, 3, 25, 12, 30, 0),
                location = Location(online = true),
                title = "CorrelCompact: Mission Datenqualität - vom Rohmaterial zum Datengold",
                link = "https://www.correlaid.org/veranstaltungen/correlcompact-datenqualitaet-25-1"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 25, 10, 0, 0),
                to = LocalDateTime.of(2025, 3, 25, 20, 0, 0),
                location = Location(
                    name = "Weizenbaum-Institut",
                    street = "Hardenbergstr.",
                    houseNumber = "32",
                    zipCode = "10623",
                    city = "Berlin",
                    lon = 13.3292227,
                    lat = 52.5081411
                ),
                title = "Yes, we are open! Künstliche Intelligenz verantwortungsbewusst gestalten",
                link = "https://www.weizenbaum-institut.de/veranstaltungen/detailseite/yes-we-are-open-kuenstliche-intelligenz-verantwortungsbewusst-gestalten/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 26, 9, 0, 0),
                to = LocalDateTime.of(2025, 3, 26, 15, 0, 0),
                location = Location(
                    name = "Katholische Hochschule für Sozialwesen Berlin",
                    street = "Köpenicker Allee",
                    houseNumber = "39-57",
                    zipCode = "10318",
                    city = "Berlin",
                    lat = 51.4176519,
                    lon = 9.6535408
                ),
                title = "Fachtagung: Soziale Dienstleistungen im digitalen Zeitalter: KI als Werkzeug zur Transformation",
                link = "https://www.khsb-berlin.de/de/node/990254"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 26, 10, 0, 0),
                to = LocalDateTime.of(2025, 3, 29, 16, 45, 0),
                location = Location(
                    name = "Schloss Münster",
                    street = "Schlossplatz",
                    houseNumber = "2",
                    zipCode = "48149",
                    city = "Münster",
                    lat = 51.96360715,
                    lon = 7.613135742994505
                ),
                title = "FOSSGIS",
                link = "https://fossgis-konferenz.de/2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 27, 11, 0, 0),
                to = LocalDateTime.of(2025, 3, 27, 12, 0, 0),
                location = Location(online = true),
                title = "openCode Community Call",
                link = "https://opencode.de/de/aktuelles/events/community-call-2-2524"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 28, 10, 0, 0),
                to = LocalDateTime.of(2025, 3, 29, 17, 0, 0),
                location = Location(
                    name = "Colosseum Kino",
                    street = "Gleimstraße",
                    houseNumber = "31",
                    zipCode = "10437",
                    city = "Berlin",
                    lat = 52.5477163,
                    lon = 13.4121477
                ),
                title = "transform_D Summit 2025",
                link = "https://www.deutsche-stiftung-engagement-und-ehrenamt.de/d-s-e-e-de-summit/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 29, 10, 0, 0),
                to = LocalDateTime.of(2025, 3, 29, 23, 59, 59),
                location = Location(name = "diverse"),
                title = "Tag des offenen Hackspace",
                link = "https://events.ccc.de/2025/02/28/tag-des-offenen-hackspace-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 29, 11, 0, 0),
                to = LocalDateTime.of(2025, 3, 29, 21, 45, 0),
                location = Location(
                    name = "Festsaal Kreuzberg",
                    street = "Am Flutgraben",
                    houseNumber = "2",
                    zipCode = "12435",
                    city = "Berlin",
                    lat = 52.49682315,
                    lon = 13.451555564938815
                ),
                title = "Acht Jahre Prototype Fund",
                link = "https://prototypefund.de/acht-jahre/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 3, 29, 19, 30, 0),
                to = LocalDateTime.of(2025, 3, 29, 21, 0, 0),
                location = Location(online = true),
                title = "Verkehrswende-Meetup",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup#Meetups"
            )
        )
        return events
    }

    private fun createFebruary2025Events(): MutableList<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 1, 9, 0, 0),
                to = LocalDateTime.of(2025, 2, 2, 17, 0, 0),
                location = Location(
                    name = "Université libre de Bruxelles (ULB) Solbosch Campus",
                    street = "Avenue Franklin Roosevelt",
                    houseNumber = "50",
                    zipCode = "1050",
                    city = "Brüssel",
                    online = true,
                    onlineLink = "https://live.fosdem.org/",
                    lon = 4.436951259577029,
                    lat = 50.468529174564935
                ),
                title = "Free and Open Source Developers European Meeting (FOSDEM 2025)",
                link = "https://fosdem.org/2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 4, 9, 0, 0),
                to = LocalDateTime.of(2025, 2, 4, 11, 0, 0),
                location = Location(online = true),
                title = "Annotierte Daten im Umweltbereich – Lessons Learned aus dem Projekt LabelledGreenData4All",
                link = "https://www.igd.fraunhofer.de/de/veranstaltungen/labelledgreendata4all-community-building-event.html"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 4, 20, 0, 0),
                to = LocalDateTime.of(2025, 2, 4, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true
                ),
                title = "143. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2025/01/143-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 4, 10, 0, 0),
                to = LocalDateTime.of(2025, 2, 4, 14, 0, 0),
                location = Location(
                    name = "Einstein Center Digital Future (ECDF)",
                    street = "Wilhelmstraße",
                    houseNumber = "67",
                    zipCode = "10117",
                    city = "Berlin",
                    online = false,
                    lat = 52.5183956,
                    lon = 13.3806021
                ),
                title = "Ist die deutsche Wissenschaftslandschaft ein starker Motor für Open Science?",
                link = "https://www.ibi.hu-berlin.de/de/forschung/infomanagement/events/open-science-als-handlungsfeld-fuer-wissenschaftliche-einrichtungen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 6, 18, 0, 0),
                to = LocalDateTime.of(2025, 2, 6, 21, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 6, 18, 0, 0),
                to = LocalDateTime.of(2025, 2, 6, 21, 0, 0),
                location = Location(
                    name = "Bitwäscherei",
                    street = "Neue Hard",
                    houseNumber = "12",
                    zipCode = "8005",
                    city = "Zürich (Schweiz)",
                    lon = 8.5204024,
                    lat = 47.3870316,
                ),
                title = "Jugendlab",
                link = "https://www.digitale-gesellschaft.ch/jugend-hackt-und-jugendlab-in-der-schweiz/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 6, 19, 31, 0),
                to = LocalDateTime.of(2025, 2, 6, 20, 30, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://bbb.tu-dresden.de/rooms/qje-7si-xu1-lul/join"
                ),
                title = "Bits & Bäume Community Vernetzungstreffen",
                link = "https://discourse.bits-und-baeume.org/tag/vernetzungstreffen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 10, 9, 0, 0),
                to = LocalDateTime.of(2025, 2, 14, 15, 0, 0),
                location = Location(
                    online = true,
                ),
                title = "forschungsdaten.info Love Data Week 2025",
                link = "https://forschungsdaten.info/fdm-im-deutschsprachigen-raum/love-data-week-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 10, 19, 0, 0),
                to = LocalDateTime.of(2025, 2, 10, 22, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Code for Berlin",
                link = "https://www.meetup.com/ok-lab-berlin/events/306008661/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 11, 14, 0, 0),
                to = LocalDateTime.of(2025, 2, 11, 15, 30, 0),
                location = Location(online = true),
                title = "Offenheit reicht nicht aus – Auf dem Weg zu einer lebendigen Datenkultur",
                link = "https://blogs.fu-berlin.de/open-access-berlin/2024/12/16/quo-vadis-4-offene-datenkultur/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 11, 10, 0, 0),
                to = LocalDateTime.of(2025, 2, 11, 12, 0, 0),
                location = Location(online = true),
                title = "17. Open Data Netzwerktreffen",
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/das-kommunale-open-data-netzwerktreffen"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 13, 11, 0, 0),
                to = LocalDateTime.of(2025, 2, 13, 12, 0, 0),
                location = Location(online = true),
                title = "Barrierefrei unterwegs: Wo stehen wir bei der Umsetzung des BehiG im Open Data-Bereich und welche Fortschritte gibt es bei Aufzugstörungen?",
                link = "https://barrierefrei-open-data-aufzugsdaten.event.sbb.ch"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 13, 18, 0, 0),
                to = LocalDateTime.of(2025, 2, 13, 21, 0, 0),
                location = Location(
                    name = "Weizenbaum-Institut",
                    street = "Hardenbergstr.",
                    houseNumber = "32",
                    zipCode = "10623",
                    city = "Berlin",
                    lon = 13.3292227,
                    lat = 52.5081411
                ),
                title = "Watching You – Die Welt von Palantir und Alex Karp",
                link = "https://www.weizenbaum-institut.de/veranstaltungen/detailseite/screening-watching-you-die-welt-von-palantir-und-alex-karp/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 13, 19, 0, 0),
                to = LocalDateTime.of(2025, 2, 13, 22, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "tech from below - 10. Treffen",
                link = "https://techfrombelow.de/2025-02-13/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 14, 18, 0, 0),
                to = LocalDateTime.of(2025, 2, 16, 21, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false,
                    lat = 52.4984142,
                    lon = 13.3810486
                ),
                title = "Berlinale Edit-a-thon 2025",
                link = "https://www.wikimedia.de/veranstaltungen/berlinale-edit-a-thon-2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 14, 19, 0, 0),
                to = LocalDateTime.of(2025, 2, 16, 21, 0, 0),
                location = Location(
                    name = "Jugendzentrum Nord (JuNo)",
                    street = "Lintforter Straße",
                    houseNumber = "132",
                    zipCode = "47445",
                    city = "Moers",
                    online = false,
                    lat = 51.489544949999996,
                    lon = 6.607030129498574,
                ),
                title = "I Love Free Software Day Community-Hackday",
                link = "https://osmcal.org/event/3312/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 14, 18, 0, 0),
                to = LocalDateTime.of(2025, 2, 16, 21, 0, 0),
                location = Location(
                    name = "Geofabrik",
                    street = "Amalienstraße",
                    houseNumber = "44",
                    zipCode = "76133",
                    city = "Karlsruhe",
                    online = false,
                    lat = 49.009606,
                    lon = 8.3902072,
                ),
                title = "Karlsruhe Hack Weekend February 2025",
                link = "https://wiki.openstreetmap.org/wiki/Karlsruhe_Hack_Weekend_February_2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 18, 18, 0, 0),
                to = LocalDateTime.of(2025, 2, 27, 19, 10, 0),
                location = Location(online = true),
                title = "Data Reuse Days 2025",
                link = "https://www.wikidata.org/wiki/Event:Data_Reuse_Days_2025"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 19, 20, 0, 0),
                to = LocalDateTime.of(2025, 2, 19, 21, 30, 0),
                location = Location(online = true),
                title = "Open Transport Meetup: Mobility Database and Canonical GTFS Schedule Validator",
                link = "https://github.com/transportkollektiv/meetup/wiki#next-otm-wednesday-2025-02-19-8pm-cet-isabelle-de-robert-mobility-database-and-canonical-gtfs-schedule-validator-jonah-br%C3%BCchert-and-felix-g%C3%BCndling-transitous"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 20, 12, 0, 0),
                to = LocalDateTime.of(2025, 2, 20, 12, 45, 0),
                location = Location(online = true),
                title = "Espresso Talk: Aufbruch ins (Un)Bekannte: reale Mehrwerte durch strukturierte Daten schaffen - am Beispiel FörderFunke",
                link = "https://community.civic-data.de/s/willkommens-space/calendar/entry/view?id=273"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 21, 10, 0, 0),
                to = LocalDateTime.of(2025, 2, 22, 16, 0, 0),
                location = Location(
                    name = "OpenSource Science B.V.",
                    street = "Etnastraat",
                    houseNumber = "20",
                    zipCode = "4814AA",
                    city = "Breda (Niederlande)",
                    online = true,
                    lat = 51.5926406,
                    lon = 4.7693296,
                ),
                title = "Foss FEST 2025: International Hackathon",
                link = "https://os-sci.com/event/foss-fest-2025-international-hackathon-14/register"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 25, 17, 30, 0),
                to = LocalDateTime.of(2025, 2, 25, 20, 30, 0),
                location = Location(
                    name = "KI-Ideenwerkstatt für Umweltschutz",
                    street = "Rollbergstr.",
                    houseNumber = "28A",
                    zipCode = "12053",
                    city = "Berlin",
                    lat = 51.5926406,
                    lon = 4.7693296,
                ),
                title = "Unterwegs in die Kreislaufgesellschaft: Wie kann KI Bürger*innen dabei helfen, Stoffkreisläufe zu schließen?",
                link = "https://www.ki-ideenwerkstatt.de/veranstaltungen/themenabend-unterwegs-in-die-kreislaufgesellschaft/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 25, 19, 30, 0),
                to = LocalDateTime.of(2025, 2, 25, 21, 0, 0),
                location = Location(online = true),
                title = "Verkehrswende-Meetup",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup#Meetups"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 27, 11, 0, 0),
                to = LocalDateTime.of(2025, 2, 27, 12, 0, 0),
                location = Location(online = true),
                title = "openCode Connect Februar 2025",
                link = "https://opencode.de/de/aktuelles/events/opencode-connect-februar-2025-2298"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 27, 14, 0, 0),
                to = LocalDateTime.of(2025, 2, 27, 15, 0, 0),
                location = Location(online = true),
                title = "CorrelCompact: So lügt man mit Statistik",
                link = "https://www.correlaid.org/veranstaltungen/correlcompact-statistik-25-1?viewType=list"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 28, 19, 0, 0),
                to = LocalDateTime.of(2025, 3, 1, 21, 0, 0),
                location = Location(
                    name = "Casinotheater Winterthur",
                    street = "Stadthausstrasse",
                    houseNumber = "119",
                    zipCode = "8400",
                    city = "Winterthur (Schweiz)",
                    lat = 47.49970345,
                    lon = 8.726622163758583,
                ),
                title = "Winterkongress der Digitalen Gesellschaft Schweiz",
                link = "https://winterkongress.ch/2025/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 2, 28, 19, 0, 0),
                to = LocalDateTime.of(2025, 3, 1, 21, 0, 0),
                location = Location(
                    name = "WIR-Haus",
                    street = "Wilhelmstraße",
                    houseNumber = "189",
                    zipCode = "42489",
                    city = "Wülfrath",
                    lon = 4.436951259577029,
                    lat = 50.468529174564935
                ),
                title = "Hack im Pott",
                link = "https://hackimpott.de"
            )
        )
        return events
    }

    private fun createJanuary2025Events(): MutableList<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2025, 1, 13, 19, 0, 0),
                to = LocalDateTime.of(2025, 1, 13, 22, 0, 0),
                location = Location(
                    name = "WikiBär Wikipedia",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "Code for Berlin",
                link = "https://www.meetup.com/ok-lab-berlin/events/304875890/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 1, 16, 9, 0, 0),
                to = LocalDateTime.of(2025, 1, 16, 18, 0, 0),
                location = Location(
                    name = "Wilhelm von Humboldt-Saal im Haus Unter den Linden der Staatsbibliothek zu Berlin",
                    street = "Unter den Linden",
                    houseNumber = "8",
                    zipCode = "10117",
                    city = "Berlin",
                    online = true,
                    lon = 13.391620476395673,
                    lat = 52.51753889200077
                ),
                title = "Initiative News-Infographics-Analytics-Maps (NIAM 2025)",
                link = "https://news-infographics-analytics-maps.media"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 1, 22, 9, 0, 0),
                to = LocalDateTime.of(2025, 1, 22, 17, 0, 0),
                location = Location(online = true),
                title = "Staat in die Zukunft",
                link = "https://staat-in-die-zukunft.de/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 1, 23, 9, 0, 0),
                to = LocalDateTime.of(2025, 1, 23, 12, 0, 0),
                location = Location(online = true),
                title = "Klimaatlas BW – Release Veranstaltung",
                link = "https://www.fortbildung-klimawandel.de/klimaatlas/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 1, 23, 10, 0, 0),
                to = LocalDateTime.of(2025, 1, 23, 11, 30, 0),
                location = Location(online = true),
                title = "Indikatoren nachhaltiger urbaner Mobilität",
                link = "https://difu.de/veranstaltungen/2025-01-23/indikatoren-nachhaltiger-urbaner-mobilitaet"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 1, 27, 11, 0, 0),
                to = LocalDateTime.of(2025, 1, 27, 15, 0, 0),
                location = Location(
                    name = "Ständehaus Merseburg",
                    street = "Oberaltenburg",
                    houseNumber = "2",
                    zipCode = "06217",
                    city = "Merseburg",
                    lon = 11.999473754588223,
                    lat = 51.35999505476602
                ),
                title = "Feierlicher Launch des Portals umwelt.info",
                link = "https://www.umweltbundesamt.de/service/termine/feierlicher-launch-des-portals-umweltinfo"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 1, 28, 11, 0, 0),
                to = LocalDateTime.of(2025, 1, 28, 12, 0, 0),
                location = Location(online = true),
                title = "Open Parl Data: Public Meeting #3",
                link = "https://opendata.ch/events/open-parl-data-public-meeting-3/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 1, 28, 19, 30, 0),
                to = LocalDateTime.of(2025, 1, 28, 21, 0, 0),
                location = Location(
                    online = true,
                    onlineLink = "https://osmvideo.cloud68.co/user/chr-g7r-xz3"
                ),
                title = "OSM-Verkehrswende #65: Kacper Goliński talks about veloplanner.com",
                link = "https://wiki.openstreetmap.org/wiki/Verkehrswende-Meetup/Meetup_2025-01-28"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2025, 1, 31, 9, 0, 0),
                to = LocalDateTime.of(2025, 1, 31, 18, 0, 0),
                location = Location(online = true),
                title = "EU Open Source Policy Summit 2025",
                link = "https://summit.openforumeurope.org"
            )
        )
        return events
    }

    private fun createDecember2024Events(): MutableList<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2024, 12, 3, 14, 0, 0),
                to = LocalDateTime.of(2024, 12, 3, 14, 45, 0),
                location = Location(online = true),
                title = "CorrelCompact: Diskriminierung durch Daten und Algorithmen",
                link = "https://www.correlaid.org/veranstaltungen/correlcompact-datenethik"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 12, 3, 20, 0, 0),
                to = LocalDateTime.of(2024, 12, 3, 22, 0, 0),
                location = Location(
                    name = "c-base",
                    street = "Rungestraße",
                    houseNumber = "20",
                    zipCode = "10179",
                    city = "Berlin",
                    online = true
                ),
                title = "142. Netzpolitischer Abend",
                link = "https://digitalegesellschaft.de/2024/11/142-netzpolitischer-abend/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 12, 4, 14, 15, 0),
                to = LocalDateTime.of(2024, 12, 4, 16, 15, 0),
                location = Location(
                    name = "Paul-Löbe-Haus, Sitzungssaal E.600",
                    street = "Konrad-Adenauer-Straße",
                    houseNumber = "1",
                    zipCode = "10557",
                    city = "Berlin",
                    online = true
                ),
                title = "Anhörung zum Thema „Open Source“",
                link = "https://www.bundestag.de/ausschuesse/a23_digitales/Anhoerungen/1024966-1024966"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 12, 5, 9, 0, 0),
                to = LocalDateTime.of(2024, 12, 5, 18, 0, 0),
                location = Location(
                    name = "WikiMUC",
                    street = "Angertorstraße",
                    houseNumber = "3",
                    zipCode = "80469",
                    city = "München",
                    online = true
                ),
                title = "Federated Queries Workshop",
                link = "https://de.wikipedia.org/wiki/Wikipedia:WikiMUC/Federated_Queries_Workshop/Agenda"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 12, 9, 19, 0, 0),
                to = LocalDateTime.of(2024, 12, 9, 20, 0, 0),
                location = Location(
                    name = "Wikimedia Deutschland e. V.",
                    street = "Tempelhofer Ufer",
                    houseNumber = "23-24",
                    zipCode = "10963",
                    city = "Berlin",
                    online = false
                ),
                title = "Monsters of Law: Rechtsgeschichte der Wikipedia",
                link = "https://www.wikimedia.de/veranstaltungen/rechtsgeschichte-der-wikipedia/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 12, 10, 15, 0, 0),
                to = LocalDateTime.of(2024, 12, 10, 17, 0, 0),
                location = Location(online = true),
                title = "Wikidata for legal historians",
                link = "https://www.lhlt.mpg.de/events/40121/2078412"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 12, 12, 9, 30, 0),
                to = LocalDateTime.of(2024, 12, 12, 17, 0, 0),
                location = Location(
                    name = "Universitätsclub Bonn",
                    street = "Konviktstraße",
                    houseNumber = "9",
                    zipCode = "53113",
                    city = "Bonn",
                    online = true
                ),
                title = "Where2B - Die Open-Source-GIS-Konferenz",
                link = "https://where2b-conference.com"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 12, 16, 17, 0, 0),
                to = LocalDateTime.of(2024, 12, 16, 18, 0, 0),
                location = Location(online = true),
                title = "Prototype Fund Fragestunde",
                link = "https://mastodon.social/@PrototypeFund/113635049516024292"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 12, 27, 10, 30, 0),
                to = LocalDateTime.of(2024, 12, 30, 18, 30, 0),
                location = Location(
                    name = "Congress Center Hamburg (CCH)",
                    street = "Congressplatz",
                    houseNumber = "1",
                    zipCode = "20355",
                    city = "Hamburg",
                    online = true
                ),
                title = "38C3",
                link = "https://fahrplan.events.ccc.de/congress/2024/fahrplan/schedule/"
            )
        )
        return events
    }

    private fun createNovember2024Events(): MutableList<Event> {
        val events = mutableListOf<Event>()
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 1, 10, 0, 0),
                to = LocalDateTime.of(2024, 11, 3, 20, 0, 0),
                location = Location(
                    name = "Jugendzentrum Nord",
                    street = "Lintforter Straße",
                    houseNumber = "132",
                    city = "Moers",
                    zipCode = "47445",
                    lat = 51.4894376,
                    lon = 6.6069422,
                ),
                title = "Community Hackday",
                link = "https://www.codeforniederrhein.de/2024/10/09/community-hackday-am-1-3-november-im-juno/"
            )
        )

        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 4, 10, 30, 0),
                to = LocalDateTime.of(2024, 11, 6, 13, 30, 0),
                location = Location(
                    online = true,
                    name = "Wiener Stadt- und Landesarchiv, Gasometer D",
                    street = "Guglgasse",
                    houseNumber = "14",
                    zipCode = "1110",
                    city = "Wien"
                ),
                title = "MediaWiki Users and Developers Conference 2024",
                link = "https://conference.knowledge.wiki/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 5, 9, 30, 0),
                to = LocalDateTime.of(2024, 11, 5, 17, 30, 0),
                title = "Reusing data: Bridging the distance between data consumers and producers",
                location = Location(
                    name = "Academy Building, Raum Telders",
                    street = "Rapenburg", houseNumber = "73",
                    zipCode = "2311 GJ", city = "Leiden"
                ),
                link = "https://www.universiteitleiden.nl/en/events/2024/11/reusing-data-bridging-the-distance-between-data-consumers-and-producers"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 5, 14, 0, 0),
                to = LocalDateTime.of(2024, 11, 5, 14, 45, 0),
                location = Location(online = true),
                title = "CorrelCompact: Mission Datenqualität - vom Rohmaterial zum Datengold",
                link = "https://www.correlaid.org/veranstaltungen/correlcompact-datenqualit%C3%A4t"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 5, 15, 0, 0),
                to = LocalDateTime.of(2024, 11, 5, 17, 0, 0),
                location = Location(online = true),
                title = "Civic Data Lab - Mit Daten überzeugen: Wirkung erfolgreich kommunizieren",
                link = "https://www.correlaid.org/veranstaltungen/cdl-wirkung-kommunizieren"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 6, 15, 0, 0),
                to = LocalDateTime.of(2024, 11, 6, 18, 0, 0),
                location = Location(online = true),
                title = "Civic Data Lab - Gemeinsam Machen 3: Infos und Beratung fürs Ankommen in Deutschland: Faktenbasiert, Vernetzt, Lösungsorientiert",
                link = "https://www.correlaid.org/veranstaltungen/cdl-gemeinsam-machen-3"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 7, 9, 0, 0),
                to = LocalDateTime.of(2024, 11, 7, 17, 30, 0),
                location = Location(
                    name = "Zukunft – Umwelt – Gesellschaft (ZUG) gGmbH",
                    street = "Stresemannstraße",
                    houseNumber = "69-71",
                    zipCode = "10963",
                    city = "Berlin"
                ),
                title = "AI Conference: Mit Künstlicher Intelligenz zu mehr Nachhaltigkeit?",
                link = "https://www.ki-ideenwerkstatt.de/veranstaltungen/ai-conference-mit-kuenstlicher-intelligenz-zu-mehr-nachhaltigkeit/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 7, 18, 0, 0),
                to = LocalDateTime.of(2024, 11, 7, 21, 0, 0),
                location = Location(
                    name = "WikiBär",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin"
                ),
                title = "Jugend editiert",
                link = "https://www.wikimedia.de/veranstaltungen/jugend-editiert/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 8, 10, 0, 0),
                to = LocalDateTime.of(2024, 11, 8, 17, 0, 0),
                location = Location(
                    name = "Moritzbastei",
                    street = "Kurt-Masur-Platz",
                    houseNumber = "1",
                    zipCode = "04109",
                    city = "Leipzig"
                ),
                title = "Public Service Lab Day 2024",
                link = "https://www.eventbrite.de/e/public-service-lab-day-2024-tickets-941917569807"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 8, 18, 0, 0),
                to = LocalDateTime.of(2024, 11, 9, 22, 45, 0),
                location = Location(
                    name = "Audimax der Uni Lübeck",
                    street = "Mönkhofer Weg",
                    houseNumber = "245",
                    zipCode = "23562",
                    city = "Lübeck"
                ),
                title = "Nights of Open Knowledge (NooK)",
                link = "https://events.ccc.de/2024/07/17/nook/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 11, 19, 0, 0),
                to = LocalDateTime.of(2024, 11, 11, 22, 0, 0),
                location = Location(
                    name = "WikiBär",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin"
                ),
                title = "Code for Berlin",
                link = "https://www.meetup.com/ok-lab-berlin/events/304012491/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 11, 19, 0, 0),
                to = LocalDateTime.of(2024, 11, 11, 21, 0, 0),
                location = Location(
                    name = "Impact Hub",
                    street = "Kaiserstr",
                    houseNumber = "97",
                    zipCode = "76131",
                    city = "Karlsruhe"
                ),
                title = "Code for Karlsruhe",
                link = "https://ok-lab-karlsruhe.de/mitmachen/#schedule"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 12, 12, 0, 0),
                to = LocalDateTime.of(2024, 11, 12, 12, 45, 0),
                location = Location(online = true),
                title = "Civic Data Lab - Espresso Talk: Your Emotional City",
                link = "https://www.correlaid.org/veranstaltungen/cdl-espressotalk-staedte"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 12, 14, 0, 0),
                to = LocalDateTime.of(2024, 11, 12, 21, 0, 0),
                location = Location(
                    name = "KINDL - Zentrum für zeitgenössische Kunst GmbH",
                    street = "Am Sudhaus",
                    houseNumber = "3",
                    zipCode = "12053",
                    city = "Berlin"
                ),
                title = "Festival der KI-Ideenwerkstatt für Umweltschutz",
                link = "https://www.ki-ideenwerkstatt.de/veranstaltungen/festival-der-ki-ideenwerkstatt-fuer-umweltschutz/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 12, 10, 0, 0),
                to = LocalDateTime.of(2024, 11, 12, 11, 30, 0),
                title = "Open-Data-Netzwerktreffen",
                location = Location(online = true),
                registration = Registration(
                    required = true,
                    link = "https://www.bertelsmann-stiftung.de/de/open-data-netzwerk"
                ),
                link = "https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/das-kommunale-open-data-netzwerktreffen#c222695"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 13, 10, 0, 0),
                to = LocalDateTime.of(2024, 11, 13, 12, 30, 0),
                location = Location(online = true),
                title = "Aarhus Digital: Public Participation Portals in Environmental Matters",
                link = "https://www.ufu.de/aarhus-digital-webinar/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 13, 10, 30, 0),
                to = LocalDateTime.of(2024, 11, 13, 17, 30, 0),
                location = Location(
                    name = "Unperfekthaus Essen",
                    street = "Friedrich-Ebert-Straße",
                    houseNumber = "18-20",
                    zipCode = "45127",
                    city = "Essen"
                ),
                registration = Registration(
                    required = true,
                    to = LocalDateTime.of(2024, 11, 4, 0, 0, 0),
                    link = "https://civicrm.eine-welt-netz-nrw.de/civicrm/event/register?id=6&reset=1"
                ),
                title = "Bits und Bäume NRW Vernetzungstreffen",
                link = "https://nrw.bits-und-baeume.org"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 15, 15, 0, 0),
                to = LocalDateTime.of(2024, 11, 17, 16, 30, 0),
                location = Location(
                    name = "Amerikahaus",
                    street = "Karolinenplatz",
                    houseNumber = "3",
                    zipCode = "80333",
                    city = "München"
                ),
                title = "Jugend hackt",
                link = "https://jugendhackt.org/events/muenchen/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 16, 0, 0, 0),
                to = LocalDateTime.of(2024, 11, 17, 0, 0, 0),
                location = Location(city = "Hannover"),
                registration = Registration(
                    required = true,
                    link = "https://cloud.okfn.de/apps/forms/s/iq4fbzdL7CW39aS8HBjA7Xam"
                ),
                title = "Umweltdatenwerkstatt",
                link = "https://datenschule.de/workshops/umweltdatenwerkstatt/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 19, 11, 30, 0),
                to = LocalDateTime.of(2024, 11, 19, 12, 15, 0),
                location = Location(online = true),
                title = "CorrelCompact: Data Storytelling - Daten sprechen lassen!",
                link = "https://www.correlaid.org/veranstaltungen/correlcompact-datastorytelling"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 21, 19, 0, 0),
                to = LocalDateTime.of(2024, 11, 21, 22, 0, 0),
                location = Location(
                    name = "Karl der Grosse",
                    street = "Kirchgasse",
                    houseNumber = "14",
                    zipCode = "8001",
                    city = "Zürich"
                ),
                title = "Netzpolitischer Abend zu \"Datenethik in der Schweiz\"",
                link = "https://www.digitale-gesellschaft.ch/event/netzpolitischer-abend-zu-datenethik-in-der-schweiz/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 23, 9, 0, 0),
                to = LocalDateTime.of(2024, 11, 23, 16, 30, 0),
                registration = Registration(
                    required = true,
                    link = "https://oknrw.de/veranstaltungen/anmeldung/"
                ),
                location = Location(
                    name = "Bergische Volkshochschule",
                    street = "Auer Schulstraße",
                    houseNumber = "20",
                    zipCode = "42103",
                    city = "Wuppertal"
                ),
                title = "OKNRW–Barcamp 2024",
                link = "https://oknrw.de/veranstaltungen/offene-kommunen-nrw-2024/"
            )
        )
        events.add(
            Event(
                from = LocalDateTime.of(2024, 11, 25, 17, 0, 0),
                to = LocalDateTime.of(2024, 11, 25, 21, 0, 0),
                location = Location(
                    name = "Anwendungslabor für Künstliche Intelligenz und Big Data am Umweltbundesamt",
                    street = "Alte Messe",
                    houseNumber = "6",
                    zipCode = "04103",
                    city = "Leipzig"
                ),
                title = "Workshop umwelt.info, Teil 1",
                link = "https://mvp.umwelt.info/sites/default/files/2024-10/Einladung_Workshop_umwelt.info_Leipzig.pdf"
            )
        )
        return events
    }

    fun generateEventLink(event: Event) =
        "* ${dateStr(event)}, ${locationStr(event.location)}: **${event.title}** ${calLink(event)}\n  * ${event.link}"

    private fun dateStr(event: Event): String {
        val weekDayFrom = event.from.dayOfWeek.getDisplayName(TextStyle.FULL_STANDALONE, Locale.GERMAN)
        val sameDay = !event.to.toLocalDate().isAfter(event.from.toLocalDate())
        val dayFormat = DateTimeFormatter.ofPattern("dd.MM.yyyy")
        val timeFormat = DateTimeFormatter.ofPattern("HH:mm")
        val dayFromStr = "$weekDayFrom, ${dayFormat.format(event.from)}"
        val timeFromStr = if (event.from.hour != 0) ", ${timeFormat.format(event.from)}" else ""
        val firstDayStr = dayFromStr + timeFromStr
        val secondDayStr = if (sameDay) {
            if (event.from.hour != 0 && event.to.hour != 0) {
                "-${timeFormat.format(event.to)}"
            } else ""
        } else {
            val weekDayTo = event.to.dayOfWeek.getDisplayName(TextStyle.FULL_STANDALONE, Locale.GERMAN)
            val dayToStr = "$weekDayTo, ${dayFormat.format(event.to)}"
            val timeToStr = if (event.to.hour != 0) ", ${timeFormat.format(event.to)}" else ""
            ", bis $dayToStr$timeToStr"
        }
        return firstDayStr + secondDayStr
    }

    private fun locationStr(location: Location): String {
        return if (location.online && location.city == null) {
            "online"
        } else {
            if (location.city != null) {
                val cityStr = "${location.zipCode?.let { "$it " } ?: ""}${location.city}"
                val streetStr = "${location.street ?: ""}${location.houseNumber?.let { " $it" } ?: ""}"
                val addressStr = "${if (streetStr.isNotEmpty()) streetStr.let { "$it, " } else ""}$cityStr"
                "${location.name?.let { "$it, " } ?: ""}$addressStr${if (location.online) " und auch online" else ""}"
            } else ""
        }
    }

    private fun calLink(event: Event): String {
        val vevent = createCalendarComponent(event)
        return calLink(event.title, vevent)
    }

    private fun calLink(title: String, vevent: CalendarComponent): String {
        val calendar = Calendar()
            .withDefaults()
            .withProdId("-//${title}//iCal4j 1.0//EN")
            .withComponent(vevent)
            .fluentTarget
        val base64 = Base64.getEncoder().encodeToString(calendar.toString().toByteArray())
        return "<a title='Kalendereintrag ${title}' download='event.ics' href=\"data:text/calendar;base64,${base64}\">&#x1F4C5;</a>"
    }

    private fun createCalendarComponent(event: Event): CalendarComponent {
        val location = net.fortuna.ical4j.model.property.Location(locationStr(event.location))
        val link = net.fortuna.ical4j.model.property.Link(event.link)
        val description = net.fortuna.ical4j.model.property.Description(event.comments.joinToString("; "))
        var vevent = VEvent(event.from, event.to, event.title)
            .withProperty(link)
            .withProperty(description)
            .withProperty(location)
        if (event.location.lat != null && event.location.lon != null) {
            val geo = net.fortuna.ical4j.model.property.Geo(
                BigDecimal.valueOf(event.location.lat), BigDecimal.valueOf(event.location.lon)
            )
            vevent = vevent.withProperty(geo)
        }
        return vevent.fluentTarget as CalendarComponent
    }

    private fun recurrentEventsMap(): Map<String, Event> {
        val events = mutableMapOf<String, Event>()
        events.put(
            "Berlin",
            Event(
                from = LocalDateTime.of(2025, 7, 21, 19, 0, 0),
                to = LocalDateTime.of(2025, 7, 21, 22, 0, 0),
                location = Location(
                    name = "WikiBär",
                    street = "Köpenicker Straße",
                    houseNumber = "45",
                    zipCode = "10179",
                    city = "Berlin"
                ),
                title = "Code for Berlin",
                link = "https://www.meetup.com/ok-lab-berlin"
            )
        )
        events.put(
            "Bielefeld",
            Event(
                from = LocalDateTime.of(2026, 9, 3, 18, 30, 0),
                to = LocalDateTime.of(2026, 9, 3, 21, 0, 0),
                location = Location(
                    name = "Innovation Office",
                    street = "Alter Markt",
                    houseNumber = "13",
                    zipCode = "33602",
                    city = "Bielefeld",
                    lat = 52.020834315056845,
                    lon = 8.532432121531627
                ),
                title = "Code for Bielefeld",
                link = "https://codefor.de/bielefeld/"
            )
        )
        events.put(
            "Flensburg",
            Event(
                from = LocalDateTime.of(2026, 9, 2, 18, 0, 0),
                to = LocalDateTime.of(2026, 9, 2, 21, 0, 0),
                location = Location(
                    name = "Aktivitetshuset",
                    street = "Norderstraße",
                    houseNumber = "49",
                    zipCode = "24939",
                    city = "Flensburg",
                    lon = 9.431249601609665,
                    lat = 54.791591785985844
                ),
                title = "OKLab Flensburg",
                link = "https://codefor.de/flensburg/"
            )
        )
        events.put(
            "Heilbronn",
            Event(
                from = LocalDateTime.of(2026, 9, 3, 18, 30, 0),
                to = LocalDateTime.of(2026, 9, 3, 23, 55, 0),
                location = Location(
                    name = "Maker Space experimenta",
                    street = "Experimenta-Platz",
                    houseNumber = "",
                    zipCode = "74072",
                    city = "Heilbronn",
                    lon = 9.2148391,
                    lat = 49.1441706,
                ),
                title = "Code for Heilbronn",
                link = "https://codefor.de/heilbronn/"
            )
        )
        events.put(
            "Karlsruhe",
            Event(
                from = LocalDateTime.of(2026, 9, 15, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 15, 21, 0, 0),
                location = Location(
                    name = "Impact Hub",
                    street = "Kaiserstr",
                    houseNumber = "97",
                    zipCode = "76131",
                    city = "Karlsruhe"
                ),
                title = "Code for Karlsruhe",
                link = "https://ok-lab-karlsruhe.de/mitmachen/#schedule"
            )
        )
        events.put(
            "Köln",
            Event(
                from = LocalDateTime.of(2026, 9, 7, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 7, 22, 0, 0),
                location = Location(
                    name = "Wikipedia Lokal K",
                    street = "Hackländerstr",
                    houseNumber = "2",
                    zipCode = "50825",
                    city = "Köln",
                    lon = 6.910391,
                    lat = 50.9556011
                ),
                title = "Code for Cologne",
                link = "https://www.meetup.com/de-DE/codeforcologne/"
            )
        )
        events.put(
            "Leipzig",
            Event(
                from = LocalDateTime.of(2026, 9, 2, 19, 0, 0),
                to = LocalDateTime.of(2026, 9, 2, 22, 0, 0),
                location = Location(
                    name = "Basislager Coworking Leipzig",
                    street = "Peterssteinweg",
                    houseNumber = "14",
                    zipCode = "04107",
                    city = "Leipzig",
                    lon = 12.3735399,
                    lat = 51.3320744
                ),
                title = "OKLab Leipzig",
                link = "https://www.meetup.com/de-DE/oklab-leipzig/"
            )
        )
        events.put(
            "Münster",
            Event(
                from = LocalDateTime.of(2026, 9, 8, 19, 30, 0),
                to = LocalDateTime.of(2026, 9, 8, 22, 0, 0),
                location = Location(
                    name = "Cafe SpecOps network",
                    street = "Aegidiimarkt",
                    houseNumber = "5",
                    zipCode = "48155",
                    city = "Münster",
                    lon = 7.6224732,
                    lat = 51.9607162
                ),
                title = "Code for Münster",
                link = "https://www.meetup.com/de-DE/code-for-munster/"
            )
        )
        events.put(
            "Niederrhein",
            Event(
                from = LocalDateTime.of(2026, 9, 1, 20, 0, 0),
                to = LocalDateTime.of(2026, 9, 1, 22, 0, 0),
                location = Location(online = true),
                title = "Code for Niederrhein",
                link = "https://www.codeforniederrhein.de/termine/"
            )
        )
        events.put(
            "temporärhaus",
            Event(
                from = LocalDateTime.of(2026, 9, 7, 19, 30, 0),
                to = LocalDateTime.of(2026, 9, 7, 22, 0, 0),
                location = Location(
                    name = "temporärhaus",
                    street = "Augsburgerstr",
                    houseNumber = "23-25",
                    zipCode = "89231",
                    city = "Neu-Ulm",
                    lon = 13.439250348721544,
                    lat = 52.50267706293607
                ),
                title = "temporärhaus: Open Data Monday",
                link = "https://temporaerhaus.de/termine-und-oeffnungszeiten/"
            )
        )
        return events
    }


    private fun recurrentEvents(): List<CalendarComponent> {
        val recurrentEventsMap = recurrentEventsMap()
        val events = mutableListOf<CalendarComponent>()
        val everyFirstMonday =
            RRule(Recur<LocalDateTime>("FREQ=MONTHLY;INTERVAL=1;BYDAY=MO;UNTIL=20261231"))
        val everyTuesday = RRule(Recur<LocalDateTime>("FREQ=WEEKLY;INTERVAL=1;BYDAY=TU;UNTIL=20261231"))
        val everyWednesday = RRule(Recur<LocalDateTime>("FREQ=WEEKLY;INTERVAL=1;BYDAY=WE;UNTIL=20261231"))
        val everyThursday = RRule(Recur<LocalDateTime>("FREQ=WEEKLY;INTERVAL=1;BYDAY=TH;UNTIL=20261231"))
        val secondAndForthTuesday = RRule(Recur<LocalDateTime>("FREQ=WEEKLY;INTERVAL=2;BYDAY=TU;UNTIL=20261231"))
        val thirdMonday =
            RRule(Recur<LocalDateTime>("FREQ=MONTHLY;INTERVAL=1;BYDAY=MO;UNTIL=20261231"))
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("Berlin")!!
            ).withProperty(thirdMonday).fluentTarget as CalendarComponent
        )
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("Bielefeld")!!
            ).withProperty(everyThursday).fluentTarget as CalendarComponent
        )
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("Flensburg")!!
            ).withProperty(everyWednesday).fluentTarget as CalendarComponent
        )
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("Heilbronn")!!
            ).withProperty(everyThursday).fluentTarget as CalendarComponent
        )
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("Karlsruhe")!!
            ).withProperty(thirdMonday).fluentTarget as CalendarComponent
        )
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("Köln")!!
            ).withProperty(everyFirstMonday).fluentTarget as CalendarComponent
        )
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("Leipzig")!!
            ).withProperty(everyWednesday).fluentTarget as CalendarComponent
        )
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("Münster")!!
            ).withProperty(everyTuesday).fluentTarget as CalendarComponent
        )
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("Niederrhein")!!
            ).withProperty(everyTuesday).fluentTarget as CalendarComponent
        )
        events.add(
            createCalendarComponent(
                recurrentEventsMap.get("temporärhaus")!!
            ).withProperty(secondAndForthTuesday).fluentTarget as CalendarComponent
        )
        return events
    }

    fun expected() = """
* Freitag, 01.11.2024, 10:00, bis Sonntag, 03.11.2024, 20:00, Jugendzentrum Nord, Lintforter Straße 132, 47445 Moers: **Community Hackday**
  * https://www.codeforniederrhein.de/2024/10/09/community-hackday-am-1-3-november-im-juno/
* Montag, 04.11.2024, 10:30, bis Mittwoch, 06.11.2024, 13:30, Wiener Stadt- und Landesarchiv, Gasometer D, Guglgasse 14, 1110 Wien und auch online: **MediaWiki Users and Developers Conference 2024**
  * https://conference.knowledge.wiki/
* Dienstag, 05.11.2024, 09:30-17:30, Academy Building, Raum Telders, Rapenburg 73, 2311 GJ Leiden: **Reusing data: Bridging the distance between data consumers and producers**
  * https://www.universiteitleiden.nl/en/events/2024/11/reusing-data-bridging-the-distance-between-data-consumers-and-producers
* Dienstag, 05.11.2024, 14:00-14:45, online: **CorrelCompact: Mission Datenqualität - vom Rohmaterial zum Datengold**
  * https://www.correlaid.org/veranstaltungen/correlcompact-datenqualit%C3%A4t
* Dienstag, 05.11.2024, 15:00-17:00, online: **Civic Data Lab - Mit Daten überzeugen: Wirkung erfolgreich kommunizieren**
  * https://www.correlaid.org/veranstaltungen/cdl-wirkung-kommunizieren
* Mittwoch, 06.11.2024, 15:00-18:00, online: **Civic Data Lab - Gemeinsam Machen 3: Infos und Beratung fürs Ankommen in Deutschland: Faktenbasiert, Vernetzt, Lösungsorientiert**
  * https://www.correlaid.org/veranstaltungen/cdl-gemeinsam-machen-3
* Donnerstag, 07.11.2024, 09:00-17:30, Zukunft – Umwelt – Gesellschaft (ZUG) gGmbH, Stresemannstraße 69-71, 10963 Berlin: **AI Conference: Mit Künstlicher Intelligenz zu mehr Nachhaltigkeit?**
  * https://www.ki-ideenwerkstatt.de/veranstaltungen/ai-conference-mit-kuenstlicher-intelligenz-zu-mehr-nachhaltigkeit/
* Donnerstag, 07.11.2024, 18:00-21:00, WikiBär, Köpenicker Straße 45, 10179 Berlin: **Jugend editiert**
  * https://www.wikimedia.de/veranstaltungen/jugend-editiert/
* Freitag, 08.11.2024, 10:00-17:00, Moritzbastei, Kurt-Masur-Platz 1, 04109 Leipzig: **Public Service Lab Day 2024**
  * https://www.eventbrite.de/e/public-service-lab-day-2024-tickets-941917569807
* Freitag, 08.11.2024, 18:00, bis Samstag, 09.11.2024, 22:45, Audimax der Uni Lübeck, Mönkhofer Weg 245, 23562 Lübeck: **Nights of Open Knowledge (NooK)**
  * https://events.ccc.de/2024/07/17/nook/
* Montag, 11.11.2024, 19:00-22:00, WikiBär, Köpenicker Straße 45, 10179 Berlin: **Code for Berlin**
  * https://www.meetup.com/ok-lab-berlin/events/304012491/
* Montag, 11.11.2024, 19:00-21:00, Impact Hub, Kaiserstr 97, 76131 Karlsruhe: **Code for Karlsruhe**
  * https://ok-lab-karlsruhe.de/mitmachen/#schedule
* Dienstag, 12.11.2024, 12:00-12:45, online: **Civic Data Lab - Espresso Talk: Your Emotional City**
  * https://www.correlaid.org/veranstaltungen/cdl-espressotalk-staedte
* Dienstag, 12.11.2024, 14:00-21:00, KINDL - Zentrum für zeitgenössische Kunst GmbH, Am Sudhaus 3, 12053 Berlin: **Festival der KI-Ideenwerkstatt für Umweltschutz**
  * https://www.ki-ideenwerkstatt.de/veranstaltungen/festival-der-ki-ideenwerkstatt-fuer-umweltschutz/
* Dienstag, 12.11.2024, 10:00-11:30, online: **Open-Data-Netzwerktreffen**
  * https://www.bertelsmann-stiftung.de/de/unsere-projekte/daten-fuer-die-gesellschaft/projektnachrichten/das-kommunale-open-data-netzwerktreffen#c222695
* Mittwoch, 13.11.2024, 10:00-12:30, online: **Aarhus Digital: Public Participation Portals in Environmental Matters**
  * https://www.ufu.de/aarhus-digital-webinar/
* Mittwoch, 13.11.2024, 10:30-17:30, Unperfekthaus Essen, Friedrich-Ebert-Straße 18-20, 45127 Essen: **Bits und Bäume NRW Vernetzungstreffen**
  * https://nrw.bits-und-baeume.org
* Freitag, 15.11.2024, 15:00, bis Sonntag, 17.11.2024, 16:30, Amerikahaus, Karolinenplatz 3, 80333 München: **Jugend hackt**
  * https://jugendhackt.org/events/muenchen/
* Samstag, 16.11.2024, bis Sonntag, 17.11.2024, Hannover: **Umweltdatenwerkstatt**
  * https://datenschule.de/workshops/umweltdatenwerkstatt/
* Dienstag, 19.11.2024, 11:30-12:15, online: **CorrelCompact: Data Storytelling - Daten sprechen lassen!**
  * https://www.correlaid.org/veranstaltungen/correlcompact-datastorytelling
* Donnerstag, 21.11.2024, 19:00-22:00, Karl der Grosse, Kirchgasse 14, 8001 Zürich: **Netzpolitischer Abend zu "Datenethik in der Schweiz"**
  * https://www.digitale-gesellschaft.ch/event/netzpolitischer-abend-zu-datenethik-in-der-schweiz/
* Samstag, 23.11.2024, 09:00-16:30, Bergische Volkshochschule, Auer Schulstraße 20, 42103 Wuppertal: **OKNRW–Barcamp 2024**
  * https://oknrw.de/veranstaltungen/offene-kommunen-nrw-2024/
* Montag, 25.11.2024, 17:00-21:00, Anwendungslabor für Künstliche Intelligenz und Big Data am Umweltbundesamt, Alte Messe 6, 04103 Leipzig: **Workshop umwelt.info, Teil 1**
  * https://mvp.umwelt.info/sites/default/files/2024-10/Einladung_Workshop_umwelt.info_Leipzig.pdf
* Montag, 02.12.2024, 17:00-21:00, Anwendungslabor für Künstliche Intelligenz und Big Data am Umweltbundesamt, Alte Messe 6, 04103 Leipzig: **Workshop umwelt.info, Teil 2**
  * https://mvp.umwelt.info/sites/default/files/2024-10/Einladung_Workshop_umwelt.info_Leipzig.pdf
* Dienstag, 03.12.2024, 14:00-14:45, online: **CorrelCompact: Diskriminierung durch Daten und Algorithmen**
  * https://www.correlaid.org/veranstaltungen/correlcompact-datenethik
    """.trimIndent()

    @Test
    @Disabled
    fun testGenerateCalendarLinksFromIcs() {
        val path = "C:\\Users\\Joerg\\Downloads\\icals.ics"
        val outpath = "C:\\Users\\Joerg\\Desktop\\icals.html"
        val links = mutableListOf<String>()
        FileInputStream(path).use { fis ->
            val cal = CalendarBuilder().build(fis)

            for (event in cal.getComponents<VEvent>()) {
                val calendar = Calendar()
                    .withDefaults()
                    .withProdId("-//Out in the Open September 2024//iCal4j 1.0//EN")
                calendar.withComponent(event)
                val base64 = Base64.getEncoder().encodeToString(calendar.toString().toByteArray())
                links.add("<a title='Kalendereintrag ${event.summary?.value}' download='event.ics' href=\"data:text/calendar;base64,${base64}\">&#x1F4C5;</a>")
            }
        }
        FileWriter(outpath).use { out ->
            out.write(
                """
                <html>
                    <body>
                        ${links.joinToString("\n")}
                    </body>
                </html>
            """.trimIndent()
            )
        }
    }
}