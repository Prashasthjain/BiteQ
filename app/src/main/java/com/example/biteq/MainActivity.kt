
package com.example.flighter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// --------------------------------------------------
// DATA CLASSES
// --------------------------------------------------

data class Meal(
    val id: Int,
    val name: String,
    val description: String,
    val price: Int,
    val emoji: String,
    val category: String,
    val rating: Double,
    val ingredients: Map<String, Int>
)

data class MealOrder(
    val meal: Meal,
    val quantity: Int,
    val pickup: String
)

// --------------------------------------------------
// COLORS
// --------------------------------------------------

val darkGreen = Color(0xFF174D3A)
val lightGreen = Color(0xFFE8F5EE)
val orange = Color(0xFFFF9F43)
val backgroundColor = Color(0xFFF5F7F5)
val purple = Color(0xFF725AC1)
val lightOrange = Color(0xFFFFF0DF)
val darkBlue = Color(0xFF23395B)
val lightBlue = Color(0xFFEAF1FC)

// --------------------------------------------------
// FOOD MENU
// --------------------------------------------------

val mealList = listOf(

    // SOUTH INDIAN

    Meal(1, "Idli Sambar", "Soft idlis served with sambar and chutney", 35, "🥘", "South Indian", 4.5,
        mapOf("Rice (grams)" to 100, "Dal (grams)" to 40)),

    Meal(2, "Masala Dosa", "Crispy dosa with potato masala", 55, "🥞", "South Indian", 4.8,
        mapOf("Rice (grams)" to 150, "Potatoes (grams)" to 100)),

    Meal(3, "Plain Dosa", "Golden crispy dosa with chutney", 40, "🥞", "South Indian", 4.4,
        mapOf("Rice (grams)" to 150)),

    Meal(4, "Medu Vada", "Crispy South Indian vada", 30, "🍩", "South Indian", 4.3,
        mapOf("Urad Dal (grams)" to 80)),

    Meal(5, "Pongal", "Traditional rice and lentil pongal", 45, "🍚", "South Indian", 4.5,
        mapOf("Rice (grams)" to 150, "Dal (grams)" to 50)),

    Meal(6, "Veg Meals", "Rice, sambar, vegetables and curd", 60, "🍛", "South Indian", 4.7,
        mapOf("Rice (grams)" to 250, "Dal (grams)" to 80,
            "Vegetables (grams)" to 120, "Curd (ml)" to 100)),

    // NORTH INDIAN

    Meal(7, "Paneer Butter Masala", "Creamy paneer curry", 110, "🍲", "North Indian", 4.9,
        mapOf("Paneer (grams)" to 100, "Tomatoes (grams)" to 100, "Cream (ml)" to 30)),

    Meal(8, "Butter Naan", "Soft naan with butter", 35, "🫓", "North Indian", 4.6,
        mapOf("Flour (grams)" to 100, "Butter (grams)" to 10)),

    Meal(9, "Veg Biryani", "Aromatic rice with vegetables", 85, "🍛", "North Indian", 4.8,
        mapOf("Rice (grams)" to 200, "Vegetables (grams)" to 120)),

    Meal(10, "Paneer Rice", "Delicious rice with paneer", 75, "🍚", "North Indian", 4.6,
        mapOf("Rice (grams)" to 250, "Paneer (grams)" to 80)),

    Meal(11, "Veg Pulao", "Flavoured rice with fresh vegetables", 65, "🍚", "North Indian", 4.4,
        mapOf("Rice (grams)" to 200, "Vegetables (grams)" to 100)),

    Meal(12, "Chapati Meals", "Chapati, dal and vegetable curry", 50, "🫓", "North Indian", 4.5,
        mapOf("Flour (grams)" to 100, "Dal (grams)" to 100)),

    // FAST FOOD

    Meal(13, "Veg Cheese Pizza", "Cheesy pizza with vegetables", 120, "🍕", "Fast Food", 4.8,
        mapOf("Cheese (grams)" to 60, "Flour (grams)" to 100)),

    Meal(14, "Veg Burger", "Burger with vegetable patty", 70, "🍔", "Fast Food", 4.5,
        mapOf("Buns (pieces)" to 1, "Vegetables (grams)" to 60)),

    Meal(15, "French Fries", "Crispy salted potato fries", 60, "🍟", "Fast Food", 4.6,
        mapOf("Potatoes (grams)" to 150)),

    Meal(16, "Veg Sandwich", "Fresh vegetable sandwich", 55, "🥪", "Fast Food", 4.3,
        mapOf("Bread (slices)" to 2, "Vegetables (grams)" to 50)),

    Meal(17, "White Sauce Pasta", "Creamy pasta with vegetables", 95, "🍝", "Fast Food", 4.7,
        mapOf("Pasta (grams)" to 150, "Milk (ml)" to 100)),

    Meal(18, "Veg Fried Rice", "Chinese-style vegetable fried rice", 80, "🍚", "Fast Food", 4.5,
        mapOf("Rice (grams)" to 200, "Vegetables (grams)" to 100)),

    // ICE CREAMS

    Meal(19, "Vanilla Ice Cream", "Classic vanilla scoop", 40, "🍦", "Ice Cream", 4.5,
        mapOf("Ice Cream (grams)" to 100)),

    Meal(20, "Chocolate Ice Cream", "Rich chocolate flavour", 50, "🍨", "Ice Cream", 4.8,
        mapOf("Ice Cream (grams)" to 100, "Chocolate (grams)" to 20)),

    Meal(21, "Strawberry Ice Cream", "Sweet strawberry scoop", 50, "🍓", "Ice Cream", 4.6,
        mapOf("Ice Cream (grams)" to 100)),

    Meal(22, "Butterscotch Ice Cream", "Crunchy butterscotch delight", 55, "🍨", "Ice Cream", 4.7,
        mapOf("Ice Cream (grams)" to 100, "Nuts (grams)" to 10)),

    Meal(23, "Mango Kulfi", "Traditional creamy mango kulfi", 45, "🍡", "Ice Cream", 4.6,
        mapOf("Milk (ml)" to 100, "Mango (grams)" to 30)),

    // JUICES AND DRINKS

    Meal(24, "Fresh Orange Juice", "Freshly prepared orange juice", 45, "🍊", "Juices", 4.7,
        mapOf("Oranges (pieces)" to 2)),

    Meal(25, "Watermelon Juice", "Refreshing watermelon juice", 35, "🍉", "Juices", 4.5,
        mapOf("Watermelon (grams)" to 200)),

    Meal(26, "Mango Shake", "Thick mango milkshake", 65, "🥭", "Juices", 4.8,
        mapOf("Mango (grams)" to 100, "Milk (ml)" to 150)),

    Meal(27, "Pineapple Juice", "Fresh pineapple juice", 45, "🍍", "Juices", 4.4,
        mapOf("Pineapple (grams)" to 150)),

    Meal(28, "Sweet Lime Juice", "Fresh sweet lime juice", 40, "🍋", "Juices", 4.5,
        mapOf("Sweet Lime (pieces)" to 2)),

    Meal(29, "Cold Coffee", "Chilled creamy coffee", 60, "🥤", "Juices", 4.7,
        mapOf("Milk (ml)" to 150, "Coffee (grams)" to 10)),

    // PREMIUM HOTEL-STYLE MENU

    Meal(30, "Royal Veg Thali", "Premium platter with rice, roti, paneer and desserts", 180,
        "👑", "Premium", 4.9,
        mapOf("Rice (grams)" to 200, "Paneer (grams)" to 80,
            "Flour (grams)" to 100, "Vegetables (grams)" to 150)),

    Meal(31, "Deluxe Paneer Combo", "Paneer curry, naan, rice and salad", 160,
        "🍽️", "Premium", 4.9,
        mapOf("Paneer (grams)" to 100, "Rice (grams)" to 150,
            "Flour (grams)" to 80)),

    Meal(32, "Special Veg Sizzler", "Premium vegetable and rice platter", 190,
        "🍱", "Premium", 4.8,
        mapOf("Rice (grams)" to 150, "Vegetables (grams)" to 200)),

    Meal(33, "Royal Dessert Bowl", "Special dessert with ice cream and chocolate", 90,
        "🍨", "Premium", 4.9,
        mapOf("Ice Cream (grams)" to 100, "Chocolate (grams)" to 30)),

    Meal(34, "Premium Party Combo", "Pizza, fries and a refreshing drink", 220,
        "🎉", "Premium", 4.8,
        mapOf("Cheese (grams)" to 50, "Potatoes (grams)" to 100,
            "Flour (grams)" to 80))
)

