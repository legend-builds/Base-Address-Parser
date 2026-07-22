# ☕ Base Address Parser (Java)

A standalone Java utility designed to quickly validate and analyze hex-encoded EVM and Base network addresses utilizing fast, compiled regular expressions.

## 🛠️ Features
- **Regex Validation:** Instantly validates checksum formats and string lengths for L2 chains.
- **EVM Compatible:** Fully supports address structures for Base, Ethereum, and other EVM networks...

## 🚀 Quick Start

### Build & Run
Ensure you have Maven and JDK 17 installed on your system:
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.legend.Parser"
