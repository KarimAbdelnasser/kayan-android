const PRODUCTS=[{"id": "p01", "name": "Wireless Headphones", "nameAr": "هيدفون لاسلكي", "desc": "Over-ear Bluetooth headphones with 30 hour battery.", "descAr": "هيدفون فوق الأذن ببلوتوث، بطارية تكفي 30 ساعة.", "price": 2910, "cat": "electronics", "count": 37, "rating": 4.2, "reviews": 18, "variants": [{"id": "v1", "ar": "أسود", "en": "Black", "stock": 15}, {"id": "v2", "ar": "أبيض", "en": "White", "stock": 12}]}, {"id": "p02", "name": "Mechanical Keyboard", "nameAr": "كيبورد ميكانيكي", "desc": "Hot-swappable keyboard with tactile switches.", "descAr": "كيبورد ميكانيكي بمفاتيح قابلة للتغيير وإحساس كتابة واضح.", "price": 4317, "cat": "electronics", "count": 24, "rating": 4.9, "reviews": 31, "variants": [{"id": "v1", "ar": "أسود", "en": "Black", "stock": 12}, {"id": "v2", "ar": "أبيض", "en": "White", "stock": 8}]}, {"id": "p03", "name": "USB-C Charger 65W", "nameAr": "شاحن USB-C بقوة 65 واط", "desc": "Compact fast charger for laptops and phones.", "descAr": "شاحن سريع وصغير للابتوب والموبايل.", "price": 1431, "cat": "electronics", "count": 80, "rating": 4.8, "reviews": 44, "variants": [{"id": "v1", "ar": "أسود", "en": "Black", "stock": 40}, {"id": "v2", "ar": "أبيض", "en": "White", "stock": 26}]}, {"id": "p04", "name": "Running Shoes", "nameAr": "حذاء جري", "desc": "Lightweight shoes for daily runs.", "descAr": "حذاء خفيف للجري اليومي.", "price": 3633, "cat": "fashion", "count": 35, "rating": 4.7, "reviews": 57, "variants": [{"id": "v1", "ar": "M", "en": "M", "stock": 17}, {"id": "v2", "ar": "L", "en": "L", "stock": 11}, {"id": "v3", "ar": "XL", "en": "XL", "stock": 8}]}, {"id": "p05", "name": "Denim Jacket", "nameAr": "جاكيت جينز", "desc": "Classic fit denim jacket.", "descAr": "جاكيت جينز بقَصّة كلاسيكية.", "price": 3104, "cat": "fashion", "count": 20, "rating": 4.6, "reviews": 70, "variants": [{"id": "v1", "ar": "M", "en": "M", "stock": 10}, {"id": "v2", "ar": "L", "en": "L", "stock": 6}, {"id": "v3", "ar": "XL", "en": "XL", "stock": 5}]}, {"id": "p06", "name": "Cotton T-Shirt", "nameAr": "تيشيرت قطن", "desc": "Soft everyday t-shirt.", "descAr": "تيشيرت قطن ناعم لكل يوم.", "price": 727, "cat": "fashion", "count": 113, "rating": 4.5, "reviews": 83, "variants": [{"id": "v1", "ar": "M", "en": "M", "stock": 56}, {"id": "v2", "ar": "L", "en": "L", "stock": 37}, {"id": "v3", "ar": "XL", "en": "XL", "stock": 28}]}, {"id": "p07", "name": "Stainless Water Bottle", "nameAr": "زمزمية ستانلس 750 مل", "desc": "Insulated 750ml bottle.", "descAr": "زمزمية ستانلس معزولة سعة 750 مل.", "price": 873, "cat": "home", "count": 60, "rating": 4.4, "reviews": 96, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 30}, {"id": "v2", "ar": "داكن", "en": "Dark", "stock": 20}]}, {"id": "p08", "name": "Desk Lamp", "nameAr": "أباجورة مكتب LED", "desc": "LED desk lamp with dimmer.", "descAr": "أباجورة مكتب بإضاءة LED ومفتاح تخفيف.", "price": 1576, "cat": "home", "count": 44, "rating": 4.3, "reviews": 109, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 19}, {"id": "v2", "ar": "داكن", "en": "Dark", "stock": 14}]}, {"id": "p09", "name": "Portable Speaker", "nameAr": "سبيكر متنقل", "desc": "Palm-sized speaker with a warm low end and a leather strap.", "descAr": "سبيكر بحجم الكف، صوت دافي وحزام جلد.", "price": 3832, "cat": "electronics", "count": 24, "rating": 4.2, "reviews": 122, "variants": [{"id": "v1", "ar": "أسود", "en": "Black", "stock": 12}, {"id": "v2", "ar": "أبيض", "en": "White", "stock": 8}]}, {"id": "p10", "name": "Instant Camera", "nameAr": "كاميرا فورية", "desc": "Pocket instant camera, glass lens, prints in ninety seconds.", "descAr": "كاميرا فورية بحجم الجيب، عدسة زجاج، تطبع الصورة في 90 ثانية.", "price": 7227, "cat": "electronics", "count": 12, "rating": 4.9, "reviews": 135, "variants": [{"id": "v1", "ar": "أسود", "en": "Black", "stock": 6}, {"id": "v2", "ar": "أبيض", "en": "White", "stock": 4}]}, {"id": "p11", "name": "Earbuds", "nameAr": "إيربودز لاسلكية", "desc": "Small wireless earbuds with a brushed steel case.", "descAr": "إيربودز صغيرة بعلبة ستانلس مصنفر.", "price": 3347, "cat": "electronics", "count": 31, "rating": 4.8, "reviews": 148, "variants": [{"id": "v1", "ar": "أسود", "en": "Black", "stock": 15}, {"id": "v2", "ar": "أبيض", "en": "White", "stock": 10}]}, {"id": "p12", "name": "Canvas Tote", "nameAr": "شنطة قماش", "desc": "Heavy cotton canvas tote with a leather base.", "descAr": "شنطة قماش تقيل بقاعدة جلد.", "price": 1843, "cat": "fashion", "count": 44, "rating": 4.7, "reviews": 21, "variants": [{"id": "v1", "ar": "M", "en": "M", "stock": 22}, {"id": "v2", "ar": "L", "en": "L", "stock": 14}, {"id": "v3", "ar": "XL", "en": "XL", "stock": 11}]}, {"id": "p13", "name": "Wool Overshirt", "nameAr": "قميص صوف", "desc": "Brushed wool overshirt, cut straight, worn open.", "descAr": "قميص صوف مفرش، قَصّة مستقيمة، يتلبس مفتوح.", "price": 5723, "cat": "fashion", "count": 16, "rating": 4.6, "reviews": 34, "variants": [{"id": "v1", "ar": "M", "en": "M", "stock": 8}, {"id": "v2", "ar": "L", "en": "L", "stock": 5}, {"id": "v3", "ar": "XL", "en": "XL", "stock": 4}]}, {"id": "p14", "name": "Leather Belt", "nameAr": "حزام جلد", "desc": "Vegetable-tanned leather belt with a solid brass buckle.", "descAr": "حزام جلد مدبوغ نباتي بإبزيم نحاس.", "price": 2619, "cat": "fashion", "count": 28, "rating": 4.5, "reviews": 47, "variants": [{"id": "v1", "ar": "M", "en": "M", "stock": 14}, {"id": "v2", "ar": "L", "en": "L", "stock": 9}, {"id": "v3", "ar": "XL", "en": "XL", "stock": 7}]}, {"id": "p15", "name": "Stoneware Vase", "nameAr": "فازة فخار", "desc": "Hand-thrown stoneware vase in a chalky glaze.", "descAr": "فازة فخار مشغولة باليد بطلاء مطفي.", "price": 2231, "cat": "home", "count": 22, "rating": 4.4, "reviews": 60, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 8}, {"id": "v2", "ar": "داكن", "en": "Dark", "stock": 7}]}, {"id": "p16", "name": "Linen Throw", "nameAr": "بطانية كتان", "desc": "Stonewashed linen throw with a hand-knotted fringe.", "descAr": "بطانية كتان مغسولة بحجر، بأطراف معقودة باليد.", "price": 4317, "cat": "home", "count": 14, "rating": 4.3, "reviews": 73, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 7}, {"id": "v2", "ar": "داكن", "en": "Dark", "stock": 4}]}, {"id": "p17", "name": "Wall Clock", "nameAr": "ساعة حائط", "desc": "Silent sweep wall clock in ash and matte black.", "descAr": "ساعة حائط بصوت ساكن، خشب زان وأسود مطفي.", "price": 3104, "cat": "home", "count": 18, "rating": 4.2, "reviews": 86, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 9}, {"id": "v2", "ar": "داكن", "en": "Dark", "stock": 6}]}, {"id": "p18", "name": "Oak Side Table", "nameAr": "طربيزة جانبية بلوط", "desc": "Solid oak side table with a tapered leg.", "descAr": "طربيزة من خشب البلوط الصلب بأرجل مخروطية.", "price": 9167, "cat": "home", "count": 9, "rating": 4.9, "reviews": 99, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 4}, {"id": "v2", "ar": "داكن", "en": "Dark", "stock": 3}]}, {"id": "p19", "name": "Cast Iron Skillet", "nameAr": "طاسة حديد زهر", "desc": "Pre-seasoned cast iron, 26cm, poured in one piece.", "descAr": "طاسة حديد زهر 26 سم، مسبوكة قطعة واحدة وجاهزة للاستخدام.", "price": 2813, "cat": "kitchen", "count": 26, "rating": 4.8, "reviews": 112, "variants": [{"id": "v1", "ar": "قياسي", "en": "Standard", "stock": 13}, {"id": "v2", "ar": "كبير", "en": "Large", "stock": 8}]}, {"id": "p20", "name": "Pour-Over Kettle", "nameAr": "كاتلي فيتر", "desc": "Gooseneck kettle with a walnut handle.", "descAr": "كاتلي فيتر برقبة رفيعة ومقبض خشب جوز.", "price": 3492, "cat": "kitchen", "count": 21, "rating": 4.7, "reviews": 125, "variants": [{"id": "v1", "ar": "قياسي", "en": "Standard", "stock": 10}, {"id": "v2", "ar": "كبير", "en": "Large", "stock": 7}]}, {"id": "p21", "name": "Chef's Knife", "nameAr": "سكينة شيف", "desc": "Carbon steel chef's knife with a pakkawood handle.", "descAr": "سكينة شيف صلب كربوني بمقبض باكاوود.", "price": 4656, "cat": "kitchen", "count": 17, "rating": 4.6, "reviews": 138, "variants": [{"id": "v1", "ar": "قياسي", "en": "Standard", "stock": 8}, {"id": "v2", "ar": "كبير", "en": "Large", "stock": 5}]}, {"id": "p22", "name": "Mortar and Pestle", "nameAr": "هون ومدقة رخام", "desc": "Carved marble mortar with an unpolished pestle.", "descAr": "هون رخام منحوت مع مدقة غير مصقولة.", "price": 2134, "cat": "kitchen", "count": 19, "rating": 4.5, "reviews": 151, "variants": [{"id": "v1", "ar": "قياسي", "en": "Standard", "stock": 6}, {"id": "v2", "ar": "كبير", "en": "Large", "stock": 6}]}, {"id": "p23", "name": "Stoneware Mugs", "nameAr": "مج فخار، طقم 2", "desc": "Two stoneware mugs, glazed inside, raw outside.", "descAr": "مجّان فخار، مطلية من الداخل وخام من الخارج.", "price": 1746, "cat": "kitchen", "count": 33, "rating": 4.4, "reviews": 24, "variants": [{"id": "v1", "ar": "قياسي", "en": "Standard", "stock": 16}, {"id": "v2", "ar": "كبير", "en": "Large", "stock": 11}]}, {"id": "p24", "name": "Linen Apron", "nameAr": "مريلة كتان", "desc": "Cross-back linen apron with a deep pocket.", "descAr": "مريلة كتان بحزام متقاطع وجيب عميق.", "price": 2037, "cat": "kitchen", "count": 25, "rating": 4.3, "reviews": 37, "variants": [{"id": "v1", "ar": "قياسي", "en": "Standard", "stock": 12}, {"id": "v2", "ar": "كبير", "en": "Large", "stock": 8}]}, {"id": "p25", "name": "Weekender Bag", "nameAr": "شنطة ويكند", "desc": "Waxed canvas weekender with a leather base and brass zips.", "descAr": "شنطة قماش مشمع بقاعدة جلد وسحابات نحاس.", "price": 8148, "cat": "travel", "count": 11, "rating": 4.2, "reviews": 50, "variants": [{"id": "v1", "ar": "بني", "en": "Brown", "stock": 5}, {"id": "v2", "ar": "أسود", "en": "Black", "stock": 3}]}, {"id": "p26", "name": "Passport Wallet", "nameAr": "محفظة باسبور", "desc": "Slim travel wallet in full-grain leather.", "descAr": "محفظة سفر رفيعة من جلد طبيعي كامل.", "price": 2377, "cat": "travel", "count": 37, "rating": 4.9, "reviews": 63, "variants": [{"id": "v1", "ar": "بني", "en": "Brown", "stock": 18}, {"id": "v2", "ar": "أسود", "en": "Black", "stock": 12}]}, {"id": "p27", "name": "Packing Cubes", "nameAr": "أكياس تنظيم الشنطة، 3 قطع", "desc": "Three ripstop packing cubes that hold their shape.", "descAr": "ثلاثة أكياس تنظيم من قماش ريبستوب تحافظ على شكلها.", "price": 1649, "cat": "travel", "count": 42, "rating": 4.8, "reviews": 76, "variants": [{"id": "v1", "ar": "بني", "en": "Brown", "stock": 21}, {"id": "v2", "ar": "أسود", "en": "Black", "stock": 14}]}, {"id": "p28", "name": "Insulated Flask", "nameAr": "ترمس حراري", "desc": "Double-walled flask, keeps twelve hours hot.", "descAr": "ترمس مزدوج الجدار، يحفظ السخونة 12 ساعة.", "price": 1892, "cat": "travel", "count": 30, "rating": 4.7, "reviews": 89, "variants": [{"id": "v1", "ar": "بني", "en": "Brown", "stock": 15}, {"id": "v2", "ar": "أسود", "en": "Black", "stock": 10}]}, {"id": "p29", "name": "Linen Notebook", "nameAr": "نوت بوك كتان", "desc": "Linen-bound notebook, 160 pages of 100gsm paper.", "descAr": "نوت بوك بغلاف كتان، 160 ورقة بوزن 100 جم.", "price": 1358, "cat": "studio", "count": 48, "rating": 4.6, "reviews": 102, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 21}, {"id": "v2", "ar": "أسود", "en": "Black", "stock": 16}]}, {"id": "p30", "name": "Brass Pen", "nameAr": "قلم نحاس", "desc": "Machined brass pen that darkens with use.", "descAr": "قلم نحاس مخروط، لونه يغمق مع الاستعمال.", "price": 1649, "cat": "studio", "count": 37, "rating": 4.5, "reviews": 115, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 18}, {"id": "v2", "ar": "أسود", "en": "Black", "stock": 12}]}, {"id": "p31", "name": "Desk Tray", "nameAr": "صينية مكتب خشب جوز", "desc": "Walnut desk tray for keys, cards and a pen.", "descAr": "صينية مكتب من خشب الجوز للمفاتيح والكروت والقلم.", "price": 2522, "cat": "studio", "count": 20, "rating": 4.4, "reviews": 128, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 10}, {"id": "v2", "ar": "أسود", "en": "Black", "stock": 6}]}, {"id": "p32", "name": "Pocket Notebooks", "nameAr": "نوت بوك جيب، 3 قطع", "desc": "Three pocket notebooks with a waxed cover.", "descAr": "ثلاثة نوت بوك جيب بغلاف مشمع.", "price": 1067, "cat": "studio", "count": 51, "rating": 4.3, "reviews": 141, "variants": [{"id": "v1", "ar": "طبيعي", "en": "Natural", "stock": 25}, {"id": "v2", "ar": "أسود", "en": "Black", "stock": 17}]}];
const DEPTS=[
 {id:'electronics',ar:'إلكترونيات',en:'Electronics',arD:'صوت وشحن وحاجات تشتغل كل يوم',enD:'Sound, charging and everyday tech',tint:'#d8e6dc',icon:'headphones'},
 {id:'fashion',ar:'لبس',en:'Fashion',arD:'قطع بسيطة تعيش معاك',enD:'Simple pieces that last',tint:'#ead9c8',icon:'shirt'},
 {id:'home',ar:'بيت',en:'Home',arD:'نور وخامات دافية للبيت',enD:'Light and warm materials',tint:'#e6ddc9',icon:'lamp'},
 {id:'kitchen',ar:'مطبخ',en:'Kitchen',arD:'أدوات تقيلة بمعنى الكلمة',enD:'Tools with real weight',tint:'#dccfc0',icon:'kettle'},
 {id:'travel',ar:'سفر',en:'Travel',arD:'شنط ومحافظ للطريق',enD:'Bags and wallets for the road',tint:'#d5dfd2',icon:'bag'},
 {id:'studio',ar:'مكتب',en:'Studio',arD:'ورق وأقلام وترتيب مكتب',enD:'Paper, pens and desk order',tint:'#e2d8e4',icon:'pen'},
];
const ZONES=[
 {id:'z1',ar:'بني سويف',en:'Beni Suef',fee:30,freeOver:1500,eta:[1,2]},
 {id:'z2',ar:'القاهرة والجيزة',en:'Cairo and Giza',fee:45,freeOver:1500,eta:[2,3]},
 {id:'z3',ar:'الدلتا والقناة',en:'Delta and canal',fee:55,freeOver:2000,eta:[3,4]},
 {id:'z4',ar:'الصعيد',en:'Upper Egypt',fee:65,freeOver:2500,eta:[3,5]},
 {id:'z5',ar:'البحر الأحمر والمناطق البعيدة',en:'Red Sea and remote',fee:90,freeOver:3000,eta:[4,7]},
];
const T={
 ar:{demo:'نسخة تجريبية للعرض — البيانات تجريبية والطلبات لا تُنفَّذ فعلياً · الدفع عند الاستلام',
  sub:'حاجات تستاهل مكانها',home:'الرئيسية',shop:'المتجر',account:'حسابي',wishlist:'المفضلة',bag:'الشنطة',
  eyebrow:'بني سويف · دفعات صغيرة · من ٢٠٢٦',heroA:'حاجات تستاهل',heroB:'مكانها',
  lede:'اتنين وتلاتين حاجة في ست أقسام، مختارين على مهل. كل قطعة ليها سبب تبقى عندك، وكل طلب بيوصلك والدفع عند الاستلام.',
  enter:'ادخل المتجر',shelfBtn:'رف الأسبوع',ship:'يوم لـ٢ في بني سويف · ٢-٣ أيام في القاهرة والجيزة',
  cod:'الدفع عند الاستلام',freeShip:'شحن مجاني فوق ١٥٠٠ جنيه',
  depts:'ست أقسام',deptsSub:'كل قسم صغير ومركّز، مفيش حشو.',seeAll:'شوف كل حاجة',
  shelf:'رف الأسبوع',shelfSub:'اختيارات الأسبوع ده من كل الأقسام.',pieces:'قطعة',piece:'قطعة',
  shopEyebrow:'المتجر كله',shopTitle:'كل حاجة، بالقسم',
  shopLede:'ست أقسام واتنين وتلاتين قطعة. دوّر، فلتر، ورتّب على مزاجك.',
  search:'دوّر: كاتل، كتان، سفر…',all:'الكل',empty:'مفيش حاجة على الرف بالوصف ده.',emptySub:'جرّب كلمة تانية أو شيل الفلاتر.',
  sortFeat:'الأبرز',sortLow:'السعر: من الأقل',sortHigh:'السعر: من الأعلى',sortRate:'الأعلى تقييماً',sortName:'بالاسم',
  egp:'جنيه',add:'ضيف للشنطة',added:'اتضافت للشنطة',inStock:'متاح',left:'فاضل',only:'بس',out:'خلصت',
  back:'رجوع',variant:'اختار',qty:'الكمية',buyNow:'اشتري دلوقتي',reviews:'تقييمات العملاء',related:'كمان من نفس القسم',
  perkShip:'شحن خلال ٤٨ ساعة',perkCod:'ادفع كاش عند الاستلام',perkReturn:'استبدال خلال ١٤ يوم',
  yourBag:'شنطتك',yourWish:'المفضلة',bagEmpty:'الشنطة فاضية',bagEmptySub:'لف في المتجر وضيف اللي يعجبك.',
  wishEmpty:'المفضلة فاضية',wishEmptySub:'دوس على القلب في أي منتج عشان تحفظه هنا.',
  subtotal:'المجموع',discount:'خصم الكوبون',delivery:'الشحن',total:'الإجمالي',checkout:'كمّل الطلب',
  freeLeft:'فاضلك',freeFor:'عشان الشحن يبقى مجاني',freeDone:'الشحن مجاني على طلبك',
  remove:'شيل',moveBag:'انقل للشنطة',
  coTitle:'إتمام الطلب',coSub:'بيانات التوصيل والدفع عند الاستلام. دي نسخة تجريبية، الطلب مش هيتنفذ فعلياً.',
  details:'بياناتك',name:'الاسم بالكامل',phone:'رقم الموبايل',email:'الإيميل',city:'المحافظة / المدينة',
  address:'العنوان بالتفصيل',notes:'ملحوظات (اختياري)',zone:'منطقة التوصيل',days:'أيام',
  coupon:'كوبون خصم',couponPh:'جرّب KAYAN10',apply:'طبّق',couponOk:'الكوبون اتطبق: خصم ١٠٪',couponBad:'الكوبون ده مش شغال',
  summary:'ملخص الطلب',placeOrder:'أكّد الطلب — دفع عند الاستلام',
  codTitle:'الدفع عند الاستلام',codSub:'ادفع كاش لما الطلب يوصلك، مفيش دفع أونلاين.',
  errName:'اكتب الاسم',errPhone:'اكتب رقم موبايل مصري صحيح',errEmail:'اكتب إيميل صحيح',errCity:'اكتب المدينة',errAddress:'اكتب العنوان',
  thanks:'طلبك وصل يا بطل',thanksSub:'هنكلمك للتأكيد قبل الشحن. احفظ رقم الطلب عشان تتابع بيه.',
  orderNo:'رقم الطلب',track:'حالة الطلب',step1:'تم الاستلام',step2:'بيتجهز',step3:'في الطريق',step4:'تم التوصيل',
  keepShopping:'كمّل تسوق',demoOrders:'طلباتك التجريبية',accountSub:'حساب تجريبي للعرض — طلبات وعناوين محفوظة كمثال.',
  addresses:'عناوين محفوظة',delivered:'تم التوصيل',onWay:'في الطريق',preparing:'بيتجهز',
  footerNote:'KAYAN — متجر صغير من بني سويف. النسخة دي للعرض التجريبي والبيانات تجريبية.',
  langBtn:'English',close:'اقفل',searchGo:'دوّر في المتجر'},
 en:{demo:'Demo storefront — sample data, orders are not really placed · Cash on delivery',
  sub:'Objects that earn their place',home:'Home',shop:'Shop',account:'Account',wishlist:'Wishlist',bag:'Bag',
  eyebrow:'Beni Suef · small batch · since 2026',heroA:'Objects that earn their',heroB:'place',
  lede:'Thirty-two objects across six departments, chosen slowly. Every piece has a reason to stay, and every order is cash on delivery.',
  enter:'Enter the shop',shelfBtn:"This week's shelf",ship:'1-2 days in Beni Suef · 2-3 in Cairo and Giza',
  cod:'Cash on delivery',freeShip:'Free delivery over EGP 1,500',
  depts:'Six departments',deptsSub:'Each department is small and focused. No filler.',seeAll:'See everything',
  shelf:"This week's shelf",shelfSub:"This week's picks from every department.",pieces:'pieces',piece:'piece',
  shopEyebrow:'The whole store',shopTitle:'Every object, by department',
  shopLede:'Six departments, thirty-two pieces. Search, filter and sort your way.',
  search:'Search: kettle, linen, travel…',all:'All',empty:'Nothing on the shelf matches that.',emptySub:'Try another word or clear the filters.',
  sortFeat:'Featured',sortLow:'Price: low to high',sortHigh:'Price: high to low',sortRate:'Top rated',sortName:'Name',
  egp:'EGP',add:'Add to bag',added:'Added to bag',inStock:'In stock',left:'Only',only:'left',out:'Sold out',
  back:'Back',variant:'Choose',qty:'Quantity',buyNow:'Buy now',reviews:'Customer reviews',related:'More from this department',
  perkShip:'Ships within 48 hours',perkCod:'Pay cash on delivery',perkReturn:'Exchange within 14 days',
  yourBag:'Your bag',yourWish:'Wishlist',bagEmpty:'Your bag is empty',bagEmptySub:'Browse the shop and add what you like.',
  wishEmpty:'Wishlist is empty',wishEmptySub:'Tap the heart on any product to keep it here.',
  subtotal:'Subtotal',discount:'Coupon discount',delivery:'Delivery',total:'Total',checkout:'Checkout',
  freeLeft:'Add',freeFor:'more for free delivery',freeDone:'Free delivery unlocked',
  remove:'Remove',moveBag:'Move to bag',
  coTitle:'Checkout',coSub:'Delivery details and cash on delivery. This is a demo; no real order is placed.',
  details:'Your details',name:'Full name',phone:'Mobile number',email:'Email',city:'City / governorate',
  address:'Full address',notes:'Notes (optional)',zone:'Delivery zone',days:'days',
  coupon:'Coupon code',couponPh:'Try KAYAN10',apply:'Apply',couponOk:'Coupon applied: 10% off',couponBad:'That coupon does not work',
  summary:'Order summary',placeOrder:'Place order — cash on delivery',
  codTitle:'Cash on delivery',codSub:'Pay in cash when your order arrives. No online payment.',
  errName:'Enter your name',errPhone:'Enter a valid Egyptian mobile',errEmail:'Enter a valid email',errCity:'Enter your city',errAddress:'Enter your address',
  thanks:'Order received',thanksSub:'We will call to confirm before dispatch. Keep your order number to track it.',
  orderNo:'Order number',track:'Order status',step1:'Received',step2:'Preparing',step3:'On its way',step4:'Delivered',
  keepShopping:'Keep shopping',demoOrders:'Your demo orders',accountSub:'Demo account for display — sample orders and addresses.',
  addresses:'Saved addresses',delivered:'Delivered',onWay:'On its way',preparing:'Preparing',
  footerNote:'KAYAN — a small store from Beni Suef. This is a demo storefront with sample data.',
  langBtn:'العربية',close:'Close',searchGo:'Search the shop'}
};
const REVIEWS=[
 {ar:['سارة ع.','الخامة أحلى من الصور، والتوصيل وصل قبل المعاد.'],en:['Sara A.','The material is better than the photos, and it arrived early.'],stars:5},
 {ar:['محمود ك.','جودة محترمة وسعرها فيها. هرجع أشتري تاني.'],en:['Mahmoud K.','Solid quality for the price. I will buy again.'],stars:5},
 {ar:['نور الدين','التغليف نضيف والمنتج زي الوصف بالظبط.'],en:['Nour ElDin','Clean packaging and exactly as described.'],stars:4},
];
const ICONS={
 search:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round"><circle cx="11" cy="11" r="7"/><path d="m20 20-3.5-3.5"/></svg>',
 heart:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linejoin="round"><path d="M12 20.5C7 16.5 3.5 13.3 3.5 9.6 3.5 6.8 5.6 5 8 5c1.7 0 3.2.9 4 2.2C12.8 5.9 14.3 5 16 5c2.4 0 4.5 1.8 4.5 4.6 0 3.7-3.5 6.9-8.5 10.9Z"/></svg>',
 bag:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linejoin="round"><path d="M5 8h14l-1.2 12H6.2L5 8Z"/><path d="M8.5 10V6.5a3.5 3.5 0 0 1 7 0V10"/></svg>',
 sun:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round"><circle cx="12" cy="12" r="4.2"/><path d="M12 2.5v2.4M12 19.1v2.4M2.5 12h2.4M19.1 12h2.4M5 5l1.7 1.7M17.3 17.3 19 19M19 5l-1.7 1.7M6.7 17.3 5 19"/></svg>',
 moon:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linejoin="round"><path d="M20 14.5A8.5 8.5 0 1 1 9.5 4a7 7 0 0 0 10.5 10.5Z"/></svg>',
 plus:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round"><path d="M12 5v14M5 12h14"/></svg>',
 home:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linejoin="round"><path d="m4 11 8-7 8 7v9a1.5 1.5 0 0 1-1.5 1.5h-13A1.5 1.5 0 0 1 4 20Z"/></svg>',
 grid:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1"><rect x="4" y="4" width="7" height="7" rx="2"/><rect x="13" y="4" width="7" height="7" rx="2"/><rect x="4" y="13" width="7" height="7" rx="2"/><rect x="13" y="13" width="7" height="7" rx="2"/></svg>',
 user:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round"><circle cx="12" cy="8" r="4"/><path d="M4.5 20.5c1.4-3.4 4.2-5 7.5-5s6.1 1.6 7.5 5"/></svg>',
 x:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.3" stroke-linecap="round"><path d="m6 6 12 12M18 6 6 18"/></svg>',
 truck:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linejoin="round"><path d="M3 7h11v9H3zM14 10h4l3 3v3h-7z"/><circle cx="7" cy="18" r="1.8"/><circle cx="17" cy="18" r="1.8"/></svg>',
 cash:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="2.5" y="6" width="19" height="12" rx="2.5"/><circle cx="12" cy="12" r="3"/></svg>',
 swap:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><path d="M4 8h13l-3.5-3.5M20 16H7l3.5 3.5"/></svg>',
 check:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.6" stroke-linecap="round" stroke-linejoin="round"><path d="m4.5 12.5 5 5 10-11"/></svg>',
 headphones:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round"><path d="M4 15v-2a8 8 0 0 1 16 0v2"/><rect x="3" y="14" width="4.5" height="7" rx="2"/><rect x="16.5" y="14" width="4.5" height="7" rx="2"/></svg>',
 shirt:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linejoin="round"><path d="M8.5 4 3.5 8l3 3L8.5 9.5V20h7V9.5L17.5 11l3-3-5-4a3.5 3.5 0 0 1-7 0Z"/></svg>',
 lamp:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linejoin="round"><path d="M8 3h8l3 8H5Z"/><path d="M12 11v7M8 21h8M12 18v3"/></svg>',
 kettle:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linejoin="round"><path d="M7 10h9l1.5 10h-12Z"/><path d="M7 12 3.5 9.5M16.5 12c2.5 0 4-1.6 4-3.5M9 10c0-3 6-3 6 0"/></svg>',
 pen:'<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linejoin="round"><path d="m5 19 1-4L16.5 4.5a2.1 2.1 0 0 1 3 3L9 18Z"/><path d="m14.5 6.5 3 3"/></svg>',
};
const LOGO_SVG=`<span class="brand-mark"><svg viewBox="0 0 48 48" fill="none" aria-hidden="true"><path d="M15 38V10" stroke="#f3e5bd" stroke-width="5" stroke-linecap="round"/><path d="M33 11 18.5 24" stroke="#f3e5bd" stroke-width="5" stroke-linecap="round"/><path d="M21 26.5 34 38" stroke="#e0683c" stroke-width="5" stroke-linecap="round"/><circle cx="35.5" cy="10.5" r="3.4" fill="#d9ab4e"/></svg></span>`;
let state={
 lang:localStorage.getItem('kayan-lang')||'ar',
 theme:localStorage.getItem('kayan-theme')||'light',
 view:'home',dept:'all',query:'',sort:'featured',
 bag:JSON.parse(localStorage.getItem('kayan-bag')||'[]'),
 wish:JSON.parse(localStorage.getItem('kayan-wish')||'[]'),
 product:null,variant:null,qty:1,gallery:0,zone:'z1',coupon:false,order:null,drawer:null,
};
const $=s=>document.querySelector(s);
const IMG_BASE='img/'; /* v4: images ship with the site, no CDN */
const IMG={"Wireless Headphones": "kayan-01-headphones.webp", "Mechanical Keyboard": "kayan-02-keyboard.webp", "USB-C Charger 65W": "kayan-03-charger.webp", "Running Shoes": "kayan-04-shoes.webp", "Denim Jacket": "kayan-05-jacket.webp", "Cotton T-Shirt": "kayan-06-tshirt.webp", "Stainless Water Bottle": "kayan-07-bottle.webp", "Desk Lamp": "kayan-08-lamp.webp", "Portable Speaker": "kayan-speaker.webp", "Instant Camera": "kayan-camera.webp", "Earbuds": "kayan-earbuds.webp", "Canvas Tote": "kayan-tote.webp", "Wool Overshirt": "kayan-overshirt.webp", "Leather Belt": "kayan-belt.webp", "Stoneware Vase": "kayan-vase.webp", "Linen Throw": "kayan-throw.webp", "Wall Clock": "kayan-clock.webp", "Oak Side Table": "kayan-table.webp", "Cast Iron Skillet": "kayan-skillet.webp", "Pour-Over Kettle": "kayan-kettle.webp", "Chef's Knife": "kayan-knife.webp", "Mortar and Pestle": "kayan-mortar.webp", "Stoneware Mugs": "kayan-mugs.webp", "Linen Apron": "kayan-apron.webp", "Weekender Bag": "kayan-weekender.webp", "Passport Wallet": "kayan-wallet.webp", "Packing Cubes": "kayan-cubes.webp", "Insulated Flask": "kayan-flask.webp", "Linen Notebook": "kayan-notebook.webp", "Brass Pen": "kayan-pen.webp", "Desk Tray": "kayan-tray.webp", "Pocket Notebooks": "kayan-notes.webp"};
const t=()=>T[state.lang];
const dept=id=>DEPTS.find(d=>d.id===id);
const prod=id=>PRODUCTS.find(p=>p.id===id);
const pname=p=>state.lang==='ar'?p.nameAr:p.name;
const pdesc=p=>state.lang==='ar'?p.descAr:p.desc;
const dname=d=>state.lang==='ar'?d.ar:d.en;
const money=n=>new Intl.NumberFormat(state.lang==='ar'?'ar-EG':'en-US').format(n)+' '+t().egp;
const esc=s=>String(s).replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
function save(){localStorage.setItem('kayan-bag',JSON.stringify(state.bag));localStorage.setItem('kayan-wish',JSON.stringify(state.wish));
 localStorage.setItem('kayan-lang',state.lang);localStorage.setItem('kayan-theme',state.theme);}
