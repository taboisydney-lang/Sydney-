package com.example.data.content

import com.example.data.model.CourseLesson
import com.example.data.model.SkillCourse

object CoursesCatalogPart1 {
    val courses = listOf(
        SkillCourse(
            id = "course_1",
            number = 1,
            title = "Article Writing",
            shortSummary = "Write clean articles for blogs, websites, and clients on Upwork & Fiverr and charge per article.",
            whatYouLearn = listOf(
                "How online article writing works and what Kenyan & global clients buy",
                "How to structure a winning headline, intro, body, and conclusion fast",
                "How to write clean English without plagiarism or AI robotic fluff",
                "How to find your first paying clients on Upwork, Fiverr, and LinkedIn",
                "How to price per 500–1,500 word article and receive payments safely"
            ),
            howMuchYouEarn = "1,000 – 4,500 KES per article ($8 – $35) as you build client reviews",
            howLongItTakes = "5 focused lessons (approx. 1.5 hours + practice)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "What Clients Actually Pay For in Article Writing",
                    steps = listOf(
                        "1. Understand the job: Businesses need blog posts (700–1,500 words) that answer customer questions clearly (e.g., 'How to Start Poultry Farming in Kenya' or 'Best Budget Solar Panels').",
                        "2. Know the 3 main article styles: List posts ('7 Ways to...'), How-To guides ('Step-by-Step Guide to...'), and Product comparisons.",
                        "3. Tools you need for free: Google Docs on your phone/laptop + Grammarly free extension or Hemingway App website to check readability."
                    ),
                    kenyaSwahiliExample = "Mfano: Duka la vifaa vya simu Nairobi linataka makala ya 'Simu 5 Bora Chini ya 20,000 KES Kenya'. Ukiandika makala safi yenye ukweli na bei halisi, mteja anakulipa 1,500 KES.",
                    actionTip = "Open Google Docs today and create a folder named 'My Writing Samples'."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "The 4-Part Formula to Write Clean Articles Fast",
                    steps = listOf(
                        "1. Hook Intro (50–80 words): State the reader's problem immediately and promise a clear answer.",
                        "2. Clear Subheadings (H2/H3): Break your article into 4–6 scannable sections. Busy readers and Google love short paragraphs (2–3 sentences each).",
                        "3. Real Facts & Examples: Support every claim with a number, real location, or practical step instead of empty filler words.",
                        "4. Strong Ending: Summarize the main takeaway in 2 lines and add a call-to-action."
                    ),
                    kenyaSwahiliExample = "Badala ya kuandika mstari mrefu usioisha, tumia muundo huu: Kichwa cha kuvutia -> Utangulizi mfupi -> Vipengele 5 vyenye namba -> Hitimisho fupi.",
                    actionTip = "Practice writing a 400-word How-To guide in 25 minutes using short paragraphs."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "Research, Originality & Avoiding Rejection",
                    steps = listOf(
                        "1. Read 3 top Google results on the topic to understand the facts, then close those tabs before writing in your own words.",
                        "2. Never copy-paste someone else's sentences — clients run Copyscape/plagiarism checks and reject copied work.",
                        "3. Read your draft out loud slowly: anywhere you stumble is a sentence that needs shortening."
                    ),
                    kenyaSwahiliExample = "Kama mteja wa Marekani anataka makala ya afya au fedha, soma vyanzo viwili vya kuaminika kisha eleza kwa maneno yako rahisi kama unamwelezea rafiki.",
                    actionTip = "Keep 2 polished 600-word sample articles saved as PDF/Google Doc links for applications."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Finding Real Clients on Upwork, Fiverr & Kenyan Businesses",
                    steps = listOf(
                        "1. Create a free account on Upwork and Fiverr (never pay anyone to 'open' or 'verify' an account).",
                        "2. Also reach out directly to Kenyan digital agencies, real estate blogs, and tech startups via email with 2 sample links.",
                        "3. In your proposal, address the client's topic in line 1: 'Hi [Name], I noticed you need a 1,000-word guide on [Topic]. Here is a similar sample I wrote...'."
                    ),
                    kenyaSwahiliExample = "Epuka matapeli wa Telegram wanaosema 'lipa 500 KES upate kazi ya article writing'. Wateja wa kweli wanakulipa wewe kupitia Upwork, Fiverr, au mkataba halali.",
                    actionTip = "Send 3 tailored proposals per day with zero copy-paste templates."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Pricing Your Articles & Receiving Money Safely",
                    steps = listOf(
                        "1. Beginner rate: $8–$15 (1,000–2,000 KES) for an 800-word article, or 2–4 KES per word locally.",
                        "2. Once you have 5 happy reviews, raise your rate to $20–$35+ per 1,000 words.",
                        "3. Payment safety: Use Upwork/Fiverr escrow, Payoneer, or M-Pesa/bank with 50% deposit for direct Kenyan clients after signing a brief agreement."
                    ),
                    kenyaSwahiliExample = "Ukiandika makala 4 kwa wiki kwa bei ya 2,000 KES kila moja, hiyo ni 8,000 KES kwa wiki kwa ujuzi wako halisi bila kuibiwa.",
                    actionTip = "Finish your first 2 portfolio samples today and set your beginner rate clearly."
                )
            )
        ),
        SkillCourse(
            id = "course_2",
            number = 2,
            title = "Proofreading & Editing",
            shortSummary = "Correct grammar, spelling, and punctuation for articles, books, and business documents and charge per word.",
            whatYouLearn = listOf(
                "The difference between proofreading (catching typos) and editing (improving flow)",
                "Most common English grammar & punctuation mistakes clients pay to fix",
                "How to use Google Docs 'Suggesting' mode and MS Word 'Track Changes'",
                "How to polish books, CVs, company reports, and blog drafts",
                "How to set per-word/per-page pricing and land repeat clients"
            ),
            howMuchYouEarn = "500 – 2,500 KES per 1,000 words ($5 – $20) depending on depth of edit",
            howLongItTakes = "5 practical lessons (approx. 1.5 hours + editing drills)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "Proofreading vs. Copyediting — Know What You Sell",
                    steps = listOf(
                        "1. Proofreading: Final check for spelling, punctuation, double spaces, and formatting errors before publishing.",
                        "2. Copyediting: Fixing grammar, awkward sentences, UK vs US spelling consistency ('colour' vs 'color'), and clarity.",
                        "3. Always ask the client: 'Do you prefer British English (Kenya/UK) or American English (US)?'"
                    ),
                    kenyaSwahiliExample = "Mwandishi wa kitabu Kenya au kampuni inayotuma proposal mara nyingi inakosa muda wa kusoma tena. Hapo ndipo unalipwa kukagua makosa yote.",
                    actionTip = "Check your phone/Docs language settings so you can switch between English (UK) and English (US)."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "Top 8 Mistakes You Will Catch Immediately",
                    steps = listOf(
                        "1. Homophones: their/there/they're, your/you're, its/it's, affect/effect, lose/loose.",
                        "2. Comma splices: Joining two full sentences with only a comma instead of a period or ';'.",
                        "3. Tense shifts: Starting a story in past tense and jumping to present tense randomly.",
                        "4. Formatting slips: Inconsistent bullet styles, missing periods, and double spaces."
                    ),
                    kenyaSwahiliExample = "Mfano halisi: 'The company lost it's customers because their not happy.' -> Sahihisho: 'The company lost its customers because they are not happy.'",
                    actionTip = "Do two passes on every document: Pass 1 for grammar/meaning, Pass 2 purely for punctuation and spacing."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "Using 'Track Changes' & 'Suggesting' Mode Like a Pro",
                    steps = listOf(
                        "1. Never overwrite a client's document silently without showing what you fixed.",
                        "2. In Google Docs, tap Edit -> switch mode from 'Editing' to 'Suggesting'. Every correction appears in green for the client to accept.",
                        "3. Add helpful polite comments: 'Consider splitting this sentence for clarity' instead of harsh criticism."
                    ),
                    kenyaSwahiliExample = "Ukikabidhi kazi kwa 'Suggesting Mode' au 'Track Changes', mteja anaona thamani ya kazi yako na anakuamini kwa kazi zijazo.",
                    actionTip = "Take any 300-word news or blog text, paste it in Google Docs, and practice Suggesting mode."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Where to Find Proofreading Clients",
                    steps = listOf(
                        "1. Create a Fiverr Gig: 'I will proofread and edit 1,000 words of your blog, book, or business document'.",
                        "2. Check Upwork jobs under 'Editing & Proofreading'. Offer a free 150-word sample edit of their text in your proposal!",
                        "3. Locally: NGOs, churches, self-published Kenyan authors, and small businesses launching websites."
                    ),
                    kenyaSwahiliExample = "Kumpa mteja mfano mfupi wa mistari 5 uliyorekebisha bure kwenye proposal kunakupa nafasi mara 5 zaidi ya kushinda kazi.",
                    actionTip = "Prepare a before-and-after screenshot of a sample paragraph you edited cleanly."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Pricing Per Word & Delivering on Time",
                    steps = listOf(
                        "1. Beginner pricing: $5 (650 KES) per 1,000 words for basic proofreading; $10–$15 (1,300–2,000 KES) for heavy line editing.",
                        "2. Deliver two files: one with Track Changes/Suggestions visible, and one 'Clean Final Copy' ready to publish.",
                        "3. Never miss a deadline — fast, accurate delivery turns one-off buyers into monthly retainers."
                    ),
                    kenyaSwahiliExample = "Ukikagua maneno 3,000 kwa siku kwa 1,000 KES kila maneno 1,000, unapata 3,000 KES kwa kazi safi ya masaa mawili.",
                    actionTip = "Set up your Fiverr/Upwork profile with clear 24-hour turnaround options for short documents."
                )
            )
        ),
        SkillCourse(
            id = "course_3",
            number = 3,
            title = "Graphic Design on Phone",
            shortSummary = "Use Canva on your phone to design posters, logos, flyers, and social posts for small businesses in Kenya.",
            whatYouLearn = listOf(
                "How to set up and master the free Canva mobile app fast",
                "Design rules: color contrast, readable fonts, alignment, and white space",
                "Step-by-step creation of event posters, business flyers, and WhatsApp promos",
                "How to make clean simple logos and brand kits on your phone",
                "How to sell design packages to Kenyan shops, salons, and churches"
            ),
            howMuchYouEarn = "500 – 3,000 KES per poster/flyer; 5,000 – 15,000 KES/month per shop retainer",
            howLongItTakes = "5 hands-on lessons (approx. 2 hours + Canva practice)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "Setting Up Canva on Your Phone Without Paying Pro",
                    steps = listOf(
                        "1. Download the official Canva app from Google Play Store and create a free account.",
                        "2. Learn the main sizes you will sell in Kenya: Instagram/WhatsApp Square (1080x1080), WhatsApp Status/Poster (1080x1920), and A4 Flyer.",
                        "3. Stick to 'Free' templates and elements (avoid items marked with the yellow crown) so you can export cleanly with zero watermarks."
                    ),
                    kenyaSwahiliExample = "Huhitaji laptop ya gharama! Simu yako ya Android na Canva ya bure inatosha kutengeneza mabango mazuri ya saluni, duka la nguo, au kanisa.",
                    actionTip = "Install Canva from Play Store and test creating one blank 1080x1080 canvas."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "The 4 Golden Rules That Separate Pro Posters From Messy Ones",
                    steps = listOf(
                        "1. Maximum 2 fonts per design: one bold heading font + one clean readable body font.",
                        "2. Maximum 3 colors: 1 main brand color, 1 dark/light neutral, 1 accent button color.",
                        "3. Hierarchy: The biggest text must be WHAT you are selling (e.g. '50% OFF SHOES'), followed by price, date/location, and phone number.",
                        "4. Leave breathing room (padding) around the edges — never push text right onto the border."
                    ),
                    kenyaSwahiliExample = "Kosa kubwa la wanaoanza ni kuweka rangi 7 na maandishi madogo kila mahali. Kumbuka: machache yenye mpangilio yanauza zaidi.",
                    actionTip = "Open a messy ad you saw on WhatsApp and list 3 things you would simplify."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "Creating a High-Converting Business Poster Step by Step",
                    steps = listOf(
                        "1. Pick a clean template or start blank with the client's photo (remove clutter using free background tools if needed).",
                        "2. Add a bold top headline, clear KES price badge, bullet list of 3 benefits, and a bottom contact bar with M-Pesa/WhatsApp/Location.",
                        "3. Export as 'PNG' (Best quality) for WhatsApp/Instagram and 'PDF Print' if the client wants to print physical flyers."
                    ),
                    kenyaSwahiliExample = "Mfano: Bango la 'Mama Mboga / Fresh Groceries Delivery Kilimani' — picha safi ya matunda, bei ya delivery, na namba ya kuorder kwa rangi kubwa.",
                    actionTip = "Design 3 demo posters (a salon, a restaurant, and a church/event) to show prospective clients."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Making Clean Simple Logos & WhatsApp Catalog Banners",
                    steps = listOf(
                        "1. A good logo works in black & white and looks clear even when tiny in a WhatsApp profile circle.",
                        "2. Use 1 simple icon + bold business name + short tagline inside a 1080x1080 square.",
                        "3. Always deliver: Logo on white background, logo on dark background, and square profile icon."
                    ),
                    kenyaSwahiliExample = "Wamiliki wa maduka ya Instagram na WhatsApp Business wako tayari kulipa 1,000 – 2,500 KES kwa logo safi na mabango mawili ya kuanzia.",
                    actionTip = "Check how your logo looks zoomed out to thumbnail size before sending to a client."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Selling Your Designs to Small Businesses in Kenya",
                    steps = listOf(
                        "1. Walk around your neighborhood or browse local Instagram/TikTok shops that post blurry phone photos.",
                        "2. Design ONE sample poster for their product with a faint watermark/preview and send politely: 'Habari! Nimekuundia sample poster ya biashara yako. Ukipenda naweza kukuundia 4 kwa wiki.'",
                        "3. Offer bundles: 1 Poster = 500 KES, 5 Posters Bundle = 2,000 KES."
                    ),
                    kenyaSwahiliExample = "Maduka 4 tu yakikulipa 2,000 KES kila mwezi kwa mabango 5, una 8,000 KES ya uhakika kutoka kwa simu yako!",
                    actionTip = "Pitch 5 local businesses this week using your 3 clean portfolio posters."
                )
            )
        ),
        SkillCourse(
            id = "course_4",
            number = 4,
            title = "Transcription",
            shortSummary = "Turn audio & video into clean text on Rev, TranscribeMe, and GoTranscript and earn per audio minute.",
            whatYouLearn = listOf(
                "What audio transcription is and how platforms like Rev, TranscribeMe & GoTranscript work",
                "Clean Verbatim vs. Full Verbatim rules so you pass entrance tests",
                "Time-saving keyboard/phone shortcuts and free audio player tools",
                "How to handle accents, multiple speakers, and unclear audio tags",
                "How to pass tests honestly and get paid weekly via PayPal/Payoneer"
            ),
            howMuchYouEarn = "$15 – $35 per audio hour (approx. 2,000 – 4,500 KES per audio hour completed)",
            howLongItTakes = "5 focused lessons (approx. 1.5 hours + typing practice)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "How Transcription Works & Real Platforms That Pay",
                    steps = listOf(
                        "1. Companies upload interviews, podcasts, and Zoom meetings. You listen carefully and type exactly what is said.",
                        "2. Real free platforms: TranscribeMe (great for beginners, short 2–4 min clips), Rev.com, and GoTranscript.",
                        "3. You NEVER pay any registration or training fee to join these platforms."
                    ),
                    kenyaSwahiliExample = "Kwenye TranscribeMe unapata vipande vifupi vya dakika 2 hadi 4. Ukimaliza kimoja unalipwa moja kwa moja kwenye akaunti yako.",
                    actionTip = "Use good earphones! Clear earphones help you hear soft consonants like 's', 'd', and 't'."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "Mastering Clean Verbatim (The #1 Rule to Pass Tests)",
                    steps = listOf(
                        "1. Clean Verbatim removes filler words ('um', 'uh', 'you know', 'like' when repeated) and stutters ('I-I-I went' -> 'I went').",
                        "2. Never change the speaker's actual grammar or replace words with synonyms — type what they meant cleanly.",
                        "3. Always read the specific platform's Style Guide PDF before clicking 'Start Test' — 80% of failures happen from ignoring formatting rules."
                    ),
                    kenyaSwahiliExample = "Kama msemaji anasema: 'Um, so yesterday, like, I went to the shop', kwa Clean Verbatim unaandika: 'So yesterday, I went to the shop.'",
                    actionTip = "Download the free TranscribeMe & GoTranscript style guides and study speaker label formatting."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "Handling Speaker Labels, Crosstalk & Inaudible Tags",
                    steps = listOf(
                        "1. Speaker labels: Format exactly as required (e.g., 'Speaker 1:' or 'Interviewer:').",
                        "2. When you cannot hear a word after listening 3 times at slower speed, NEVER guess randomly! Use the exact tag like [inaudible 00:01:24].",
                        "3. Use free web tools like Express Scribe or oTranscribe.com (works in browser) to slow audio to 0.75x and pause with one key."
                    ),
                    kenyaSwahiliExample = "Usibuni neno ambalo hujasikia vizuri — kutumia tag ya [inaudible 00:02:15] kwa usahihi kunaongeza alama zako za mtihani.",
                    actionTip = "Open oTranscribe.com and test slowing down a YouTube or podcast audio clip."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Improving Typing Speed & Accuracy",
                    steps = listOf(
                        "1. Aim for 45+ words per minute with 98% accuracy. Accuracy matters MORE than speed.",
                        "2. Practice 15 minutes daily on Keybr.com or TypingClub.com for free.",
                        "3. Google unfamiliar names, company names, and technical terms mentioned in the audio to ensure correct spelling."
                    ),
                    kenyaSwahiliExample = "Kama mtu kwenye audio anataja kampuni au dawa usiyoijua, i-Google haraka uhakikishe herufi zake ni sahihi.",
                    actionTip = "Take a 3-minute free typing speed test today and track your WPM weekly."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Passing Entrance Exams & Direct Kenyan Transcription Clients",
                    steps = listOf(
                        "1. Double-check every punctuation mark, capitalization, and timestamp before submitting your entrance test.",
                        "2. Beyond platforms: Kenyan NGOs, university PhD students, journalists, and podcasters pay 1,000–2,000 KES per audio hour for English & Swahili interviews.",
                        "3. Connect a verified PayPal or Payoneer account to withdraw directly to M-Pesa or Kenyan bank."
                    ),
                    kenyaSwahiliExample = "Wanafunzi wa Masters/PhD na mashirika ya utafiti Kenya hutafuta watu wa kuandika mahojiano ya Kiswahili na Kiingereza mara kwa mara!",
                    actionTip = "Apply to TranscribeMe first, and also offer Swahili-English interview transcription to local researchers."
                )
            )
        ),
        SkillCourse(
            id = "course_5",
            number = 5,
            title = "Data Entry & Virtual Assistant",
            shortSummary = "Work on Clickworker & Remotasks or assist busy founders with emails, Excel/Sheets, and online research.",
            whatYouLearn = listOf(
                "What Virtual Assistants (VAs) do daily for busy business owners",
                "Essential Google Sheets / Excel formulas, sorting, and clean formatting",
                "Professional email inbox management, calendar scheduling, and web research",
                "Microtask platforms (Clickworker, Toloka, Remotasks) vs. direct VA retainers",
                "How to price monthly VA packages and stay organized"
            ),
            howMuchYouEarn = "10,000 – 35,000 KES/month per part-time VA client ($80 – $280/mo)",
            howLongItTakes = "5 step-by-step lessons (approx. 1.5 hours + spreadsheet drill)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "What a Virtual Assistant Does & Who Hires Them",
                    steps = listOf(
                        "1. Busy entrepreneurs, real estate agents, coaches, and e-commerce stores drown in admin tasks: replying to inquiries, updating spreadsheets, booking calls, and researching leads.",
                        "2. As a VA, you do these tasks remotely using your phone or laptop.",
                        "3. Microtask sites like Clickworker and Toloka let you start earning small amounts immediately with zero interviews while you build VA experience."
                    ),
                    kenyaSwahiliExample = "Duka kubwa la nguo Instagram linapokea DM 50 kila siku. Mmiliki hana muda wa kujibu bei na kuandika order kwenye kitabu — wewe unamsaidia na anakulipa kila mwezi.",
                    actionTip = "List 5 admin tasks you are already comfortable doing (e.g., WhatsApp replies, Google Sheets, Canva, research)."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "Google Sheets & Excel Skills Clients Test You On",
                    steps = listOf(
                        "1. Learn to create clean tables: frozen header row, consistent date formats, zero blank rows, and clear column titles.",
                        "2. Master 5 essential formulas: =SUM(), =AVERAGE(), =COUNTIF(), =TRIM() (removes extra spaces), and Filters/Sorting.",
                        "3. Practice turning messy customer lists (names, phones, amounts) into a neat sorted tracker."
                    ),
                    kenyaSwahiliExample = "Ukijua kutumia =SUM() na Filters kwenye Google Sheets kwenye simu au kompyuta, tayari una ujuzi wa asilimia 80 wa kazi za Data Entry.",
                    actionTip = "Install Google Sheets free app and build a sample 20-row sales/expense tracker."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "Inbox Management, Calendar & Lead Research",
                    steps = listOf(
                        "1. Email organization: Create labels/folders (Urgent, Invoices, Customers, Newsletters) and draft polite replies for the owner to approve.",
                        "2. Internet research: Finding 30 suppliers, podcast hosts, or property listings and putting their Name, Website, Email, and Phone into a Google Sheet.",
                        "3. Calendar booking: Always double-check time zones (EAT is UTC+3 vs London/New York) before sending invites!"
                    ),
                    kenyaSwahiliExample = "Kumbuka saa za Kenya (EAT) ni tofauti na Ulaya au Marekani. Kutumia WorldTimeBuddy.com kunakuzuia kukosea muda wa mkutano.",
                    actionTip = "Practice finding 10 Kenyan hardware or logistics companies on Google Maps and recording their details cleanly in Sheets."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Getting Clients Without Paying Fake Agencies",
                    steps = listOf(
                        "1. Create an Upwork profile titled 'Reliable Data Entry & Virtual Assistant | Google Sheets, Research, Inbox'.",
                        "2. Apply on Remote.co, WeWorkRemotely, and LinkedIn (filter by 'Remote' + 'Entry Level').",
                        "3. Never pay 'training/registration fees' to any WhatsApp VA recruiter — real employers onboard you for free."
                    ),
                    kenyaSwahiliExample = "Kila anayekuomba 1,000 KES ya 'kusajiliwa kazi ya data entry' ni tapeli. Upwork, Clickworker na Ajira Digital ni bure.",
                    actionTip = "Prepare a 1-page PDF showing 3 VA services you offer and 2 sample spreadsheet screenshots."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Setting Monthly Retainers & Delivering Weekly Reports",
                    steps = listOf(
                        "1. Beginner hourly rate: $5–$8/hour (650–1,000 KES/hr), or $100/month for 10 hours/week.",
                        "2. Send a short 3-bullet Friday summary every week: 'Completed this week / Pending / Plan for next week'. Clients LOVE proactive communication.",
                        "3. Track your hours honestly using free Clockify or Toggl Track."
                    ),
                    kenyaSwahiliExample = "Ukiwa na wateja 2 tu wanaokulipa 12,000 KES kwa mwezi kwa saa 2 kila siku, unafanya kazi nyumbani kwa amani.",
                    actionTip = "Set up a daily 1-hour block to apply for 3 verified VA or microtask opportunities."
                )
            )
        )
    )
}