val categories = listOf(
    "All",
    "South Indian",
    "North Indian",
    "Fast Food",
    "Ice Cream",
    "Juices",
    "Premium"
)

// --------------------------------------------------
// MAIN ACTIVITY
// --------------------------------------------------

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()

            val orders = remember {
                mutableStateListOf<MealOrder>()
            }

            val backStackEntry by
            navController.currentBackStackEntryAsState()

            val currentRoute = backStackEntry?.destination?.route

            MaterialTheme {

                Scaffold(
                    containerColor = backgroundColor,

                    bottomBar = {

                        NavigationBar(
                            containerColor = Color.White
                        ) {

                            NavigationBarItem(
                                selected = currentRoute == "home",
                                onClick = { navController.navigate("home") },
                                icon = { Text("🏠") },
                                label = { Text("Home") }
                            )

                            NavigationBarItem(
                                selected = currentRoute == "menu",
                                onClick = { navController.navigate("menu") },
                                icon = { Text("🍱") },
                                label = { Text("Menu") }
                            )

                            NavigationBarItem(
                                selected = currentRoute == "orders",
                                onClick = { navController.navigate("orders") },
                                icon = { Text("📋") },
                                label = { Text("Orders") }
                            )

                            NavigationBarItem(
                                selected = currentRoute == "vendor",
                                onClick = { navController.navigate("vendor") },
                                icon = { Text("📊") },
                                label = { Text("Vendor") }
                            )
                        }
                    }

                ) { padding ->

                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(padding)
                    ) {

                        composable("home") {
                            HomeScreen(navController, orders)
                        }

                        composable("menu") {
                            MenuScreen(orders)
                        }

                        composable("orders") {
                            OrdersScreen(orders)
                        }

                        composable("vendor") {
                            VendorScreen(orders)
                        }
                    }
                }
            }
        }
    }
}

