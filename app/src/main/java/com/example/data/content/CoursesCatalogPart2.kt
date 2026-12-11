package com.example.data.content

import com.example.data.model.CourseLesson
import com.example.data.model.SkillCourse

object CoursesCatalogPart2 {
    val courses = listOf(
        SkillCourse(
            id = "course_6",
            number = 6,
            title = "Content Writing & Blogging",
            shortSummary = "Learn SEO writing, how to write blog posts that rank on Google, and how to start your own blog.",
            whatYouLearn = listOf(
                "How Search Engine Optimization (SEO) helps blogs get free Google traffic",
                "How to find low-competition keywords Kenyans & global readers search",
                "How to structure an SEO blog post with H1, H2, meta description, and links",
                "How to start a free or low-cost blog and monetize honestly",
                "How to sell SEO content packages to businesses"
            ),
            howMuchYouEarn = "1,500 – 5,000 KES per SEO article; long-term blog income grows over 6–12 months",
            howLongItTakes = "5 step-by-step lessons (approx. 1.5 hours + keyword practice)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "How SEO Works in Plain Language",
                    steps = listOf(
                        "1. SEO simply means writing clearly about what people are ALREADY typing into Google.",
                        "2. Instead of guessing topics, look at Google Autocomplete: type 'how to start...' and watch what real people search.",
                        "3. Every blog post should target ONE primary search phrase (keyword) and answer it better than anyone else."
                    ),
                    kenyaSwahiliExample = "Watu wengi hawaandiki 'Kilimo bora'. Wanauliza 'cost of greenhouse farming in Kenya 2026'. Ukijibu swali hilo kamili, Google inaleta wasomaji bure.",
                    actionTip = "Open Google and type 3 questions around a topic you know well, noting the exact autocomplete suggestions."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "Finding Winning Keywords Without Paid Tools",
                    steps = listOf(
                        "1. Use Google's 'People Also Ask' box — each question there makes a great H2 subheading inside your article!",
                        "2. Target long-tail keywords (4+ words) like 'best solar water pump prices in Kenya' rather than 1-word terms.",
                        "3. Check the top 3 results: if forums or thin pages rank, you can beat them with a detailed, honest guide."
                    ),
                    kenyaSwahiliExample = "Maswali ya 'People Also Ask' kwenye Google ni dhahabu — jibu kila swali kwa uwazi chini ya kichwa chake.",
                    actionTip = "Pick 1 narrow topic and list 5 'People Also Ask' questions from Google."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "Writing a Rank-Ready Blog Post",
                    steps = listOf(
                        "1. Place your main keyword naturally in: Title (H1), First 100 words, 1–2 H2 headings, and Meta Description.",
                        "2. Add internal links (to other helpful posts) and external links (to official sources like .go.ke or trusted studies).",
                        "3. Use bullet lists, comparison tables, and clear numbers so readers stay longer on the page."
                    ),
                    kenyaSwahiliExample = "Usirudie neno moja mara 30 kwa lazima (keyword stuffing) — andika kwa mtiririko wa kawaida unaomsaidia msomaji.",
                    actionTip = "Draft a 900-word SEO guide answering all 5 questions you collected in Lesson 2."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Starting Your Own Niche Blog Safely",
                    steps = listOf(
                        "1. Choose ONE clear niche: Kenya Agribusiness, Tech Reviews, Personal Finance, or Career Guides.",
                        "2. Start free on Medium, Substack, or Blogger/WordPress.com, or buy a clean .co.ke/.com domain later from a real registrar when you have traffic.",
                        "3. Real blog monetization takes consistency (30–50 helpful posts) via Google AdSense, affiliate links, or sponsored business reviews."
                    ),
                    kenyaSwahiliExample = "Blog haikuletei milioni kwa wiki moja — lakini ukiandika makala 2 za uhakika kila wiki kwa miezi 6, inaanza kujenga mapato ya kudumu.",
                    actionTip = "Write down your blog niche and 10 article titles you can publish over the next 5 weeks."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Selling SEO Blog Writing to Businesses",
                    steps = listOf(
                        "1. Most Kenyan & international businesses have dead blogs (last post was 2 years ago) and lose Google customers.",
                        "2. Pitch them: 'I found 3 keywords your customers search every month. I can write 4 SEO posts/month for you.'",
                        "3. Charge per monthly package (e.g., 4 posts = 8,000–15,000 KES/month)."
                    ),
                    kenyaSwahiliExample = "Makampuni ya tours & travel, real estate, na clinic Kenya yanahitaji makala ya Google ili kupata wateja wapya kila mwezi.",
                    actionTip = "Check 3 Kenyan company websites today and spot those with outdated blogs."
                )
            )
        ),
        SkillCourse(
            id = "course_7",
            number = 7,
            title = "Video Editing on Phone",
            shortSummary = "Master CapCut on phone to edit TikTok, Reels & YouTube videos with captions and transitions.",
            whatYouLearn = listOf(
                "CapCut mobile workspace, cutting dead air, and tight pacing",
                "Adding accurate animated captions that boost watch time",
                "Clean transitions, zoom cuts, and background music volume balancing",
                "Aspect ratios (9:16 TikTok/Reels vs 16:9 YouTube) and crisp 1080p export",
                "How to sell editing packages to Kenyan creators, pastors, and businesses"
            ),
            howMuchYouEarn = "500 – 2,500 KES per short Reel/TikTok; 2,000 – 6,000 KES per YouTube video",
            howLongItTakes = "5 practical lessons (approx. 1.5 hours + CapCut practice)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "Setting Up CapCut & The Secret of Fast Pacing",
                    steps = listOf(
                        "1. Download official CapCut from Play Store. Start a new project and set Format -> 9:16 (vertical for TikTok/Reels/Shorts) or 16:9 (YouTube).",
                        "2. Rule #1 of retention: Cut out every 'umm', breath pause, and silence at the start and end of clips using 'Split' + 'Delete'.",
                        "3. Keep the first 3 seconds punchy — start right at the hook sentence!"
                    ),
                    kenyaSwahiliExample = "Watazamaji wa TikTok na Reels huondoka ndani ya sekunde 3 kama mtu anachelewa kuanza kuongea. Kata sehemu zote za ukimya.",
                    actionTip = "Record a 30-second clip on your phone and trim all pauses in CapCut so it flows smoothly."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "Adding Bold Readable Captions (Auto-Captions & Styling)",
                    steps = listOf(
                        "1. Most people watch mobile videos on mute in matatus or offices! Captions double views.",
                        "2. In CapCut tap Text -> Auto Captions (or type manual Swahili captions cleanly because auto-caption struggles with Swahili/Sheng).",
                        "3. Always proofread captions, use bold high-contrast text (white with black outline or yellow highlight), and place them ABOVE the bottom TikTok icon zone."
                    ),
                    kenyaSwahiliExample = "Kwa video za Kiswahili au Sheng, andika captions fupi za maneno 3–5 kwa mstari katikati-chini ili zisifichwe na vitufe vya TikTok.",
                    actionTip = "Add clean styled captions to your 30-second test clip and check alignment."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "Audio Mixing, B-Roll & Clean Zoom Cuts",
                    steps = listOf(
                        "1. Voice MUST be louder than music: keep main speaker volume at 100–150% and background beat low at 8–15%.",
                        "2. Use 'Overlay' to drop product photos or extra clips (B-roll) while the person keeps talking.",
                        "3. Instead of flashy distracting 3D spins, use subtle jump-cut zooms (100% -> 112%) every 5–7 seconds to keep eyes engaged."
                    ),
                    kenyaSwahiliExample = "Kosa kubwa ni kuweka muziki mkubwa mpaka sauti ya anayeongea haisikiki. Punguza sauti ya beat hadi 10%.",
                    actionTip = "Practice adding 2 overlay photos and balancing music volume in CapCut."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Exporting Cleanly Without Blur or Watermark",
                    steps = listOf(
                        "1. Always tap the CapCut ending logo clip at the end of your timeline and Delete it so your client gets a clean pro video.",
                        "2. Export at 1080p, 30fps (or 60fps for smooth motion), high bit rate.",
                        "3. Send finished videos to clients via Google Drive or WhatsApp 'Document' mode so WhatsApp doesn't compress and blur the video!"
                    ),
                    kenyaSwahiliExample = "Ukituma video kwa WhatsApp kama kawaida inapoteza ubora. Tuma kama 'Document' au Google Drive link ili ibaki safi 1080p.",
                    actionTip = "Practice exporting 1080p without the CapCut outro clip."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Finding Creators & Businesses Who Pay Weekly",
                    steps = listOf(
                        "1. Target: Real estate agents showing houses, fitness coaches, chefs, churches, and online shops on TikTok/Instagram.",
                        "2. Download one of their raw talking clips, edit it cleanly with captions & B-roll, and send it as a free demo!",
                        "3. Charge per bundle: 10 short Reels/TikToks per month = 6,000–12,000 KES."
                    ),
                    kenyaSwahiliExample = "Madalali wa nyumba (real estate) na maduka ya nguo wanataka video fupi za TikTok kila wiki lakini hawana muda wa ku-edit — wauzie huduma hiyo!",
                    actionTip = "Edit 2 short demo videos today and save them in a Google Drive portfolio folder."
                )
            )
        ),
        SkillCourse(
            id = "course_8",
            number = 8,
            title = "Social Media Management",
            shortSummary = "Manage business pages, create content calendars, post consistently, reply to leads, and earn monthly.",
            whatYouLearn = listOf(
                "What Social Media Managers actually get paid to do every week",
                "How to audit and optimize an Instagram, Facebook, and TikTok business bio",
                "Creating a simple 30-day content calendar (Educate, Entertain, Sell)",
                "Writing captions that drive WhatsApp orders and DMs",
                "How to send monthly results reports and retain business clients"
            ),
            howMuchYouEarn = "8,000 – 25,000 KES/month per small business client (manage 2–4 clients part-time)",
            howLongItTakes = "5 structured lessons (approx. 1.5 hours + calendar exercise)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "The Business Problem You Solve as a Page Manager",
                    steps = listOf(
                        "1. Small business owners are busy opening shops, buying stock, and handling deliveries — their social pages go quiet for weeks.",
                        "2. You step in to plan posts, design/schedule them, write captions, and reply politely to comments & DMs.",
                        "3. Use free Meta Business Suite to schedule Facebook & Instagram posts in advance."
                    ),
                    kenyaSwahiliExample = "Mmiliki wa saluni au hardware hana muda wa kupost kila siku. Wewe unashika ukurasa wake wa Instagram/Facebook/TikTok na unalipwa kila mwezi.",
                    actionTip = "Install Meta Business Suite (free) and explore the post planner."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "Optimizing Any Business Profile in 15 Minutes",
                    steps = listOf(
                        "1. Clear Profile Photo (clean logo, not a blurry screenshot).",
                        "2. Bio Formula: What you sell + Where you are / Delivery + How to order (WhatsApp link/number).",
                        "3. Set up Story Highlights: 'Prices', 'Reviews', 'Location', 'How to Order'."
                    ),
                    kenyaSwahiliExample = "Bio nzuri: 'Quality Leather Shoes in Nairobi | CBD Delivery Ksh 200 | Order on WhatsApp: 07XX...' — mteja akisoma anajua cha kufanya mara moja.",
                    actionTip = "Audit one local business page and rewrite their bio cleanly in your notes."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "Building a 30-Day Content Calendar (The 4-3-2 Rule)",
                    steps = listOf(
                        "1. Don't post 'Buy now!' every single day — people scroll past.",
                        "2. Rotate 3 content pillars: Helpful Tips (40%), Behind-the-Scenes & Customer Reviews (30%), Direct Product/Price Offers (30%).",
                        "3. Batch-create 1 week of posts in 2 hours every Sunday using Google Sheets + Canva."
                    ),
                    kenyaSwahiliExample = "Kama unasimamia ukurasa wa duka la nguo: Jumatatu = jinsi ya kupima saizi, Jumatano = video fupi ya mzigo mpya, Ijumaa = offer ya wikendi.",
                    actionTip = "Draft a simple 7-day post schedule in Google Sheets for an imaginary Kenyan business."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Writing Captions & Managing DMs That Convert to Sales",
                    steps = listOf(
                        "1. Caption structure: Hook question/statement -> Key benefit & KES price -> Clear Call-To-Action ('DM ORDER or WhatsApp 07XX').",
                        "2. Reply to DMs fast and politely with clear price, delivery cost, and payment instructions (never rude one-word replies).",
                        "3. Use 5–10 relevant local hashtags (e.g., #NairobiFashion #KenyaBusiness) instead of 30 spam tags."
                    ),
                    kenyaSwahiliExample = "Mteja akiuliza 'How much?' kwenye comment, usimwambie 'Check DM' kama si lazima — jibu kwa heshima na mwelekeze WhatsApp au bei wazi.",
                    actionTip = "Write 3 saved quick-reply scripts for common customer questions (Price, Delivery, Location)."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Pricing Monthly Retainers & Reporting Results",
                    steps = listOf(
                        "1. Starter Kenyan package: 3 posts/week + basic DM/comment replies = 8,000–12,000 KES/month.",
                        "2. Pro package: 5 posts/week + 4 Reels + monthly analytics report = 15,000–25,000 KES/month.",
                        "3. At month end, send a 1-page summary showing: Posts published, Reach/Views, and Inquiries/DMs generated."
                    ),
                    kenyaSwahiliExample = "Mteja akiona ukurasa wake umeleta maulizo 40 ya WhatsApp mwezi huu, hawezi kukataa kukulipa mwezi ujao.",
                    actionTip = "Create a 1-page service flyer showing your Starter and Pro social media packages."
                )
            )
        ),
        SkillCourse(
            id = "course_9",
            number = 9,
            title = "How to Earn on Upwork",
            shortSummary = "Build a winning Upwork profile, write proposals clients actually reply to, land your first dollar client.",
            whatYouLearn = listOf(
                "How Upwork works, Connects explained, and how to get approved cleanly",
                "Writing a specialized profile headline & overview that wins client trust",
                "The 4-line proposal formula that beats 50 copy-paste bidders",
                "Avoiding Upwork scams (Telegram/WhatsApp off-platform traps!)",
                "Getting your first 5-star review and withdrawing dollars to Kenya"
            ),
            howMuchYouEarn = "$100 – $600+/month part-time once your first 2–3 reviews are in",
            howLongItTakes = "5 practical lessons (approx. 1.5 hours + profile setup)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "Setting Up a Specialized Upwork Profile (Not a Jack-of-All-Trades)",
                    steps = listOf(
                        "1. Clients hire specialists! Never write 'I can do anything: data entry, design, coding, singing'. Pick ONE primary skill.",
                        "2. Title example: 'Accurate Transcription & Swahili-English Translator' or 'SEO Blog Writer for SaaS & Finance'.",
                        "3. Upload a bright, friendly smiling headshot and add 3 real portfolio items (even self-made samples)."
                    ),
                    kenyaSwahiliExample = "Mteja anayetafuta mwandishi wa makala hatamchagua mtu aliyeandika 'I do data entry, logo, and accounting'. Chagua ujuzi mmoja mkuu.",
                    actionTip = "Write your specialized 8-word Upwork headline and first 3 lines of your bio today."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "How to Filter Good Jobs & Save Your Connects",
                    steps = listOf(
                        "1. Upwork uses 'Connects' to apply. Never waste them on suspicious or dead posts.",
                        "2. Check 4 green flags before applying: 'Payment Method Verified', posted < 2 hours ago, fewer than 15 proposals, and realistic budget.",
                        "3. Avoid jobs with 50+ proposals or clients with 1-star review history."
                    ),
                    kenyaSwahiliExample = "Kabla hujatuma proposal, angalia kama imeandikwa 'Payment Verified'. Usipoteze Connects zako kwa kazi iliyotumwa wiki mbili zilizopita.",
                    actionTip = "Practice filtering Upwork search by 'Payment Verified' and 'Less than 10 proposals'."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "The 4-Part Proposal Formula That Gets Replies",
                    steps = listOf(
                        "1. Line 1 (Hook): Mention their exact project goal immediately — never start with 'Dear Sir/Madam, I am a hardworking Kenyan...'",
                        "2. Line 2 (Proof): Share 1 relevant sample or specific result you can deliver.",
                        "3. Line 3 (Mini-Plan): Explain in 2 short bullets HOW you will do their task.",
                        "4. Line 4 (Easy Question): End with a polite question like 'Would you like me to send a 100-word sample of your topic?'"
                    ),
                    kenyaSwahiliExample = "Mistari miwili ya kwanza ndiyo mteja huona kabla hajafungua proposal yako. Mjulishe umeelewa kazi yake katika sentensi ya kwanza kabisa!",
                    actionTip = "Write a custom 120-word proposal template with blanks you personalize for every job."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Spotting & Avoiding Upwork Scams (CRITICAL)",
                    steps = listOf(
                        "1. NEVER move to Telegram, WhatsApp, or email before an official Upwork contract is active — scammers lure beginners off-platform!",
                        "2. NEVER pay a 'security deposit', 'software license fee', or 'bank verification fee' to receive a salary.",
                        "3. NEVER accept a 'check image' to deposit into your bank."
                    ),
                    kenyaSwahiliExample = "Kwenye Upwork, ukiona mteja anasema 'Message @manager on Telegram for typing job', huyo ni tapeli 100%. Ripoti mara moja na usiondoke Upwork.",
                    actionTip = "Always check that the Upwork contract shows 'Funded in Escrow' (fixed price) or active Hourly Tracker before starting work."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Landing Your First Review & Withdrawing Dollars to Kenya",
                    steps = listOf(
                        "1. On your first 1–2 small jobs, deliver early, communicate politely, and over-deliver on neatness to earn glowing 5-star reviews.",
                        "2. Set up withdrawal: Payoneer or Direct to Kenyan Bank (KCB/Equity/Co-op) or M-Pesa via Payoneer/PayPal.",
                        "3. Remember: Upwork takes 10% service fee, so factor that into your pricing."
                    ),
                    kenyaSwahiliExample = "Kazi ya kwanza ndiyo ngumu zaidi. Ukipata review yako ya kwanza ya nyota 5, wateja wengine wanaanza kukuamini haraka.",
                    actionTip = "Link your verified Kenyan bank/Payoneer details cleanly in Upwork Settings -> Get Paid."
                )
            )
        ),
        SkillCourse(
            id = "course_10",
            number = 10,
            title = "How to Earn on Fiverr",
            shortSummary = "Create high-converting Fiverr Gigs, price smartly, get orders, earn 5-star reviews, and withdraw safely.",
            whatYouLearn = listOf(
                "How Fiverr search works and choosing low-competition Gig keywords",
                "Writing a clickable Gig title, 3-tier pricing (Basic/Standard/Premium), and FAQ",
                "Designing a clean Gig cover image on Canva that stands out",
                "Handling your first orders smoothly for 5-star reviews",
                "Staying safe from Fiverr phishing inbox scams and withdrawing earnings"
            ),
            howMuchYouEarn = "$50 – $500+/month depending on Gig niche and reviews",
            howLongItTakes = "5 step-by-step lessons (approx. 1.5 hours + Gig setup)",
            lessons = listOf(
                CourseLesson(
                    lessonNumber = 1,
                    title = "Picking a Niche Gig That Beginners Can Actually Rank For",
                    steps = listOf(
                        "1. Never create a super broad Gig like 'I will do graphic design' (100,000+ competitors!).",
                        "2. Niche down: 'I will design an African or church event flyer in 24 hours' or 'I will translate English to natural Kenyan Swahili'.",
                        "3. Search your idea on Fiverr and check how many Gigs appear — under 2,000 services is great for beginners."
                    ),
                    kenyaSwahiliExample = "Badala ya kushindana na watu 80,000 kwa 'Logo Design', chagua huduma maalum kama 'Swahili-English Transcription' au 'CV Rewrite for Tech Jobs'.",
                    actionTip = "Search 3 narrow Gig ideas on Fiverr.com and note the number of competing Gigs."
                ),
                CourseLesson(
                    lessonNumber = 2,
                    title = "Writing Your Gig Title, Tags & 3-Package Pricing",
                    steps = listOf(
                        "1. Gig Title: 'I will [specific deliverable] for [target customer]'. Keep it under 60 characters.",
                        "2. Set 3 packages: Basic ($5–$10 starter trial), Standard ($20–$35 best value), Premium ($50+ full bundle).",
                        "3. Fill all 5 search tags with exact words buyers type."
                    ),
                    kenyaSwahiliExample = "Bei ya Basic ($5–$10) inawasaidia wateja wa kwanza kukujaribu bila hofu, kisha wengi hununua Standard ya $25.",
                    actionTip = "Draft your Basic, Standard, and Premium package details in your notes before publishing."
                ),
                CourseLesson(
                    lessonNumber = 3,
                    title = "Designing a High-Click Gig Cover Image in Canva",
                    steps = listOf(
                        "1. Buyers scroll fast and look at the Gig thumbnail image FIRST before reading a word.",
                        "2. In Canva, use size 1280x769 px. Put: 3–5 big bold words ('CLEAN SWAHILI TRANSLATION'), 1 visual sample, and bright clean contrast.",
                        "3. Avoid cluttering the thumbnail with tiny paragraphs nobody can read."
                    ),
                    kenyaSwahiliExample = "Picha ya Gig yako ni kama bango la duka — maneno makubwa 4 tu na rangi safi yanavutia wanunuzi kubonyeza.",
                    actionTip = "Create 1 crisp 1280x769 Gig cover image in Canva today."
                ),
                CourseLesson(
                    lessonNumber = 4,
                    title = "Winning 5-Star Reviews & Avoiding Fiverr Scams",
                    steps = listOf(
                        "1. Reply to buyer messages fast (Fiverr tracks your Response Rate — keep it above 90%).",
                        "2. CRITICAL SCAM WARNING: Scammers message new Fiverr sellers saying 'To confirm order, enter your email or click this QR/link to verify your card!' — NEVER click external verification links or give your email!",
                        "3. Real Fiverr orders appear directly under 'Orders' inside Fiverr with money already collected by Fiverr."
                    ),
                    kenyaSwahiliExample = "Ukifungua akaunti mpya ya Fiverr, matapeli hutuma ujumbe wa kukuomba email yako eti 'Order failed, verify bank card'. Hiyo ni scam — block na usibonyeze link!",
                    actionTip = "Keep all communication and payments strictly inside the official Fiverr website/app."
                ),
                CourseLesson(
                    lessonNumber = 5,
                    title = "Withdrawing Your Fiverr Money Safely in Kenya",
                    steps = listOf(
                        "1. Fiverr clears funds 14 days after an order is marked Complete (7 days for Top Rated).",
                        "2. Link Payoneer or PayPal to withdraw cleanly to your Kenyan bank or M-Pesa.",
                        "3. Create 3–5 complementary Gigs (e.g., Article Writing + Proofreading + Blog SEO) to increase impressions."
                    ),
                    kenyaSwahiliExample = "Kila agizo likikamilika, pesa inasubiri siku 14 kwa usalama kisha unatoa moja kwa moja kupitia Payoneer au PayPal hadi M-Pesa.",
                    actionTip = "Publish your first specialized Fiverr Gig cleanly and double-check all FAQs."
                )
            )
        )
    )
}
