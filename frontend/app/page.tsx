"use client"

import { useEffect, useRef, useState } from "react"
import Banner from "@/components/Banner"
import CreditCard from "@/components/CreditCard"
import PinInput from "@/components/PinInput"
import { onlyDigits } from "@/helpers/helperFunctions"
import { inputClass } from "@/helpers/helperClassnames"

export default function Page() {

	const [cardNumber, setCardNumber] = useState<string>("")
	const [pin, setPin] = useState<string>("")
	const inputRef = useRef<HTMLInputElement>(null)

	useEffect(() => {
		inputRef.current?.focus()
	}, [])

	return (
		<>
			<Banner />
			<section className="mx-auto grid w-full max-w-6xl flex-1 items-center justify-items-center gap-12 px-6 py-10 lg:grid-cols-2">
				<form className="flex w-full max-w-md flex-col gap-6">
					<div className="text-center lg:text-left">
						<h1 className="text-4xl font-bold">Welcome</h1>
						<p className="mt-2 text-lg text-slate-600">Enter your card number and PIN</p>
					</div>
					<label className="flex flex-col gap-2 text-lg font-semibold">
						Card number
						<input
							ref={inputRef}
							type="text"
							name="cardNumber"
							inputMode="numeric"
							autoComplete="off"
							value={cardNumber}
							onChange={(event) => setCardNumber(onlyDigits(event.target.value, 16))}
							placeholder="16 digits"
							className={inputClass}
						/>
					</label>
					<label className="flex flex-col gap-2 text-lg font-semibold">
						PIN
						<PinInput
							className={inputClass}
							value={pin}
							onChange={(value) => setPin(onlyDigits(value, 4))}
						/>
					</label>
					<button
						type="button"
						className="rounded-xl bg-[#00ADEE] py-4 text-xl font-bold hover:bg-sky-400 cursor-pointer"
					>
						Continue
					</button>
				</form>
				<CreditCard cardNumber="9999482173051642" name="Muhammad" />
			</section>
			<footer className="flex flex-col items-center gap-3 border-t border-slate-200 px-6 py-5 sm:flex-row sm:justify-between">
				<p className="text-lg text-slate-600">No account yet?</p>
				<button
					type="button"
					className="rounded-xl border-2 border-slate-900 px-6 py-3 text-lg font-bold hover:bg-slate-100 cursor-pointer"
				>
					Open a new account
				</button>
			</footer>
		</>
	)
}