package com.example.lab4

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {
    private lateinit var chatRecyclerView: RecyclerView
    private lateinit var chatAdapter: ChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        chatRecyclerView = findViewById(R.id.chatRecyclerView)
        chatAdapter = ChatAdapter(messages)
        val layoutManager = LinearLayoutManager(this).apply {
            reverseLayout = true
            stackFromEnd = true
        }
        chatRecyclerView.layoutManager = layoutManager
        chatRecyclerView.adapter = chatAdapter
        chatRecyclerView.smoothScrollToPosition(0)
    }
}

data class ChatMessage(
    val text: String,
    val additionalText: String? = null,
    val reactions: Map<String, Int>,
    val imageUrl: String? = null
)

data class PollMessage(
    val pollQuestion: String,
    val options: List<String>,
    val totalVotes: Int
)

class ChatAdapter(private val messages: List<Any>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemViewType(position: Int): Int {
        return when {
            messages[position] is PollMessage -> 3 // Poll message
            (messages[position] as? ChatMessage)?.imageUrl != null -> 2 // Image message
            else -> 1 // Text message
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            1 -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_text_message, parent, false)
                TextMessageViewHolder(view)
            }
            2 -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_image_message, parent, false)
                ImageMessageViewHolder(view)
            }
            3 -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_poll_message, parent, false)
                PollMessageViewHolder(view)
            }
            else -> error("View type should be either 1, 2, or 3")
        }
    }


    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val message = messages[position]
        when (holder) {
            is TextMessageViewHolder -> holder.bind(message as ChatMessage)
            is ImageMessageViewHolder -> holder.bind(message as ChatMessage)
            is PollMessageViewHolder -> holder.bind(message as PollMessage)
        }
    }

    override fun getItemCount() : Int {
        return messages.size
    }


    inner class TextMessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val mainText: TextView = view.findViewById(R.id.mainText)
        private val additionalText: TextView = view.findViewById(R.id.additionalText)
        private val reactionsContainer: TextView = view.findViewById(R.id.reactionsContainer)

        fun bind(message: ChatMessage) {
            mainText.text = message.text
            additionalText.text = message.additionalText
            additionalText.visibility = if (message.additionalText != null) View.VISIBLE else View.GONE
            reactionsContainer.text = message.reactions.entries.joinToString(" ") { "${it.key} ${it.value}" }
        }
    }

    inner class PollMessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val pollQuestion: TextView = view.findViewById(R.id.pollQuestion)
        private val option1: TextView = view.findViewById(R.id.option1)
        private val option2: TextView = view.findViewById(R.id.option2)
        private val option3: TextView = view.findViewById(R.id.option3)
        private val totalVotes: TextView = view.findViewById(R.id.totalVotes)

        fun bind(pollMessage: PollMessage) {
            pollQuestion.text = pollMessage.pollQuestion
            option1.text = pollMessage.options[0]
            option2.text = pollMessage.options[1]
            option3.text = pollMessage.options[2]
            totalVotes.text = "Total votes: ${pollMessage.totalVotes}"
        }
    }

    inner class ImageMessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val messageText: TextView = view.findViewById(R.id.messageText)
        private val additionalText: TextView = view.findViewById(R.id.additionalText)
        private val messageImage: ImageView = view.findViewById(R.id.messageImage)
        private val reactionsContainer: TextView = view.findViewById(R.id.reactionsContainer)

        fun bind(message: ChatMessage) {
            messageText.text = message.text
            additionalText.text = message.additionalText

            Glide.with(messageText.context)
                .load(message.imageUrl)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_foreground)
                .into(messageImage)

            reactionsContainer.text = message.reactions.entries.joinToString(" ") { "${it.key} ${it.value}" }
        }
    }
}

val messages = listOf(
    PollMessage(
        pollQuestion = "Takskı yazmaq rahat idi?",
        options = listOf("Çox🤩", "Belə də😐", "Qətiyyən💀"),
        totalVotes = 10
    ),
    ChatMessage(
        "Burada sizin reklamınız ola bilərdi.",
        "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum.\n",
        mapOf(
            "😁" to 57,
            "👍" to 16,
            "👻" to 7,
            "👾" to 5,
            "⚡" to 3,
            "❤️" to 3,
            "✍️" to 2,
            "👀" to 1
        )
    ),
    ChatMessage(
        "Nuclear War Is Bad For Kittens",
        "Won't somebody please think of the kittens?\n",
        mapOf(
            "🔥" to 56,
            "👀" to 22,
            "👍" to 6,
            "✍️" to 3,
            "⚡" to 1,
            "❤️" to 1,
            "🆒" to 1
        ),
        imageUrl = "https://pbs.twimg.com/media/F3MPcSjWIAEGD_s.jpg:large"
    )
)