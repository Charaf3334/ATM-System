export function onlyDigits(value: string, maxLength: number) {
	return value.replace(/\D/g, "").slice(0, maxLength)
}