function art(p,seed=0){
 const f=IMG[p.name];
 const src=f?(seed?f.replace('.webp','@d.webp'):f):'placeholder.webp';
 return `<img class="photo" src="${IMG_BASE}${src}" alt="${esc(pname(p))}" loading="lazy" decoding="async" onerror="this.onerror=null;this.src='${IMG_BASE}placeholder.webp';this.classList.add('photo-missing')">`;
}
const starSvg=on=>`<svg class="star-ic ${on?'on':''}" viewBox="0 0 24 24" aria-hidden="true"><path d="m12 3 2.7 5.6 6.1.8-4.5 4.3 1.1 6.1L12 16.9l-5.4 2.9 1.1-6.1L3.2 9.4l6.1-.8Z"/></svg>`;
function stars(p){const full=Math.round(p.rating);return `<div class="stars">${[1,2,3,4,5].map(i=>starSvg(i<=full)).join('')}<span>${p.rating} · ${p.reviews}</span></div>`}
function stockNote(p){const s=p.variants.reduce((a,v)=>a+v.stock,0);
 if(s===0)return `<div class="stock-note low">${t().out}</div>`;
 if(s<=15)return `<div class="stock-note low">${t().left} ${s} ${t().only}</div>`;
 return `<div class="stock-note">${t().inStock} · ${s}</div>`;}
