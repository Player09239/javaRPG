package chaos.rpg.Utilities;

public class Bar {
    public static String coloredBar(int current, int max) {
        double pct = (current / max) * 100;

        if (pct >= 100) return Color.green("100% [██████████████████████████████████████████████████]");
        if (pct >= 98)  return Color.green("98%  [█████████████████████████████████████████████████ ]");
        if (pct >= 96)  return Color.green("96%  [████████████████████████████████████████████████  ]");
        if (pct >= 94)  return Color.green("94%  [███████████████████████████████████████████████   ]");
        if (pct >= 92)  return Color.green("92%  [██████████████████████████████████████████████    ]");
        if (pct >= 90)  return Color.green("90%  [█████████████████████████████████████████████     ]");

        if (pct >= 88)  return Color.green("88%  [████████████████████████████████████████████      ]");
        if (pct >= 86)  return Color.green("86%  [███████████████████████████████████████████       ]");
        if (pct >= 84)  return Color.green("84%  [██████████████████████████████████████████        ]");
        if (pct >= 82)  return Color.green("82%  [█████████████████████████████████████████         ]");
        if (pct >= 80)  return Color.green("80%  [████████████████████████████████████████          ]");

        if (pct >= 78)  return Color.green("78%  [███████████████████████████████████████           ]");
        if (pct >= 76)  return Color.green("76%  [██████████████████████████████████████            ]");
        if (pct >= 74)  return Color.yellow("74%  [█████████████████████████████████████             ]");
        if (pct >= 72)  return Color.yellow("72%  [████████████████████████████████████              ]");
        if (pct >= 70)  return Color.yellow("70%  [███████████████████████████████████               ]");

        if (pct >= 68)  return Color.yellow("68%  [██████████████████████████████████                ]");
        if (pct >= 66)  return Color.yellow("66%  [█████████████████████████████████                 ]");
        if (pct >= 64)  return Color.yellow("64%  [████████████████████████████████                  ]");
        if (pct >= 62)  return Color.yellow("62%  [███████████████████████████████                   ]");
        if (pct >= 60)  return Color.yellow("60%  [██████████████████████████████                    ]");

        if (pct >= 58)  return Color.orange("58%  [█████████████████████████████                     ]");
        if (pct >= 56)  return Color.orange("56%  [████████████████████████████                      ]");
        if (pct >= 54)  return Color.yellow("54%  [███████████████████████████                       ]");
        if (pct >= 52)  return Color.yellow("52%  [██████████████████████████                        ]");
        if (pct >= 50)  return Color.yellow("50%  [█████████████████████████                         ]");

        if (pct >= 48)  return Color.orange("48%  [████████████████████████                          ]");
        if (pct >= 46)  return Color.orange("46%  [███████████████████████                           ]");
        if (pct >= 44)  return Color.orange("44%  [██████████████████████                            ]");
        if (pct >= 42)  return Color.orange("42%  [█████████████████████                             ]");
        if (pct >= 40)  return Color.orange("40%  [████████████████████                              ]");

        if (pct >= 38)  return Color.orange("38%  [███████████████████                               ]");
        if (pct >= 36)  return Color.orange("36%  [██████████████████                                ]");
        if (pct >= 34)  return Color.orange("34%  [█████████████████                                 ]");
        if (pct >= 32)  return Color.orange("32%  [████████████████                                  ]");
        if (pct >= 30)  return Color.orange("30%  [███████████████                                   ]");

        if (pct >= 28)  return Color.orange("28%  [██████████████                                    ]");
        if (pct >= 26)  return Color.orange("26%  [█████████████                                     ]");
        if (pct >= 24)  return Color.orange("24%  [████████████                                      ]");
        if (pct >= 22)  return Color.red("22%  [███████████                                       ]");
        if (pct >= 20)  return Color.red("20%  [██████████                                        ]");

        if (pct >= 18)  return Color.red("18%  [█████████                                         ]");
        if (pct >= 16)  return Color.red("16%  [████████                                          ]");
        if (pct >= 14)  return Color.red("14%  [███████                                           ]");
        if (pct >= 12)  return Color.red("12%  [██████                                            ]");
        if (pct >= 10)  return Color.red("10%  [█████                                             ]");

        if (pct >= 8)   return Color.red("8%   [████                                              ]");
        if (pct >= 6)   return Color.red("6%   [███                                               ]");
        if (pct >= 4)   return Color.red("4%   [██                                                ]");
        if (pct >= 2)   return Color.red("2%   [█                                                 ]");

        return Color.red("0%   [                                                  ]");
    }