// --------------------------------------------------
// HOME SCREEN
// --------------------------------------------------

@Composable
fun HomeScreen(
    navController: NavHostController,
    orders: List<MealOrder>
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            "BiteQ 🍴",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = darkGreen
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Good food.",
            fontSize = 34.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            "Less waiting. More enjoying!",
            color = Color.Gray,
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(22.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(25.dp),
            colors = CardDefaults.cardColors(
                containerColor = darkGreen
            )
        ) {

            Column(
                modifier = Modifier.padding(22.dp)
            ) {

                Text("✨ PREMIUM CAMPUS DINING", color = orange)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    "Your favourite food, just one tap away.",
                    fontSize = 25.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "Explore delicious meals, refreshing juices and desserts.",
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = { navController.navigate("menu") },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = orange
                    )
                ) {
                    Text("Explore Full Menu →", color = Color.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            "Your Overview",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OverviewCard(
                "📦",
                "${orders.sumOf { it.quantity }}",
                "Meals Ordered",
                lightGreen,
                Modifier.weight(1f)
            )

            OverviewCard(
                "🍽️",
                "${mealList.size}",
                "Menu Items",
                lightOrange,
                Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            "Explore Categories",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        categories.drop(1).forEach { category ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 9.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(16.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        when (category) {
                            "South Indian" -> "🥘"
                            "North Indian" -> "🍛"
                            "Fast Food" -> "🍔"
                            "Ice Cream" -> "🍨"
                            "Juices" -> "🥤"
                            else -> "👑"
                        },
                        fontSize = 27.sp
                    )

                    Spacer(modifier = Modifier.width(14.dp))

                    Text(
                        category,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )

                    Text(
                        "Explore →",
                        color = darkGreen
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate("menu") },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = darkGreen
            )
        ) {
            Text("View All Food Items")
        }
    }
}

@Composable
fun OverviewCard(
    emoji: String,
    number: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = color
        ),
        shape = RoundedCornerShape(18.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(emoji, fontSize = 26.sp)

            Text(
                number,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )

            Text(label, fontSize = 12.sp)
        }
    }
}

