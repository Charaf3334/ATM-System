interface PinInputProps
{
	className: string
	value: string
	onChange: (value: string) => void
}

export default function PinInput({ className, value, onChange }: PinInputProps) {
	return (
		<span className="relative block">
			<input
				type="password"
				name="pin"
				inputMode="numeric"
				autoComplete="off"
				placeholder="4 digits"
				value={value}
				className={`${className} text-transparent caret-transparent selection:text-transparent`}
				onChange={(event) => onChange(event.target.value)}
			/>
			<span
				aria-hidden="true"
				className="pointer-events-none absolute inset-y-0 left-5 flex items-center pt-2 font-mono text-3xl tracking-[0.3em]"
			>
				{"*".repeat(value.length)}
			</span>
		</span>
	)
}