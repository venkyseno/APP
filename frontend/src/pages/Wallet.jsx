import { useEffect, useState } from "react"
import { getWallet } from "../api/api"

export default function Wallet() {
  const [wallet, setWallet] = useState(null)

  useEffect(() => {
    getWallet(101).then(setWallet)
  }, [])

  return (
    <div className="p-4">
      <h2 className="text-xl font-semibold">Wallet</h2>
      <p className="mt-2 text-lg">
        Cashback Balance: ₹{wallet?.balance}
      </p>
    </div>
  )
}
