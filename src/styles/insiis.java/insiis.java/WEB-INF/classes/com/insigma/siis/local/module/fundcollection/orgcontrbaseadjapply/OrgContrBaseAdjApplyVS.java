/*     */ package WEB.com.insigma.siis.local.module.fundcollection.orgcontrbaseadjapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseAdjApplyDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseAdjEventBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgContrBaseAdjApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgPayBaseDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgPerInfoDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.orgcontrbaseadjapply.OrgContrBaseAdjApplyDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class OrgContrBaseAdjApplyVS extends VSSupport {
/*     */   public List<OrgPerInfoDTO> getPersonnelInsuranceInfo(Long aaz001) throws AppException {
/*  22 */     OrgContrBaseAdjApplyBS bs = new OrgContrBaseAdjApplyBS();
/*  23 */     return bs.getPersonnelInsuranceInfo(aaz001);
/*     */   }
/*     */   
/*     */   public List<Ac43DTO> calculate(Long aaz001, String grid, Long begin, Long end, String aab033) throws AppException {
/*  27 */     OrgContrBaseAdjApplyBS bs = new OrgContrBaseAdjApplyBS();
/*  28 */     List<OrgPayBaseDTO> baselist = bs.getMax_Min(aaz001);
/*  29 */     List<Ac43DTO> list = new ArrayList<Ac43DTO>();
/*  30 */     JSONArray jList = JSONArray.fromObject(grid);
/*  31 */     String aab019 = bs.getOrgKind(aaz001);
/*  32 */     for (int i = 0; i < jList.size(); i++) {
/*  33 */       JSONObject jObj = jList.getJSONObject(i);
/*  34 */       if (jObj.getBoolean("check")) {
/*  35 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/*  36 */         Double eac084 = Double.valueOf(jObj.getDouble("eac084"));
/*  37 */         Double eac084_other = eac084;
/*  38 */         String aae140 = null;
/*  39 */         boolean oldcheck = jObj.getBoolean("old");
/*  40 */         if (oldcheck) {
/*  41 */           aae140 = "10";
/*  42 */           if (!aab019.equals("21")) {
/*  43 */             for (OrgPayBaseDTO dto : baselist) {
/*  44 */               if (dto.getAae140().equals("10")) {
/*  45 */                 if (eac084.doubleValue() > dto.getMax().doubleValue()) {
/*  46 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + dto.getMax().toString());
/*     */                 }
/*  48 */                 if (eac084.doubleValue() < dto.getMin().doubleValue()) {
/*  49 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + dto.getMin().toString());
/*     */                 }
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } else {
/*  56 */             for (OrgPayBaseDTO dto : baselist) {
/*  57 */               if (dto.getAae140().equals("10")) {
/*  58 */                 eac084_other = dto.getMin();
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/*  63 */           List<Ac43DTO> list_old = bs.calculate(aaz001, aac001, eac084_other, aae140, begin, end, aab033);
/*  64 */           if (list_old != null) {
/*  65 */             list.addAll(list_old);
/*     */           }
/*     */         } 
/*  68 */         boolean old11check = jObj.getBoolean("old11");
/*  69 */         if (old11check) {
/*  70 */           aae140 = "11";
/*  71 */           if (!aab019.equals("21")) {
/*  72 */             for (OrgPayBaseDTO dto : baselist) {
/*  73 */               if (dto.getAae140().equals("11")) {
/*  74 */                 if (eac084.doubleValue() > dto.getMax().doubleValue()) {
/*  75 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + dto.getMax().toString());
/*     */                 }
/*  77 */                 if (eac084.doubleValue() < dto.getMin().doubleValue()) {
/*  78 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + dto.getMin().toString());
/*     */                 }
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } else {
/*  85 */             for (OrgPayBaseDTO dto : baselist) {
/*  86 */               if (dto.getAae140().equals("11")) {
/*  87 */                 eac084_other = dto.getMin();
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/*  92 */           List<Ac43DTO> list_old11 = bs.calculate(aaz001, aac001, eac084_other, aae140, begin, end, aab033);
/*  93 */           if (list_old11 != null) {
/*  94 */             list.addAll(list_old11);
/*     */           }
/*     */         } 
/*  97 */         boolean medcheck = jObj.getBoolean("med");
/*  98 */         if (medcheck) {
/*  99 */           aae140 = "20";
/* 100 */           for (OrgPayBaseDTO dto : baselist) {
/* 101 */             if (dto.getAae140().equals("20")) {
/* 102 */               if (eac084.doubleValue() > dto.getMax().doubleValue()) {
/* 103 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + dto.getMax().toString());
/*     */               }
/* 105 */               if (eac084.doubleValue() < dto.getMin().doubleValue()) {
/* 106 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + dto.getMin().toString());
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 111 */           List<Ac43DTO> list_med = bs.calculate(aaz001, aac001, eac084, aae140, begin, end, aab033);
/* 112 */           if (list_med != null) {
/* 113 */             list.addAll(list_med);
/*     */           }
/*     */         } 
/* 116 */         boolean med22check = jObj.getBoolean("med22");
/* 117 */         if (med22check) {
/* 118 */           aae140 = "22";
/* 119 */           for (OrgPayBaseDTO dto : baselist) {
/* 120 */             if (dto.getAae140().equals("22")) {
/* 121 */               if (eac084.doubleValue() > dto.getMax().doubleValue()) {
/* 122 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + dto.getMax().toString());
/*     */               }
/* 124 */               if (eac084.doubleValue() < dto.getMin().doubleValue()) {
/* 125 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + dto.getMin().toString());
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 130 */           List<Ac43DTO> list_med22 = bs.calculate(aaz001, aac001, eac084, aae140, begin, end, aab033);
/* 131 */           if (list_med22 != null) {
/* 132 */             list.addAll(list_med22);
/*     */           }
/*     */         } 
/* 135 */         boolean med23check = jObj.getBoolean("med23");
/* 136 */         if (med23check) {
/* 137 */           aae140 = "23";
/* 138 */           for (OrgPayBaseDTO dto : baselist) {
/* 139 */             if (dto.getAae140().equals("23")) {
/* 140 */               if (eac084.doubleValue() > dto.getMax().doubleValue()) {
/* 141 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + dto.getMax().toString());
/*     */               }
/* 143 */               if (eac084.doubleValue() < dto.getMin().doubleValue()) {
/* 144 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + dto.getMin().toString());
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 149 */           List<Ac43DTO> list_med23 = bs.calculate(aaz001, aac001, eac084, aae140, begin, end, aab033);
/* 150 */           if (list_med23 != null) {
/* 151 */             list.addAll(list_med23);
/*     */           }
/*     */         } 
/* 154 */         boolean idlecheck = jObj.getBoolean("idle");
/* 155 */         if (idlecheck) {
/* 156 */           aae140 = "50";
/* 157 */           if (!aab019.equals("21")) {
/* 158 */             for (OrgPayBaseDTO dto : baselist) {
/* 159 */               if (dto.getAae140().equals("50")) {
/* 160 */                 if (eac084.doubleValue() > dto.getMax().doubleValue()) {
/* 161 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + dto.getMax().toString());
/*     */                 }
/* 163 */                 if (eac084.doubleValue() < dto.getMin().doubleValue()) {
/* 164 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + dto.getMin().toString());
/*     */                 }
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } else {
/* 171 */             for (OrgPayBaseDTO dto : baselist) {
/* 172 */               if (dto.getAae140().equals("50")) {
/* 173 */                 eac084_other = dto.getMin();
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/* 178 */           List<Ac43DTO> list_idle = bs.calculate(aaz001, aac001, eac084_other, aae140, begin, end, aab033);
/* 179 */           if (list_idle != null) {
/* 180 */             list.addAll(list_idle);
/*     */           }
/*     */         } 
/*     */         
/* 184 */         boolean bearcheck = jObj.getBoolean("bear");
/* 185 */         if (bearcheck) {
/* 186 */           aae140 = "40";
/* 187 */           for (OrgPayBaseDTO dto : baselist) {
/* 188 */             if (dto.getAae140().equals("40")) {
/* 189 */               if (eac084.doubleValue() > dto.getMax().doubleValue()) {
/* 190 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + dto.getMax().toString());
/*     */               }
/* 192 */               if (eac084.doubleValue() < dto.getMin().doubleValue()) {
/* 193 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + dto.getMin().toString());
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 198 */           List<Ac43DTO> list_bear = bs.calculate(aaz001, aac001, eac084, aae140, begin, end, aab033);
/* 199 */           if (list_bear != null) {
/* 200 */             list.addAll(list_bear);
/*     */           }
/*     */         } 
/* 203 */         boolean injurecheck = jObj.getBoolean("injure");
/* 204 */         if (injurecheck) {
/* 205 */           aae140 = "30";
/* 206 */           if (!aab019.equals("21")) {
/* 207 */             for (OrgPayBaseDTO dto : baselist) {
/* 208 */               if (dto.getAae140().equals("30")) {
/* 209 */                 if (eac084.doubleValue() > dto.getMax().doubleValue()) {
/* 210 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + dto.getMax().toString());
/*     */                 }
/* 212 */                 if (eac084.doubleValue() < dto.getMin().doubleValue()) {
/* 213 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + dto.getMin().toString());
/*     */                 }
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } else {
/* 220 */             for (OrgPayBaseDTO dto : baselist) {
/* 221 */               if (dto.getAae140().equals("30")) {
/* 222 */                 eac084_other = dto.getMin();
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/* 227 */           List<Ac43DTO> list_inj = bs.calculate(aaz001, aac001, eac084_other, aae140, begin, end, aab033);
/* 228 */           if (list_inj != null) {
/* 229 */             list.addAll(list_inj);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 234 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(OrgContrBaseAdjApplyDTO orgContrBaseAdjApplyDTO) throws AppException {
/* 239 */     Long sno = BusinessLogBS.initializeBusLog("A20013", "1");
/* 240 */     OrgContrBaseAdjApplyBS bs = new OrgContrBaseAdjApplyBS();
/* 241 */     Long aaz001 = orgContrBaseAdjApplyDTO.getAaz001();
/* 242 */     List<OrgPayBaseDTO> baselist = bs.getMax_Min(aaz001);
/* 243 */     Long begin = orgContrBaseAdjApplyDTO.getBegin();
/* 244 */     Long end = orgContrBaseAdjApplyDTO.getEnd();
/* 245 */     String aab033 = orgContrBaseAdjApplyDTO.getAab033();
/* 246 */     Boolean eac013 = Boolean.valueOf(orgContrBaseAdjApplyDTO.getEae013());
/* 247 */     JSONArray jList = JSONArray.fromObject(orgContrBaseAdjApplyDTO.getGridData());
/* 248 */     String aab019 = bs.getOrgKind(aaz001);
/*     */     
/* 250 */     for (int i = 0; i < jList.size(); i++) {
/* 251 */       JSONObject jObj = jList.getJSONObject(i);
/* 252 */       if (jObj.getBoolean("check")) {
/* 253 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 254 */         Double eac084 = Double.valueOf(jObj.getDouble("eac084"));
/* 255 */         Double eac084_other = eac084;
/* 256 */         String aae140 = null;
/* 257 */         boolean oldcheck = jObj.getBoolean("old");
/* 258 */         if (oldcheck) {
/* 259 */           aae140 = "10";
/* 260 */           if (!aab019.equals("21")) {
/* 261 */             for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 262 */               if (orgPayBaseDTO.getAae140().equals("10")) {
/* 263 */                 if (eac084.doubleValue() > orgPayBaseDTO.getMax().doubleValue()) {
/* 264 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + orgPayBaseDTO.getMax().toString());
/*     */                 }
/* 266 */                 if (eac084.doubleValue() < orgPayBaseDTO.getMin().doubleValue()) {
/* 267 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + orgPayBaseDTO.getMin().toString());
/*     */                 }
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } else {
/* 273 */             for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 274 */               if (orgPayBaseDTO.getAae140().equals("10")) {
/* 275 */                 eac084_other = orgPayBaseDTO.getMin();
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/* 280 */           List<Ac43DTO> list_old = bs.calculate(aaz001, aac001, eac084_other, aae140, begin, end, aab033);
/* 281 */           ContrBaseAdjApplyDTO dto = new ContrBaseAdjApplyDTO();
/* 282 */           dto.setAaz001(aaz001);
/* 283 */           dto.setAac001(aac001);
/* 284 */           dto.setAae140(aae140);
/* 285 */           dto.setAab033(aab033);
/* 286 */           dto.setEac084(eac084_other.doubleValue());
/* 287 */           dto.setEac083(eac084_other.doubleValue());
/* 288 */           dto.setEae013(eac013.booleanValue());
/* 289 */           dto.setAc43DTOList(list_old);
/* 290 */           dto.setSno(sno);
/* 291 */           ContrBaseAdjEventBS contrBaseAdjEventBS = new ContrBaseAdjEventBS();
/*     */ 
/*     */           
/* 294 */           eac084_other = eac084;
/*     */         } 
/* 296 */         boolean old11check = jObj.getBoolean("old11");
/* 297 */         if (old11check) {
/* 298 */           aae140 = "11";
/* 299 */           if (!aab019.equals("21")) {
/* 300 */             for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 301 */               if (orgPayBaseDTO.getAae140().equals("11")) {
/* 302 */                 if (eac084.doubleValue() > orgPayBaseDTO.getMax().doubleValue()) {
/* 303 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + orgPayBaseDTO.getMax().toString());
/*     */                 }
/* 305 */                 if (eac084.doubleValue() < orgPayBaseDTO.getMin().doubleValue()) {
/* 306 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + orgPayBaseDTO.getMin().toString());
/*     */                 }
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } else {
/* 312 */             for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 313 */               if (orgPayBaseDTO.getAae140().equals("11")) {
/* 314 */                 eac084_other = orgPayBaseDTO.getMin();
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/* 320 */           List<Ac43DTO> list_old11 = bs.calculate(aaz001, aac001, eac084_other, aae140, begin, end, aab033);
/* 321 */           ContrBaseAdjApplyDTO dto = new ContrBaseAdjApplyDTO();
/* 322 */           dto.setAaz001(aaz001);
/* 323 */           dto.setAac001(aac001);
/* 324 */           dto.setAae140(aae140);
/* 325 */           dto.setAab033(aab033);
/* 326 */           dto.setEac084(eac084_other.doubleValue());
/* 327 */           dto.setEac083(eac084_other.doubleValue());
/* 328 */           dto.setEae013(eac013.booleanValue());
/* 329 */           dto.setAc43DTOList(list_old11);
/* 330 */           dto.setSno(sno);
/* 331 */           ContrBaseAdjEventBS contrBaseAdjEventBS = new ContrBaseAdjEventBS();
/*     */ 
/*     */           
/* 334 */           eac084_other = eac084;
/*     */         } 
/* 336 */         boolean medcheck = jObj.getBoolean("med");
/* 337 */         if (medcheck) {
/* 338 */           aae140 = "20";
/* 339 */           for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 340 */             if (orgPayBaseDTO.getAae140().equals("20")) {
/* 341 */               if (eac084.doubleValue() > orgPayBaseDTO.getMax().doubleValue()) {
/* 342 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + orgPayBaseDTO.getMax().toString());
/*     */               }
/* 344 */               if (eac084.doubleValue() < orgPayBaseDTO.getMin().doubleValue()) {
/* 345 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + orgPayBaseDTO.getMin().toString());
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 350 */           List<Ac43DTO> list_med = bs.calculate(aaz001, aac001, eac084, aae140, begin, end, aab033);
/* 351 */           ContrBaseAdjApplyDTO dto = new ContrBaseAdjApplyDTO();
/* 352 */           dto.setAaz001(aaz001);
/* 353 */           dto.setAac001(aac001);
/* 354 */           dto.setAae140(aae140);
/* 355 */           dto.setAab033(aab033);
/* 356 */           dto.setEac084(eac084.doubleValue());
/* 357 */           dto.setEac083(eac084.doubleValue());
/* 358 */           dto.setEae013(eac013.booleanValue());
/* 359 */           dto.setAc43DTOList(list_med);
/* 360 */           dto.setSno(sno);
/* 361 */           ContrBaseAdjEventBS contrBaseAdjEventBS = new ContrBaseAdjEventBS();
/*     */         } 
/*     */ 
/*     */         
/* 365 */         boolean med22check = jObj.getBoolean("med22");
/* 366 */         if (med22check) {
/* 367 */           aae140 = "22";
/* 368 */           for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 369 */             if (orgPayBaseDTO.getAae140().equals("22")) {
/* 370 */               if (eac084.doubleValue() > orgPayBaseDTO.getMax().doubleValue()) {
/* 371 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + orgPayBaseDTO.getMax().toString());
/*     */               }
/* 373 */               if (eac084.doubleValue() < orgPayBaseDTO.getMin().doubleValue()) {
/* 374 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + orgPayBaseDTO.getMin().toString());
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 379 */           List<Ac43DTO> list_med22 = bs.calculate(aaz001, aac001, eac084, aae140, begin, end, aab033);
/* 380 */           ContrBaseAdjApplyDTO dto = new ContrBaseAdjApplyDTO();
/* 381 */           dto.setAaz001(aaz001);
/* 382 */           dto.setAac001(aac001);
/* 383 */           dto.setAae140(aae140);
/* 384 */           dto.setAab033(aab033);
/* 385 */           dto.setEac084(eac084.doubleValue());
/* 386 */           dto.setEac083(eac084.doubleValue());
/* 387 */           dto.setEae013(eac013.booleanValue());
/* 388 */           dto.setAc43DTOList(list_med22);
/* 389 */           dto.setSno(sno);
/* 390 */           ContrBaseAdjEventBS contrBaseAdjEventBS = new ContrBaseAdjEventBS();
/*     */         } 
/*     */ 
/*     */         
/* 394 */         boolean med23check = jObj.getBoolean("med23");
/* 395 */         if (med23check) {
/* 396 */           aae140 = "23";
/* 397 */           for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 398 */             if (orgPayBaseDTO.getAae140().equals("23")) {
/* 399 */               if (eac084.doubleValue() > orgPayBaseDTO.getMax().doubleValue()) {
/* 400 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + orgPayBaseDTO.getMax().toString());
/*     */               }
/* 402 */               if (eac084.doubleValue() < orgPayBaseDTO.getMin().doubleValue()) {
/* 403 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + orgPayBaseDTO.getMin().toString());
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 408 */           List<Ac43DTO> list_med23 = bs.calculate(aaz001, aac001, eac084, aae140, begin, end, aab033);
/* 409 */           ContrBaseAdjApplyDTO dto = new ContrBaseAdjApplyDTO();
/* 410 */           dto.setAaz001(aaz001);
/* 411 */           dto.setAac001(aac001);
/* 412 */           dto.setAae140(aae140);
/* 413 */           dto.setAab033(aab033);
/* 414 */           dto.setEac084(eac084.doubleValue());
/* 415 */           dto.setEac083(eac084.doubleValue());
/* 416 */           dto.setEae013(eac013.booleanValue());
/* 417 */           dto.setAc43DTOList(list_med23);
/* 418 */           dto.setSno(sno);
/* 419 */           ContrBaseAdjEventBS contrBaseAdjEventBS = new ContrBaseAdjEventBS();
/*     */         } 
/*     */ 
/*     */         
/* 423 */         boolean idlecheck = jObj.getBoolean("idle");
/* 424 */         if (idlecheck) {
/* 425 */           aae140 = "50";
/* 426 */           if (!aab019.equals("21")) {
/* 427 */             for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 428 */               if (orgPayBaseDTO.getAae140().equals("50")) {
/* 429 */                 if (eac084.doubleValue() > orgPayBaseDTO.getMax().doubleValue()) {
/* 430 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + orgPayBaseDTO.getMax().toString());
/*     */                 }
/* 432 */                 if (eac084.doubleValue() < orgPayBaseDTO.getMin().doubleValue()) {
/* 433 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + orgPayBaseDTO.getMin().toString());
/*     */                 }
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } else {
/* 439 */             for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 440 */               if (orgPayBaseDTO.getAae140().equals("50")) {
/* 441 */                 eac084_other = orgPayBaseDTO.getMin();
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/* 446 */           List<Ac43DTO> list_idle = bs.calculate(aaz001, aac001, eac084_other, aae140, begin, end, aab033);
/* 447 */           ContrBaseAdjApplyDTO dto = new ContrBaseAdjApplyDTO();
/* 448 */           dto.setAaz001(aaz001);
/* 449 */           dto.setAac001(aac001);
/* 450 */           dto.setAae140(aae140);
/* 451 */           dto.setAab033(aab033);
/* 452 */           dto.setEac084(eac084_other.doubleValue());
/* 453 */           dto.setEac083(eac084_other.doubleValue());
/* 454 */           dto.setEae013(eac013.booleanValue());
/* 455 */           dto.setAc43DTOList(list_idle);
/* 456 */           dto.setSno(sno);
/* 457 */           ContrBaseAdjEventBS contrBaseAdjEventBS = new ContrBaseAdjEventBS();
/*     */ 
/*     */           
/* 460 */           eac084_other = eac084;
/*     */         } 
/* 462 */         boolean bearcheck = jObj.getBoolean("bear");
/* 463 */         if (bearcheck) {
/* 464 */           aae140 = "40";
/* 465 */           for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 466 */             if (orgPayBaseDTO.getAae140().equals("40")) {
/* 467 */               if (eac084.doubleValue() > orgPayBaseDTO.getMax().doubleValue()) {
/* 468 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + orgPayBaseDTO.getMax().toString());
/*     */               }
/* 470 */               if (eac084.doubleValue() < orgPayBaseDTO.getMin().doubleValue()) {
/* 471 */                 throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + orgPayBaseDTO.getMin().toString());
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 476 */           List<Ac43DTO> list_bear = bs.calculate(aaz001, aac001, eac084, aae140, begin, end, aab033);
/* 477 */           ContrBaseAdjApplyDTO dto = new ContrBaseAdjApplyDTO();
/* 478 */           dto.setAaz001(aaz001);
/* 479 */           dto.setAac001(aac001);
/* 480 */           dto.setAae140(aae140);
/* 481 */           dto.setAab033(aab033);
/* 482 */           dto.setEac084(eac084.doubleValue());
/* 483 */           dto.setEac083(eac084.doubleValue());
/* 484 */           dto.setEae013(eac013.booleanValue());
/* 485 */           dto.setAc43DTOList(list_bear);
/* 486 */           dto.setSno(sno);
/* 487 */           ContrBaseAdjEventBS contrBaseAdjEventBS = new ContrBaseAdjEventBS();
/*     */         } 
/*     */ 
/*     */         
/* 491 */         boolean injurecheck = jObj.getBoolean("injure");
/* 492 */         if (injurecheck) {
/* 493 */           aae140 = "30";
/* 494 */           if (!aab019.equals("21")) {
/* 495 */             for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 496 */               if (orgPayBaseDTO.getAae140().equals("30")) {
/* 497 */                 if (eac084.doubleValue() > orgPayBaseDTO.getMax().doubleValue()) {
/* 498 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲楂樹簬" + orgPayBaseDTO.getMax().toString());
/*     */                 }
/* 500 */                 if (eac084.doubleValue() < orgPayBaseDTO.getMin().doubleValue()) {
/* 501 */                   throw new AppException("缂磋垂鍩烘暟涓嶅彲浣庝簬" + orgPayBaseDTO.getMin().toString());
/*     */                 }
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } else {
/* 507 */             for (OrgPayBaseDTO orgPayBaseDTO : baselist) {
/* 508 */               if (orgPayBaseDTO.getAae140().equals("30")) {
/* 509 */                 eac084_other = orgPayBaseDTO.getMin();
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/* 515 */           List<Ac43DTO> list_inj = bs.calculate(aaz001, aac001, eac084_other, aae140, begin, end, aab033);
/* 516 */           ContrBaseAdjApplyDTO dto = new ContrBaseAdjApplyDTO();
/* 517 */           dto.setAaz001(aaz001);
/* 518 */           dto.setAac001(aac001);
/* 519 */           dto.setAae140(aae140);
/* 520 */           dto.setAab033(aab033);
/* 521 */           dto.setEac084(eac084_other.doubleValue());
/* 522 */           dto.setEac083(eac084_other.doubleValue());
/* 523 */           dto.setEae013(eac013.booleanValue());
/* 524 */           dto.setAc43DTOList(list_inj);
/* 525 */           dto.setSno(sno);
/* 526 */           ContrBaseAdjEventBS contrBaseAdjEventBS = new ContrBaseAdjEventBS();
/*     */ 
/*     */           
/* 529 */           eac084_other = eac084;
/*     */         } 
/*     */       } 
/*     */     } 
/* 533 */     AuditManager.addAudit(sno);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long sno) throws AppException {
/* 542 */     BusinessLogBS.eventAudit(sno, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 554 */       BusinessLogBS.auditBusLog(sno, "1", "1");
/* 555 */     } catch (Exception e) {
/* 556 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\orgcontrbaseadjapply\OrgContrBaseAdjApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
