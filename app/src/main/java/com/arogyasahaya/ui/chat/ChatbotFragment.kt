package com.arogyasahaya.ui.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.arogyasahaya.databinding.FragmentChatbotBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ChatbotFragment : Fragment() {

    private var _binding: FragmentChatbotBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ChatAdapter
    private val messages = mutableListOf<ChatMessage>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatbotBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ChatAdapter()
        binding.rvChat.layoutManager = LinearLayoutManager(requireContext())
        binding.rvChat.adapter = adapter

        // Welcome message
        addBotMessage("Namaste! 🙏 I am your Arogya Assistant.\n\nI can provide information on many health topics including:\n• Fever, Cough & Cold\n• Stomach Pain & Acidity\n• BP & Diabetes\n• Skin Rashes & Allergies\n• Joint & Muscle Pain\n• Dengue & Malaria\n• Eye & Ear care\n• First Aid\n\nHow can I help you today?")

        binding.btnSend.setOnClickListener {
            val text = binding.etMessage.text.toString().trim()
            if (text.isNotEmpty()) {
                addUserMessage(text)
                binding.etMessage.text.clear()
                processUserMessage(text)
            }
        }
    }

    private fun addUserMessage(text: String) {
        val msg = ChatMessage(text, true)
        messages.add(msg)
        adapter.submitList(messages.toList())
        binding.rvChat.smoothScrollToPosition(messages.size - 1)
    }

    private fun addBotMessage(text: String) {
        val msg = ChatMessage(text, false)
        messages.add(msg)
        adapter.submitList(messages.toList())
        binding.rvChat.smoothScrollToPosition(messages.size - 1)
    }

    private fun processUserMessage(text: String) {
        val lowerText = text.lowercase()
        val response = when {
            lowerText.contains("fever") -> {
                "🌡️ **Fever (Pyrexia)**\n\n" +
                "• **Common Medicine:** Paracetamol (Dolo 650, Crocin) is standard for reducing fever.\n" +
                "• **Dosage:** 1 tablet every 6 hours as needed. Do not exceed 4g (6-7 tablets of 500mg) in 24 hours.\n" +
                "• **When to take:** Best taken after food to avoid stomach irritation.\n" +
                "• **Tips:** Stay hydrated, get plenty of rest, and use a damp cloth on the forehead for cooling.\n" +
                "• **Warning:** Seek medical help if fever > 103°F, lasts > 3 days, or is accompanied by a severe headache/stiff neck."
            }
            lowerText.contains("cough") || lowerText.contains("cold") -> {
                "🤧 **Cough & Common Cold**\n\n" +
                "• **Dry Cough:** Lozenges or cough suppressants (like Dextromethorphan) can help.\n" +
                "• **Wet/Productive Cough:** Expectorants (like Guaifenesin) help clear mucus.\n" +
                "• **Common Cold:** Cetirizine (10mg once daily) can help with runny nose and sneezing.\n" +
                "• **Home Remedy:** Saltwater gargles and steam inhalation 2-3 times a day are very effective.\n" +
                "• **Note:** Most colds are viral and do NOT need antibiotics."
            }
            lowerText.contains("headache") || lowerText.contains("migraine") -> {
                "🤕 **Headache**\n\n" +
                "• **Tension Headache:** Paracetamol or Ibuprofen usually helps. Rest in a dark, quiet room.\n" +
                "• **Migraine:** Identified by pulsing pain on one side. Consult a doctor for specific triptan medications.\n" +
                "• **Triggers:** Dehydration, lack of sleep, or eye strain. Drink water and take a break from screens."
            }
            lowerText.contains("stomach") || lowerText.contains("diarrhea") || lowerText.contains("loose motion") -> {
                "🤢 **Stomach Issues / Diarrhea**\n\n" +
                "• **Diarrhea:** The most important thing is hydration. Use ORS (Oral Rehydration Salts) after every loose motion.\n" +
                "• **Acidity/Gas:** Antacids (like Digene or Pantoprazole 40mg before breakfast) can provide relief.\n" +
                "• **Diet:** Follow the BRAT diet (Bananas, Rice, Applesauce, Toast). Avoid spicy and oily foods."
            }
            lowerText.contains("pressure") || lowerText.contains("hypertension") || lowerText.contains("bp") -> {
                "❤️ **Blood Pressure (BP)**\n\n" +
                "• **Normal Range:** 120/80 mmHg.\n" +
                "• **Management:** Reduce salt intake, exercise regularly, and manage stress.\n" +
                "• **Medicines:** BP medicines (like Amlodipine or Telmisartan) MUST be taken only as prescribed by a doctor. Never skip doses."
            }
            lowerText.contains("sugar") || lowerText.contains("diabetes") -> {
                "🩸 **Diabetes / High Blood Sugar**\n\n" +
                "• **Symptoms:** Excessive thirst, frequent urination, and unexplained weight loss.\n" +
                "• **Care:** Regular monitoring of blood glucose is vital. Maintain a low-sugar, high-fiber diet.\n" +
                "• **Warning:** If you feel dizzy, sweaty, or shaky, your sugar might be too low (hypoglycemia). Consume something sugary immediately."
            }
            lowerText.contains("skin") || lowerText.contains("rash") || lowerText.contains("itch") || lowerText.contains("allergy") -> {
                "✨ **Skin & Allergies**\n\n" +
                "• **Itching/Rashes:** Calamine lotion can soothe the skin. Cetirizine (10mg) helps if it's an allergic reaction.\n" +
                "• **Fungal Infection:** Keep the area dry. Use anti-fungal powders or creams (like Clotrimazole).\n" +
                "• **Sunburn:** Apply aloe vera and stay out of the sun.\n" +
                "• **Note:** If a rash spreads quickly or causes breathing difficulty, seek emergency care immediately."
            }
            lowerText.contains("pain") || lowerText.contains("back") || lowerText.contains("joint") || lowerText.contains("muscle") -> {
                "💪 **Joint & Muscle Pain**\n\n" +
                "• **General Pain:** Ibuprofen or Naproxen can help reduce inflammation and pain.\n" +
                "• **Back Pain:** Maintain good posture. Light stretching and a firm mattress often help. Avoid heavy lifting.\n" +
                "• **Joint Pain/Arthritis:** Keep joints moving with low-impact exercise like walking. Warm compresses can relieve stiffness.\n" +
                "• **Topical relief:** Pain relief gels (containing Diclofenac) are effective for localized pain."
            }
            lowerText.contains("dengue") || lowerText.contains("malaria") || lowerText.contains("mosquito") -> {
                "🦟 **Dengue & Malaria**\n\n" +
                "• **Dengue:** Watch for high fever, severe headache, and pain behind the eyes. Stay extremely hydrated. Avoid Aspirin or Ibuprofen (use only Paracetamol).\n" +
                "• **Malaria:** Characterized by high fever with shivering (chills) and sweating. Requires blood test and specific anti-malarial treatment.\n" +
                "• **Prevention:** Use mosquito nets, repellents, and wear long sleeves. Ensure no stagnant water around your home."
            }
            lowerText.contains("eye") || lowerText.contains("ear") -> {
                "👁️👂 **Eye & Ear Care**\n\n" +
                "• **Eye Redness (Conjunctivitis):** Wash eyes with clean water. Avoid touching or rubbing. Use lubricating eye drops. Consult a doctor for antibiotic drops if there's discharge.\n" +
                "• **Earache:** Do NOT put oil or sharp objects in the ear. A warm compress outside the ear may help. See a doctor if there's hearing loss or fluid drainage."
            }
            lowerText.contains("breath") || lowerText.contains("asthma") || lowerText.contains("chest") -> {
                "🫁 **Respiratory / Breathing**\n\n" +
                "• **Asthma:** Always keep your rescue inhaler (Salbutamol) handy. Avoid triggers like dust, smoke, or pollen.\n" +
                "• **Shortness of Breath:** If sudden and severe, sit upright and try to remain calm. Seek immediate medical help if it's accompanied by chest pain."
            }
            lowerText.contains("weakness") || lowerText.contains("anemia") || lowerText.contains("iron") -> {
                "🥗 **Weakness & Nutrition**\n\n" +
                "• **Anemia:** Common symptoms include tiredness and pale skin. Eat iron-rich foods like spinach, beetroot, jaggery, and lentils.\n" +
                "• **General Weakness:** Ensure you are drinking 2-3 liters of water and getting 7-8 hours of sleep. Check for vitamin deficiencies (B12 and D3 are common)."
            }
            lowerText.contains("urine") || lowerText.contains("uti") || lowerText.contains("burning") -> {
                "💧 **Urinary Health / UTI**\n\n" +
                "• **UTI:** Burning sensation during urination or frequent urge to pee. \n" +
                "• **Action:** Drink plenty of water and cranberry juice. Avoid caffeine and spicy foods. Most UTIs require a course of antibiotics from a doctor."
            }
            lowerText.contains("sleep") || lowerText.contains("stress") || lowerText.contains("anxiety") -> {
                "🧘 **Mental Well-being & Sleep**\n\n" +
                "• **Sleep:** Maintain a consistent sleep schedule. Avoid screens 1 hour before bed.\n" +
                "• **Stress:** Try deep breathing exercises or meditation for 5-10 minutes daily. Physical activity also helps reduce stress hormones."
            }
            lowerText.contains("tooth") || lowerText.contains("dental") || lowerText.contains("mouth") -> {
                "🦷 **Dental & Mouth Care**\n\n" +
                "• **Toothache:** Rinse with warm salt water. Clove oil can provide temporary relief. Avoid very cold or hot food.\n" +
                "• **Mouth Ulcers:** Apply a numbing gel or honey. Avoid spicy food. Often caused by B-complex deficiency.\n" +
                "• **Prevention:** Brush twice a day and floss regularly."
            }
            lowerText.contains("heart") || lowerText.contains("cholesterol") -> {
                "🫀 **Heart Health**\n\n" +
                "• **Cholesterol:** Limit saturated fats and fried foods. Eat more oats, nuts, and fatty fish.\n" +
                "• **Heart Attack Signs:** Sudden chest pain/pressure, sweating, and pain radiating to the left arm or jaw. If these occur, use the SOS button immediately."
            }
            lowerText.contains("injury") || lowerText.contains("cut") || lowerText.contains("wound") -> {
                "🩹 **First Aid for Injuries**\n\n" +
                "• **Cuts/Scrapes:** Wash with clean water, apply an antiseptic (like Betadine), and cover with a bandage.\n" +
                "• **Minor Burns:** Hold under cool running water for 10-15 mins. Do NOT use ice or butter. Apply aloe vera or a burn cream.\n" +
                "• **Sprains:** Use R.I.C.E - Rest, Ice, Compression, Elevation."
            }
            lowerText.contains("medicine") || lowerText.contains("tablet") -> {
                "💊 **General Medicine Info**\n\n" +
                "I can provide info on: \n" +
                "• Paracetamol (Fever/Pain)\n" +
                "• Cetirizine (Allergies/Cold)\n" +
                "• ORS (Dehydration)\n" +
                "• Antacids (Acidity)\n" +
                "\nWhich one would you like to know more about? Always check the expiry date before use."
            }
            lowerText.contains("hello") || lowerText.contains("hi") || lowerText.contains("hey") -> {
                "Namaste! 🙏 I'm your health assistant. You can ask me about:\n" +
                "• Common illnesses (Fever, Cold, Headache)\n" +
                "• Chronic conditions (BP, Diabetes)\n" +
                "• First aid for injuries\n" +
                "• Medicine dosages and timing"
            }
            else -> {
                "I'm here to help with information on common health issues like fever, cough, stomach pain, BP, or first aid. \n\n" +
                "Could you please tell me more about what's bothering you? For emergencies, please call your doctor or use the SOS button."
            }
        }
        
        binding.root.postDelayed({
            addBotMessage(response)
        }, 500)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