function card(p,i=0){const wished=state.wish.includes(p.id);
 return `<article class="card rise" style="animation-delay:${Math.min(i,8)*45}ms">
  <div class="thumb" style="--tint:${dept(p.cat).tint}">
    <button data-open="${p.id}" aria-label="${esc(pname(p))}" style="position:absolute;inset:0;padding:0">${art(p)}</button>
    <span class="tag">${esc(dname(dept(p.cat)))}</span>
    <button class="heart ${wished?'on':''}" data-wish="${p.id}" aria-label="${t().wishlist}">${ICONS.heart}</button>
  </div>
  <div class="card-body">
    <h3><button data-open="${p.id}" style="padding:0;text-align:start;font:inherit">${esc(pname(p))}</button></h3>
    ${stars(p)}<p class="desc">${esc(pdesc(p))}</p>${stockNote(p)}
    <div class="price-row"><span class="price">${money(p.price)}</span>
    <button class="add-btn" data-add="${p.id}" aria-label="${t().add}">${ICONS.plus}</button></div>
  </div></article>`;}
function chrome(){
 document.documentElement.lang=state.lang;
 document.documentElement.dir=state.lang==='ar'?'rtl':'ltr';
 document.documentElement.dataset.theme=state.theme;
 $('#demoBar').textContent=t().demo;
 
 $('#langBtn').textContent=t().langBtn;
 $('#themeBtn').innerHTML=state.theme==='light'?ICONS.moon:ICONS.sun;
 $('#searchBtn').innerHTML=ICONS.search;
 const bagCount=state.bag.reduce((a,l)=>a+l.qty,0);
 $('#wishBtn').innerHTML=ICONS.heart+(state.wish.length?`<b>${state.wish.length}</b>`:'');
 $('#bagBtn').innerHTML=ICONS.bag+(bagCount?`<b>${bagCount}</b>`:'');
 const nav=[['home',t().home],['shop',t().shop],['account',t().account]];
 $('#mainNav').innerHTML=nav.map(([v,l])=>`<button data-nav="${v}" class="${state.view===v?'active':''}">${l}</button>`).join('');
 const mnav=[['home',ICONS.home,t().home],['shop',ICONS.grid,t().shop],['wishlist',ICONS.heart,t().wishlist],['bag',ICONS.bag,t().bag],['account',ICONS.user,t().account]];
 $('#mobileNav').innerHTML=mnav.map(([v,i,l])=>`<button data-nav="${v}" class="${state.view===v?'active':''}">${i}<span>${l}</span></button>`).join('');
 document.querySelectorAll('#mainNav [data-nav], #mobileNav [data-nav]').forEach(b=>b.onclick=()=>{
   if(b.dataset.nav==='bag')return openDrawer('bag');
   if(b.dataset.nav==='wishlist')return openDrawer('wish');
   go(b.dataset.nav);});
 $('#footer').innerHTML=`<div><div class="footer-brand">${LOGO_SVG}<span class="brand-word">${state.lang==='ar'?'كيان':'KAYAN'}<small>${state.lang==='ar'?'KAYAN':'كيان'}</small></span></div><p>${t().footerNote}</p></div>
  <div>${t().ship}<br>${t().cod} · ${t().freeShip}</div>`;
 save();
}
function go(view){state.view=view;closeDrawer();render();window.scrollTo({top:0,behavior:'smooth'});}
function render(){chrome();
 const app=$('#app');
 if(state.view==='home')app.innerHTML=viewHome();
 else if(state.view==='shop')app.innerHTML=viewShop();
 else if(state.view==='product')app.innerHTML=viewProduct();
 else if(state.view==='checkout')app.innerHTML=viewCheckout();
 else if(state.view==='success')app.innerHTML=viewSuccess();
 else if(state.view==='account')app.innerHTML=viewAccount();
 bind(app);
}
function viewHome(){
 const shelf=[PRODUCTS[0],PRODUCTS[7],PRODUCTS[18],PRODUCTS[24],PRODUCTS[29],PRODUCTS[4],PRODUCTS[12],PRODUCTS[21]];
 return `<section class="hero-band"><div class="hero-watermark">كيان</div><div class="wrap hero">
  <div class="rise"><div class="eyebrow">${t().eyebrow}</div>
   <h1>${t().heroA} <em>${t().heroB}</em></h1><p class="lede">${t().lede}</p>
   <div style="display:flex;gap:12px;flex-wrap:wrap">
    <button class="btn" data-nav="shop">${t().enter}</button>
    <a class="btn ghost" href="#shelf">${t().shelfBtn}</a></div>
   <div class="hero-meta"><span class="chip">${ICONS.truck.replace('<svg','<svg width="17" height="17"')} ${t().ship}</span>
   <span class="chip">${t().cod}</span><span class="chip">${t().freeShip}</span></div></div>
  <div class="hero-art rise">
    <div class="hero-collage">
      <figure class="hc-main">${art(PRODUCTS[7])}</figure>
      <figure class="hc-side">${art(PRODUCTS[0])}</figure>
      <figure class="hc-side2">${art(PRODUCTS[24])}</figure>
      <div class="hc-stamp">KAYAN<span>${state.lang==='ar'?'كيان':'est. Beni Suef'}</span></div>
    </div>
   <div class="hero-card"><div class="thumb">${art(shelf[1])}</div>
    <div style="flex:1"><b>${esc(pname(shelf[1]))}</b><div style="color:var(--muted);font-size:13.5px">${t().shelf}</div></div>
    <b>${money(shelf[1].price)}</b></div></div>
 </div></section>
 <div class="marquee"><div class="marquee-track">${(DEPTS.map(d=>`<span>${esc(dname(d))}</span><i aria-hidden="true">◆</i>`).join('')).repeat(3)}</div></div>
 <section class="wrap section"><div class="section-head"><div><h2>${t().depts}</h2><p>${t().deptsSub}</p></div>
  <button class="btn ghost" data-nav="shop">${t().seeAll}</button></div>
  <div class="dept-grid">${DEPTS.map(d=>{const n=PRODUCTS.filter(p=>p.cat===d.id).length;
   return `<button class="dept rise" style="--tint:${d.tint}" data-dept="${d.id}">
    <span class="dept-photo">${art(PRODUCTS.find(p=>p.cat===d.id))}</span><span class="count">${n} ${t().pieces}</span>
    <h3>${esc(dname(d))}</h3><p>${esc(state.lang==='ar'?d.arD:d.enD)}</p></button>`}).join('')}</div></section>
 <section class="wrap section" id="shelf"><div class="section-head"><div><h2>${t().shelf}</h2><p>${t().shelfSub}</p></div></div>
  <div class="grid">${shelf.map(card).join('')}</div></section>`;
}
function filtered(){
 let list=PRODUCTS.filter(p=>(state.dept==='all'||p.cat===state.dept)&&
  (!state.query||(p.name+' '+p.nameAr+' '+p.desc+' '+p.descAr).toLowerCase().includes(state.query.toLowerCase())));
 if(state.sort==='low')list.sort((a,b)=>a.price-b.price);
 if(state.sort==='high')list.sort((a,b)=>b.price-a.price);
 if(state.sort==='rate')list.sort((a,b)=>b.rating-a.rating);
 if(state.sort==='name')list.sort((a,b)=>pname(a).localeCompare(pname(b),state.lang));
 return list;
}
function viewShop(){const list=filtered();
 return `<section class="wrap"><div class="page-head"><div class="eyebrow">${t().shopEyebrow}</div>
  <h1>${t().shopTitle}</h1><p class="lede">${t().shopLede}</p></div>
  <div class="toolbar"><label class="search-box">${ICONS.search}
   <input id="searchInput" type="search" placeholder="${t().search}" value="${esc(state.query)}"></label>
   <select class="select" id="sortSelect" aria-label="Sort">
    ${[['featured',t().sortFeat],['low',t().sortLow],['high',t().sortHigh],['rate',t().sortRate],['name',t().sortName]]
      .map(([v,l])=>`<option value="${v}" ${state.sort===v?'selected':''}>${l}</option>`).join('')}
   </select></div>
  <div class="filter-row">
   <button class="filter ${state.dept==='all'?'active':''}" data-filter="all">${t().all}</button>
   ${DEPTS.map(d=>`<button class="filter ${state.dept===d.id?'active':''}" data-filter="${d.id}">${esc(dname(d))}</button>`).join('')}
  </div>
  <p style="color:var(--muted);font-weight:700">${list.length} ${t().pieces}</p>
  ${list.length?`<div class="grid">${list.map(card).join('')}</div>`
   :`<div class="empty"><h3>${t().empty}</h3><p>${t().emptySub}</p></div>`}
 </section>`;
}
function openProduct(id){state.product=prod(id);state.variant=state.product.variants.find(v=>v.stock>0)||state.product.variants[0];
 state.qty=1;state.gallery=0;go('product');}