// --------------------------------------------------
// MENU SCREEN
// --------------------------------------------------

@Composable
fun MenuScreen(
    orders: MutableList<MealOrder>
) {

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    var searchText by remember {
        mutableStateOf("")
    }

    var selectedSlot by remember {
        mutableStateOf("12:30 PM")
    }

    var quantity by remember {
        mutableIntStateOf(1)
    }

    var message by remember {
        mutableStateOf("")
    }

    val filteredMeals = mealList.filter { meal ->

        val matchesCategory =
            selectedCategory == "All" ||
                    meal.category == selectedCategory

        val matchesSearch =
            meal.name.contains(searchText, ignoreCase = true) ||
                    meal.description.contains(searchText, ignoreCase = true)

        matchesCategory && matchesSearch
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp)
    ) {

        Text(
            "Explore Our Menu 🍽️",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "${mealList.size} delicious choices available",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search food, juice, dessert...") },
            singleLine = true,
            shape = RoundedCornerShape(15.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "Food Categories",
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.horizontalScroll(
                rememberScrollState()
            ),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            categories.forEach { category ->

                FilterChip(
                    selected = selectedCategory == category,
                    onClick = {
                        selectedCategory = category
                    },
                    label = { Text(category) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "Pickup Time",
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier.horizontalScroll(
                rememberScrollState()
            ),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            listOf(
                "12:30 PM",
                "1:00 PM",
                "1:30 PM"
            ).forEach { slot ->

                FilterChip(
                    selected = selectedSlot == slot,
                    onClick = { selectedSlot = slot },
                    label = { Text(slot) }
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                "Quantity: $quantity",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )

            TextButton(
                onClick = {
                    if (quantity > 1) quantity--
                }
            ) {
                Text("−")
            }

            Text(
                "$quantity",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            TextButton(
                onClick = {
                    if (quantity < 10) quantity++
                }
            ) {
                Text("+")
            }
        }

        Text(
            message,
            color = darkGreen,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                "Available Food",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Text(
                "${filteredMeals.size} items",
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(filteredMeals) { meal ->

                MealCard(
                    meal = meal,
                    onOrder = {

                        orders.add(
                            MealOrder(
                                meal = meal,
                                quantity = quantity,
                                pickup = selectedSlot
                            )
                        )

                        message = "✓ ${meal.name} added to your orders!"

                        quantity = 1
                    }
                )
            }

            if (filteredMeals.isEmpty()) {
                item {
                    Text(
                        "No matching food items found.",
                        modifier = Modifier.padding(20.dp),
                        color = Color.Gray
                    )
                }
            }
        }
    }
}

// --------------------------------------------------
// REUSABLE FOOD CARD
// --------------------------------------------------

@Composable
fun MealCard(
    meal: Meal,
    onOrder: () -> Unit
) {

    val isPremium = meal.category == "Premium"

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isPremium) lightOrange else Color.White
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    meal.emoji,
                    fontSize = 45.sp
                )

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        meal.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        meal.description,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )

                    Text(
                        "⭐ ${meal.rating}  •  ${meal.category}",
                        color = darkGreen,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    "₹${meal.price}",
                    fontSize = 22.sp,
                    color = darkGreen,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.weight(1f)
                )

                Button(
                    onClick = onOrder,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isPremium) purple else darkGreen
                    )
                ) {
                    Text("Add +")
                }
            }
        }
    }
}

