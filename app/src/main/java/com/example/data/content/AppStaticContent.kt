package com.example.data.content

import com.example.data.local.CommunityReportEntity
import com.example.data.model.LegitJobPlatform
import com.example.data.model.ScamAlertItem
import com.example.data.model.ScamSchoolLesson

data class WeeklyTopScam(
    val rank: Int,
    val title: String,
    val reportedCountLabel: String,
    val warningTag: String,
    val quickCheckQuery: String
)

object AppStaticContent {

    val top5ScamsThisWeek = listOf(
        WeeklyTopScam(
            rank = 1,
            title = "Fake M-Pesa Reversal & 'Safaricom Care' 07XX Calls",
            reportedCountLabel = "420+ reports this week",
            warningTag = "PIN / Reversal Trap",
            quickCheckQuery = "Someone called from 0722 saying they sent 3500 KES by mistake and want me to dial *334#"
        ),
        WeeklyTopScam(
            rank = 2,
            title = "Fake eCitizen & Hustler/Youth Grant Links (.xyz)",
            reportedCountLabel = "315+ reports this week",
            warningTag = "Phishing Link",
            quickCheckQuery = "https://ecitizen-grant-kenya.xyz/claim-15000"
        ),
        WeeklyTopScam(
            rank = 3,
            title = "'Like TikTok/YouTube Videos' Task Deposit Scam",
            reportedCountLabel = "280+ reports this week",
            warningTag = "Upfront Fee Scam",
            quickCheckQuery = "Job on Telegram paying 300 KES per TikTok like, asking 2000 KES VIP deposit first"
        ),
        WeeklyTopScam(
            rank = 4,
            title = "Fake Car & Laptop Deals on Personal Till Numbers",
            reportedCountLabel = "195+ reports this week",
            warningTag = "Personal Till Fraud",
            quickCheckQuery = "Car selling for 110,000 KES, seller insists on booking deposit to personal Till 8492014"
        ),
        WeeklyTopScam(
            rank = 5,
            title = "Fake Dubai / Canada Job Offers Asking Medical/Visa Fee",
            reportedCountLabel = "160+ reports this week",
            warningTag = "Fake Job Fee",
            quickCheckQuery = "Dubai security job 95,000 KES/month, send 4,500 KES for medical clearance today only"
        )
    )

    val scamAlertsToday = listOf(
        ScamAlertItem(
            id = "alert_1",
            title = "Fake M-Pesa Reversal SMS + Call",
            categoryTag = "M-Pesa Scam",
            exampleMessage = "\"Confirmed. You have received Ksh 4,500 from MARY WANJIKU...\" followed immediately by a call from a normal 07XX number crying \"Nimetuma kimakosa, tafadhali rudisha!\"",
            whyScam = "Ujumbe ni feki (umetumwa kama SMS ya kawaida, sio kutoka 'MPESA'). Hakuna pesa imeingia kwa simu yako.",
            howToAvoid = "Fungua M-Pesa app au piga *334# uone balance yako ya kweli kabla ya kurudisha pesa yoyote."
        ),
        ScamAlertItem(
            id = "alert_2",
            title = "Fake KCB / Equity / Safaricom Promo Links",
            categoryTag = "Phishing Link",
            exampleMessage = "\"Hongera! Namba yako imeshinda 25,000 KES kutoka Safaricom/KCB. Bonyeza https://safaricom-rewards-ke.top/claim sasa!\"",
            whyScam = "Link sio safaricom.co.ke au kcbgroup.com. Ukibonyeza wanaiba PIN yako na OTP.",
            howToAvoid = "Usibonyeze link za zawadi WhatsApp. Safaricom rasmi ni namba 234 au safaricom.co.ke pekee."
        ),
        ScamAlertItem(
            id = "alert_3",
            title = "'Earn 2,000 KES Daily Liking Videos' VIP Scam",
            categoryTag = "Fake Online Job",
            exampleMessage = "\"Habari! Fanya kazi ya ku-like video TikTok/YouTube upate 2,000 KES kila siku. Tuma 1,500 KES ufungue VIP level!\"",
            whyScam = "Wanakuibia pesa ya 'VIP upgrade'. Hakuna kampuni hulipa pesa nyingi kwa ku-like video tu.",
            howToAvoid = "Kazi ya kweli haikuhitaji utume pesa zako kwanza. Kama wanaomba deposit, block mara moja."
        ),
        ScamAlertItem(
            id = "alert_4",
            title = "Fake Loan App Asking Processing Fee on WhatsApp",
            categoryTag = "Loan Scam",
            exampleMessage = "\"Mkopo wa haraka 50,000 KES bila CRB! Tuma 650 KES ya registration kwa 07XX kabla hatujatuma mkopo.\"",
            whyScam = "Tala, Branch, M-Shwari na KCB M-Pesa haziombangi pesa ya usajili kwanza kwa WhatsApp.",
            howToAvoid = "Kopa kupitia app rasmi za Play Store pekee (Tala, Branch, M-Shwari, Fuliza)."
        ),
        ScamAlertItem(
            id = "alert_5",
            title = "'Fixed Match' / Guaranteed Betting Odds Scam",
            categoryTag = "Betting Scam",
            exampleMessage = "\"Fixed match 100% sure odd 45.00 leo usiku! Lipa 1,000 KES upate ticket ya uhakika.\"",
            whyScam = "Hakuna kitu kama fixed match WhatsApp au Telegram. Picha za ushindi wanazotuma zimehaririwa (photoshop).",
            howToAvoid = "SportPesa, Betika na Odibets ni halali, lakini hakuna mtu anayeweza kuhakikishia ushindi."
        )
    )