function viewProduct(){const p=state.product||PRODUCTS[0];state.product=p;
 if(!state.variant)state.variant=p.variants[0];
 const related=PRODUCTS.filter(x=>x.cat===p.cat&&x.id!==p.id).slice(0,4);
 const wished=state.wish.includes(p.id);
 return `<section class="wrap"><button class="back-link" data-nav="shop"><span class="back-arrow" aria-hidden="true">←</span> ${t().back}</button>
 <div class="pdp"><div class="gallery rise">
   <div class="main-art"><div class="thumb" style="--tint:${dept(p.cat).tint}">${art(p,state.gallery)}
    <span class="tag">${esc(dname(dept(p.cat)))}</span></div></div>
   <div class="thumb-row">${[0,1,2].map(i=>`<button data-gallery="${i}" class="${state.gallery===i?'active':''}">
     <span class="thumb" style="--tint:${dept(p.cat).tint}">${art(p,i)}</span></button>`).join('')}</div>
   <div class="reviews"><h2 style="font-size:25px;margin-bottom:8px">${t().reviews}</h2>${stars(p)}
    ${REVIEWS.map(r=>{const [name,text]=state.lang==='ar'?r.ar:r.en;
     return `<div class="review"><div class="review-head"><span>${esc(name)}</span><span style="color:var(--brass)">${[1,2,3,4,5].map(i=>starSvg(i<=r.stars)).join('')}</span></div><p>${esc(text)}</p></div>`}).join('')}
   </div></div>
  <div class="pdp-info rise"><div class="eyebrow">${esc(dname(dept(p.cat)))}</div>
   <h1>${esc(pname(p))}</h1>${stars(p)}<p class="desc">${esc(pdesc(p))}</p>
   <div class="pdp-price">${money(p.price)}</div>${stockNote(p)}
   <h3 style="margin-top:24px;font-family:var(--font);font-size:16px">${t().variant}</h3>
   <div class="variant-row">${p.variants.map(v=>`<button class="variant ${state.variant.id===v.id?'active':''}"
     data-variant="${v.id}" ${v.stock===0?'disabled':''}>${esc(state.lang==='ar'?v.ar:v.en)} · ${v.stock}</button>`).join('')}</div>
   <div class="qty-row"><span style="font-weight:750">${t().qty}</span>
    <span class="qty"><button data-qty="-1" aria-label="-">−</button><b>${state.qty}</b><button data-qty="1" aria-label="+">+</button></span>
    <button class="icon-btn heart ${wished?'on':''}" style="position:static" data-wish="${p.id}" aria-label="${t().wishlist}">${ICONS.heart}</button></div>
   <div style="display:flex;gap:12px;flex-wrap:wrap">
    <button class="btn" data-add-current="1">${t().add}</button>
    <button class="btn brass" data-buy-now="1">${t().buyNow}</button></div>
   <div class="perks">
    <div class="perk">${ICONS.truck}${t().perkShip}</div>
    <div class="perk">${ICONS.cash}${t().perkCod}</div>
    <div class="perk">${ICONS.swap}${t().perkReturn}</div></div>
  </div></div>
 <section class="section"><div class="section-head"><h2>${t().related}</h2></div>
  <div class="grid">${related.map(card).join('')}</div></section></section>`;
}
function totals(){const sub=state.bag.reduce((a,l)=>a+prod(l.id).price*l.qty,0);
 const discount=state.coupon?Math.round(sub*.10):0;
 const zone=ZONES.find(z=>z.id===state.zone)||ZONES[0];
 const delivery=sub===0?0:(sub-discount>=zone.freeOver?0:zone.fee);
 return{sub,discount,delivery,total:sub-discount+delivery,zone};}
