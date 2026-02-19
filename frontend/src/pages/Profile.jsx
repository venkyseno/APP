export default function Profile() {
  return (
    <div className="p-4 space-y-4">
      <div className="flex items-center justify-between">
        <div className="flex items-center gap-3">
          <div className="w-12 h-12 bg-gray-300 rounded-full"></div>
          <div>
            <p className="font-semibold">Venkatesh</p>
            <p className="text-sm text-gray-500">9999999999</p>
          </div>
        </div>
        <span>→</span>
      </div>

      <div className="divide-y bg-white rounded-xl shadow">
        {["Orders","Addresses","Wallet","Coupons","Notifications","Help"].map(item => (
          <div key={item} className="p-4 flex justify-between">
            <span>{item}</span>
            <span>→</span>
          </div>
        ))}
      </div>

      <button className="w-full bg-red-500 text-white p-3 rounded-xl">
        Sign Out
      </button>
    </div>
  )
}
