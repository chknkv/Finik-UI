# Changelog

## [Unreleased]

### Added

- `FinikLoader` shows a rotating accent arc for indeterminate progress. Choose `SMALL` (16 dp), `MEDIUM` (24 dp, default), or `LARGE` (36 dp). An optional caption below the ring defaults to two lines. Set `maxLines` to change the limit. Customize the ring and caption through `FinikComponentStyles.loader` or `FinikLoaderDefaults.style(config.size).copy(...)` for one instance.
- `FinikSnackbar` displays a message with an optional icon, subtitle, action and close button. When space is tight, the controls move below the text. Customize individual messages or set `FinikComponentStyles.snackbar` for a subtree.
- `FinikSnackbarHost` shows one message at a time in the order received, above system bars and the keyboard. `FinikSnackbarHostState.show()` returns `ACTION_PERFORMED`, `DISMISSED` or `TIMEOUT`. Short and long messages stay visible for 4 and 10 seconds by default, subject to accessibility settings. Use `FinikComponentStyles.snackbarHost` to customize placement and message styling.
- `FinikIcon` displays a caller-provided painter with an optional shaped background. Choose from five sizes, seven tones and three background shapes. Use `FinikIconConfig.Tone.ORIGINAL` to preserve image colors. Customize the style per instance or through `FinikComponentStyles.icon`. A hidden background takes up no space.
- `ColorTokens.SuccessForeground` and `ColorTokens.SuccessTint` let themes style successful outcomes independently of the brand accent.
- `FinikSurface` wraps arbitrary Compose content with a customizable fill, outline, shape and padding. Use `FinikComponentStyles.surface` to customize a subtree. A visible outline reserves space by default. Set `FinikSurfaceConfig(reserveOutlineSpace = false)` to draw it over the content.
- `FinikDivider` separates items with a full-width horizontal line by default. Use `widthFraction` to shorten it and `alignment` to position it at the start, center, or end. Start and end mirror in RTL layouts. Customize color and thickness per instance or through `FinikComponentStyles.divider`.
- `FinikCellConfig.label` accepts an optional `FinikLabelConfig` to show a status, counter, or dot before the chevron or at the end of the row when the chevron is hidden.

### Changed

- Under `FinikTheme`, clickable `FinikCell` rows (including those in `FinikCellGroup`) and unselected `FinikSegmentedControl` options now show a bounded ripple on quick taps and long presses. Pressing the selected option again produces no ripple, callback, or haptic feedback.
  - The ripple uses `ColorTokens.TextPrimary` at 10% opacity by default and respects explicit `ColorTokens.PressedOverlay` and `LocalIndication` overrides. The library now depends on Compose `material-ripple`.
- In light mode, `ColorTokens.Surface` changed from `#EAE9E9` to `#FBFAFA`. This makes `FinikSurface` and `FinikCellGroup` lighter than the screen background. `ColorTokens.Background` and the dark palette are unchanged.
- Default line heights decreased from `21.sp` to `16.8.sp` for `TextStyles.TitleSmall` and from `20.5.sp` to `16.4.sp` for `TextStyles.BodySmall`. Font sizes are unchanged. To keep the previous line heights, override these styles through the `textStyles` parameter of `FinikTheme`.
- `FinikCell` uses `FinikIcon` for its leading image. The cell's existing style still controls the image and badge.
- `FinikCell` now uses `FinikDivider` for its bottom line. The existing `divider`, `dividerColor`, and `dividerThickness` settings still apply.
- `FinikCellGroup` now uses one `FinikSurface` for the background, shape, and outline. The outline adds no padding, and dividers appear only between rows. Setting `outlineWidth = 0.dp` now hides the outline.
- The new `label` parameter precedes `showChevron` in `FinikCellConfig`. If you passed `showChevron` positionally, use named arguments from `showChevron` onward.

## [0.2.0]

### Added

- `FinikLabel` displays a dot, text, or a counter in four tones, with tinted and outlined variants.
- `FinikCell` displays a static or clickable row with an optional subtitle, leading icon, and RTL-aware chevron.
- `FinikCellGroup` groups rows on a shared surface, preserves their identity by ID, and adds dividers only between rows.
- `FinikInfoBubble` shows an animated hint next to an anchor and adjusts its position near window edges.
- `FinikSegmentedControl` lets users select one of several equal-width options. Tapping the selected option again skips both `onSelectedChange` and haptic feedback.
- 77 public design tokens cover 20 colors, 29 sizes, and 28 text styles. Read them with `getThemedColor()`, `getSize()`, and `getTextStyle()`. Override individual values through `FinikTheme` using `colors`, `sizes`, and `textStyles`.
- `FinikComponentStyles` customizes component defaults for an entire app or a subtree. Pass an explicit `style` to override them for one instance.

### Changed

- `FinikTheme` follows the system appearance by default. Set `darkTheme` to `true` or `false` to force dark or light mode. Nested themes inherit the parent mode and any tokens they do not override.
- `FinikTheme` provides default press, focus, and hover feedback for Compose Foundation controls through `LocalIndication`.
- On Android, the root theme adjusts system bar icon contrast. Set `applySystemBarsAppearance = false` if your app manages it. On iOS, the host controls the status bar.

## [0.1.0]

- Initial Android and iOS library release with a minimal `FinikTheme` API.
