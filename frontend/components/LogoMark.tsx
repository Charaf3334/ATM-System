export default function LogoMark({ className }: { className?: string }) {
	return (
		<svg className={className} viewBox="75 155 362 201" aria-hidden="true">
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