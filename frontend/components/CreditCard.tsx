import LogoMark from "@/components/LogoMark"

interface CreditCardProps
{
	cardNumber: string
	name: string
}

export default function CreditCard({ cardNumber, name }: CreditCardProps) {

	const formatted = cardNumber.replace(/(.{4})(?=.)/g, "$1 ")

	return (
		<div className="@container w-full max-w-md">
			<div className="flex aspect-[1.586] flex-col justify-between rounded-2xl bg-linear-to-br from-slate-800 to-slate-950 p-[7cqw] text-white shadow-2xl">
				<div className="flex items-start justify-between">
					<svg viewBox="0 0 50 38" aria-hidden="true" className="w-[13cqw]">
						<rect width="50" height="38" rx="6" fill="#d9b55b" />
						<path
							d="M0 13H16V25H0 M50 13H34V25H50 M16 0V38 M34 0V38"
							fill="none"
							stroke="#8a6d25"
							strokeWidth="1.5"
						/>
					</svg>
					<svg viewBox="0 0 24 24" aria-hidden="true" className="w-[8cqw]">
						<path
							d="M6 8.5a5 5 0 0 1 0 7 M10 6a9 9 0 0 1 0 12 M14 3.5a13 13 0 0 1 0 17"
							fill="none"
							stroke="currentColor"
							strokeWidth="1.8"
							strokeLinecap="round"
						/>
					</svg>
				</div>
				<p className="font-mono text-[6.5cqw] whitespace-nowrap">{formatted}</p>
				<div className="flex items-end justify-between gap-[4cqw]">
					<p className="min-w-0 truncate text-[4.5cqw] font-semibold tracking-widest uppercase">
						{name}
					</p>
					<LogoMark className="w-[22cqw] shrink-0" />
				</div>
			</div>
		</div>
	)
}