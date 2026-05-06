/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.InsuranceInfoDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Vector;
/*     */ 
/*     */ public class AccountInfoBS extends BSSupport {
/*  19 */   static String neizi = "1";
/*  20 */   static String waizi = "2";
/*  21 */   static String other = "5";
/*  22 */   static Map<String, String> map = null;
/*     */   static {
/*  24 */     map = new HashMap<String, String>();
/*  25 */     map.put("100", neizi);
/*  26 */     map.put("110", neizi);
/*  27 */     map.put("120", neizi);
/*  28 */     map.put("130", neizi);
/*  29 */     map.put("140", neizi);
/*  30 */     map.put("141", neizi);
/*  31 */     map.put("142", neizi);
/*  32 */     map.put("143", neizi);
/*  33 */     map.put("149", neizi);
/*  34 */     map.put("150", neizi);
/*  35 */     map.put("151", neizi);
/*  36 */     map.put("159", neizi);
/*  37 */     map.put("160", neizi);
/*  38 */     map.put("170", neizi);
/*  39 */     map.put("171", neizi);
/*  40 */     map.put("172", neizi);
/*  41 */     map.put("173", neizi);
/*  42 */     map.put("174", neizi);
/*  43 */     map.put("175", neizi);
/*  44 */     map.put("179", neizi);
/*  45 */     map.put("190", neizi);
/*  46 */     map.put("200", neizi);
/*  47 */     map.put("210", neizi);
/*  48 */     map.put("220", neizi);
/*  49 */     map.put("230", neizi);
/*  50 */     map.put("240", neizi);
/*  51 */     map.put("290", neizi);
/*  52 */     map.put("300", waizi);
/*  53 */     map.put("310", waizi);
/*  54 */     map.put("320", waizi);
/*  55 */     map.put("330", waizi);
/*  56 */     map.put("340", waizi);
/*  57 */     map.put("390", waizi);
/*  58 */     map.put("900", other);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<AccountJsonObjectDTO.FinancePara> getAccount(Double flag1, Double flag2, Double flag3, Double flag4, String eac070, String aab019, String aab020, String ezd001) throws AppException {
/*  67 */     AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/*  68 */     List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/*     */ 
/*     */     
/*  71 */     if (flag1.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("1")) {
/*  72 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/*  73 */       fp_bj.setAaa157("202301");
/*  74 */       fp_bj.setEad018(flag1);
/*  75 */       fpLst.add(fp_bj);
/*  76 */     } else if (flag1.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("10") || aab019.equals("70")) && (((String)map.get(aab020)).equals("2") || ((String)map.get(aab020)).equals("5"))) {
/*  77 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/*  78 */       fp_bj.setAaa157("202302");
/*  79 */       fp_bj.setEad018(flag1);
/*  80 */       fpLst.add(fp_bj);
/*  81 */     } else if (flag1.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("10") || aab019.equals("70")) && ezd001.equals("24")) {
/*  82 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/*  83 */       fp_bj.setAaa157("202303");
/*  84 */       fp_bj.setEad018(flag1);
/*  85 */       fpLst.add(fp_bj);
/*  86 */     } else if (flag1.doubleValue() != 0.0D && eac070.equals("0") && aab019.equals("30")) {
/*  87 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/*  88 */       fp_bj.setAaa157("202304");
/*  89 */       fp_bj.setEad018(flag1);
/*  90 */       fpLst.add(fp_bj);
/*  91 */     } else if (flag1.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("20") || aab019.equals("21") || aab019.equals("22") || aab019.equals("23") || aab019.equals("24") || aab019.equals("31") || aab019.equals("40") || aab019.equals("50"))) {
/*  92 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/*  93 */       fp_bj.setAaa157("202305");
/*  94 */       fp_bj.setEad018(flag1);
/*  95 */       fpLst.add(fp_bj);
/*  96 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("1")) {
/*  97 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/*  98 */       fp_bj.setAaa157("202311");
/*  99 */       fp_bj.setEad018(flag1);
/* 100 */       fpLst.add(fp_bj);
/* 101 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("2")) {
/* 102 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 103 */       fp_bj.setAaa157("202312");
/* 104 */       fp_bj.setEad018(flag1);
/* 105 */       fpLst.add(fp_bj);
/* 106 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && (aab019.equals("10") || aab019.equals("70")) && ezd001.equals("24")) {
/* 107 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 108 */       fp_bj.setAaa157("202313");
/* 109 */       fp_bj.setEad018(flag1);
/* 110 */       fpLst.add(fp_bj);
/* 111 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && ((String)map.get(aab020)).equals("5")) {
/* 112 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 113 */       fp_bj.setAaa157("202316");
/* 114 */       fp_bj.setEad018(flag1);
/* 115 */       fpLst.add(fp_bj);
/* 116 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && aab019.equals("30")) {
/* 117 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 118 */       fp_bj.setAaa157("202314");
/* 119 */       fp_bj.setEad018(flag1);
/* 120 */       fpLst.add(fp_bj);
/* 121 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && (aab019.equals("20") || aab019.equals("21") || aab019.equals("22") || aab019.equals("23") || aab019.equals("24") || aab019.equals("31") || aab019.equals("40") || aab019.equals("50"))) {
/* 122 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 123 */       fp_bj.setAaa157("202315");
/* 124 */       fp_bj.setEad018(flag1);
/* 125 */       fpLst.add(fp_bj);
/* 126 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("1")) {
/* 127 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 128 */       fp_bj.setAaa157("202321");
/* 129 */       fp_bj.setEad018(flag1);
/* 130 */       fpLst.add(fp_bj);
/* 131 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("2")) {
/* 132 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 133 */       fp_bj.setAaa157("202322");
/* 134 */       fp_bj.setEad018(flag1);
/* 135 */       fpLst.add(fp_bj);
/* 136 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && (aab019.equals("10") || aab019.equals("70")) && ezd001.equals("24")) {
/* 137 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 138 */       fp_bj.setAaa157("202323");
/* 139 */       fp_bj.setEad018(flag1);
/* 140 */       fpLst.add(fp_bj);
/* 141 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && aab019.equals("30")) {
/* 142 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 143 */       fp_bj.setAaa157("202324");
/* 144 */       fp_bj.setEad018(flag1);
/* 145 */       fpLst.add(fp_bj);
/* 146 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && (aab019.equals("20") || aab019.equals("21") || aab019.equals("22") || aab019.equals("23") || aab019.equals("24") || aab019.equals("31") || aab019.equals("40") || aab019.equals("50"))) {
/* 147 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 148 */       fp_bj.setAaa157("202325");
/* 149 */       fp_bj.setEad018(flag1);
/* 150 */       fpLst.add(fp_bj);
/* 151 */     } else if (flag1.doubleValue() != 0.0D && (eac070.equals("0") || eac070.equals("1")) && aab019.equals("00") && ((String)map.get(aab020)).equals("5")) {
/* 152 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 153 */       fp_bj.setAaa157("202324");
/* 154 */       fp_bj.setEad018(flag1);
/* 155 */       fpLst.add(fp_bj);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 160 */     if (flag2.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("5")) {
/* 161 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj2 = new AccountJsonObjectDTO.FinancePara(dto);
/* 162 */       fp_bj2.setAaa157("202306");
/* 163 */       fp_bj2.setEad018(flag2);
/* 164 */       fpLst.add(fp_bj2);
/* 165 */     } else if (flag2.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("5")) {
/* 166 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj2 = new AccountJsonObjectDTO.FinancePara(dto);
/* 167 */       fp_bj2.setAaa157("202326");
/* 168 */       fp_bj2.setEad018(flag2);
/* 169 */       fpLst.add(fp_bj2);
/* 170 */     } else if (flag2.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && ((String)map.get(aab020)).equals("5")) {
/* 171 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj2 = new AccountJsonObjectDTO.FinancePara(dto);
/* 172 */       fp_bj2.setAaa157("202316");
/* 173 */       fp_bj2.setEad018(flag2);
/* 174 */       fpLst.add(fp_bj2);
/* 175 */     } else if (flag2.doubleValue() != 0.0D && (eac070.equals("0") || eac070.equals("1")) && aab019.equals("00") && (((String)map.get(aab020)).equals("5") || ((String)map.get(aab020)).equals("900"))) {
/* 176 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj2 = new AccountJsonObjectDTO.FinancePara(dto);
/* 177 */       fp_bj2.setAaa157("202306");
/* 178 */       fp_bj2.setEad018(flag2);
/* 179 */       fpLst.add(fp_bj2);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 185 */     if (flag3.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("1")) {
/* 186 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 187 */       fp_bj1.setAaa157("202331");
/* 188 */       fp_bj1.setEad018(flag3);
/* 189 */       fpLst.add(fp_bj1);
/* 190 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("0") || eac070.equals("1")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("5")) {
/* 191 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 192 */       fp_bj1.setAaa157("202346");
/* 193 */       fp_bj1.setEad018(flag3);
/* 194 */       fpLst.add(fp_bj1);
/* 195 */     } else if (flag3.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("2")) {
/* 196 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 197 */       fp_bj1.setAaa157("202332");
/* 198 */       fp_bj1.setEad018(flag3);
/* 199 */       fpLst.add(fp_bj1);
/* 200 */     } else if (flag3.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("10") || aab019.equals("70")) && ezd001.equals("24")) {
/* 201 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 202 */       fp_bj1.setAaa157("202333");
/* 203 */       fp_bj1.setEad018(flag3);
/* 204 */       fpLst.add(fp_bj1);
/* 205 */     } else if (flag3.doubleValue() != 0.0D && eac070.equals("0") && aab019.equals("30")) {
/* 206 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 207 */       fp_bj1.setAaa157("202334");
/* 208 */       fp_bj1.setEad018(flag3);
/* 209 */       fpLst.add(fp_bj1);
/* 210 */     } else if (flag3.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("20") || aab019.equals("21") || aab019.equals("22") || aab019.equals("23") || aab019.equals("24") || aab019.equals("31") || aab019.equals("40") || aab019.equals("50"))) {
/* 211 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 212 */       fp_bj1.setAaa157("202335");
/* 213 */       fp_bj1.setEad018(flag3);
/* 214 */       fpLst.add(fp_bj1);
/* 215 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("1")) {
/* 216 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 217 */       fp_bj1.setAaa157("202341");
/* 218 */       fp_bj1.setEad018(flag3);
/* 219 */       fpLst.add(fp_bj1);
/*     */     }
/* 221 */     else if (flag3.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("2")) {
/* 222 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 223 */       fp_bj1.setAaa157("202342");
/* 224 */       fp_bj1.setEad018(flag3);
/* 225 */       fpLst.add(fp_bj1);
/* 226 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && (aab019.equals("10") || aab019.equals("70")) && ezd001.equals("24")) {
/* 227 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 228 */       fp_bj1.setAaa157("202343");
/* 229 */       fp_bj1.setEad018(flag3);
/* 230 */       fpLst.add(fp_bj1);
/* 231 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && aab019.equals("30")) {
/* 232 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 233 */       fp_bj1.setAaa157("202344");
/* 234 */       fp_bj1.setEad018(flag3);
/* 235 */       fpLst.add(fp_bj1);
/* 236 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && (aab019.equals("20") || aab019.equals("21") || aab019.equals("22") || aab019.equals("23") || aab019.equals("24") || aab019.equals("31") || aab019.equals("40") || aab019.equals("50"))) {
/* 237 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 238 */       fp_bj1.setAaa157("202345");
/* 239 */       fp_bj1.setEad018(flag3);
/* 240 */       fpLst.add(fp_bj1);
/* 241 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("1")) {
/* 242 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 243 */       fp_bj1.setAaa157("202351");
/* 244 */       fp_bj1.setEad018(flag3);
/* 245 */       fpLst.add(fp_bj1);
/* 246 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("2")) {
/* 247 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 248 */       fp_bj1.setAaa157("202352");
/* 249 */       fp_bj1.setEad018(flag3);
/* 250 */       fpLst.add(fp_bj1);
/* 251 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && (aab019.equals("10") || aab019.equals("70")) && ezd001.equals("24")) {
/* 252 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 253 */       fp_bj1.setAaa157("202353");
/* 254 */       fp_bj1.setEad018(flag3);
/* 255 */       fpLst.add(fp_bj1);
/* 256 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && aab019.equals("30")) {
/* 257 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 258 */       fp_bj1.setAaa157("202354");
/* 259 */       fp_bj1.setEad018(flag3);
/* 260 */       fpLst.add(fp_bj1);
/* 261 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && (aab019.equals("20") || aab019.equals("21") || aab019.equals("22") || aab019.equals("23") || aab019.equals("24") || aab019.equals("31") || aab019.equals("40") || aab019.equals("50"))) {
/* 262 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 263 */       fp_bj1.setAaa157("202355");
/* 264 */       fp_bj1.setEad018(flag3);
/* 265 */       fpLst.add(fp_bj1);
/* 266 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && ((String)map.get(aab020)).equals("5")) {
/* 267 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 268 */       fp_bj1.setAaa157("202346");
/* 269 */       fp_bj1.setEad018(flag3);
/* 270 */       fpLst.add(fp_bj1);
/* 271 */     } else if (flag3.doubleValue() != 0.0D && (eac070.equals("0") || eac070.equals("1")) && aab019.equals("00") && ((String)map.get(aab020)).equals("5")) {
/* 272 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 273 */       fp_bj1.setAaa157("202346");
/* 274 */       fp_bj1.setEad018(flag3);
/* 275 */       fpLst.add(fp_bj1);
/*     */     } 
/*     */ 
/*     */     
/* 279 */     if (flag4.doubleValue() != 0.0D && eac070.equals("0") && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("5")) {
/* 280 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj3 = new AccountJsonObjectDTO.FinancePara(dto);
/* 281 */       fp_bj3.setAaa157("202336");
/* 282 */       fp_bj3.setEad018(flag4);
/* 283 */       fpLst.add(fp_bj3);
/* 284 */     } else if (flag4.doubleValue() != 0.0D && (eac070.equals("2") || eac070.equals("4") || eac070.equals("5") || eac070.equals("6")) && (aab019.equals("10") || aab019.equals("70")) && ((String)map.get(aab020)).equals("5")) {
/* 285 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj3 = new AccountJsonObjectDTO.FinancePara(dto);
/* 286 */       fp_bj3.setAaa157("202346");
/* 287 */       fp_bj3.setEad018(flag4);
/* 288 */       fpLst.add(fp_bj3);
/* 289 */     } else if (flag4.doubleValue() != 0.0D && (eac070.equals("1") || eac070.equals("3")) && ((String)map.get(aab020)).equals("5")) {
/* 290 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj3 = new AccountJsonObjectDTO.FinancePara(dto);
/* 291 */       fp_bj3.setAaa157("202356");
/* 292 */       fp_bj3.setEad018(flag4);
/* 293 */       fpLst.add(fp_bj3);
/* 294 */     } else if (flag4.doubleValue() != 0.0D && eac070.equals("0") && aab019.equals("00") && ((String)map.get(aab020)).equals("5")) {
/* 295 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj3 = new AccountJsonObjectDTO.FinancePara(dto);
/* 296 */       fp_bj3.setAaa157("202356");
/* 297 */       fp_bj3.setEad018(flag4);
/* 298 */       fpLst.add(fp_bj3);
/*     */     } 
/*     */     
/* 301 */     return fpLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InsuranceInfoDTO findInsuranceInfo(Long aaz159, Long aaz001, Long aac001) throws AppException {
/* 312 */     HBSession sess = HBUtil.getHBSession();
/* 313 */     InsuranceInfoDTO dto = new InsuranceInfoDTO();
/* 314 */     StringBuffer sql = new StringBuffer();
/* 315 */     sql.append("select distinct a.eac070,d.aab019,d.aab020,b.ezd001,f.aac003,e.aab004,f.eac001,d.aab001 from ac02 a,Ac20Ac25 b,ab02 c,ab01 d,ae10 e,ac01 f where a.aaz159=b.aaz159 and b.aaz001=c.aaz001 and c.aaz001=d.aaz001 and d.aaz001=e.aaz001 and a.aac001=f.aac001 and a.aac001=" + aac001 + " and b.aaz001=" + aaz001 + " and a.aaz159=" + aaz159);
/* 316 */     CommonQueryBS query = new CommonQueryBS();
/* 317 */     query.setConnection(sess.connection());
/* 318 */     query.setQuerySQL(sql.toString());
/* 319 */     Vector<?> vector = query.query();
/* 320 */     Iterator<?> iterator = vector.iterator();
/* 321 */     while (iterator.hasNext()) {
/* 322 */       HashMap hp = (HashMap)iterator.next();
/* 323 */       CopyIgnoreProperty.copyHashMap(hp, dto);
/*     */     } 
/* 325 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\AccountInfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
