/*     */ package WEB.com.insigma.siis.local.module.fundcollection.financedealwith;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.financedealwith.Ac38DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FinanceDealWithBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(Ac38DTO dto) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  42 */     FinanceTradeInterface ftce = new FinanceTradeInterface();
/*  43 */     String aac013 = null;
/*     */     
/*  45 */     Query query_ac10 = sess.createQuery(" from Ac10 a where a.aac001=:aac001 and a.aac155='EAC310'");
/*  46 */     query_ac10.setLong("aac001", dto.getAac001_1().longValue());
/*  47 */     List<Ac10> ac10Lst = query_ac10.list();
/*  48 */     if (ac10Lst != null && !ac10Lst.isEmpty()) {
/*     */       
/*  50 */       Ac10 ac10 = ac10Lst.get(0);
/*  51 */       ac10.setAac156(dto.getEac310());
/*  52 */       sess.update(ac10);
/*     */     } else {
/*  54 */       Ac10 ac10 = new Ac10();
/*  55 */       ac10.setAac001(dto.getAac001_1());
/*  56 */       ac10.setAac156(dto.getEac310());
/*  57 */       ac10.setAac155("EAC310");
/*  58 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_Aaz305")));
/*  59 */       sess.save(ac10);
/*     */     } 
/*     */     
/*  62 */     if (!dto.getEab009().equalsIgnoreCase("109")) {
/*  63 */       Query query_ac01 = sess.createQuery(" from Ac01 a where a.aac001=:aac001 ");
/*  64 */       query_ac01.setLong("aac001", dto.getAac001_1().longValue());
/*  65 */       List<Ac01> ac01Lst = query_ac01.list();
/*  66 */       if (ac01Lst != null && !ac01Lst.isEmpty()) {
/*     */         
/*  68 */         Ac01 ac01 = ac01Lst.get(0);
/*  69 */         ac01.setEab009(dto.getEab009());
/*  70 */         ac01.setAab301(dto.getAab301());
/*  71 */         sess.update(ac01);
/*     */       } 
/*     */     } 
/*     */     
/*  75 */     sess.flush();
/*     */ 
/*     */     
/*  78 */     Query query_ac20 = sess.createQuery(" from Ac20 a where a.aac001=:aac001 and a.aae140='12' ");
/*  79 */     query_ac20.setLong("aac001", dto.getAac001_1().longValue());
/*  80 */     List<Ac20> ac20Lst = query_ac20.list();
/*  81 */     if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  82 */       aac013 = ((Ac20)ac20Lst.get(0)).getAac013();
/*     */     }
/*     */     
/*  85 */     PersonnelShuXingDTO persondto = (new ShuXingAlterBS()).getPersonnelShuXing(dto.getAac001_1());
/*  86 */     Query query = sess.createQuery(" from Ac38 a where a.aac001=:aac001 and a.aae078='0' ");
/*  87 */     query.setLong("aac001", dto.getAac001_1().longValue());
/*  88 */     List<Ac38> ac38Lst = query.list();
/*  89 */     if (ac38Lst != null && !ac38Lst.isEmpty()) {
/*  90 */       Long aae002_1 = Long.valueOf(0L);
/*  91 */       Long aaz001_1 = Long.valueOf(0L);
/*  92 */       Long aae002_2 = Long.valueOf(0L);
/*  93 */       Long aaz001_2 = Long.valueOf(0L);
/*  94 */       Double aae020 = Double.valueOf(0.0D);
/*  95 */       Double aae021 = Double.valueOf(0.0D);
/*  96 */       Double aae022 = Double.valueOf(0.0D);
/*  97 */       Double aae023 = Double.valueOf(0.0D);
/*     */       
/*  99 */       Double aae024 = Double.valueOf(0.0D);
/* 100 */       Long ead001_yb = Long.valueOf(0L);
/* 101 */       Double aae025 = Double.valueOf(0.0D);
/* 102 */       Long ead001_sh = Long.valueOf(0L);
/* 103 */       Double aae026 = Double.valueOf(0.0D);
/* 104 */       Long ead001_hf = Long.valueOf(0L);
/* 105 */       Double aae027 = Double.valueOf(0.0D);
/* 106 */       for (int i = 0; i < ac38Lst.size(); i++) {
/* 107 */         if (((Ac38)ac38Lst.get(i)).getAaa121().equalsIgnoreCase("T20022")) {
/* 108 */           aae020 = Double.valueOf(aae020.doubleValue() + ((Ac38)ac38Lst.get(i)).getAae022().doubleValue());
/* 109 */           aae021 = Double.valueOf(aae021.doubleValue() + ((Ac38)ac38Lst.get(i)).getAae020().doubleValue());
/* 110 */           aae002_1 = ((Ac38)ac38Lst.get(i)).getAae002();
/* 111 */           aaz001_1 = ((Ac38)ac38Lst.get(i)).getAaz001();
/* 112 */         } else if (((Ac38)ac38Lst.get(i)).getAaa121().equalsIgnoreCase("A21009") || ((Ac38)ac38Lst.get(i)).getAaa121().equalsIgnoreCase("A21006") || ((Ac38)ac38Lst.get(i)).getAaa121().equalsIgnoreCase("A21001")) {
/* 113 */           aae022 = Double.valueOf(aae022.doubleValue() + ((Ac38)ac38Lst.get(i)).getAae022().doubleValue());
/* 114 */           aae023 = Double.valueOf(aae023.doubleValue() + ((Ac38)ac38Lst.get(i)).getAae020().doubleValue());
/* 115 */           aae002_2 = ((Ac38)ac38Lst.get(i)).getAae002();
/* 116 */           if (!((Ac38)ac38Lst.get(i)).getAaa121().equalsIgnoreCase("A21001")) {
/* 117 */             aaz001_2 = ((Ac38)ac38Lst.get(i)).getAaz001();
/*     */           }
/* 119 */         } else if (((Ac38)ac38Lst.get(i)).getAaa121().equalsIgnoreCase("A20062")) {
/* 120 */           aae024 = Double.valueOf(aae024.doubleValue() + ((Ac38)ac38Lst.get(i)).getAae022().doubleValue());
/* 121 */           ead001_yb = ((Ac38)ac38Lst.get(i)).getEad001();
/* 122 */         } else if (((Ac38)ac38Lst.get(i)).getAaa121().equalsIgnoreCase("T20025")) {
/* 123 */           aae025 = Double.valueOf(aae025.doubleValue() + ((Ac38)ac38Lst.get(i)).getAae022().doubleValue() + ((Ac38)ac38Lst.get(i)).getAae020().doubleValue());
/* 124 */           ead001_sh = ((Ac38)ac38Lst.get(i)).getEad001();
/* 125 */         } else if (((Ac38)ac38Lst.get(i)).getAaa121().equalsIgnoreCase("A21004")) {
/* 126 */           aae026 = Double.valueOf(aae026.doubleValue() + ((Ac38)ac38Lst.get(i)).getAae022().doubleValue());
/* 127 */           ead001_hf = ((Ac38)ac38Lst.get(i)).getEad001();
/*     */         } 
/*     */       } 
/* 130 */       aae027 = Double.valueOf(aae024.doubleValue() + aae025.doubleValue() + aae026.doubleValue());
/* 131 */       List<FinanceTradeInterfaceDTO> ftdtolist = new ArrayList<FinanceTradeInterfaceDTO>();
/* 132 */       if (aae020.doubleValue() + aae021.doubleValue() + aae022.doubleValue() + aae023.doubleValue() == 0.0D) {
/* 133 */         if (aae024.doubleValue() != 0.0D) {
/* 134 */           FinanceTradeInterfaceDTO dto4 = new FinanceTradeInterfaceDTO();
/* 135 */           dto4.setEad001(ead001_yb);
/* 136 */           dto4.setFlag("0");
/* 137 */           ftdtolist.add(dto4);
/*     */         } 
/*     */         
/* 140 */         if (aae025.doubleValue() != 0.0D) {
/* 141 */           FinanceTradeInterfaceDTO dto5 = new FinanceTradeInterfaceDTO();
/* 142 */           dto5.setEad001(ead001_sh);
/* 143 */           dto5.setFlag("1");
/* 144 */           ftdtolist.add(dto5);
/*     */         } 
/*     */         
/* 147 */         if (aae026.doubleValue() != 0.0D) {
/* 148 */           FinanceTradeInterfaceDTO dto6 = new FinanceTradeInterfaceDTO();
/* 149 */           dto6.setEad001(ead001_hf);
/* 150 */           dto6.setFlag("1");
/* 151 */           ftdtolist.add(dto6);
/*     */         } 
/*     */         
/* 154 */         ftce.FinanceCZ615Trade(dto.getAac001_1(), Long.valueOf(0L), ftdtolist, dto.getEab009());
/* 155 */       } else if (aae022.doubleValue() + aae023.doubleValue() - aae020.doubleValue() - aae021.doubleValue() <= 0.0D) {
/*     */         
/* 157 */         if (aae022.doubleValue() + aae023.doubleValue() - aae020.doubleValue() - aae021.doubleValue() < 0.0D)
/*     */         {
/*     */ 
/*     */           
/* 161 */           FinancePayDTO ft = new FinancePayDTO();
/*     */           
/* 163 */           ft.setAaa121("T20022");
/* 164 */           ft.setAaz002(dto.getAaz002());
/* 165 */           ft.setAae002(aae002_1);
/* 166 */           ft.setEad031(Double.valueOf(Arith.add(aae022.doubleValue(), aae023.doubleValue())));
/* 167 */           ft.setAac001(dto.getAac001_1());
/* 168 */           ft.setAaz001(aaz001_1);
/*     */           
/* 170 */           List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*     */           
/* 172 */           FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */           
/* 174 */           FindOrgInfoRtnDTO dto_1 = getAab001(aaz001_1);
/* 175 */           fpa.setAab004(dto_1.getAab004());
/* 176 */           fpa.setAab001(dto_1.getAab001());
/* 177 */           fpa.setEac001(persondto.getEac001());
/* 178 */           fpa.setAac003(persondto.getAac003());
/* 179 */           fpa.setAab019(dto_1.getAab019());
/* 180 */           fpa.setAab020(dto_1.getAab020());
/*     */           
/* 182 */           List<ItemDTO> list = new ArrayList<ItemDTO>();
/* 183 */           ItemDTO itemdto = new ItemDTO();
/* 184 */           if (aac013.equalsIgnoreCase("2")) {
/* 185 */             itemdto.setAaa157("120564");
/*     */           } else {
/* 187 */             itemdto.setAaa157("12056E");
/*     */           } 
/* 189 */           itemdto.setEad018(Double.valueOf(Arith.add(aae022.doubleValue(), aae023.doubleValue())));
/* 190 */           list.add(itemdto);
/* 191 */           fundList.addAll(list);
/* 192 */           ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 193 */           StringBuffer sb = new StringBuffer();
/* 194 */           JSONObject jsonin = JSONObject.fromObject(ft);
/* 195 */           sb.append(jsonin.toString());
/* 196 */           sb.append(";");
/* 197 */           JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 198 */           sb.append(jsonarr.toString());
/* 199 */           sb.append(";");
/* 200 */           jsonin = JSONObject.fromObject(fpa);
/* 201 */           sb.append(jsonin.toString());
/*     */           
/* 203 */           String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 204 */           JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 205 */           if (jsonobj.getInt("ri_ret") != 0) {
/* 206 */             throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */           }
/* 208 */           Long ead001_d1 = Long.valueOf(jsonobj.getLong("ead001"));
/* 209 */           FinanceTradeInterfaceDTO dto1 = new FinanceTradeInterfaceDTO();
/* 210 */           dto1.setEad001(Long.valueOf(ead001_d1.longValue()));
/* 211 */           dto1.setFlag("1");
/* 212 */           ftdtolist.add(dto1);
/*     */           
/* 214 */           if (aae027.doubleValue() != 0.0D) {
/* 215 */             if (aae020.doubleValue() - aae022.doubleValue() - aae023.doubleValue() <= aae027.doubleValue())
/*     */             {
/*     */ 
/*     */               
/* 219 */               FinancePayDTO ft1 = new FinancePayDTO();
/*     */               
/* 221 */               ft1.setAaa121("T20026");
/* 222 */               ft1.setAaz002(dto.getAaz002());
/* 223 */               ft1.setAae002(aae002_1);
/* 224 */               ft1.setEad031(Double.valueOf(aae020.doubleValue() + aae021.doubleValue() - aae022.doubleValue() - aae023.doubleValue()));
/* 225 */               ft1.setAac001(dto.getAac001_1());
/* 226 */               ft1.setAaz001(aaz001_1);
/*     */               
/* 228 */               List<ItemDTO> fundList1 = new ArrayList<ItemDTO>();
/*     */               
/* 230 */               FinanacePayAssistantDTO fpa1 = new FinanacePayAssistantDTO();
/*     */               
/* 232 */               fpa1.setAab004(dto_1.getAab004());
/* 233 */               fpa1.setAab001(dto_1.getAab001());
/* 234 */               fpa1.setEac001(persondto.getEac001());
/* 235 */               fpa1.setAac003(persondto.getAac003());
/* 236 */               fpa1.setAab019(dto_1.getAab019());
/* 237 */               fpa1.setAab020(dto_1.getAab020());
/*     */               
/* 239 */               List<ItemDTO> list1 = new ArrayList<ItemDTO>();
/* 240 */               ItemDTO itemdto1 = new ItemDTO();
/* 241 */               if (aac013.equalsIgnoreCase("2")) {
/* 242 */                 itemdto1.setAaa157("120574");
/*     */               } else {
/* 244 */                 itemdto1.setAaa157("12057E");
/*     */               } 
/* 246 */               itemdto1.setEad018(Double.valueOf(aae020.doubleValue() + aae021.doubleValue() - aae022.doubleValue() - aae023.doubleValue()));
/* 247 */               list1.add(itemdto1);
/* 248 */               fundList1.addAll(list1);
/* 249 */               ft1.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 250 */               StringBuffer sb1 = new StringBuffer();
/* 251 */               JSONObject jsonin1 = JSONObject.fromObject(ft1);
/* 252 */               sb1.append(jsonin1.toString());
/* 253 */               sb1.append(";");
/* 254 */               JSONArray jsonarr1 = JSONArray.fromObject(fundList1);
/* 255 */               sb1.append(jsonarr1.toString());
/* 256 */               sb1.append(";");
/* 257 */               jsonin1 = JSONObject.fromObject(fpa1);
/* 258 */               sb1.append(jsonin1.toString());
/*     */               
/* 260 */               String jsonout1 = (new FinanceInterface()).financeinterface(sb1.toString());
/* 261 */               JSONObject jsonobj1 = JSONObject.fromObject(jsonout1);
/* 262 */               if (jsonobj1.getInt("ri_ret") != 0) {
/* 263 */                 throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj1.getString("rv_msg"));
/*     */               }
/* 265 */               Long ead001_d2 = Long.valueOf(jsonobj1.getLong("ead001"));
/* 266 */               FinanceTradeInterfaceDTO dtod2 = new FinanceTradeInterfaceDTO();
/* 267 */               dtod2.setEad001(Long.valueOf(ead001_d2.longValue()));
/* 268 */               dtod2.setFlag("1");
/* 269 */               ftdtolist.add(dtod2);
/*     */             
/*     */             }
/*     */             else
/*     */             {
/*     */               
/* 275 */               FinancePayDTO ft1 = new FinancePayDTO();
/*     */               
/* 277 */               ft1.setAaa121("T20026");
/* 278 */               ft1.setAaz002(dto.getAaz002());
/* 279 */               ft1.setAae002(aae002_1);
/* 280 */               ft1.setEad031(aae027);
/* 281 */               ft1.setAac001(dto.getAac001_1());
/* 282 */               ft1.setAaz001(aaz001_1);
/*     */               
/* 284 */               List<ItemDTO> fundList1 = new ArrayList<ItemDTO>();
/*     */               
/* 286 */               FinanacePayAssistantDTO fpa1 = new FinanacePayAssistantDTO();
/*     */               
/* 288 */               fpa1.setAab004(dto_1.getAab004());
/* 289 */               fpa1.setAab001(dto_1.getAab001());
/* 290 */               fpa1.setEac001(persondto.getEac001());
/* 291 */               fpa1.setAac003(persondto.getAac003());
/* 292 */               fpa1.setAab019(dto_1.getAab019());
/* 293 */               fpa1.setAab020(dto_1.getAab020());
/*     */               
/* 295 */               List<ItemDTO> list1 = new ArrayList<ItemDTO>();
/* 296 */               ItemDTO itemdto1 = new ItemDTO();
/* 297 */               if (aac013.equalsIgnoreCase("2")) {
/* 298 */                 itemdto1.setAaa157("120574");
/*     */               } else {
/* 300 */                 itemdto1.setAaa157("12057E");
/*     */               } 
/* 302 */               itemdto1.setEad018(aae027);
/* 303 */               list1.add(itemdto1);
/* 304 */               fundList1.addAll(list1);
/* 305 */               ft1.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 306 */               StringBuffer sb1 = new StringBuffer();
/* 307 */               JSONObject jsonin1 = JSONObject.fromObject(ft1);
/* 308 */               sb1.append(jsonin1.toString());
/* 309 */               sb1.append(";");
/* 310 */               JSONArray jsonarr1 = JSONArray.fromObject(fundList1);
/* 311 */               sb1.append(jsonarr1.toString());
/* 312 */               sb1.append(";");
/* 313 */               jsonin1 = JSONObject.fromObject(fpa1);
/* 314 */               sb1.append(jsonin1.toString());
/*     */               
/* 316 */               String jsonout1 = (new FinanceInterface()).financeinterface(sb1.toString());
/* 317 */               JSONObject jsonobj1 = JSONObject.fromObject(jsonout1);
/* 318 */               if (jsonobj1.getInt("ri_ret") != 0) {
/* 319 */                 throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj1.getString("rv_msg"));
/*     */               }
/* 321 */               Long ead001_d2 = Long.valueOf(jsonobj1.getLong("ead001"));
/* 322 */               FinanceTradeInterfaceDTO dtod2 = new FinanceTradeInterfaceDTO();
/* 323 */               dtod2.setEad001(Long.valueOf(ead001_d2.longValue()));
/* 324 */               dtod2.setFlag("1");
/* 325 */               ftdtolist.add(dtod2);
/*     */ 
/*     */ 
/*     */               
/* 329 */               FinancePayDTO ft2 = new FinancePayDTO();
/*     */               
/* 331 */               ft2.setAaa121("T20023");
/* 332 */               ft2.setAaz002(dto.getAaz002());
/* 333 */               ft2.setAae002(aae002_1);
/* 334 */               ft2.setEad031(Double.valueOf(aae020.doubleValue() + aae021.doubleValue() - aae022.doubleValue() - aae023.doubleValue() - aae027.doubleValue()));
/* 335 */               ft2.setAac001(dto.getAac001_1());
/* 336 */               ft2.setAaz001(aaz001_1);
/*     */               
/* 338 */               List<ItemDTO> fundList2 = new ArrayList<ItemDTO>();
/*     */               
/* 340 */               FinanacePayAssistantDTO fpa2 = new FinanacePayAssistantDTO();
/*     */               
/* 342 */               fpa2.setAab004(dto_1.getAab004());
/* 343 */               fpa2.setAab001(dto_1.getAab001());
/* 344 */               fpa2.setEac001(persondto.getEac001());
/* 345 */               fpa2.setAac003(persondto.getAac003());
/* 346 */               fpa2.setAab019(dto_1.getAab019());
/* 347 */               fpa2.setAab020(dto_1.getAab020());
/*     */               
/* 349 */               List<ItemDTO> list2 = new ArrayList<ItemDTO>();
/* 350 */               ItemDTO itemdto2 = new ItemDTO();
/* 351 */               if (aac013.equalsIgnoreCase("2")) {
/* 352 */                 itemdto2.setAaa157("120571");
/*     */               } else {
/* 354 */                 itemdto2.setAaa157("120570");
/*     */               } 
/* 356 */               itemdto2.setEad018(Double.valueOf(aae020.doubleValue() + aae021.doubleValue() - aae022.doubleValue() - aae023.doubleValue() - aae027.doubleValue()));
/* 357 */               list2.add(itemdto2);
/* 358 */               fundList2.addAll(list2);
/* 359 */               ft2.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 360 */               StringBuffer sb2 = new StringBuffer();
/* 361 */               JSONObject jsonin2 = JSONObject.fromObject(ft2);
/* 362 */               sb2.append(jsonin2.toString());
/* 363 */               sb2.append(";");
/* 364 */               JSONArray jsonarr2 = JSONArray.fromObject(fundList2);
/* 365 */               sb2.append(jsonarr2.toString());
/* 366 */               sb2.append(";");
/* 367 */               jsonin2 = JSONObject.fromObject(fpa2);
/* 368 */               sb2.append(jsonin2.toString());
/*     */               
/* 370 */               String jsonout2 = (new FinanceInterface()).financeinterface(sb2.toString());
/* 371 */               JSONObject jsonobj2 = JSONObject.fromObject(jsonout2);
/* 372 */               if (jsonobj2.getInt("ri_ret") != 0) {
/* 373 */                 throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj2.getString("rv_msg"));
/*     */               }
/* 375 */               Long ead001_d3 = Long.valueOf(jsonobj2.getLong("ead001"));
/* 376 */               FinanceTradeInterfaceDTO dtod3 = new FinanceTradeInterfaceDTO();
/* 377 */               dtod3.setEad001(Long.valueOf(ead001_d3.longValue()));
/* 378 */               dtod3.setFlag("1");
/* 379 */               ftdtolist.add(dtod3);
/*     */             }
/*     */           
/*     */           }
/*     */           else {
/*     */             
/* 385 */             FinancePayDTO ft2 = new FinancePayDTO();
/*     */             
/* 387 */             ft2.setAaa121("T20023");
/* 388 */             ft2.setAaz002(dto.getAaz002());
/* 389 */             ft2.setAae002(aae002_1);
/* 390 */             ft2.setEad031(Double.valueOf(aae020.doubleValue() + aae021.doubleValue() - aae022.doubleValue() - aae023.doubleValue()));
/* 391 */             ft2.setAac001(dto.getAac001_1());
/* 392 */             ft2.setAaz001(aaz001_1);
/*     */             
/* 394 */             List<ItemDTO> fundList2 = new ArrayList<ItemDTO>();
/*     */             
/* 396 */             FinanacePayAssistantDTO fpa2 = new FinanacePayAssistantDTO();
/*     */             
/* 398 */             fpa2.setAab004(dto_1.getAab004());
/* 399 */             fpa2.setAab001(dto_1.getAab001());
/* 400 */             fpa2.setEac001(persondto.getEac001());
/* 401 */             fpa2.setAac003(persondto.getAac003());
/* 402 */             fpa2.setAab019(dto_1.getAab019());
/* 403 */             fpa2.setAab020(dto_1.getAab020());
/*     */             
/* 405 */             List<ItemDTO> list2 = new ArrayList<ItemDTO>();
/* 406 */             ItemDTO itemdto2 = new ItemDTO();
/* 407 */             if (aac013.equalsIgnoreCase("2")) {
/* 408 */               itemdto2.setAaa157("120571");
/*     */             } else {
/* 410 */               itemdto2.setAaa157("120570");
/*     */             } 
/* 412 */             itemdto2.setEad018(Double.valueOf(aae020.doubleValue() + aae021.doubleValue() - aae022.doubleValue() - aae023.doubleValue()));
/* 413 */             list2.add(itemdto2);
/* 414 */             fundList2.addAll(list2);
/* 415 */             ft2.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 416 */             StringBuffer sb2 = new StringBuffer();
/* 417 */             JSONObject jsonin2 = JSONObject.fromObject(ft2);
/* 418 */             sb2.append(jsonin2.toString());
/* 419 */             sb2.append(";");
/* 420 */             JSONArray jsonarr2 = JSONArray.fromObject(fundList2);
/* 421 */             sb2.append(jsonarr2.toString());
/* 422 */             sb2.append(";");
/* 423 */             jsonin2 = JSONObject.fromObject(fpa2);
/* 424 */             sb2.append(jsonin2.toString());
/*     */             
/* 426 */             String jsonout2 = (new FinanceInterface()).financeinterface(sb2.toString());
/* 427 */             JSONObject jsonobj2 = JSONObject.fromObject(jsonout2);
/* 428 */             if (jsonobj2.getInt("ri_ret") != 0) {
/* 429 */               throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj2.getString("rv_msg"));
/*     */             }
/*     */             
/* 432 */             Long ead001_d2 = Long.valueOf(jsonobj2.getLong("ead001"));
/* 433 */             FinanceTradeInterfaceDTO dtod2 = new FinanceTradeInterfaceDTO();
/* 434 */             dtod2.setEad001(Long.valueOf(ead001_d2.longValue()));
/* 435 */             dtod2.setFlag("1");
/* 436 */             ftdtolist.add(dtod2);
/*     */           } 
/*     */           
/* 439 */           if (aae022.doubleValue() + aae023.doubleValue() != 0.0D) {
/*     */             
/* 441 */             String ead001_1 = financeinterface("A21002", Double.valueOf(0.0D), Double.valueOf(aae022.doubleValue() + aae023.doubleValue()), aae002_2, aaz001_2, dto.getAac001_1(), name);
/* 442 */             FinanceTradeInterfaceDTO dto2 = new FinanceTradeInterfaceDTO();
/* 443 */             dto2.setEad001(Long.valueOf(ead001_1));
/* 444 */             dto2.setFlag("0");
/* 445 */             ftdtolist.add(dto2);
/* 446 */             String ead001_2 = financeinterface("A21009", Double.valueOf(0.0D), Double.valueOf(0.0D), aae002_2, aaz001_2, dto.getAac001_1(), name);
/* 447 */             FinanceTradeInterfaceDTO dto3 = new FinanceTradeInterfaceDTO();
/* 448 */             dto3.setEad001(Long.valueOf(ead001_2));
/* 449 */             dto3.setFlag("0");
/* 450 */             ftdtolist.add(dto3);
/* 451 */             updateac38(dto.getAac001_1(), Long.valueOf(ead001_2));
/*     */           } 
/*     */ 
/*     */           
/* 455 */           if (aae024.doubleValue() != 0.0D) {
/* 456 */             FinanceTradeInterfaceDTO dto4 = new FinanceTradeInterfaceDTO();
/* 457 */             dto4.setEad001(ead001_yb);
/* 458 */             dto4.setFlag("0");
/* 459 */             ftdtolist.add(dto4);
/*     */           } 
/*     */           
/* 462 */           if (aae025.doubleValue() != 0.0D) {
/* 463 */             FinanceTradeInterfaceDTO dto5 = new FinanceTradeInterfaceDTO();
/* 464 */             dto5.setEad001(ead001_sh);
/* 465 */             dto5.setFlag("1");
/* 466 */             ftdtolist.add(dto5);
/*     */           } 
/*     */           
/* 469 */           if (aae026.doubleValue() != 0.0D) {
/* 470 */             FinanceTradeInterfaceDTO dto6 = new FinanceTradeInterfaceDTO();
/* 471 */             dto6.setEad001(ead001_hf);
/* 472 */             dto6.setFlag("1");
/* 473 */             ftdtolist.add(dto6);
/*     */           } 
/*     */           
/* 476 */           ftce.FinanceCZ615Trade(dto.getAac001_1(), Long.valueOf(0L), ftdtolist, dto.getEab009());
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */         else
/*     */         {
/*     */ 
/*     */ 
/*     */           
/* 486 */           FinancePayDTO ft = new FinancePayDTO();
/*     */           
/* 488 */           ft.setAaa121("T20022");
/* 489 */           ft.setAaz002(dto.getAaz002());
/* 490 */           ft.setAae002(aae002_1);
/* 491 */           ft.setEad031(Double.valueOf(Arith.add(aae022.doubleValue(), aae023.doubleValue())));
/* 492 */           ft.setAac001(dto.getAac001_1());
/* 493 */           ft.setAaz001(aaz001_1);
/*     */           
/* 495 */           List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*     */           
/* 497 */           FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */           
/* 499 */           FindOrgInfoRtnDTO dto_1 = getAab001(aaz001_1);
/* 500 */           fpa.setAab004(dto_1.getAab004());
/* 501 */           fpa.setAab001(dto_1.getAab001());
/* 502 */           fpa.setEac001(persondto.getEac001());
/* 503 */           fpa.setAac003(persondto.getAac003());
/* 504 */           fpa.setAab019(dto_1.getAab019());
/* 505 */           fpa.setAab020(dto_1.getAab020());
/*     */           
/* 507 */           List<ItemDTO> list = new ArrayList<ItemDTO>();
/* 508 */           ItemDTO itemdto = new ItemDTO();
/* 509 */           if (aac013.equalsIgnoreCase("2")) {
/* 510 */             itemdto.setAaa157("120564");
/*     */           } else {
/* 512 */             itemdto.setAaa157("12056E");
/*     */           } 
/* 514 */           itemdto.setEad018(Double.valueOf(Arith.add(aae022.doubleValue(), aae023.doubleValue())));
/* 515 */           list.add(itemdto);
/* 516 */           fundList.addAll(list);
/* 517 */           ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 518 */           StringBuffer sb = new StringBuffer();
/* 519 */           JSONObject jsonin = JSONObject.fromObject(ft);
/* 520 */           sb.append(jsonin.toString());
/* 521 */           sb.append(";");
/* 522 */           JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 523 */           sb.append(jsonarr.toString());
/* 524 */           sb.append(";");
/* 525 */           jsonin = JSONObject.fromObject(fpa);
/* 526 */           sb.append(jsonin.toString());
/*     */           
/* 528 */           String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 529 */           JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 530 */           if (jsonobj.getInt("ri_ret") != 0) {
/* 531 */             throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */           }
/*     */           
/* 534 */           Long ead001_zf = Long.valueOf(jsonobj.getLong("ead001"));
/* 535 */           FinanceTradeInterfaceDTO dto1 = new FinanceTradeInterfaceDTO();
/* 536 */           dto1.setEad001(ead001_zf);
/* 537 */           dto1.setFlag("1");
/* 538 */           ftdtolist.add(dto1);
/*     */ 
/*     */           
/* 541 */           String ead001_1 = financeinterface("A21002", Double.valueOf(0.0D), aae020, aae002_2, aaz001_2, dto.getAac001_1(), name);
/* 542 */           FinanceTradeInterfaceDTO dto2 = new FinanceTradeInterfaceDTO();
/* 543 */           dto2.setEad001(Long.valueOf(ead001_1));
/* 544 */           dto2.setFlag("0");
/* 545 */           ftdtolist.add(dto2);
/* 546 */           String ead001_2 = financeinterface("A21009", Double.valueOf(0.0D), Double.valueOf(0.0D), aae002_2, aaz001_2, dto.getAac001_1(), name);
/* 547 */           FinanceTradeInterfaceDTO dto3 = new FinanceTradeInterfaceDTO();
/* 548 */           dto3.setEad001(Long.valueOf(ead001_2));
/* 549 */           dto3.setFlag("0");
/* 550 */           ftdtolist.add(dto3);
/* 551 */           updateac38(dto.getAac001_1(), Long.valueOf(ead001_2));
/*     */ 
/*     */           
/* 554 */           if (aae024.doubleValue() != 0.0D) {
/* 555 */             FinanceTradeInterfaceDTO dto4 = new FinanceTradeInterfaceDTO();
/* 556 */             dto4.setEad001(ead001_yb);
/* 557 */             dto4.setFlag("0");
/* 558 */             ftdtolist.add(dto4);
/*     */           } 
/*     */           
/* 561 */           if (aae025.doubleValue() != 0.0D) {
/* 562 */             FinanceTradeInterfaceDTO dto5 = new FinanceTradeInterfaceDTO();
/* 563 */             dto5.setEad001(ead001_sh);
/* 564 */             dto5.setFlag("1");
/* 565 */             ftdtolist.add(dto5);
/*     */           } 
/*     */           
/* 568 */           if (aae026.doubleValue() != 0.0D) {
/* 569 */             FinanceTradeInterfaceDTO dto6 = new FinanceTradeInterfaceDTO();
/* 570 */             dto6.setEad001(ead001_hf);
/* 571 */             dto6.setFlag("1");
/* 572 */             ftdtolist.add(dto6);
/*     */           } 
/*     */           
/* 575 */           ftce.FinanceCZ615Trade(dto.getAac001_1(), Long.valueOf(0L), ftdtolist, dto.getEab009());
/*     */         }
/*     */       
/*     */       }
/* 579 */       else if (aae022.doubleValue() + aae023.doubleValue() - aae020.doubleValue() - aae021.doubleValue() <= 0.0D) {
/*     */ 
/*     */ 
/*     */         
/* 583 */         FinancePayDTO ft = new FinancePayDTO();
/*     */         
/* 585 */         ft.setAaa121("T20022");
/* 586 */         ft.setAaz002(dto.getAaz002());
/* 587 */         ft.setAae002(aae002_1);
/* 588 */         ft.setEad031(Double.valueOf(aae022.doubleValue() + aae023.doubleValue()));
/* 589 */         ft.setAac001(dto.getAac001_1());
/* 590 */         ft.setAaz001(aaz001_1);
/*     */         
/* 592 */         List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*     */         
/* 594 */         FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */         
/* 596 */         FindOrgInfoRtnDTO dto_1 = getAab001(aaz001_1);
/* 597 */         fpa.setAab004(dto_1.getAab004());
/* 598 */         fpa.setAab001(dto_1.getAab001());
/* 599 */         fpa.setEac001(persondto.getEac001());
/* 600 */         fpa.setAac003(persondto.getAac003());
/* 601 */         fpa.setAab019(dto_1.getAab019());
/* 602 */         fpa.setAab020(dto_1.getAab020());
/*     */         
/* 604 */         List<ItemDTO> list = new ArrayList<ItemDTO>();
/* 605 */         ItemDTO itemdto = new ItemDTO();
/* 606 */         if (aac013.equalsIgnoreCase("2")) {
/* 607 */           itemdto.setAaa157("120564");
/*     */         } else {
/* 609 */           itemdto.setAaa157("12056E");
/*     */         } 
/* 611 */         itemdto.setEad018(aae020);
/* 612 */         list.add(itemdto);
/* 613 */         ItemDTO itemdto1 = new ItemDTO();
/* 614 */         if (aac013.equalsIgnoreCase("2")) {
/* 615 */           itemdto1.setAaa157("120565");
/*     */         } else {
/* 617 */           itemdto1.setAaa157("12056H");
/*     */         } 
/* 619 */         itemdto1.setEad018(Double.valueOf(aae022.doubleValue() + aae023.doubleValue() - aae020.doubleValue() - aae021.doubleValue()));
/* 620 */         list.add(itemdto1);
/* 621 */         fundList.addAll(list);
/* 622 */         ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 623 */         StringBuffer sb = new StringBuffer();
/* 624 */         JSONObject jsonin = JSONObject.fromObject(ft);
/* 625 */         sb.append(jsonin.toString());
/* 626 */         sb.append(";");
/* 627 */         JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 628 */         sb.append(jsonarr.toString());
/* 629 */         sb.append(";");
/* 630 */         jsonin = JSONObject.fromObject(fpa);
/* 631 */         sb.append(jsonin.toString());
/*     */         
/* 633 */         String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 634 */         JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 635 */         if (jsonobj.getInt("ri_ret") != 0) {
/* 636 */           throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */         }
/* 638 */         Long ead001_zf = Long.valueOf(jsonobj.getLong("ead001"));
/* 639 */         FinanceTradeInterfaceDTO dto1 = new FinanceTradeInterfaceDTO();
/* 640 */         dto1.setEad001(ead001_zf);
/* 641 */         dto1.setFlag("1");
/* 642 */         ftdtolist.add(dto1);
/*     */ 
/*     */         
/* 645 */         String ead001_1 = financeinterface("A21002", Double.valueOf(0.0D), Double.valueOf(aae022.doubleValue() + aae023.doubleValue()), aae002_2, aaz001_2, dto.getAac001_1(), name);
/* 646 */         FinanceTradeInterfaceDTO dto2 = new FinanceTradeInterfaceDTO();
/* 647 */         dto2.setEad001(Long.valueOf(ead001_1));
/* 648 */         dto2.setFlag("0");
/* 649 */         ftdtolist.add(dto2);
/* 650 */         String ead001_2 = financeinterface("A21009", Double.valueOf(0.0D), Double.valueOf(0.0D), aae002_2, aaz001_2, dto.getAac001_1(), name);
/* 651 */         FinanceTradeInterfaceDTO dto3 = new FinanceTradeInterfaceDTO();
/* 652 */         dto3.setEad001(Long.valueOf(ead001_2));
/* 653 */         dto3.setFlag("0");
/* 654 */         ftdtolist.add(dto3);
/* 655 */         updateac38(dto.getAac001_1(), Long.valueOf(ead001_2));
/*     */         
/* 657 */         if (aae024.doubleValue() != 0.0D) {
/* 658 */           FinanceTradeInterfaceDTO dto4 = new FinanceTradeInterfaceDTO();
/* 659 */           dto4.setEad001(ead001_yb);
/* 660 */           dto4.setFlag("0");
/* 661 */           ftdtolist.add(dto4);
/*     */         } 
/*     */         
/* 664 */         if (aae025.doubleValue() != 0.0D) {
/* 665 */           FinanceTradeInterfaceDTO dto5 = new FinanceTradeInterfaceDTO();
/* 666 */           dto5.setEad001(ead001_sh);
/* 667 */           dto5.setFlag("1");
/* 668 */           ftdtolist.add(dto5);
/*     */         } 
/*     */         
/* 671 */         if (aae026.doubleValue() != 0.0D) {
/* 672 */           FinanceTradeInterfaceDTO dto6 = new FinanceTradeInterfaceDTO();
/* 673 */           dto6.setEad001(ead001_hf);
/* 674 */           dto6.setFlag("1");
/* 675 */           ftdtolist.add(dto6);
/*     */         } 
/*     */         
/* 678 */         ftce.FinanceCZ615Trade(dto.getAac001_1(), Long.valueOf(0L), ftdtolist, dto.getEab009());
/*     */       }
/*     */       else {
/*     */         
/* 682 */         if (aae020.doubleValue() + aae021.doubleValue() != 0.0D) {
/*     */ 
/*     */           
/* 685 */           FinancePayDTO ft = new FinancePayDTO();
/*     */           
/* 687 */           ft.setAaa121("T20022");
/* 688 */           ft.setAaz002(dto.getAaz002());
/* 689 */           ft.setAae002(aae002_1);
/* 690 */           ft.setEad031(Double.valueOf(aae020.doubleValue() + aae021.doubleValue()));
/* 691 */           ft.setAac001(dto.getAac001_1());
/* 692 */           ft.setAaz001(aaz001_1);
/*     */           
/* 694 */           List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*     */           
/* 696 */           FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */           
/* 698 */           FindOrgInfoRtnDTO dto_1 = getAab001(aaz001_1);
/* 699 */           fpa.setAab004(dto_1.getAab004());
/* 700 */           fpa.setAab001(dto_1.getAab001());
/* 701 */           fpa.setEac001(persondto.getEac001());
/* 702 */           fpa.setAac003(persondto.getAac003());
/* 703 */           fpa.setAab019(dto_1.getAab019());
/* 704 */           fpa.setAab020(dto_1.getAab020());
/*     */           
/* 706 */           List<ItemDTO> list = new ArrayList<ItemDTO>();
/* 707 */           ItemDTO itemdto = new ItemDTO();
/* 708 */           if (aac013.equalsIgnoreCase("2")) {
/* 709 */             itemdto.setAaa157("120564");
/*     */           } else {
/* 711 */             itemdto.setAaa157("12056E");
/*     */           } 
/* 713 */           itemdto.setEad018(aae020);
/* 714 */           list.add(itemdto);
/* 715 */           ItemDTO itemdto1 = new ItemDTO();
/* 716 */           if (aac013.equalsIgnoreCase("2")) {
/* 717 */             itemdto1.setAaa157("120565");
/*     */           } else {
/* 719 */             itemdto1.setAaa157("12056H");
/*     */           } 
/* 721 */           itemdto1.setEad018(aae021);
/* 722 */           list.add(itemdto1);
/* 723 */           fundList.addAll(list);
/* 724 */           ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 725 */           StringBuffer sb = new StringBuffer();
/* 726 */           JSONObject jsonin = JSONObject.fromObject(ft);
/* 727 */           sb.append(jsonin.toString());
/* 728 */           sb.append(";");
/* 729 */           JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 730 */           sb.append(jsonarr.toString());
/* 731 */           sb.append(";");
/* 732 */           jsonin = JSONObject.fromObject(fpa);
/* 733 */           sb.append(jsonin.toString());
/*     */           
/* 735 */           String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 736 */           JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 737 */           if (jsonobj.getInt("ri_ret") != 0) {
/* 738 */             throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */           }
/*     */           
/* 741 */           Long ead001_zf = Long.valueOf(jsonobj.getLong("ead001"));
/* 742 */           FinanceTradeInterfaceDTO dto1 = new FinanceTradeInterfaceDTO();
/* 743 */           dto1.setEad001(Long.valueOf(ead001_zf.longValue()));
/* 744 */           dto1.setFlag("1");
/* 745 */           ftdtolist.add(dto1);
/*     */           
/* 747 */           String ead001_1 = financeinterface("A21002", Double.valueOf(0.0D), Double.valueOf(aae020.doubleValue() + aae021.doubleValue()), aae002_2, aaz001_2, dto.getAac001_1(), name);
/* 748 */           FinanceTradeInterfaceDTO dto2 = new FinanceTradeInterfaceDTO();
/* 749 */           dto2.setEad001(Long.valueOf(ead001_1));
/* 750 */           dto2.setFlag("0");
/* 751 */           ftdtolist.add(dto2);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 756 */         if (aae022.doubleValue() >= aae020.doubleValue() + aae021.doubleValue()) {
/* 757 */           String ead001_2 = financeinterface("A21009", aae023, Double.valueOf(aae022.doubleValue() - aae020.doubleValue() - aae021.doubleValue()), aae002_2, aaz001_2, dto.getAac001_1(), name);
/* 758 */           FinanceTradeInterfaceDTO dto3 = new FinanceTradeInterfaceDTO();
/* 759 */           dto3.setEad001(Long.valueOf(ead001_2));
/* 760 */           dto3.setFlag("0");
/* 761 */           ftdtolist.add(dto3);
/* 762 */           updateac38(dto.getAac001_1(), Long.valueOf(ead001_2));
/*     */         } else {
/*     */           
/* 765 */           String ead001_2 = financeinterface("A21009", Double.valueOf(aae023.doubleValue() + aae022.doubleValue() - aae020.doubleValue() - aae021.doubleValue()), Double.valueOf(0.0D), aae002_2, aaz001_2, dto.getAac001_1(), name);
/* 766 */           FinanceTradeInterfaceDTO dto3 = new FinanceTradeInterfaceDTO();
/* 767 */           dto3.setEad001(Long.valueOf(ead001_2));
/* 768 */           dto3.setFlag("0");
/* 769 */           ftdtolist.add(dto3);
/* 770 */           updateac38(dto.getAac001_1(), Long.valueOf(ead001_2));
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 776 */         if (aae024.doubleValue() != 0.0D) {
/* 777 */           FinanceTradeInterfaceDTO dto4 = new FinanceTradeInterfaceDTO();
/* 778 */           dto4.setEad001(ead001_yb);
/* 779 */           dto4.setFlag("0");
/* 780 */           ftdtolist.add(dto4);
/*     */         } 
/*     */         
/* 783 */         if (aae025.doubleValue() != 0.0D) {
/* 784 */           FinanceTradeInterfaceDTO dto5 = new FinanceTradeInterfaceDTO();
/* 785 */           dto5.setEad001(ead001_sh);
/* 786 */           dto5.setFlag("1");
/* 787 */           ftdtolist.add(dto5);
/*     */         } 
/*     */         
/* 790 */         if (aae026.doubleValue() != 0.0D) {
/* 791 */           FinanceTradeInterfaceDTO dto6 = new FinanceTradeInterfaceDTO();
/* 792 */           dto6.setEad001(ead001_hf);
/* 793 */           dto6.setFlag("1");
/* 794 */           ftdtolist.add(dto6);
/*     */         } 
/*     */         
/* 797 */         ftce.FinanceCZ615Trade(dto.getAac001_1(), Long.valueOf(0L), ftdtolist, dto.getEab009());
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 803 */       Query query_1 = sess.createQuery(" from Ac38 a where a.aac001=:aac001 and a.aae078='0' ");
/* 804 */       query_1.setLong("aac001", dto.getAac001_1().longValue());
/* 805 */       List<Ac38> ac38Lst1 = query_1.list();
/* 806 */       if (ac38Lst1 != null && !ac38Lst1.isEmpty()) {
/* 807 */         for (int j = 0; j < ac38Lst1.size(); j++) {
/* 808 */           Ac38 ac38 = new Ac38();
/* 809 */           ac38 = ac38Lst1.get(j);
/* 810 */           ac38.setAae078("1");
/* 811 */           sess.update(ac38);
/*     */         }
/*     */       
/*     */       }
/*     */     } else {
/*     */       
/* 817 */       throw new AppException("璇ヤ汉娌℃湁221琛ョ即鏁版嵁璇锋牳瀵?);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FindOrgInfoRtnDTO getAab001(Long aaz001) throws AppException {
/* 824 */     FindOrgInfoRtnDTO dto = new FindOrgInfoRtnDTO();
/* 825 */     HBSession session = HBUtil.getHBSession();
/* 826 */     Query query = session.createQuery("from Ab01 a where a.aaz001=" + aaz001);
/* 827 */     if (query.list().size() <= 0) {
/* 828 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/* 830 */     Ab01 ab01 = query.list().get(0);
/* 831 */     Ae10 ae10 = (Ae10)session.get(Ae10.class, ab01.getAaz001());
/* 832 */     CopyEventBeanExtends.copy(ab01, dto);
/* 833 */     CopyEventBeanExtends.copy(ae10, dto);
/*     */     
/* 835 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String financeinterface(String aaa121, Double aae020, Double aae022, Long aae002, Long aaz001, Long aac001, String aae011) throws AppException {
/* 842 */     HBSession session = HBUtil.getHBSession();
/* 843 */     session.flush();
/*     */     
/* 845 */     CallableStatement proc = null;
/*     */     try {
/* 847 */       proc = session.connection().prepareCall("{ call Personcalculate.p_Patifycollect_Peson(?,?,?,?,?,?,?,?,?) }");
/* 848 */       proc.setString(1, aaa121);
/* 849 */       proc.setDouble(2, aae020.doubleValue());
/* 850 */       proc.setDouble(3, aae022.doubleValue());
/* 851 */       proc.setLong(4, aae002.longValue());
/* 852 */       proc.setLong(5, aaz001.longValue());
/* 853 */       proc.setLong(6, aac001.longValue());
/* 854 */       proc.setString(7, aae011);
/* 855 */       proc.registerOutParameter(8, 4);
/* 856 */       proc.registerOutParameter(9, 12);
/* 857 */       proc.execute();
/* 858 */       Integer ret = Integer.valueOf(proc.getInt(8));
/* 859 */       String msg = proc.getString(9);
/* 860 */       if (ret.intValue() == -1) {
/* 861 */         throw new AppException(msg);
/*     */       }
/* 863 */       session.flush();
/* 864 */       return msg;
/* 865 */     } catch (Exception e) {
/* 866 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触!", e);
/*     */     } finally {
/*     */       try {
/* 869 */         proc.close();
/* 870 */       } catch (SQLException e) {
/* 871 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触!", e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateac38(Long aac001, Long ead001) throws AppException {
/* 880 */     HBSession sess = HBUtil.getHBSession();
/* 881 */     Query query_1 = sess.createQuery(" from Ac38 a where a.aac001=:aac001 and a.aaa121 in ('A21006','A21009','A21001')");
/* 882 */     query_1.setLong("aac001", aac001.longValue());
/* 883 */     List<Ac38> ac38Lst1 = query_1.list();
/* 884 */     if (ac38Lst1 != null && !ac38Lst1.isEmpty())
/* 885 */       for (int j = 0; j < ac38Lst1.size(); j++) {
/* 886 */         Ac38 ac38 = new Ac38();
/* 887 */         ac38 = ac38Lst1.get(j);
/* 888 */         ac38.setEad001(ead001);
/* 889 */         sess.update(ac38);
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\financedealwith\FinanceDealWithBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