function totalsHtml(showDelivery=true){const x=totals();
 return `<div class="totals"><div><span>${t().subtotal}</span><b>${money(x.sub)}</b></div>
 ${x.discount?`<div class="discount"><span>${t().discount}</span><b>− ${money(x.discount)}</b></div>`:''}
 ${showDelivery?`<div><span>${t().delivery} · ${esc(state.lang==='ar'?x.zone.ar:x.zone.en)}</span><b>${x.delivery?money(x.delivery):t().freeDone.split(' ')[0]==='Free'?'Free':(state.lang==='ar'?'مجاني':'Free')}</b></div>`:''}
 <div class="grand"><span>${t().total}</span><b>${money(x.total)}</b></div></div>`;}
function progressHtml(){const x=totals(),target=x.zone.freeOver,left=Math.max(0,target-(x.sub-x.discount));
 const pct=Math.min(100,Math.round((x.sub-x.discount)/target*100));
 return `<div class="progress ${left===0?'done':''}"><p>${left===0?t().freeDone:`${t().freeLeft} ${money(left)} ${t().freeFor}`}</p>
 <div class="bar"><i style="width:${pct}%"></i></div></div>`;}
function lineHtml(l,i){const p=prod(l.id),v=p.variants.find(x=>x.id===l.variant)||p.variants[0];
 return `<div class="line-item"><div class="thumb" style="--tint:${dept(p.cat).tint}">${art(p)}</div>
 <div class="grow"><h4>${esc(pname(p))}</h4><div class="sub">${esc(state.lang==='ar'?v.ar:v.en)}</div>
 <span class="mini-qty"><button data-line-qty="${i}|-1">−</button><b>${l.qty}</b><button data-line-qty="${i}|1">+</button></span>
 <button class="remove-btn" data-line-remove="${i}">${t().remove}</button></div>
 <b>${money(p.price*l.qty)}</b></div>`;}
