package com.example.model

object TemplatePresets {
    val presets = listOf(
        preset(-1, "Premium Team Welcome", "Welcome", "#2563EB", "WELCOME TO THE TEAM", "We are excited to grow with you", "New Team Member"),
        preset(-2, "New Partner Launch", "Welcome", "#4F46E5", "WELCOME PARTNER", "A new journey starts today", "Let us build together"),
        preset(-3, "Business Family Welcome", "Welcome", "#7C3AED", "WELCOME ABOARD", "Your success story begins here", "Team Growth"),
        preset(-4, "First Day Recognition", "Welcome", "#0EA5E9", "NEW MEMBER", "Proud to have you with us", "Welcome"),
        preset(-17, "Executive Team Welcome", "Welcome", "#0369A1", "WELCOME TO THE TEAM", "Your talent makes our team stronger", "Together We Grow"),
        preset(-18, "Corporate Hero Welcome", "Welcome", "#4338CA", "WELCOME ABOARD", "A new chapter of success begins", "Team Excellence"),

        preset(-5, "Gold Achievement Milestone", "Achievement", "#F59E0B", "ACHIEVEMENT UNLOCKED", "Celebrating success and leadership", "Congratulations"),
        preset(-6, "Rank Advancement Award", "Achievement", "#EA580C", "RANK ADVANCEMENT", "Your dedication created this milestone", "Well Deserved"),
        preset(-7, "Top Performer Certificate", "Achievement", "#D97706", "TOP PERFORMER", "Recognizing consistency and excellence", "Recognition"),
        preset(-8, "Milestone Celebration", "Achievement", "#FB923C", "MILESTONE ACHIEVED", "Your hard work inspires the team", "Proud Moment"),
        preset(-19, "Champion Portrait Award", "Achievement", "#B45309", "CHAMPION ACHIEVEMENT", "A proud moment of excellence and leadership", "Award of Excellence"),
        preset(-20, "Hall of Success Hero", "Achievement", "#92400E", "SUCCESS CHAMPION", "Your achievement inspires everyone", "Top Performer"),

        preset(-21, "Royal Hero Birthday", "Birthday", "#080808", "HAPPY BIRTHDAY", "Wishing you success, happiness and prosperity", "Royal Birthday"),
        preset(-22, "Full Portrait Story Birthday", "Birthday", "#6D28D9", "HAPPY BIRTHDAY", "Wishing you success and prosperity", "Premium Birthday"),
        preset(-9, "Luxury Black Gold Birthday", "Birthday", "#EC4899", "HAPPY BIRTHDAY", "Wishing you happiness and success", "Celebrate Your Day"),
        preset(-10, "Elegant Photo Birthday", "Birthday", "#DB2777", "BIRTHDAY WISHES", "May this year bring new wins", "Best Wishes"),
        preset(-11, "Celebration Birthday", "Birthday", "#9333EA", "SPECIAL DAY", "From all of us, have a wonderful year", "With Love"),
        preset(-12, "Premium Gold Birthday", "Birthday", "#BE185D", "CELEBRATE TODAY", "A bright year begins now", "Happy Birthday"),

        preset(-13, "Income Reward Recognition", "Income", "#059669", "INCOME & REWARD", "Recognizing performance and momentum", "Congratulations"),
        preset(-14, "Weekly Earnings Highlight", "Income", "#16A34A", "EARNINGS HIGHLIGHT", "Showcasing your growth and effort", "Reward Moment"),
        preset(-15, "Team Income Celebration", "Income", "#047857", "TEAM REWARD", "Success grows when the team grows", "Income Recognition"),
        preset(-16, "Leadership Bonus Poster", "Income", "#10B981", "BONUS ACHIEVED", "Celebrating leadership and results", "Keep Growing"),
        preset(-23, "Growth Leader Portrait", "Income", "#047857", "INCOME SUCCESS", "Celebrating strong performance and growth", "Growth Recognition"),
        preset(-24, "Business Success Hero", "Income", "#065F46", "SUCCESS MILESTONE", "Leadership, growth and rewarding results", "Keep Rising")
    )

    private fun preset(
        id: Int,
        title: String,
        category: String,
        backgroundColorHex: String,
        headline: String,
        subtitle: String,
        footer: String
    ): Poster {
        return Poster(
            id = id,
            title = title,
            category = category,
            backgroundType = "solid",
            backgroundColorHex = backgroundColorHex,
            elements = listOf(
                PosterElement(
                    id = "${id}_headline",
                    type = "text",
                    textValue = headline,
                    textColorHex = "#FFFFFF",
                    fontSizeSp = 28,
                    isBold = true,
                    xOffset = 0.5f,
                    yOffset = 0.24f
                ),
                PosterElement(
                    id = "${id}_subtitle",
                    type = "text",
                    textValue = subtitle,
                    textColorHex = "#F4F0FF",
                    fontSizeSp = 15,
                    xOffset = 0.5f,
                    yOffset = 0.52f
                ),
                PosterElement(
                    id = "${id}_footer",
                    type = "text",
                    textValue = footer,
                    textColorHex = "#FDE68A",
                    fontSizeSp = 19,
                    isBold = true,
                    xOffset = 0.5f,
                    yOffset = 0.72f
                )
            )
        )
    }
}
