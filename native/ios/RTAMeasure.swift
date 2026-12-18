import SwiftUI
import Foundation

@main
struct RTAMeasure: App {
    var body: some Scene {
        WindowGroup { MeasureView() }
    }
}

struct MeasureView: View {
    @State private var input = ""
    @State private var inches = true

    private var result: String? {
        let cleaned = input.trimmingCharacters(in: .whitespacesAndNewlines)
            .replacingOccurrences(of: ",", with: ".")
        guard cleaned.range(of: #"^[0-9]+(\.[0-9]+)?$"#, options: .regularExpression) != nil,
              let value = Double(cleaned), value.isFinite, value > 0 else { return nil }
        let mm = inches ? value * 25.4 : value
        guard mm <= 10_000 else { return nil }
        return (inches ? mm : mm / 25.4).formatted(.number.precision(.fractionLength(0...2)))
    }

    var body: some View {
        NavigationStack {
            Form {
                Section("Convert a measurement") {
                    Picker("Input unit", selection: $inches) {
                        Text("Inches").tag(true)
                        Text("Millimeters").tag(false)
                    }
                    .pickerStyle(.segmented)
                    TextField("Measurement", text: $input).keyboardType(.decimalPad)
                    if let result {
                        LabeledContent("Converted measurement", value: result + (inches ? " mm" : " in"))
                    } else {
                        Text(input.isEmpty ? "Enter a measurement to convert." : "Use a positive decimal up to 10,000 mm or its equivalent.")
                            .foregroundStyle(.secondary)
                    }
                }
                Section("Before you order") {
                    Text("Measure at more than one point and note obstructions. This tool converts units only. Verify clearances and all dimensions before ordering.")
                }
            }
            .navigationTitle("RTA Measure")
        }
    }
}