function openDrawer(kind){state.drawer=kind;const d=$('#drawer'),s=$('#scrim');
 const wasOpen=!d.hidden;
 s.hidden=false;d.hidden=false;document.body.classList.add('locked');
 requestAnimationFrame(()=>requestAnimationFrame(()=>{d.classList.add('open');s.classList.add('open');}));
 if(kind==='bag'){
  d.innerHTML=`<div class="drawer-head"><h2>${t().yourBag}</h2><button class="icon-btn" data-close aria-label="${t().close}">${ICONS.x}</button></div>
  <div class="drawer-body">${state.bag.length?progressHtml()+state.bag.map(lineHtml).join('')
   :`<div class="empty"><h3>${t().bagEmpty}</h3><p>${t().bagEmptySub}</p></div>`}</div>
  ${state.bag.length?`<div class="drawer-foot">${totalsHtml(false)}
   <button class="btn" data-nav="checkout" style="width:100%">${t().checkout}</button></div>`:''}`;
 }else{
  d.innerHTML=`<div class="drawer-head"><h2>${t().yourWish}</h2><button class="icon-btn" data-close aria-label="${t().close}">${ICONS.x}</button></div>
  <div class="drawer-body">${state.wish.length?state.wish.map(id=>{const p=prod(id);
   return `<div class="line-item"><div class="thumb" style="--tint:${dept(p.cat).tint}">${art(p)}</div>
   <div class="grow"><h4>${esc(pname(p))}</h4><div class="sub">${money(p.price)}</div>
   <button class="remove-btn" data-wish="${p.id}">${t().remove}</button></div>
   <button class="btn ghost" style="padding:9px 14px" data-add="${p.id}">${t().moveBag}</button></div>`}).join('')
   :`<div class="empty"><h3>${t().wishEmpty}</h3><p>${t().wishEmptySub}</p></div>`}</div>`;
 }
 bind(d);
}
function closeDrawer(){if(!state.drawer&&$('#drawer').hidden)return;state.drawer=null;
 const d=$('#drawer'),s=$('#scrim');d.classList.remove('open');s.classList.remove('open');
 document.body.classList.remove('locked');
 setTimeout(()=>{if(!state.drawer){d.hidden=true;s.hidden=true;}},340);}
