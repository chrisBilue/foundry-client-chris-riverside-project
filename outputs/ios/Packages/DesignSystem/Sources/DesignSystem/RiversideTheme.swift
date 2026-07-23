import SwiftUI

private struct RiversideColorsKey: EnvironmentKey {
    static let defaultValue = lightRiversideColors
}

extension EnvironmentValues {
    /// The active token set, installed by `RiversideTheme` and read by `RiversideTokens.color(_:)`.
    public var riversideColors: RiversideColorTokens {
        get { self[RiversideColorsKey.self] }
        set { self[RiversideColorsKey.self] = newValue }
    }
}

/// Installs the light/dark token set into the environment so `RiversideTokens` can resolve
/// fixture token strings against it. Follows system dark mode, same as the Android build.
public struct RiversideTheme<Content: View>: View {
    @Environment(\.colorScheme) private var colorScheme
    private let content: Content

    public init(@ViewBuilder content: () -> Content) {
        self.content = content()
    }

    public var body: some View {
        content
            .environment(\.riversideColors, colorScheme == .dark ? darkRiversideColors : lightRiversideColors)
            .tint(colorScheme == .dark ? darkRiversideColors.primary : lightRiversideColors.primary)
    }
}
