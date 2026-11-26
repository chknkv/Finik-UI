import UIKit
import SwiftUI
import FinikCatalog

struct ComposeView: UIViewControllerRepresentable {
    @Binding var appearance: ColorScheme?

    func makeUIViewController(context: Self.Context) -> UIViewController {
        MainViewControllerKt.MainViewController { isDark in
            appearance = isDark.map { $0.boolValue ? .dark : .light }
        }
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Self.Context) {}
}

struct ContentView: View {
    @State private var appearance: ColorScheme?

    var body: some View {
        ComposeView(appearance: $appearance)
            .ignoresSafeArea()
            .preferredColorScheme(appearance)
    }
}