function toast(msg){const el=$('#toast');el.textContent=msg;el.hidden=false;
 clearTimeout(toast._h);toast._h=setTimeout(()=>el.hidden=true,2400);}
function addToBag(id,variantId,qty=1){const p=prod(id);
 const v=p.variants.find(x=>x.id===variantId&&x.stock>0)||p.variants.find(x=>x.stock>0)||p.variants[0];
 const line=state.bag.find(l=>l.id===id&&l.variant===v.id);
 if(line)line.qty=Math.min(v.stock||99,line.qty+qty);else state.bag.push({id,variant:v.id,qty});
 chrome();toast(t().added+' · '+pname(p));}
function viewCheckout(){
 if(!state.bag.length)return `<section class="wrap"><div class="empty"><h3>${t().bagEmpty}</h3>
  <p>${t().bagEmptySub}</p><button class="btn" data-nav="shop">${t().enter}</button></div></section>`;
 return `<section class="wrap"><div class="page-head"><div class="eyebrow">KAYAN</div>
  <h1>${t().coTitle}</h1><p class="lede">${t().coSub}</p></div>
 <div class="checkout"><form class="panel form" id="checkoutForm" novalidate>
   <h2>${t().details}</h2>
   <div class="two">
    <label class="field">${t().name}<input name="name" autocomplete="name"><span class="err" data-err="name"></span></label>
    <label class="field">${t().phone}<input name="phone" inputmode="tel" autocomplete="tel" placeholder="01xxxxxxxxx"><span class="err" data-err="phone"></span></label>
   </div>
   <label class="field">${t().email}<input name="email" type="email" autocomplete="email"><span class="err" data-err="email"></span></label>
   <div class="two">
    <label class="field">${t().city}<input name="city"><span class="err" data-err="city"></span></label>
    <label class="field">${t().address}<input name="address"><span class="err" data-err="address"></span></label>
   </div>
   <label class="field">${t().notes}<textarea name="notes" rows="2"></textarea></label>
   <h2 style="margin-top:8px">${t().zone}</h2>
   <div class="zone-grid">${ZONES.map(z=>`<button type="button" class="zone ${state.zone===z.id?'active':''}" data-zone="${z.id}">
     <span><b>${esc(state.lang==='ar'?z.ar:z.en)}</b><span>${z.eta[0]}–${z.eta[1]} ${t().days} · ${t().freeShip.replace('1,500',z.freeOver.toLocaleString()).replace('١٥٠٠',z.freeOver)}</span></span>
     <b>${money(z.fee)}</b></button>`).join('')}</div>
   <div class="cod">${ICONS.cash}<span>${t().codTitle}<small>${t().codSub}</small></span></div>
   <button class="btn brass" type="submit" style="width:100%;padding:16px">${t().placeOrder}</button>
  </form>
  <aside class="panel"><h2>${t().summary}</h2>${progressHtml()}
   <div>${state.bag.map(lineHtml).join('')}</div>
   <div style="margin:18px 0"><label class="field">${t().coupon}</label>
    <div class="coupon-row"><input id="couponInput" placeholder="${t().couponPh}" value="${state.coupon?'KAYAN10':''}">
    <button class="btn ghost" type="button" id="couponBtn">${t().apply}</button></div>
    <p id="couponMsg" style="font-weight:700;color:var(--brand)"></p></div>
   ${totalsHtml(true)}</aside></div></section>`;
}
function viewSuccess(){const o=state.order||{code:'KYN-DEMO',total:0};
 return `<section class="wrap"><div class="success rise">
  <div class="ring">${ICONS.check}</div><h1>${t().thanks}</h1><p class="lede" style="margin-inline:auto">${t().thanksSub}</p>
  <div><span style="color:var(--muted);font-weight:700">${t().orderNo}</span><br><span class="order-code">${esc(o.code)}</span></div>
  <p><b>${t().total}: ${money(o.total)}</b> · ${t().codTitle}</p>
  <div class="trail"><div class="step done">${t().step1}</div><div class="step done">${t().step2}</div>
   <div class="step">${t().step3}</div><div class="step">${t().step4}</div></div>
  <button class="btn" data-nav="shop">${t().keepShopping}</button></div></section>`;}
