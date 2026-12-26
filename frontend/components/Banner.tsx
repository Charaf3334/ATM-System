import Logo from "@/components/Logo"
import Link from "next/link"

export default function Banner() {
	return (
		<header className="flex justify-center border-b-4 border-[#F1AA16] px-6 py-6">
			<Link href="/">
				<Logo className="h-auto w-56 md:w-72" />
			</Link>
		</header>
	)
}