    public static String barify(int current, int max) {
        double pct = (current / max) * 100;

        if (pct >= 100) return "100% [██████████████████████████████████████████████████]";
        if (pct >= 98)  return "98%  [█████████████████████████████████████████████████ ]";
        if (pct >= 96)  return "96%  [████████████████████████████████████████████████  ]";
        if (pct >= 94)  return "94%  [███████████████████████████████████████████████   ]";
        if (pct >= 92)  return "92%  [██████████████████████████████████████████████    ]";
        if (pct >= 90)  return "90%  [█████████████████████████████████████████████     ]";

        if (pct >= 88)  return "88%  [████████████████████████████████████████████      ]";
        if (pct >= 86)  return "86%  [███████████████████████████████████████████       ]";
        if (pct >= 84)  return "84%  [██████████████████████████████████████████        ]";
        if (pct >= 82)  return "82%  [█████████████████████████████████████████         ]";
        if (pct >= 80)  return "80%  [████████████████████████████████████████          ]";

        if (pct >= 78)  return "78%  [███████████████████████████████████████           ]";
        if (pct >= 76)  return "76%  [██████████████████████████████████████            ]";
        if (pct >= 74)  return "74%  [█████████████████████████████████████             ]";
        if (pct >= 72)  return "72%  [████████████████████████████████████              ]";
        if (pct >= 70)  return "70%  [███████████████████████████████████               ]";

        if (pct >= 68)  return "68%  [██████████████████████████████████                ]";
        if (pct >= 66)  return "66%  [█████████████████████████████████                 ]";
        if (pct >= 64)  return "64%  [████████████████████████████████                  ]";
        if (pct >= 62)  return "62%  [███████████████████████████████                   ]";
        if (pct >= 60)  return "60%  [██████████████████████████████                    ]";

        if (pct >= 58)  return "58%  [█████████████████████████████                     ]";
        if (pct >= 56)  return "56%  [████████████████████████████                      ]";
        if (pct >= 54)  return "54%  [███████████████████████████                       ]";
        if (pct >= 52)  return "52%  [██████████████████████████                        ]";
        if (pct >= 50)  return "50%  [█████████████████████████                         ]";

        if (pct >= 48)  return "48%  [████████████████████████                          ]";
        if (pct >= 46)  return "46%  [███████████████████████                           ]";
        if (pct >= 44)  return "44%  [██████████████████████                            ]";
        if (pct >= 42)  return "42%  [█████████████████████                             ]";
        if (pct >= 40)  return "40%  [████████████████████                              ]";

        if (pct >= 38)  return "38%  [███████████████████                               ]";
        if (pct >= 36)  return "36%  [██████████████████                                ]";
        if (pct >= 34)  return "34%  [█████████████████                                 ]";
        if (pct >= 32)  return "32%  [████████████████                                  ]";
        if (pct >= 30)  return "30%  [███████████████                                   ]";

        if (pct >= 28)  return "28%  [██████████████                                    ]";
        if (pct >= 26)  return "26%  [█████████████                                     ]";
        if (pct >= 24)  return "24%  [████████████                                      ]";
        if (pct >= 22)  return "22%  [███████████                                       ]";
        if (pct >= 20)  return "20%  [██████████                                        ]";

        if (pct >= 18)  return "18%  [█████████                                         ]";
        if (pct >= 16)  return "16%  [████████                                          ]";
        if (pct >= 14)  return "14%  [███████                                           ]";
        if (pct >= 12)  return "12%  [██████                                            ]";
        if (pct >= 10)  return "10%  [█████                                             ]";

        if (pct >= 8)   return "8%   [████                                              ]";
        if (pct >= 6)   return "6%   [███                                               ]";
        if (pct >= 4)   return "4%   [██                                                ]";
        if (pct >= 2)   return "2%   [█                                                 ]";

        return "0%   [                                                  ]";
    }
}