    val legitJobPlatforms = listOf(
        LegitJobPlatform(
            id = "job_upwork",
            name = "Upwork",
            description = "Soko kubwa la kimataifa la writing, design, virtual assistant, programming, na translation. Wateja wanakulipa kwa dola.",
            asksForMoney = "No — Free to join & apply",
            joinUrl = "https://www.upwork.com",
            checkPreFill = "Upwork freelance platform (upwork.com) — free signup, client pays via Upwork escrow"
        ),
        LegitJobPlatform(
            id = "job_fiverr",
            name = "Fiverr",
            description = "Unatengeneza huduma yako (Gig) kama kuandika makala, logo design, au CV editing, na wateja wanakupata wenyewe.",
            asksForMoney = "No — Free to list services",
            joinUrl = "https://www.fiverr.com",
            checkPreFill = "Fiverr marketplace (fiverr.com) — free account, withdraw earnings via Payoneer or bank"
        ),
        LegitJobPlatform(
            id = "job_toloka",
            name = "Toloka (toloka.com)",
            description = "Kazi ndogo ndogo za kutathmini picha, maandishi, na AI data kwa kutumia simu au laptop.",
            asksForMoney = "No — Never pays or asks fees",
            joinUrl = "https://toloka.com",
            checkPreFill = "Toloka (toloka.com) — microtasks platform, no upfront registration fee"
        ),
        LegitJobPlatform(
            id = "job_clickworker",
            name = "Clickworker",
            description = "Kazi za data entry, kuandika maelezo mafupi, surveys, na kusaidia AI kuelewa data.",
            asksForMoney = "No — Free registration",
            joinUrl = "https://www.clickworker.com",
            checkPreFill = "Clickworker (clickworker.com) — microtask & data entry platform"
        ),
        LegitJobPlatform(
            id = "job_transcribeme",
            name = "TranscribeMe",
            description = "Unasikiliza sauti fupi za Kiingereza na kuandika maneno (transcription). Nzuri sana kwa wanaoanza Kenya.",
            asksForMoney = "No — Free grammar test",
            joinUrl = "https://www.transcribeme.com",
            checkPreFill = "TranscribeMe (transcribeme.com) — audio transcription platform with free test"
        ),
        LegitJobPlatform(
            id = "job_rev",
            name = "Rev",
            description = "Kampuni ya kimataifa ya transcription na kuweka captions kwenye video. Malipo ni kila wiki kupitia PayPal.",
            asksForMoney = "No — Free application",
            joinUrl = "https://www.rev.com/freelancers",
            checkPreFill = "Rev.com freelancers (rev.com) — transcription and captioning jobs"
        ),
        LegitJobPlatform(
            id = "job_remotasks",
            name = "Remotasks",
            description = "Kazi za kutrain AI (image annotation, data labeling). Unafanya mafunzo ya bure kwanza kabla ya kuanza tasks.",
            asksForMoney = "No — Free training & signup",
            joinUrl = "https://www.remotasks.com",
            checkPreFill = "Remotasks (remotasks.com) — AI data labeling platform"
        ),
        LegitJobPlatform(
            id = "job_ajira",
            name = "Ajira Digital",
            description = "Mpango rasmi wa Serikali ya Kenya kufundisha vijana kazi za mtandaoni bila malipo katika vituo na online.",
            asksForMoney = "No — Government free program",
            joinUrl = "https://ajiradigital.go.ke",
            checkPreFill = "Ajira Digital Kenya (ajiradigital.go.ke) — official Kenyan government digital jobs program"
        )
    )

