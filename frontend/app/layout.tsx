import type { Metadata } from "next"
import { Montserrat } from "next/font/google"
import "./globals.css"

const montserrat = Montserrat({
	subsets: ["latin"],
})

export const metadata: Metadata = {
	title: "OUR Bank",
	description: "A virtual ATM implementation to understand how banking works",
}

export default function RootLayout({ children }: LayoutProps<"/">) {
	return (
		<html lang="en" className={`${montserrat.className} antialiased`}>
			<body>
				<main className="flex min-h-dvh flex-col bg-white text-slate-900">{children}</main>
			</body>
		</html>
	)
}