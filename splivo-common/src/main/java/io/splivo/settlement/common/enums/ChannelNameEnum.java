package io.splivo.settlement.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * @author Cyborg
 * @since 2026/1/28 10:57
 */
@Getter
@RequiredArgsConstructor
public enum ChannelNameEnum {
    WXCMPAY001("WXCMPAY001", "微信");

    private final String channelName;

    private final String channelOrgName;

    public static String getChannelOrgName(String channelName) {
        for (ChannelNameEnum value : ChannelNameEnum.values()) {
            if (value.getChannelName().equals(channelName)) {
                return value.getChannelOrgName();
            }
        }
        return null;
    }
}