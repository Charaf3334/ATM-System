export default function Logo({ className }: { className?: string }) {
	return (
		<svg
			className={className}
			viewBox="-265 135 1137 242"
			width="600"
			height="128"
			xmlns="http://www.w3.org/2000/svg"
			role="img"
			aria-label="OUR Bank"
		>
			<g
				fill="currentColor"
				fontFamily="inherit"
				fontSize="130"
				fontWeight="900"
				dominantBaseline="central"
			>
				<text x="35" y="256" textAnchor="end" textLength="280" lengthAdjust="spacingAndGlyphs">
					OUR
				</text>
				<text x="477" y="256" textAnchor="start" textLength="375" lengthAdjust="spacingAndGlyphs">
					BANK
				</text>
			</g>

			<g transform="rotate(90 256 256)">
				<path
					d="M155 75 L343 192 C350 197 349 206 340 212 L269 256 L155 186 Z"
					fill="#F1AA16"
				/>
				<path
					d="M343 192 C352 197 356 207 356 218 V292 C356 306 350 316 339 323 L155 437 V326 L340 212 C349 206 350 197 343 192 Z"
					fill="#00ADEE"
				/>
			</g>
		</svg>
	);
}