    val scamSchoolLessons = listOf(
        ScamSchoolLesson(
            number = 1,
            title = "Real job never asks for money",
            lines = listOf(
                "Kazi ya kweli ni mwajiri anayekulipa wewe, si wewe kumlipa mwajiri.",
                "Ukisikia 'tuma pesa ya uniform, medical, badge, au registration', hiyo ni scam 100%.",
                "Hata kama ni 200 KES tu, wakishapata wanazima simu au kukuomba zaidi."
            ),
            example = "Mfano: 'Umeshinda kazi ya driver KPLC, tuma 1,200 KES ya ID card kwa 07XX kabla saa kumi.' -> SCAM!"
        ),
        ScamSchoolLesson(
            number = 2,
            title = "Forex 5000 to 50000 is a lie",
            lines = listOf(
                "Hakuna biashara halali inayoweza kuongeza 5,000 KES kuwa 50,000 KES kwa siku moja au wiki.",
                "Wale wa 'account management' kwenye Telegram na WhatsApp wanachukua pesa zako na kukublock.",
                "Ukiona picha za noti nyingi na magari ya kifahari, wanazitumia kukudanganya."
            ),
            example = "Mfano: 'Nitumie 5,000 KES nifanye forex trading nikurudishie 45,000 KES kesho.' -> SCAM!"
        ),
        ScamSchoolLesson(
            number = 3,
            title = "If they rush you, it is a scam",
            lines = listOf(
                "Matapeli hawataki upate muda wa kufikiria au kuuliza rafiki yako.",
                "Wanatumia maneno kama 'Leo tu!', 'Imebaki nafasi moja!', 'Tuma ndani ya dakika 10!'.",
                "Biashara ya kweli inakupa muda wa kuhakikisha na kuona bidhaa."
            ),
            example = "Mfano: 'Mteja mwingine anatuma pesa sasa hivi, lipa deposit ya 3,000 KES haraka nikushikie!' -> SCAM!"
        ),
        ScamSchoolLesson(
            number = 4,
            title = "How to know a fake link",
            lines = listOf(
                "Angalia mwisho wa website kwa makini: Serikali ya Kenya hutumia .go.ke (mfano ecitizen.go.ke, kra.go.ke).",
                "Kampuni kubwa Kenya hutumia .co.ke au .com rasmi (mfano safaricom.co.ke, jumia.co.ke).",
                "Ukiona .xyz, .top, .blogspot, au herufi zilizokosewa kama 'saafaricom', USIBONYEZE."
            ),
            example = "Mfano: 'https://helb-bursary-claim.xyz' badala ya 'helb.co.ke' -> SCAM!"
        ),
        ScamSchoolLesson(
            number = 5,
            title = "Personal Till is dangerous",
            lines = listOf(
                "Kampuni kubwa au duka halali mara nyingi lina Till au Paybill yenye jina la biashara iliyosajiliwa.",
                "Ukiona tangazo kubwa la magari, simu, au TV lakini Till inaonyesha jina la mtu binafsi kama 'JOHN KAMAU', simama!",
                "Ni rahisi mtu binafsi kufunga laini yake na kupotea na pesa yako."
            ),
            example = "Mfano: 'Nairobi Mega Electronics' lakini M-Pesa Till inaleta jina 'PETER OMONDI'. -> TAHADHARI/SCAM!"
        ),
        ScamSchoolLesson(
            number = 6,
            title = "M-Pesa reversal scam",
            lines = listOf(
                "Matapeli hutuma SMS bandia inayofanana na M-Pesa kutoka namba ya kawaida (07XX).",
                "Baadaye wanakupigia wakilia wametuma kimakosa na kukuambia ubrief/udial codes za simu.",
                "Kamwe usirudishe pesa kabla hujaangalia balance yako halisi kwenye *334# au M-Pesa App."
            ),
            example = "Mfano: SMS inasema 'Confirmed Ksh 5,000 received' lakini sender sio 'MPESA' bali '0712...'. -> SCAM!"
        ),
        ScamSchoolLesson(
            number = 7,
            title = "Job of liking videos is a scam",
            lines = listOf(
                "Kazi zinazosema utalipwa 200 KES kwa ku-like TikTok au YouTube ni mtego unaojulikana sana.",
                "Siku ya kwanza wanaweza kukutumia 150 KES kukuaminisha, kisha wakuombe 3,000 KES ya 'VIP level'.",
                "Ukishatuma hiyo pesa kubwa, akaunti yako inafungwa."
            ),
            example = "Mfano: 'Join Telegram task group, like 5 videos, upgrade VIP 3,000 KES to withdraw.' -> SCAM!"
        ),
        ScamSchoolLesson(
            number = 8,
            title = "Scholarship never asks for money",
            lines = listOf(
                "Ufadhili wa masomo (scholarship) au bursary za kweli kama HELB, Equity Wings to Fly, au Chevening hazitozi ada kwa WhatsApp.",
                "Usimtumie mtu yeyote pesa eti 'akuongeze kwa list ya bursary' au 'processing fee'.",
                "Omba kupitia tovuti rasmi ya chuo au serikali pekee."
            ),
            example = "Mfano: 'Umechaguliwa kupata scholarship ya Canada, tuma 2,500 KES ya file.' -> SCAM!"
        ),
        ScamSchoolLesson(
            number = 9,
            title = "Fixed match does not exist",
            lines = listOf(
                "Hakuna mtu yeyote WhatsApp, Telegram, au Facebook anayejua matokeo ya mechi kabla haijachezwa.",
                "Hata kama wanatuma screenshots za ushindi wa SportPesa au Betika, zote ni za kutengenezwa.",
                "Kama kweli wangekuwa na sure odds za 50.00, wangebet wenyewe badala ya kukuuzia kwa 500 KES."
            ),
            example = "Mfano: 'Sure Odd 30.00 today VIP ticket 1,000 KES pay after win? No pay first!' -> SCAM!"
        ),
        ScamSchoolLesson(
            number = 10,
            title = "If it is too good to be true, it is a scam",
            lines = listOf(
                "iPhone 15 mpya kwa 18,000 KES au gari la Toyota Vitz kwa 120,000 KES haiwezekani Kenya.",
                "Matapeli huweka bei ndogo sana ili tamaa ikufanye utume deposit kabla hujaona kitu.",
                "Kama bei iko chini sana kuliko soko la kawaida, kataa kutuma pesa mtandaoni!"
            ),
            example = "Mfano: 'PlayStation 5 brand new 15,000 KES delivery after payment only.' -> SCAM!"
        )
    )