// --------------------------------------------------
// ORDERS SCREEN
// --------------------------------------------------

@Composable
fun OrdersScreen(
    orders: MutableList<MealOrder>
) {

    val total = orders.sumOf {
        it.meal.price * it.quantity
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(18.dp)
    ) {

        Text(
            "My Orders 📋",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Your food is just a pickup away!",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(15.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = darkGreen
            ),
            shape = RoundedCornerShape(18.dp)
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    "TOTAL ORDER VALUE",
                    color = Color.White
                )

                Text(
                    "₹$total",
                    fontSize = 30.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "${orders.sumOf { it.quantity }} food items",
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        if (orders.isEmpty()) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text("🍽️", fontSize = 55.sp)

                Text(
                    "No Orders Yet",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Explore the menu to order your favourite food.",
                    color = Color.Gray
                )
            }

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(orders.toList()) { order ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        shape = RoundedCornerShape(18.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                "${order.meal.emoji} ${order.meal.name}",
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text("Quantity: ${order.quantity}")

                            Text("Pickup: ${order.pickup}")

                            Text(
                                "₹${order.meal.price * order.quantity}",
                                fontSize = 20.sp,
                                color = darkGreen,
                                fontWeight = FontWeight.Bold
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {

                                TextButton(
                                    onClick = {
                                        orders.remove(order)
                                    }
                                ) {
                                    Text(
                                        "Cancel Order",
                                        color = Color.Red
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// --------------------------------------------------
// VENDOR DASHBOARD
// --------------------------------------------------

@Composable
fun VendorScreen(
    orders: List<MealOrder>
) {

    val totalMeals = orders.sumOf {
        it.quantity
    }

    val totalRevenue = orders.sumOf {
        it.meal.price * it.quantity
    }

    val ingredientDemand = mutableMapOf<String, Int>()

    orders.forEach { order ->

        order.meal.ingredients.forEach { ingredient ->

            val requiredAmount =
                ingredient.value * order.quantity

            ingredientDemand[ingredient.key] =
                (ingredientDemand[ingredient.key] ?: 0) + requiredAmount
        }
    }

    val categoryDemand = orders
        .groupBy { it.meal.category }
        .mapValues { entry ->
            entry.value.sumOf { it.quantity }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(18.dp)
    ) {

        Text(
            "Vendor Dashboard 📊",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = purple
        )

        Text(
            "Daily demand and food planning",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            OverviewCard(
                "🍱",
                "$totalMeals",
                "Meals Ordered",
                lightGreen,
                Modifier.weight(1f)
            )

            OverviewCard(
                "💰",
                "₹$totalRevenue",
                "Revenue",
                lightOrange,
                Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Category Demand",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (categoryDemand.isEmpty()) {

            Text(
                "No category demand yet.",
                color = Color.Gray
            )

        } else {

            categoryDemand.forEach { (category, count) ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 7.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = lightBlue
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(13.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Text(category, fontWeight = FontWeight.Medium)

                        Text(
                            "$count items",
                            fontWeight = FontWeight.Bold,
                            color = darkBlue
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            "Ingredient Requirements 🥬",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Calculated from student orders",
            color = Color.Gray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (ingredientDemand.isEmpty()) {

            Text(
                "Place some orders to see ingredient requirements.",
                color = Color.Gray
            )

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(ingredientDemand.toList().sortedBy { it.first }) { ingredient ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(15.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text("🥬", fontSize = 25.sp)

                            Spacer(modifier = Modifier.width(12.dp))

                            Text(
                                ingredient.first,
                                modifier = Modifier.weight(1f)
                            )

                            Text(
                                "${ingredient.second}",
                                fontSize = 18.sp,
                                color = darkGreen,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
