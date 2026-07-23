import SwiftUI
import SDUIEngine
import DesignSystem

struct TextRenderer: View {
    let spec: TextSpec
    @Environment(\.riversideColors) private var colors

    var body: some View {
        Text(spec.value)
            .font(RiversideTokens.font(spec.style))
            .foregroundStyle(RiversideTokens.color(spec.color, in: colors))
            .lineLimit(spec.maxLines)
            .truncationMode(.tail)
    }
}

struct HeadingRenderer: View {
    let spec: HeadingSpec
    @Environment(\.riversideColors) private var colors

    var body: some View {
        Text(spec.value)
            .font(RiversideTokens.font(spec.style))
            .foregroundStyle(RiversideTokens.color(spec.color, in: colors))
    }
}

struct IconRenderer: View {
    let spec: IconSpec
    @Environment(\.riversideColors) private var colors

    var body: some View {
        let size = RiversideTokens.iconSize(spec.size)
        let image = Image(systemName: RiversideAssets.symbolName(for: spec.asset))
            .resizable()
            .scaledToFit()
            .frame(width: size, height: size)

        Group {
            if let tint = spec.tint {
                image.foregroundStyle(RiversideTokens.color(tint, in: colors))
            } else {
                image
            }
        }
        .accessibilityHidden(true)
    }
}

struct SpacerRenderer: View {
    let spec: SpacerSpec

    var body: some View {
        let size = RiversideTokens.spacing(spec.size)
        Color.clear.frame(width: size, height: size)
    }
}

struct DividerRenderer: View {
    let spec: DividerSpec
    @Environment(\.riversideColors) private var colors

    var body: some View {
        Rectangle()
            .fill(RiversideTokens.color(spec.color, in: colors))
            .frame(height: 1)
    }
}
