package com.daprimeatce.odinextras.utils

import net.minecraft.client.Minecraft

// Started to see duplicate regex usage between files, so regex goes here now or something
object RegexUtils {
    // Instanced content regex
    val stormStartRegex = Regex("\\[BOSS] Storm: Pathetic Maxor, just like expected\\.")
    val stormEnrageRegex = Regex("^⚠ Storm is enraged! ⚠$")
    val stormMoveRegex = Regex("^\\[BOSS] Storm: (ENERGY HEED MY CALL|THUNDER LET ME BE YOUR CATALYST)!$")
    //    val witherKingStartRegex = Regex("^\\[BOSS] Wither King: You\\.\\.\\. again\\?$")
//    val professorRegex = Regex("^\\[BOSS] The Professor: Oh\\? You found my Guardians' one weakness\\?$")
    val startOfDungeonRegex = Regex("\\[NPC] Mort: Here, I found this map when I first entered the dungeon\\.|\\[NPC] Mort: Right-click the Orb for spells, and Left-click \\(or Drop\\) to use your Ultimate!")
    val endOfDungeonRegex = Regex("^\\s*☠ Defeated (.+) in 0?([\\dhms ]+?)\\s*(\\(NEW RECORD!\\))?$")
    val startOfKuudraRegex = Regex("^\\[NPC] Elle: Okay adventurers, I will go and fish up Kuudra!$")
    val endOfKuudraRegex = Regex("^\\[NPC] Elle: Good job everyone. A hard fought battle come to an end. Let's get out of here before we run into any more trouble!$")
    val playerDeathRegex = Regex("^ (☠) ?(\\w{1,16}) ?(.+) (and became a ghost\\.)$")

    // Slayer regex
    private val mcName get() = Minecraft.getInstance().user.name
    val slayerNameRegex = Regex("^${Regex.escape(mcName)}'s SLAYER BOSS$")
    val slayerTimeRegex = Regex("\\d\\d:\\d\\d")
    val slayerSpawnRegex = Regex("^SLAYER BOSS! The (.*) spawned!$")
    val slayerCocoonRegex = Regex("^(\\s*)YOU COCOONED YOUR SLAYER BOSS$")
    val slayerCompleteRegex = Regex("^(\\s*)SLAYER QUEST COMPLETE!$")
    val slayerFailRegex = Regex("^(\\s*)SLAYER QUEST FAILED!$")
    val slayerCancelRegex = Regex("^Your Slayer Quest has been cancelled!$")

    // Misc regex
    val messageRegex = Regex("^(?:Party > (\\[[^]]*?])? ?(\\w{1,16})(?: [ቾ⚒])?: ?(.+)\$|Guild > (\\[[^]]*?])? ?(\\w{1,16})(?: \\[([^]]*?)])?: ?(.+)\$|(From|To) (\\[[^]]*?])? ?(\\w{1,16}): ?(.+)|Co-op > (\\[[^]]*?])? ?(\\w{1,16}): ?(.+)|(Party Finder > (\\[[^]]*?])? ?(\\w{1,16}) joined the (dungeon group!|group!) \\(?(\\w{1,7}) Level \\w{1,60}\\)$))")
    val serverRegex = Regex("^Sending to server (.*)...$")

    // Chat spam regex
    val implosionRegex = Regex("^Your Implosion hit (\\d{1,3}) (enemy|enemies) for ((?:\\d{1,3},?)+(?:\\.\\d)?) damage.$")
    val teleportRegex = Regex("^There are blocks in the way!$")
    val inventoryFullRegex = Regex("^Inventory full\\? Don't forget to check out your Storage inside the SkyBlock Menu!$")
    val blaztekkRadioRegex = Regex("^Your radio is weak\\. Find another enjoyer to boost it\\.$")
    val pickupStashRegex = Regex("^ {16}>>> CLICK HERE to pick them up! <<<$|^ {1,14}\\(This totals (?:\\d{1,3},?)+ types of materials stashed!\\)$")
    val secretEssenceRegex = Regex("^(?:ESSENCE! ?(\\w{1,16}) found x\\d{1,3},? ?(\\w{1,7}) Essence!$|(\\w{1,16}) found a Wither Essence! Everyone gains an extra essence!)$")
    val secretBlessingRegex = Regex("^DUNGEON BUFF! (?:(?:A (Blessing of ?(\\w{1,16} \\w{1,3}) was found!) .{1,13}|(\\w{1,16}) found a (Blessing of ?(\\w{1,16} \\w{1,3}))! .{1,13})|(?:A (Blessing of ?(\\w{1,16} \\w{1,3}) was found!)|(\\w{1,16}) found a (Blessing of ?(\\w{1,16} \\w{1,3}))!))| {0,6}(?:Granted you|Also granted you) ((\\+\\d.\\d{2}x)|(\\+\\d{1,3})|(\\+\\d{1,2}.\\d)) (?:HP and|and|&) (\\+\\d.\\d{2}x)( . (Health Regen|Crit Damage|(\\w{1,16} and ((\\+\\d{1,3})|(\\+\\d{1,2}.\\d)) . \\w{1,16})|(\\w{1,16})|and (\\w{1,16})).| HP, ((\\+\\d{1,3})|(\\+\\d.\\d)) & (\\+\\d.\\d{2}x) . (\\w{1,16}), ((\\+\\d{1,3})|(\\+\\d.\\d)) & (\\+\\d.\\d{2}x) . (\\w{1,16}), and ((\\+\\d{1,3})|(\\+\\d.\\d)) & (\\+\\d.\\d{2}x) . (\\w{1,16}).)\$|((\\[[^]]*?])? ?(\\w{1,16}) has obtained Blessing of (\\w{1,6})!|A Blessing of (\\w{1,6}) was picked up!)$") // REGEX STRAIGHT FROM HELL
}