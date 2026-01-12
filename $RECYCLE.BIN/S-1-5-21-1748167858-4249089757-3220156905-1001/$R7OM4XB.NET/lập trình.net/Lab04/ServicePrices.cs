using System;
using System.Globalization;
using System.IO;
using System.Xml.Linq;

namespace Lab04
{
    internal sealed class ServicePrices
    {
        public decimal Clean { get; set; }
        public decimal Whitening { get; set; }
        public decimal XRay { get; set; }
        public decimal FillingUnit { get; set; }

        public static ServicePrices Default => new ServicePrices
        {
            Clean = 100000m,
            Whitening = 1200000m,
            XRay = 200000m,
            FillingUnit = 80000m,
        };

        public static ServicePrices Load(string filePath)
        {
            var ext = Path.GetExtension(filePath);

            if (!File.Exists(filePath))
            {
                if (string.Equals(ext, ".xml", StringComparison.OrdinalIgnoreCase))
                {
                    var legacyTxtPath = Path.ChangeExtension(filePath, ".txt");
                    if (File.Exists(legacyTxtPath))
                    {
                        var migrated = LoadFromText(legacyTxtPath);
                        migrated.Save(filePath);
                        return migrated;
                    }
                }

                var prices = Default;
                prices.Save(filePath);
                return prices;
            }

            if (string.Equals(ext, ".xml", StringComparison.OrdinalIgnoreCase))
            {
                return LoadFromXml(filePath);
            }

            return LoadFromText(filePath);
        }

        public void Save(string filePath)
        {
            var ext = Path.GetExtension(filePath);
            if (string.Equals(ext, ".xml", StringComparison.OrdinalIgnoreCase))
            {
                SaveToXml(filePath);
                return;
            }

            SaveToText(filePath);
        }

        private static ServicePrices LoadFromXml(string filePath)
        {
            var doc = XDocument.Load(filePath);
            var root = doc.Element("ServicePrices");
            if (root == null)
            {
                return Default;
            }

            var fallback = Default;
            return new ServicePrices
            {
                Clean = ReadDecimal(root, nameof(Clean), fallback.Clean),
                Whitening = ReadDecimal(root, nameof(Whitening), fallback.Whitening),
                XRay = ReadDecimal(root, nameof(XRay), fallback.XRay),
                FillingUnit = ReadDecimal(root, nameof(FillingUnit), fallback.FillingUnit),
            };
        }

        private void SaveToXml(string filePath)
        {
            var doc = new XDocument(
                new XElement("ServicePrices",
                    new XElement(nameof(Clean), Clean.ToString(CultureInfo.InvariantCulture)),
                    new XElement(nameof(Whitening), Whitening.ToString(CultureInfo.InvariantCulture)),
                    new XElement(nameof(XRay), XRay.ToString(CultureInfo.InvariantCulture)),
                    new XElement(nameof(FillingUnit), FillingUnit.ToString(CultureInfo.InvariantCulture))
                )
            );

            doc.Save(filePath);
        }

        private static decimal ReadDecimal(XElement root, string elementName, decimal fallback)
        {
            var el = root.Element(elementName);
            if (el == null)
            {
                return fallback;
            }

            if (decimal.TryParse(el.Value, NumberStyles.Number, CultureInfo.InvariantCulture, out var value))
            {
                return value;
            }

            return fallback;
        }

        private static ServicePrices LoadFromText(string filePath)
        {
            var dict = new System.Collections.Generic.Dictionary<string, decimal>(StringComparer.OrdinalIgnoreCase);
            foreach (var rawLine in File.ReadAllLines(filePath))
            {
                var line = rawLine?.Trim();
                if (string.IsNullOrWhiteSpace(line))
                {
                    continue;
                }

                var parts = line.Split(new[] { '=' }, 2);
                if (parts.Length != 2)
                {
                    continue;
                }

                var key = parts[0].Trim();
                var valueText = parts[1].Trim();

                if (decimal.TryParse(valueText, NumberStyles.Number, CultureInfo.InvariantCulture, out var value))
                {
                    dict[key] = value;
                }
            }

            var fallback = Default;
            return new ServicePrices
            {
                Clean = dict.TryGetValue(nameof(Clean), out var clean) ? clean : fallback.Clean,
                Whitening = dict.TryGetValue(nameof(Whitening), out var whitening) ? whitening : fallback.Whitening,
                XRay = dict.TryGetValue(nameof(XRay), out var xray) ? xray : fallback.XRay,
                FillingUnit = dict.TryGetValue(nameof(FillingUnit), out var fillingUnit) ? fillingUnit : fallback.FillingUnit,
            };
        }

        private void SaveToText(string filePath)
        {
            var lines = new[]
            {
                $"{nameof(Clean)}={Clean.ToString(CultureInfo.InvariantCulture)}",
                $"{nameof(Whitening)}={Whitening.ToString(CultureInfo.InvariantCulture)}",
                $"{nameof(XRay)}={XRay.ToString(CultureInfo.InvariantCulture)}",
                $"{nameof(FillingUnit)}={FillingUnit.ToString(CultureInfo.InvariantCulture)}",
            };

            File.WriteAllLines(filePath, lines);
        }
    }
}
