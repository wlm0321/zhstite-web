/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netnewaddregverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ea30;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddReg2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetNewAddRegVerifyAutoVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void AutoSave() {
/*     */     try {
/*  61 */       NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*  62 */       List listaddinfo = bs.getNewAddRegInfo(null, null);
/*     */       
/*  64 */       IdCardManageBS idbs = new IdCardManageBS();
/*  65 */       ShuXingAlterBS alert = new ShuXingAlterBS();
/*     */       
/*  67 */       boolean bool = false;
/*  68 */       List<NetNewAddReg2DTO> rtList_Succ = new ArrayList<NetNewAddReg2DTO>();
/*  69 */       List<NetNewAddReg2DTO> rtList_Fail = new ArrayList<NetNewAddReg2DTO>();
/*     */ 
/*     */       
/*  72 */       if (listaddinfo != null && !listaddinfo.isEmpty()) {
/*  73 */         for (int i = 0; i < listaddinfo.size(); i++) {
/*  74 */           Object obj = listaddinfo.get(i);
/*  75 */           String aaz001 = null;
/*  76 */           String aae135 = null;
/*  77 */           NetNewAddReg2DTO dto = new NetNewAddReg2DTO();
/*  78 */           dto.setCheck(true);
/*  79 */           BigDecimal cae001_ = (BigDecimal)((Object[])obj)[0];
/*  80 */           dto.setCae001(cae001_.toString());
/*     */           
/*  82 */           dto.setCae003((String)((Object[])obj)[1]);
/*  83 */           dto.setCae0005((String)((Object[])obj)[2]);
/*  84 */           dto.setAab001((String)((Object[])obj)[3]);
/*  85 */           dto.setAab004((String)((Object[])obj)[4]);
/*  86 */           dto.setAab002((String)((Object[])obj)[5]);
/*     */           
/*  88 */           dto.setAac002((String)((Object[])obj)[6]);
/*  89 */           dto.setAac003((String)((Object[])obj)[7]);
/*  90 */           dto.setAac004((String)((Object[])obj)[8]);
/*  91 */           dto.setAac006((String)((Object[])obj)[9]);
/*  92 */           dto.setAac007((String)((Object[])obj)[10]);
/*  93 */           dto.setAac009((String)((Object[])obj)[11]);
/*  94 */           dto.setAac005((String)((Object[])obj)[12]);
/*  95 */           dto.setAae005((String)((Object[])obj)[13]);
/*  96 */           dto.setAae006((String)((Object[])obj)[14]);
/*     */           
/*  98 */           BigDecimal aac039 = (BigDecimal)((Object[])obj)[15];
/*  99 */           dto.setAac039(aac039.toString());
/*     */           
/* 101 */           dto.setAac013((String)((Object[])obj)[16]);
/* 102 */           dto.setAae035((String)((Object[])obj)[17]);
/*     */           
/* 104 */           dto.setAae160((String)((Object[])obj)[18]);
/* 105 */           dto.setAaz001((String)((Object[])obj)[19]);
/* 106 */           dto.setAae147((String)((Object[])obj)[20]);
/* 107 */           bool = true;
/* 108 */           if (bool) {
/* 109 */             aaz001 = dto.getAaz001();
/* 110 */             aae135 = dto.getAac002();
/* 111 */             String idcard = idbs.checkIdCard(aae135);
/* 112 */             if (!idcard.equalsIgnoreCase("Error")) {
/* 113 */               String msg = bs.getCheck(aaz001, idcard);
/* 114 */               if (msg == "0") {
/* 115 */                 dto.setError("鍙互瀹℃牳锛?);
/* 116 */                 dto.setFlag("0");
/* 117 */                 dto.setAac002(idcard);
/* 118 */                 dto.setCae009("");
/* 119 */                 rtList_Succ.add(dto);
/* 120 */               } else if (msg == "1") {
/* 121 */                 dto.setError("姝や汉闇€绐楀彛鍔炵悊");
/* 122 */                 dto.setCae009("姝や汉闇€绐楀彛鍔炵悊");
/* 123 */                 dto.setCheck(false);
/* 124 */                 dto.setFlag("1");
/* 125 */                 rtList_Fail.add(dto);
/* 126 */               } else if (msg == "2") {
/* 127 */                 dto.setError("鍙互瀹℃牳锛?);
/* 128 */                 dto.setAac002(idcard);
/* 129 */                 dto.setFlag("0");
/* 130 */                 dto.setCae009("");
/* 131 */                 rtList_Succ.add(dto);
/*     */               } else {
/* 133 */                 Long aac001 = bs.getAac001(idcard);
/* 134 */                 String mark = alert.medicalInsuranceInterrupt(aac001, "20");
/* 135 */                 if (!mark.equals("false")) {
/* 136 */                   dto.setError("鍖荤枟涓柇瓒呰繃3涓湀");
/* 137 */                   dto.setCheck(false);
/* 138 */                   dto.setAac002(idcard);
/* 139 */                   dto.setCae009("鍖荤枟涓柇瓒呰繃3涓湀");
/* 140 */                   dto.setFlag("1");
/* 141 */                   rtList_Fail.add(dto);
/*     */                 }
/* 143 */                 else if (msg.equalsIgnoreCase("997000")) {
/* 144 */                   dto.setError("鑷皨鑱屼笟鍦ㄤ繚");
/* 145 */                   dto.setCheck(false);
/* 146 */                   dto.setAac002(idcard);
/* 147 */                   dto.setFlag("1");
/* 148 */                   dto.setCae009("鑷皨鑱屼笟鍦ㄤ繚");
/* 149 */                   rtList_Fail.add(dto);
/*     */                 } else {
/* 151 */                   dto.setError(String.valueOf(msg) + " 鍗曚綅鍦ㄤ繚");
/* 152 */                   dto.setCheck(false);
/* 153 */                   dto.setAac002(idcard);
/* 154 */                   dto.setFlag("1");
/* 155 */                   dto.setCae009(String.valueOf(msg) + " 鍗曚綅鍦ㄤ繚");
/* 156 */                   rtList_Fail.add(dto);
/*     */                 }
/*     */               
/*     */               }
/*     */             
/* 161 */             } else if (!bs.insureAgeCheck(aae135)) {
/* 162 */               dto.setError("骞撮緞涓嶇鍚堣姹?);
/* 163 */               dto.setCheck(false);
/* 164 */               dto.setFlag("1");
/* 165 */               dto.setCae009("骞撮緞涓嶇鍚堣姹?);
/* 166 */               rtList_Fail.add(dto);
/*     */             } else {
/* 168 */               dto.setError("韬唤璇佹牸寮忎笉瀵?);
/* 169 */               dto.setCheck(false);
/* 170 */               dto.setCae009("韬唤璇佹牸寮忎笉瀵?);
/* 171 */               dto.setFlag("1");
/* 172 */               rtList_Fail.add(dto);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 179 */       HBSession sess = HBUtil.getHBSession();
/* 180 */       SysCal syscal = new SysCal();
/* 181 */       UnitsPublicBS payBs = new UnitsPublicBS();
/* 182 */       String name = "hzzdsh";
/* 183 */       for (NetNewAddReg2DTO addDTO : rtList_Fail) {
/* 184 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, Long.valueOf(addDTO.getCae001()));
/* 185 */         net.setCAE006("6");
/* 186 */         net.setCAE009(addDTO.getCae009());
/* 187 */         sess.update(net);
/* 188 */         NETAE11 ae11 = new NETAE11();
/*     */         
/* 190 */         ae11.setCae001(Long.valueOf(addDTO.getCae001()));
/* 191 */         ae11.setCae006("6");
/* 192 */         ae11.setCae007(name);
/* 193 */         ae11.setCae008(HBUtil.getSysdate());
/* 194 */         ae11.setCae009(addDTO.getCae009());
/* 195 */         sess.save(ae11);
/*     */       } 
/*     */ 
/*     */       
/* 199 */       for (NetNewAddReg2DTO addDTO : rtList_Succ)
/*     */       {
/*     */         try {
/* 202 */           Long aaz002 = Long.valueOf(HBUtil.getSequence("SQ_AAZ002"));
/* 203 */           Ae02 ae02 = new Ae02();
/* 204 */           ae02.setAaz002(aaz002);
/* 205 */           ae02.setAaa121("A40003");
/* 206 */           ae02.setAae002(syscal.getOpym());
/* 207 */           ae02.setAae011(name);
/* 208 */           ae02.setAae217(HBUtil.getSysdate());
/* 209 */           ae02.setAae016("0");
/* 210 */           sess.save(ae02);
/*     */           
/* 212 */           Operationaudit audit = new Operationaudit();
/* 213 */           Long opseno = Long.valueOf(HBUtil.getSequence("SB_OPSENO"));
/* 214 */           audit.setOpseno(opseno);
/* 215 */           audit.setSeno(aaz002);
/* 216 */           audit.setAuflag("0");
/* 217 */           audit.setAuuser(name);
/* 218 */           audit.setAudate(HBUtil.getSysdate());
/* 219 */           sess.save(audit);
/*     */           
/* 221 */           SbdsUserlog log = new SbdsUserlog();
/*     */           
/* 223 */           log.setOpseno(opseno);
/* 224 */           log.setFunctionid("wangshangshenbaozidongshenhe");
/* 225 */           log.setAae002(Integer.valueOf(syscal.getOpym().toString()));
/* 226 */           log.setAac001("");
/* 227 */           log.setAab001(addDTO.getAaz001());
/* 228 */           log.setAae011(name);
/* 229 */           log.setAae036(HBUtil.getSysdate());
/* 230 */           log.setEae024("0");
/* 231 */           sess.save(log);
/*     */ 
/*     */           
/* 234 */           Long cae001 = Long.valueOf(addDTO.getCae001());
/*     */           
/* 236 */           Long aac001 = bs.checkPersonInfo(addDTO.getAac002());
/* 237 */           if (aac001.longValue() == 0L) {
/* 238 */             Long aaz308_ac17 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 239 */             Aa50 aa50 = new Aa50();
/* 240 */             aa50.setAaz308(aaz308_ac17);
/* 241 */             aa50.setAaz002(aaz002);
/* 242 */             aa50.setAaz309("AC17");
/* 243 */             aa50.setAae011(name);
/* 244 */             aa50.setAae036(HBUtil.getSysdate());
/* 245 */             sess.save(aa50);
/*     */ 
/*     */             
/* 248 */             Ac17 ac17 = new Ac17();
/*     */             try {
/* 250 */               CopyIgnoreProperty.copy(addDTO, ac17);
/* 251 */               ac17.setAae135(addDTO.getAac002());
/* 252 */               ac17.setAaa029("1");
/* 253 */               ac17.setAaa084("1");
/* 254 */               ac17.setAac001(Long.valueOf(HBUtil.getSequence("SQ_AAC001")));
/* 255 */               ac17.setEac001((new PersonPublicBS()).createEac001());
/* 256 */               ac17.setAac028("0");
/* 257 */               ac17.setAaz308(aaz308_ac17);
/* 258 */             } catch (Exception e) {
/* 259 */               throw new AppException("浠嶥TO鍒癆c17澶嶅埗灞炴€уけ璐?, e);
/*     */             } 
/* 261 */             sess.save(ac17);
/* 262 */             aac001 = ac17.getAac001();
/*     */           } 
/*     */           
/* 265 */           List<NetAc22> netList = bs.getRegInfo(cae001);
/*     */ 
/*     */           
/* 268 */           String aac013 = addDTO.getAac013();
/* 269 */           String aae147 = addDTO.getAae147();
/* 270 */           for (int j = 0; j < netList.size(); j++) {
/* 271 */             Long aaz289; String aae140 = ((NetAc22)netList.get(j)).getAAE140();
/* 272 */             if (aae140.equals("50") && aac013.equals("2")) {
/* 273 */               aaz289 = Long.valueOf(5001L);
/* 274 */             } else if (aae140.equals("50") && aac013.equals("3")) {
/* 275 */               aaz289 = Long.valueOf(5002L);
/*     */             } else {
/* 277 */               aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/*     */             } 
/*     */             
/* 280 */             String ezd001 = bs.getEzd001(aaz289);
/* 281 */             Long aaa042 = ((NetAc22)netList.get(j)).getAAA042();
/* 282 */             String aac0300 = ((NetAc22)netList.get(j)).getAAC030();
/* 283 */             String[] aae = aac0300.split("-");
/* 284 */             String aac030 = String.valueOf(aae[0]) + aae[1] + aae[2];
/*     */             
/* 286 */             Long aaz159 = bs.CheckPersonInfo(aac001, aae140);
/* 287 */             if (aaz159.longValue() == 0L) {
/* 288 */               Long aaz308_ac21 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 289 */               Aa50 aa501 = new Aa50();
/* 290 */               aa501.setAaz308(aaz308_ac21);
/* 291 */               aa501.setAaz002(aaz002);
/* 292 */               aa501.setAaz309("AC21");
/* 293 */               aa501.setAae011(name);
/* 294 */               aa501.setAae036(HBUtil.getSysdate());
/* 295 */               sess.save(aa501);
/*     */               
/* 297 */               Ac21 ac21 = new Ac21();
/* 298 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 299 */               ac21.setAaz159(aaz159);
/* 300 */               ac21.setAaz308(aaz308_ac21);
/* 301 */               ac21.setAac001(aac001);
/* 302 */               ac21.setAae140(aae140);
/* 303 */               ac21.setAac050("01");
/* 304 */               ac21.setEac070("0");
/* 305 */               ac21.setAaa027("330400");
/* 306 */               ac21.setAic001(Long.valueOf(0L));
/* 307 */               ac21.setAac033(syscal.getOpym());
/* 308 */               ac21.setAae030(syscal.getOpym());
/* 309 */               ac21.setAab050(syscal.getOpym());
/* 310 */               ac21.setAae206(syscal.getOpym());
/* 311 */               ac21.setAae036(HBUtil.getSysdate());
/* 312 */               ac21.setAae011(name);
/* 313 */               sess.save(ac21);
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 319 */             Long aaz308_ac22 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 320 */             Aa50 aa50 = new Aa50();
/* 321 */             aa50.setAaz308(aaz308_ac22);
/* 322 */             aa50.setAaz002(aaz002);
/* 323 */             aa50.setAaz309("AC22");
/* 324 */             aa50.setAae011(name);
/* 325 */             aa50.setAae036(HBUtil.getSysdate());
/* 326 */             sess.save(aa50);
/*     */             
/* 328 */             Ac22 ac22 = new Ac22();
/* 329 */             ac22.setAaz308(aaz308_ac22);
/* 330 */             ac22.setAaz159(aaz159);
/* 331 */             ac22.setAaz001(Long.valueOf(addDTO.getAaz001()));
/* 332 */             ac22.setAac001(aac001);
/* 333 */             ac22.setAae140(aae140);
/* 334 */             ac22.setEzd001(ezd001);
/* 335 */             if (aae140.equals("50") && aac013.equals("2")) {
/* 336 */               aaz289 = Long.valueOf(5001L);
/* 337 */             } else if (aae140.equals("50") && aac013.equals("3")) {
/* 338 */               aaz289 = Long.valueOf(5002L);
/*     */             } 
/*     */             
/* 341 */             ac22.setAaz289(aaz289);
/* 342 */             ac22.setAac013(aac013);
/* 343 */             ac22.setAab033("2");
/* 344 */             if (aae147 != null && aae147.equals("1") && ac22.getAae140().equals("10")) {
/* 345 */               ac22.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */             } else {
/* 347 */               ac22.setAae030(syscal.getOpym());
/*     */             } 
/* 349 */             ac22.setAac050("01");
/* 350 */             if (aae140.substring(0, 1).equalsIgnoreCase("2")) {
/* 351 */               ac22.setAic020(payBs.getAic020ByPayBaseControl(aaz289, syscal.getOpym()).getAae180_lower());
/*     */             } else {
/* 353 */               ac22.setAic020(Double.valueOf(addDTO.getAac039()));
/*     */             } 
/* 355 */             ac22.setAaz157(
/* 356 */                 Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 357 */             ac22.setAae036(HBUtil.getSysdate());
/* 358 */             ac22.setAae011(name);
/* 359 */             sess.save(ac22);
/*     */           } 
/*     */ 
/*     */           
/* 363 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 364 */           net.setCAE006("5");
/* 365 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 366 */           sess.update(net);
/* 367 */           NETAE11 ae11 = new NETAE11();
/* 368 */           ae11.setCae001(cae001);
/* 369 */           ae11.setCae006("5");
/* 370 */           ae11.setCae007(name);
/* 371 */           ae11.setCae008(HBUtil.getSysdate());
/* 372 */           sess.save(ae11);
/* 373 */           sess.flush();
/*     */ 
/*     */         
/*     */         }
/* 377 */         catch (Exception e) {
/* 378 */           e.getMessage();
/*     */         }
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 384 */     catch (Exception e) {
/*     */       
/* 386 */       e.getMessage();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void AutoAudit() {
/* 393 */     HBSession session = HBUtil.getHBSession();
/* 394 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/*     */     
/* 396 */     Query query_Ae02 = session.createQuery(" from Ae02 a where a.aaa121='A40003' and a.aae002=201403 and a.aae016='0' and a.aae011='hzzdsh'");
/* 397 */     List<Ae02> list_ae02 = query_Ae02.list();
/*     */     
/* 399 */     String aae011 = "hzzdsh";
/* 400 */     if (!list_ae02.isEmpty())
/*     */     {
/* 402 */       for (Ae02 ae02 : list_ae02) {
/*     */         
/*     */         try {
/* 405 */           SysCal syscal = new SysCal();
/* 406 */           Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 407 */           query.setLong("aaz002", ae02.getAaz002().longValue());
/* 408 */           List<Aa50> listAa50 = query.list();
/* 409 */           List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 410 */           List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 411 */           if (listAa50.size() <= 0) {
/* 412 */             throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */           }
/* 414 */           for (int i = 0; i < listAa50.size(); i++) {
/* 415 */             Aa50 aa50 = listAa50.get(i);
/* 416 */             if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 417 */               NetNewAddRegVerifyBS verifybs = new NetNewAddRegVerifyBS();
/* 418 */               verifybs.load(aa50.getAaz308());
/* 419 */               verifybs.audit();
/*     */             
/*     */             }
/* 422 */             else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 423 */               Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 424 */               Ac02DTO ac02 = new Ac02DTO();
/* 425 */               CopyEventBeanExtends.copy(ac21, ac02);
/* 426 */               ac02.setEaz132("1");
/*     */               
/* 428 */               ac02.setAac008("1");
/* 429 */               ac02.setAae031(ac21.getAae030());
/* 430 */               list_ac02.add(ac02);
/*     */             }
/* 432 */             else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 433 */               Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 434 */               Ac20DTO ac20 = new Ac20DTO();
/* 435 */               CopyEventBeanExtends.copy(ac22, ac20);
/* 436 */               ac20.setEaz132("1");
/* 437 */               ac20.setAac031("1");
/* 438 */               ac20.setAae031(ac22.getAae030());
/* 439 */               list_ac20.add(ac20);
/*     */             } 
/*     */           } 
/* 442 */           if (!list_ac02.isEmpty()) {
/* 443 */             Long aac001 = ((Ac02DTO)list_ac02.get(0)).getAac001();
/* 444 */             Query query_Ac02 = session.createQuery("from Ac02 a where  a.aac008='4' and a.aac001=:aac001").setLong("aac001", aac001.longValue());
/* 445 */             List<Ac02> list_Ac02Old = query_Ac02.list();
/* 446 */             for (Ac02 ac02 : list_Ac02Old) {
/* 447 */               Ea30 ea30 = new Ea30();
/* 448 */               CopyEventBeanExtends.copy(ac02, ea30);
/* 449 */               ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/* 450 */               ea30.setAae031(syscal.getOpym());
/* 451 */               session.save(ea30);
/* 452 */               session.delete(ac02);
/*     */             } 
/*     */           } 
/* 455 */           for (Ac02DTO ac02dto : list_ac02) {
/* 456 */             Ac02 ac02 = new Ac02();
/* 457 */             CopyEventBeanExtends.copy(ac02dto, ac02);
/* 458 */             session.save(ac02);
/* 459 */             if ("1".equalsIgnoreCase(ac02.getEaz132()) && 
/* 460 */               "1".equalsIgnoreCase(ac02.getEac086()) && 
/* 461 */               "1".equalsIgnoreCase(ac02.getAac008()) && !"21".equalsIgnoreCase(ac02.getAae140())) {
/* 462 */               if (ac02.getAae206() == null)
/* 463 */                 ac02.setAae206(syscal.getOpym()); 
/* 464 */               AccountBS.createAccount(ac02);
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 474 */           if (!list_ac20.isEmpty()) {
/* 475 */             Long aac001 = ((Ac20DTO)list_ac20.get(0)).getAac001();
/* 476 */             Query query_Ac20 = session.createQuery("from Ac20 a where  a.aac031='3' and a.aac001=:aac001").setLong("aac001", aac001.longValue());
/* 477 */             List<Ac20> list_Ac20Old = query_Ac20.list();
/* 478 */             for (Ac20 ac20 : list_Ac20Old) {
/* 479 */               Ea31 ea31 = new Ea31();
/* 480 */               CopyEventBeanExtends.copy(ac20, ea31);
/* 481 */               ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 482 */               ea31.setAae031(syscal.getOpym());
/* 483 */               session.save(ea31);
/* 484 */               session.delete(ac20);
/*     */             } 
/*     */           } 
/* 487 */           for (Ac20DTO ac20dto : list_ac20) {
/* 488 */             Ac20 ac20 = new Ac20();
/* 489 */             CopyEventBeanExtends.copy(ac20dto, ac20);
/* 490 */             session.save(ac20);
/* 491 */             if ("1".equalsIgnoreCase(ac20.getEaz132()) && ac20.getAae140().equalsIgnoreCase("20") && 
/* 492 */               "1".equalsIgnoreCase(ac20.getAac031())) {
/* 493 */               YearCal year = new YearCal();
/* 494 */               Long aae001 = year.getYear("20", (new SysCal()).getOpym());
/* 495 */               MedicalAccountBS.initMeAccuInfo(aae001, ac20.getAac001(), ac20.getAaz159(), ac20.getEzd001());
/*     */             } 
/* 497 */             if ("50".equalsIgnoreCase(ac20.getAae140()) && (
/* 498 */               "1".equalsIgnoreCase(ac20.getAac031()) || "2".equalsIgnoreCase(ac20.getAac031())) && 
/* 499 */               "1".equalsIgnoreCase(ac20.getEaz132())) {
/* 500 */               (new UnemploymentBS()).terminate(ac20.getAaz308(), ac20.getAac001());
/*     */             }
/*     */           } 
/*     */ 
/*     */           
/* 505 */           session.flush();
/*     */ 
/*     */           
/*     */           try {
/* 509 */             CallableStatement proc = session.connection().prepareCall(
/* 510 */                 "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 511 */             proc.setLong(1, ae02.getAaz002().longValue());
/* 512 */             proc.setLong(2, syscal.getOpym().longValue());
/* 513 */             proc.setString(3, "0");
/* 514 */             proc.setString(4, aae011);
/* 515 */             proc.registerOutParameter(5, 4);
/* 516 */             proc.registerOutParameter(6, 12);
/* 517 */             proc.execute();
/* 518 */             int return_ret = proc.getInt(5);
/* 519 */             String return_msg = proc.getString(6);
/* 520 */             proc.close();
/* 521 */             if (return_ret == -1) {
/* 522 */               throw new AppException(return_msg);
/*     */             }
/* 524 */           } catch (Exception e) {
/* 525 */             throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */           } 
/*     */           
/* 528 */           ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*     */           
/* 530 */           PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/* 531 */           DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 532 */           Long begin_bj = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/*     */           
/* 534 */           if (propertydto.getEab014().equals("0")) {
/* 535 */             for (int k = 0; k < list_ac20.size(); k++) {
/* 536 */               if (((Ac20DTO)list_ac20.get(k)).getAae140().equals("10") && (
/* 537 */                 (Ac20DTO)list_ac20.get(k)).getAae030().longValue() == begin_bj.longValue()) {
/* 538 */                 SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 539 */                 scdto.setEaa035("1");
/* 540 */                 scdto.setAaa115("8");
/* 541 */                 scdto.setAab033("2");
/* 542 */                 scdto.setAaa121("A20107");
/* 543 */                 if (propertydto.getEab014().equals("0")) {
/* 544 */                   scdto.setEaz133("1");
/*     */                 } else {
/* 546 */                   scdto.setEaz133("2");
/*     */                 } 
/* 548 */                 scdto.setSno(ae02.getAaz002());
/* 549 */                 scdto.setParameters(((Ac20DTO)list_ac20.get(k)).getAaz159(), ((Ac20DTO)list_ac20.get(k)).getAaz157(), ((Ac20DTO)list_ac20.get(k)).getAaz001(), ((Ac20DTO)list_ac20.get(k)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(k)).getAae140(), ((Ac20DTO)list_ac20.get(k)).getEzd001(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(k)).getAae030(), begin_bj);
/* 550 */                 dcbs.save(ae02.getAaz002(), scdto);
/*     */               } 
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/* 556 */           (new DeferredContrApplyBS(ae02.getAaz002())).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */           
/* 558 */           ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 559 */           int h = 0;
/* 560 */           for (int j = 0; j < list_ac20.size(); j++) {
/* 561 */             if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 562 */               h = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 566 */           if (h == 1) {
/* 567 */             Long time = Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01");
/* 568 */             List<Long> Lst = new ArrayList<Long>();
/* 569 */             for (int k = 0; k < list_ac20.size(); k++) {
/* 570 */               Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 571 */               if (Lst == null || Lst.isEmpty()) {
/* 572 */                 Lst.add(aac001);
/* 573 */                 PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 574 */                 Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */                 
/* 577 */                 String eac070 = "0";
/* 578 */                 Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 579 */                 query_ac02.setLong("aac001", aac001.longValue());
/* 580 */                 List<Ac02> ac02Lst = query_ac02.list();
/* 581 */                 if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 582 */                   Ac02 ac02 = ac02Lst.get(0);
/* 583 */                   eac070 = ac02.getEac070();
/*     */                 } 
/*     */                 
/* 586 */                 String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 587 */                 if (!flag.equalsIgnoreCase("false")) {
/*     */                   String akc021;
/* 589 */                   Ac23 ac23 = new Ac23();
/* 590 */                   ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 591 */                   ac23.setAaz002(ae02.getAaz002());
/* 592 */                   ac23.setAac001(aac001);
/* 593 */                   ac23.setEac159(Long.valueOf(flag));
/* 594 */                   ac23.setEad164("0");
/* 595 */                   ac23.setAae030(syscal.getOpym());
/* 596 */                   session.save(ac23);
/*     */                   try {
/* 598 */                     akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, aae011, Long.valueOf(1L));
/* 599 */                   } catch (Exception e) {
/* 600 */                     throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */                   } 
/* 602 */                   sxbs.audit3(aac001, akc021);
/*     */                 } else {
/*     */                   String akc021; try {
/* 605 */                     akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, aae011, Long.valueOf(0L));
/* 606 */                   } catch (Exception e) {
/* 607 */                     throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */                   } 
/* 609 */                   sxbs.audit3(aac001, akc021);
/*     */                 } 
/*     */               } else {
/* 612 */                 int m = 0;
/* 613 */                 for (int n = 0; n < Lst.size(); n++) {
/* 614 */                   if (((Long)Lst.get(n)).intValue() == aac001.intValue()) {
/* 615 */                     m = 1;
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 619 */                 if (m == 0) {
/* 620 */                   Lst.add(aac001);
/* 621 */                   PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 622 */                   Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */                   
/* 625 */                   String eac070 = "0";
/* 626 */                   Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 627 */                   query_ac02.setLong("aac001", aac001.longValue());
/* 628 */                   List<Ac02> ac02Lst = query_ac02.list();
/* 629 */                   if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 630 */                     Ac02 ac02 = ac02Lst.get(0);
/* 631 */                     eac070 = ac02.getEac070();
/*     */                   } 
/*     */                   
/* 634 */                   String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 635 */                   if (!flag.equalsIgnoreCase("false")) {
/*     */                     String akc021;
/* 637 */                     Ac23 ac23 = new Ac23();
/* 638 */                     ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 639 */                     ac23.setAaz002(ae02.getAaz002());
/* 640 */                     ac23.setAac001(aac001);
/* 641 */                     ac23.setEac159(Long.valueOf(flag));
/* 642 */                     ac23.setEad164("0");
/* 643 */                     ac23.setAae030(syscal.getOpym());
/* 644 */                     session.save(ac23);
/*     */                     try {
/* 646 */                       akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, aae011, Long.valueOf(0L));
/* 647 */                     } catch (Exception e) {
/* 648 */                       throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */                     } 
/* 650 */                     sxbs.audit3(aac001, akc021);
/*     */                   } else {
/*     */                     String akc021; try {
/* 653 */                       akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, aae011, Long.valueOf(0L));
/* 654 */                     } catch (Exception e) {
/* 655 */                       throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */                     } 
/* 657 */                     sxbs.audit3(aac001, akc021);
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 665 */           ae02.setAae016("1");
/* 666 */           session.update(ae02);
/* 667 */         } catch (Exception e) {
/* 668 */           e.getMessage();
/* 669 */           ae02.setAae016("2");
/* 670 */           session.update(ae02);
/* 671 */           session.flush();
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netnewaddregverify\NetNewAddRegVerifyAutoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