    val initialSeedReports = listOf(
        CommunityReportEntity(
            id = "seed_1",
            businessOrIdentifier = "Safaricom 2026 Promo (.xyz)",
            phone = "0798 004 112",
            tillOrPaybill = "Personal Till 918273",
            link = "https://safaricom-bonus-ke.xyz",
            description = "Sent SMS claiming I won 30,000 KES and asked me to pay 450 KES tax first.",
            aiAssessment = "SCAM — Uses fake .xyz domain and asks for money to claim a prize you never entered.",
            aiVerdict = "SCAM",
            votes = 14,
            hasVoted = false,
            isSynced = true
        ),
        CommunityReportEntity(
            id = "seed_2",
            businessOrIdentifier = "Apex Quick Loans WhatsApp",
            phone = "0741 882 390",
            tillOrPaybill = "0741882390",
            link = "",
            description = "Promised 40,000 KES instant loan without CRB if I send 550 KES processing fee.",
            aiAssessment = "SCAM — Legit Kenyan loan apps (Tala, Branch, M-Shwari) never charge upfront fees via WhatsApp.",
            aiVerdict = "SCAM",
            votes = 11,
            hasVoted = false,
            isSynced = true
        ),
        CommunityReportEntity(
            id = "seed_3",
            businessOrIdentifier = "Mombasa Cheap Cars Deals",
            phone = "0113 449 201",
            tillOrPaybill = "Personal Till 773120",
            link = "",
            description = "Selling Toyota Passo for 140,000 KES, demanding 10,000 KES booking deposit before viewing.",
            aiAssessment = "SCAM — Unrealistically low car price paired with personal Till deposit pressure.",
            aiVerdict = "SCAM",
            votes = 7,
            hasVoted = false,
            isSynced = true
        )
    )
}