function viewAccount(){
 const orders=[{code:'KYN-2481',status:t().delivered,total:3492,items:pname(PRODUCTS[18])},
  {code:'KYN-2517',status:t().onWay,total:2910,items:pname(PRODUCTS[0])},
  {code:'KYN-2530',status:t().preparing,total:1746,items:pname(PRODUCTS[22])}];
 return `<section class="wrap"><div class="page-head"><div class="eyebrow">KAYAN</div>
  <h1>${t().account}</h1><p class="lede">${t().accountSub}</p></div>
  <h2 style="font-size:30px;margin-top:18px">${t().demoOrders}</h2>
  <div class="account-grid">${orders.map(o=>`<div class="order-card rise">
   <div class="top"><span>${o.code}</span><span class="status-pill">${o.status}</span></div>
   <p style="color:var(--muted)">${esc(o.items)}</p><b>${money(o.total)}</b> · ${t().cod}</div>`).join('')}</div>
  <div class="panel" style="margin-bottom:44px"><h2>${t().addresses}</h2>
   <p><b>${state.lang==='ar'?'البيت':'Home'}</b> — ${state.lang==='ar'?'بني سويف، شارع الروضة':'Beni Suef, Rawda Street'}</p>
   <p><b>${state.lang==='ar'?'الشغل':'Work'}</b> — ${state.lang==='ar'?'القاهرة، وسط البلد':'Cairo, Downtown'}</p></div>
 </section>`;
}
function bind(root){
 root.querySelectorAll('[data-nav]').forEach(b=>b.onclick=()=>{
   if(b.dataset.nav==='bag')return openDrawer('bag');
   if(b.dataset.nav==='wishlist')return openDrawer('wish');
   go(b.dataset.nav);});
 root.querySelectorAll('[data-open]').forEach(b=>b.onclick=()=>openProduct(b.dataset.open));
 root.querySelectorAll('[data-dept]').forEach(b=>b.onclick=()=>{state.dept=b.dataset.dept;go('shop');});
 root.querySelectorAll('[data-filter]').forEach(b=>b.onclick=()=>{state.dept=b.dataset.filter;render();});
 root.querySelectorAll('[data-add]').forEach(b=>b.onclick=()=>{addToBag(b.dataset.add);
   if(state.drawer)openDrawer(state.drawer);});
 root.querySelectorAll('[data-wish]').forEach(b=>b.onclick=()=>{
   const id=b.dataset.wish;
   state.wish=state.wish.includes(id)?state.wish.filter(x=>x!==id):[...state.wish,id];
   chrome();if(state.drawer)openDrawer(state.drawer);else render();});
 root.querySelectorAll('[data-close]').forEach(b=>b.onclick=closeDrawer);
 root.querySelectorAll('[data-line-qty]').forEach(b=>b.onclick=()=>{
   const[i,d]=b.dataset.lineQty.split('|').map(Number);
   state.bag[i].qty+=d;if(state.bag[i].qty<1)state.bag.splice(i,1);
   chrome();if(state.drawer)openDrawer('bag');else render();});
 root.querySelectorAll('[data-line-remove]').forEach(b=>b.onclick=()=>{
   state.bag.splice(Number(b.dataset.lineRemove),1);chrome();
   if(state.drawer)openDrawer('bag');else render();});
 const search=root.querySelector('#searchInput');
 if(search)search.oninput=()=>{state.query=search.value;
   const pos=search.selectionStart;render();
   const n=$('#searchInput');n.focus();n.setSelectionRange(pos,pos);};
 const sort=root.querySelector('#sortSelect');
 if(sort)sort.onchange=()=>{state.sort=sort.value;render();};
 root.querySelectorAll('[data-variant]').forEach(b=>b.onclick=()=>{
   state.variant=state.product.variants.find(v=>v.id===b.dataset.variant);state.qty=1;render();});
 root.querySelectorAll('[data-gallery]').forEach(b=>b.onclick=()=>{state.gallery=Number(b.dataset.gallery);render();});
 root.querySelectorAll('[data-qty]').forEach(b=>b.onclick=()=>{
   state.qty=Math.max(1,Math.min(state.variant.stock||1,state.qty+Number(b.dataset.qty)));render();});
 const addCur=root.querySelector('[data-add-current]');
 if(addCur)addCur.onclick=()=>addToBag(state.product.id,state.variant.id,state.qty);
 const buy=root.querySelector('[data-buy-now]');
 if(buy)buy.onclick=()=>{addToBag(state.product.id,state.variant.id,state.qty);go('checkout');};
 root.querySelectorAll('[data-zone]').forEach(b=>b.onclick=()=>{
   const form=$('#checkoutForm');const keep={};
   if(form)new FormData(form).forEach((v,k)=>keep[k]=v);
   state.zone=b.dataset.zone;render();
   const f2=$('#checkoutForm');Object.entries(keep).forEach(([k,v])=>{if(f2.elements[k])f2.elements[k].value=v;});});
 const couponBtn=root.querySelector('#couponBtn');
 if(couponBtn)couponBtn.onclick=()=>{
   const code=$('#couponInput').value.trim().toUpperCase();
   if(code==='KAYAN10'){state.coupon=true;render();const m=$('#couponMsg');if(m)m.textContent=t().couponOk;toast(t().couponOk);}
   else{state.coupon=false;const m=$('#couponMsg');m.textContent=t().couponBad;m.style.color='var(--danger)';}};
 const form=root.querySelector('#checkoutForm');
 if(form)form.onsubmit=e=>{e.preventDefault();
   const fd=new FormData(form);let ok=true;
   const check=(name,valid,msg)=>{const el=form.querySelector(`[data-err="${name}"]`);
     el.textContent=valid?'':msg;if(!valid)ok=false;};
   check('name',String(fd.get('name')||'').trim().length>=2,t().errName);
   check('phone',/^01[0125]\d{8}$/.test(String(fd.get('phone')||'').replace(/\s/g,'')),t().errPhone);
   check('email',/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(String(fd.get('email')||'')),t().errEmail);
   check('city',String(fd.get('city')||'').trim().length>=2,t().errCity);
   check('address',String(fd.get('address')||'').trim().length>=5,t().errAddress);
   if(!ok)return;
   state.order={code:'KYN-'+Math.floor(1000+Math.random()*9000),total:totals().total};
   state.bag=[];state.coupon=false;go('success');};
}
$('#langBtn').onclick=()=>{state.lang=state.lang==='ar'?'en':'ar';render();};
$('#themeBtn').onclick=()=>{state.theme=state.theme==='light'?'dark':'light';render();};
$('#bagBtn').onclick=()=>openDrawer('bag');
$('#wishBtn').onclick=()=>openDrawer('wish');
$('#searchBtn').onclick=()=>{go('shop');setTimeout(()=>{const s=$('#searchInput');if(s)s.focus();},60);};
$('#scrim').onclick=closeDrawer;
document.addEventListener('keydown',e=>{if(e.key==='Escape')closeDrawer();});
document.querySelector('.brand').onclick=()=>go('home');
/* v4 keyboard: hide bottom nav + toast while typing, track visual viewport */
(function(){
 const vv=window.visualViewport;
 function kb(){
   const h=vv?vv.height:window.innerHeight;
   document.documentElement.style.setProperty('--vvh',h+'px');
   const focused=document.activeElement&&document.activeElement.matches('input,textarea,select');
   const open=(vv&&(window.innerHeight-vv.height>120))||focused;
   document.body.classList.toggle('kb-open',!!open);
 }
 if(vv){vv.addEventListener('resize',kb);vv.addEventListener('scroll',kb);} window.addEventListener('resize',kb);
 document.addEventListener('focusin',e=>{
   if(e.target.matches('input,textarea,select')){document.body.classList.add('kb-open');
     setTimeout(()=>e.target.scrollIntoView({block:'center',behavior:'smooth'}),280);}});
 document.addEventListener('focusout',()=>setTimeout(()=>{
   if(!document.activeElement||!document.activeElement.matches('input,textarea,select'))
     document.body.classList.remove('kb-open');kb();},60));
 kb();
})();
render();
