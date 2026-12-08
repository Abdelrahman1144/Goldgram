/*
 * Gold Settings: the Gold/Plus-style settings menu for this fork.
 *
 * Every switch on these pages is backed by an option the fork already ships,
 * so turning it on here does exactly what turning it on in Fork Settings does
 * (same preference key, same ForkSettings.applyEffect side effects).
 * Sections whose features are not written yet show a note instead of a switch,
 * so nothing on this screen pretends to work.
 */

package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.forkgram.ForkSettings;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GoldSettingsActivity extends BaseFragment {

    private static final int PAGE_MAIN = 0;
    private static final int PAGE_GENERAL = 1;
    private static final int PAGE_DIALOGS = 2;
    private static final int PAGE_STORIES = 3;
    private static final int PAGE_MESSAGES = 4;
    private static final int PAGE_TOPICS = 5;
    private static final int PAGE_DRAWER = 6;
    private static final int PAGE_PROFILE = 7;
    private static final int PAGE_NOTIFICATIONS = 8;
    private static final int PAGE_PRIVACY = 9;
    private static final int PAGE_SHARED_MEDIA = 10;
    private static final int PAGE_DOWNLOADS = 11;
    private static final int PAGE_ADS = 12;

    private static final String[] PAGE_TITLES = {
        "Telegram Gold",
        "General",
        "Dialogs",
        "Stories",
        "Messages",
        "Topics",
        "Navigation drawer",
        "Profile",
        "Notifications",
        "Privacy and Security",
        "Shared Media",
        "Downloads",
        "Ads"
    };

    // section rows on the main page
    private static final int ID_SECTION_BASE = 1000;
    // navigation rows
    private static final int ID_NAV_FORK_SETTINGS = 2000;
    private static final int ID_NAV_HIDDEN_ACCOUNTS = 2001;
    // Gold-only options (no fork equivalent)
    private static final int ID_GOLD_HIDE_SPONSORED = 3000;

    public static final String PREF_HIDE_SPONSORED = "goldHideSponsored";

    private int page;

    private UniversalRecyclerView listView;

    public GoldSettingsActivity() {
        this(PAGE_MAIN);
    }

    public GoldSettingsActivity(int page) {
        super();
        this.page = page;
    }

    private static SharedPreferences prefs() {
        return MessagesController.getGlobalMainSettings();
    }

    private static boolean pref(String key, boolean byDefault) {
        return prefs().getBoolean(key, byDefault);
    }

    /**
     * Ads switch, read by ChatActivity.addSponsoredMessages: when it is on the
     * client never asks for sponsored messages, so nothing is drawn. This is a
     * local filter, unlike the official "disable ads" request that changes the
     * account on the server.
     */
    public static boolean hideSponsored() {
        return pref(PREF_HIDE_SPONSORED, false);
    }

    private static void setCellChecked(View view, boolean value) {
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(value);
        } else if (view instanceof NotificationsCheckCell) {
            ((NotificationsCheckCell) view).setChecked(value);
        }
    }

    /** One switch: the fork preference key it drives and that key's default. */
    private static final class Opt {
        final String key;
        final boolean byDefault;

        Opt(String key, boolean byDefault) {
            this.key = key;
            this.byDefault = byDefault;
        }
    }

    private static final Map<Integer, Opt> OPTS = new HashMap<>();

    static {
        // General
        OPTS.put(ForkSettingsActivity.ID_HIDE_IN_APP_HINTS, new Opt("hideInAppHints", false));
        OPTS.put(ForkSettingsActivity.ID_SHOW_NEW_MESSAGE_BUTTON, new Opt("showNewMessageButton", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_GREETING_STICKERS, new Opt("hideGreetingStickers", false));
        OPTS.put(ForkSettingsActivity.ID_GIF_PLAYBACK_CONTROLS, new Opt("gifPlaybackControls", false));
        OPTS.put(ForkSettingsActivity.ID_BLUETOOTH_CALL_CONTROLS, new Opt("bluetoothCallControls", false));
        // Dialogs
        OPTS.put(ForkSettingsActivity.ID_SYNC_PINS, new Opt("syncPins", true));
        OPTS.put(ForkSettingsActivity.ID_UNMUTED_ON_TOP, new Opt("unmutedOnTop", false));
        OPTS.put(ForkSettingsActivity.ID_OPEN_ARCHIVE_ON_PULL, new Opt("openArchiveOnPull", true));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_THUMBS_IN_DIALOG_LIST, new Opt("disableThumbsInDialogList", false));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_GLOBAL_SEARCH, new Opt("disableGlobalSearch", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_CONTACTS_IN_DIALOGS, new Opt("hideContactsInDialogs", false));
        OPTS.put(ForkSettingsActivity.ID_ENABLE_LAST_SEEN_DOTS, new Opt("enableLastSeenDots", true));
        // Stories
        OPTS.put(ForkSettingsActivity.ID_HIDE_STORIES_IN_ARCHIVE, new Opt("hideStoriesInArchive", false));
        // Messages
        OPTS.put(ForkSettingsActivity.ID_REPLACE_FORWARD, new Opt("replaceForward", true));
        OPTS.put(ForkSettingsActivity.ID_MENTION_BY_NAME, new Opt("mentionByName", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_SEND_AS, new Opt("hideSendAs", false));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_LINK_PREVIEW_BY_DEFAULT, new Opt("disableLinkPreviewByDefault", false));
        OPTS.put(ForkSettingsActivity.ID_EXTERNAL_SHARE_SILENT_BY_DEFAULT, new Opt("externalShareSilentByDefault", false));
        OPTS.put(ForkSettingsActivity.ID_DELETE_ALL_UNPINNED, new Opt("addItemToDeleteAllUnpinnedMessages", false));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_SLIDE_TO_NEXT_CHANNEL, new Opt("disableSlideToNextChannel", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_CHANNEL_MUTE_BUTTON, new Opt("hideChannelMuteButton", false));
        OPTS.put(ForkSettingsActivity.ID_FORMAT_WITH_SECONDS, new Opt("formatWithSeconds", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_AI_EDITOR, new Opt("hideAiEditor", false));
        OPTS.put(ForkSettingsActivity.ID_QUICK_REPEAT, new Opt("quickRepeatButton", false));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_QUICK_REACTION, new Opt("disableQuickReaction", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_MESSAGE_REACTIONS, new Opt("hideMessageReactions", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_SAVED_MESSAGES_TAGS, new Opt("hideSavedMessagesTags", false));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_LOCKED_ANIMATED_EMOJI, new Opt("disableLockedAnimatedEmoji", false));
        OPTS.put(ForkSettingsActivity.ID_CONFIRM_GIF_STICKER_SEND, new Opt("confirmGifStickerSend", false));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_MESSAGE_WIDGETS, new Opt("disableMessageWidgets", false));
        // Navigation drawer
        OPTS.put(ForkSettingsActivity.ID_HIDE_ALL_CHATS_TAB, new Opt("hideAllChatsTab", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_CONTACTS_TAB, new Opt("hideContactsTab", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_NEWS_TAB, new Opt("hideNewsTab", false));
        OPTS.put(ForkSettingsActivity.ID_HIDE_BOTTOM_BUTTON, new Opt("hideBottomButton", false));
        // Profile
        OPTS.put(ForkSettingsActivity.ID_HIDE_SENSITIVE_PHONE, new Opt("hideSensitivePhone", true));
        OPTS.put(ForkSettingsActivity.ID_HIDE_SENSITIVE_USERNAME, new Opt("hideSensitiveUsername", true));
        OPTS.put(ForkSettingsActivity.ID_HIDE_SENSITIVE_BIO, new Opt("hideSensitiveBio", true));
        OPTS.put(ForkSettingsActivity.ID_HIDE_SENSITIVE_ID, new Opt("hideSensitiveId", true));
        // Notifications
        OPTS.put(ForkSettingsActivity.ID_SHOW_NOTIFICATION_CONTENT, new Opt("showNotificationContent", false));
        OPTS.put(ForkSettingsActivity.ID_DROP_SCREENSHOT_CAPTION, new Opt("dropScreenshotCaption", true));
        // Privacy and Security
        OPTS.put(ForkSettingsActivity.ID_HIDE_SENSITIVE_DATA, new Opt("hideSensitiveData", false));
        OPTS.put(ForkSettingsActivity.ID_FORCE_BLOCK_SCREENSHOTS, new Opt("forceBlockScreenshots", false));
        // Downloads
        OPTS.put(ForkSettingsActivity.ID_SATELLITE_DATA_SAVING, new Opt("satelliteDataSaving", true));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_RECENT_FILES_ATTACHMENT, new Opt("disableRecentFilesAttachment", false));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_AUTOPLAY_NEXT_VOICE, new Opt("disableAutoplayNextVoice", false));
        OPTS.put(ForkSettingsActivity.ID_DISABLE_PLAY_VISIBLE_VIDEO_ON_VOLUME, new Opt("disablePlayVisibleVideoOnVolume", false));
        // Ads (Gold-only)
        OPTS.put(ID_GOLD_HIDE_SPONSORED, new Opt(PREF_HIDE_SPONSORED, false));
    }

    @Override
    public View createView(Context context) {
        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setTitle(PAGE_TITLES[page]);
        actionBar.setAllowOverlayTitle(true);
        if (AndroidUtilities.isTablet()) {
            actionBar.setOccupyStatusBar(false);
        }
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    onBackPressed(true);
                }
            }
        });

        fragmentView = new FrameLayout(context);
        fragmentView.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray));
        final FrameLayout frameLayout = (FrameLayout) fragmentView;

        listView = new UniversalRecyclerView(this, this::fillItems, this::onClick, null);
        listView.setGlowColor(Theme.getColor(Theme.key_avatar_backgroundActionBarBlue));
        frameLayout.addView(listView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT, Gravity.TOP | Gravity.LEFT));

        return fragmentView;
    }

    @Override
    public boolean onBackPressed(boolean invoked) {
        if (page != PAGE_MAIN) {
            openPage(PAGE_MAIN);
            return true;
        }
        return super.onBackPressed(invoked);
    }

    private void openPage(int newPage) {
        page = newPage;
        if (actionBar != null) {
            actionBar.setTitle(PAGE_TITLES[page]);
        }
        if (listView != null) {
            listView.scrollToPosition(0);
            listView.adapter.update(true);
        }
    }

    private void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        if (page == PAGE_MAIN) {
            fillMain(items);
        } else {
            fillSection(items);
        }
    }

    private void fillMain(ArrayList<UItem> items) {
        items.add(UItem.asHeader("Gold Settings"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_GENERAL, R.drawable.settings_fork, "General", "Hints, new message button, GIF and call controls"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_DIALOGS, R.drawable.settings_chat, "Dialogs", "Chat list, pinned chats, contacts and archive"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_STORIES, R.drawable.settings_channel, "Stories", "Stories in the archive"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_MESSAGES, R.drawable.settings_features, "Messages", "Forwarding, reactions, formatting and widgets"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_TOPICS, R.drawable.settings_group, "Topics", "Group topics"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_DRAWER, R.drawable.settings_folders, "Navigation drawer", "Tabs, bottom bar and the news tab"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_PROFILE, R.drawable.settings_account, "Profile", "What your own profile shows"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_NOTIFICATIONS, R.drawable.settings_sounds, "Notifications", "Notification text and screenshot captions"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_PRIVACY, R.drawable.settings_privacy, "Privacy and Security", "Sensitive data, screenshots and hidden accounts"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_SHARED_MEDIA, R.drawable.settings_data, "Shared Media", "Media tabs"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_DOWNLOADS, R.drawable.settings_power, "Downloads", "Autoplay and recent files"));
        items.add(UItem.asSettingsCell(ID_SECTION_BASE + PAGE_ADS, R.drawable.settings_premium, "Ads", "Sponsored messages"));
        items.add(UItem.asShadow(null));

        items.add(UItem.asSettingsCell(ID_NAV_FORK_SETTINGS, R.drawable.settings_fork, "Full Fork Settings", "Language, icons, app title, voice and everything else"));
        items.add(UItem.asShadow(null));
    }

    private void fillSection(ArrayList<UItem> items) {
        switch (page) {
            case PAGE_GENERAL:
                items.add(UItem.asHeader("General"));
                add(items, ForkSettingsActivity.ID_HIDE_IN_APP_HINTS, "Hide in-app hints", "Hide the hint rows Telegram shows inside the app");
                add(items, ForkSettingsActivity.ID_SHOW_NEW_MESSAGE_BUTTON, "Show new message button", "Keep the floating compose button on the chat list");
                add(items, ForkSettingsActivity.ID_HIDE_GREETING_STICKERS, "Hide greeting stickers", "No greeting sticker in empty chats");
                add(items, ForkSettingsActivity.ID_GIF_PLAYBACK_CONTROLS, "GIF playback controls", "Show controls while a GIF plays");
                add(items, ForkSettingsActivity.ID_BLUETOOTH_CALL_CONTROLS, "Bluetooth call controls", "Answer and hang up from a Bluetooth headset");
                items.add(UItem.asShadow(null));
                break;

            case PAGE_DIALOGS:
                items.add(UItem.asHeader("Dialogs"));
                add(items, ForkSettingsActivity.ID_SYNC_PINS, "Sync pinned chats", "Keep pinned chats across accounts");
                add(items, ForkSettingsActivity.ID_UNMUTED_ON_TOP, "Unmuted chats on top", "Unmuted chats above muted ones");
                add(items, ForkSettingsActivity.ID_OPEN_ARCHIVE_ON_PULL, "Open archive on pull", "Pull the chat list down to open the archive");
                add(items, ForkSettingsActivity.ID_DISABLE_THUMBS_IN_DIALOG_LIST, "Hide chat list photos", "No preview pictures in the chat list");
                add(items, ForkSettingsActivity.ID_DISABLE_GLOBAL_SEARCH, "Hide global search", "Only search the current chat list");
                add(items, ForkSettingsActivity.ID_HIDE_CONTACTS_IN_DIALOGS, "Hide contacts in chat list", "Contacts you have not messaged stay out");
                add(items, ForkSettingsActivity.ID_ENABLE_LAST_SEEN_DOTS, "Last seen dots", "Show the online dot on avatars");
                items.add(UItem.asShadow(null));
                break;

            case PAGE_STORIES:
                items.add(UItem.asHeader("Stories"));
                add(items, ForkSettingsActivity.ID_HIDE_STORIES_IN_ARCHIVE, "Hide stories in archive", "Stories row hidden inside the archive");
                items.add(UItem.asShadow("Hiding the stories row on the main screen, and muting every story, come with the next build."));
                break;

            case PAGE_MESSAGES:
                items.add(UItem.asHeader("Messages"));
                add(items, ForkSettingsActivity.ID_REPLACE_FORWARD, "Replace forwarded header", "Swap the forwarded-from line for your own text");
                add(items, ForkSettingsActivity.ID_MENTION_BY_NAME, "Mention by name", "Mentions use names instead of usernames");
                add(items, ForkSettingsActivity.ID_HIDE_SEND_AS, "Hide send as", "No send-as row above the input field");
                add(items, ForkSettingsActivity.ID_DISABLE_LINK_PREVIEW_BY_DEFAULT, "No link previews", "Links are sent without a preview");
                add(items, ForkSettingsActivity.ID_EXTERNAL_SHARE_SILENT_BY_DEFAULT, "Share without sound", "Sharing from another app does not play a sound");
                add(items, ForkSettingsActivity.ID_DELETE_ALL_UNPINNED, "Delete all unpinned", "Add that entry to the delete menu");
                add(items, ForkSettingsActivity.ID_DISABLE_SLIDE_TO_NEXT_CHANNEL, "No slide between channels", "Stop the swipe that jumps to the next channel");
                add(items, ForkSettingsActivity.ID_HIDE_CHANNEL_MUTE_BUTTON, "Hide channel mute button", "No mute button in the channel bar");
                add(items, ForkSettingsActivity.ID_FORMAT_WITH_SECONDS, "Timestamps with seconds", "Show seconds in message times");
                add(items, ForkSettingsActivity.ID_HIDE_AI_EDITOR, "Hide AI editor", "No AI edit entry in the context menu");
                add(items, ForkSettingsActivity.ID_QUICK_REPEAT, "Quick repeat button", "Resend the last message with one tap");
                add(items, ForkSettingsActivity.ID_DISABLE_QUICK_REACTION, "No quick reaction", "Double tap does not react");
                add(items, ForkSettingsActivity.ID_HIDE_MESSAGE_REACTIONS, "Hide reactions", "Reactions are not drawn under messages");
                add(items, ForkSettingsActivity.ID_HIDE_SAVED_MESSAGES_TAGS, "Hide Saved Messages tags", "No tag chips in Saved Messages");
                add(items, ForkSettingsActivity.ID_DISABLE_LOCKED_ANIMATED_EMOJI, "Still emoji for locked content", "No animated emoji where it is locked");
                add(items, ForkSettingsActivity.ID_CONFIRM_GIF_STICKER_SEND, "Confirm GIF send", "Ask before sending a GIF or sticker");
                add(items, ForkSettingsActivity.ID_DISABLE_MESSAGE_WIDGETS, "Disable message widgets", "No link, poll or mini-app widgets under messages");
                items.add(UItem.asShadow(null));
                break;

            case PAGE_TOPICS:
                items.add(UItem.asHeader("Topics"));
                items.add(UItem.asShadow("Topics settings are not written yet. This page will hold topic tabs, a compact topic list and hiding the general topic."));
                break;

            case PAGE_DRAWER:
                items.add(UItem.asHeader("Navigation drawer"));
                add(items, ForkSettingsActivity.ID_HIDE_ALL_CHATS_TAB, "Hide All chats tab", "Folder tabs without the All chats tab");
                add(items, ForkSettingsActivity.ID_HIDE_CONTACTS_TAB, "Hide contacts tab", "No contacts tab in the bottom bar");
                add(items, ForkSettingsActivity.ID_HIDE_NEWS_TAB, "Hide news tab", "No news tab in the bottom bar");
                add(items, ForkSettingsActivity.ID_HIDE_BOTTOM_BUTTON, "Hide bottom bar", "Hide the whole bottom bar");
                items.add(UItem.asShadow(null));
                break;

            case PAGE_PROFILE:
                items.add(UItem.asHeader("Profile"));
                add(items, ForkSettingsActivity.ID_HIDE_SENSITIVE_PHONE, "Hide phone number", "Blur your phone number on your own profile");
                add(items, ForkSettingsActivity.ID_HIDE_SENSITIVE_USERNAME, "Hide username", "Blur your username on your own profile");
                add(items, ForkSettingsActivity.ID_HIDE_SENSITIVE_BIO, "Hide bio", "Blur your bio on your own profile");
                add(items, ForkSettingsActivity.ID_HIDE_SENSITIVE_ID, "Hide ID", "Blur your numeric ID on your own profile");
                items.add(UItem.asShadow("These four only take effect once Hide sensitive data is on, in Privacy and Security. Avatar corners and the app icon move here in the next build."));
                break;

            case PAGE_NOTIFICATIONS:
                items.add(UItem.asHeader("Notifications"));
                add(items, ForkSettingsActivity.ID_SHOW_NOTIFICATION_CONTENT, "Show notification content", "Show message text on the lock screen");
                add(items, ForkSettingsActivity.ID_DROP_SCREENSHOT_CAPTION, "Drop screenshot caption", "No caption line on screenshot notifications");
                items.add(UItem.asShadow(null));
                break;

            case PAGE_PRIVACY:
                items.add(UItem.asHeader("Privacy and Security"));
                add(items, ForkSettingsActivity.ID_HIDE_SENSITIVE_DATA, "Hide sensitive data", "Blur private fields across the app");
                add(items, ForkSettingsActivity.ID_FORCE_BLOCK_SCREENSHOTS, "Block screenshots", "Stop screenshots and screen recording");
                items.add(UItem.asSettingsCell(ID_NAV_HIDDEN_ACCOUNTS, R.drawable.settings_privacy, "Hidden accounts", "Accounts hidden behind a lock"));
                items.add(UItem.asShadow("The fingerprint lock for this settings screen is in Full Fork Settings, under Fork Settings Lock."));
                break;

            case PAGE_SHARED_MEDIA:
                items.add(UItem.asHeader("Shared Media"));
                items.add(UItem.asShadow("Shared media settings are not written yet. This page will hold which tabs appear, and hiding empty ones."));
                break;

            case PAGE_DOWNLOADS:
                items.add(UItem.asHeader("Downloads"));
                add(items, ForkSettingsActivity.ID_SATELLITE_DATA_SAVING, "Save data on satellite", "Lower quality media on a satellite connection");
                add(items, ForkSettingsActivity.ID_DISABLE_RECENT_FILES_ATTACHMENT, "No recent files row", "Hide recent files when attaching a document");
                add(items, ForkSettingsActivity.ID_DISABLE_AUTOPLAY_NEXT_VOICE, "No next voice autoplay", "Voice messages do not chain");
                add(items, ForkSettingsActivity.ID_DISABLE_PLAY_VISIBLE_VIDEO_ON_VOLUME, "Volume keys stay quiet", "Volume keys do not start the visible video");
                items.add(UItem.asShadow(null));
                break;

            case PAGE_ADS:
                items.add(UItem.asHeader("Ads"));
                add(items, ID_GOLD_HIDE_SPONSORED, "Hide sponsored messages", "The app stops asking for sponsored posts, so none are drawn in channels");
                items.add(UItem.asShadow("This only hides them on this device. It does not change your account on Telegram's side."));
                break;
        }
    }

    private void add(ArrayList<UItem> items, int id, CharSequence title, CharSequence info) {
        final Opt opt = OPTS.get(id);
        final boolean checked = opt != null && pref(opt.key, opt.byDefault);
        items.add(UItem.asButtonCheck(id, title, info).setChecked(checked).setMultiline(info != null));
    }

    private void onClick(UItem item, View view, int position, float x, float y) {
        final int id = item.id;

        if (id > ID_SECTION_BASE && id < ID_SECTION_BASE + PAGE_TITLES.length) {
            openPage(id - ID_SECTION_BASE);
            return;
        }
        if (id == ID_NAV_FORK_SETTINGS) {
            presentFragment(new ForkSettingsActivity());
            return;
        }
        if (id == ID_NAV_HIDDEN_ACCOUNTS) {
            presentFragment(new HiddenAccountsActivity());
            return;
        }

        final Opt opt = OPTS.get(id);
        if (opt == null) {
            return;
        }
        final boolean value = !item.checked;
        item.checked = value;
        prefs().edit().putBoolean(opt.key, value).commit();
        setCellChecked(view, value);
        ForkSettings.applyEffect(currentAccount, opt.key, value);
    }
}
