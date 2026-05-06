/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.shixishenglaorengpiliang;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AloneInjuryBatchBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CheckInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShiXiShengRaoRenGSBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.retirement.RetirementBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.shixishenglaorengpiliang.ShixishengpiliangFrom;
/*     */ import com.insigma.siis.local.module.insuredmgmt.shixishenglaorengs.ShixiShengLaoRenForm;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShixishengpiliangVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(ShixishengpiliangFrom form) throws AppException {
/*  47 */     RetirementBS bs = new RetirementBS();
/*  48 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20184", "1");
/*  49 */     JSONArray jList = JSONArray.fromObject(form.getAa01data());
/*  50 */     UnitsPublicBS payBs = new UnitsPublicBS();
/*  51 */     PersonPublicBS pbs = new PersonPublicBS();
/*  52 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  53 */     CheckInsureBS checkbs = new CheckInsureBS();
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  56 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  57 */     eventDto.setAaz002(aaz002);
/*  58 */     for (int i = 0; i < jList.size(); i++) {
/*  59 */       JSONObject jObj = jList.getJSONObject(i);
/*  60 */       boolean checked = jObj.getBoolean("check");
/*  61 */       if (checked) {
/*  62 */         List<Ac01> ac01 = (new PersonPublicBS()).findcheckPersonInfoByIdCard(jObj.getString("aae135"));
/*  63 */         if (ac01 == null) {
/*  64 */           eventDto.setAaz309("AC17");
/*  65 */           Long aaz308_ac17 = null;
/*     */           try {
/*  67 */             aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/*  68 */           } catch (Exception e) {
/*  69 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  71 */           Ac17 ac17 = new Ac17();
/*  72 */           ac17.setAac003(jObj.getString("aac003"));
/*  73 */           ac17.setAae135(jObj.getString("aae135"));
/*  74 */           Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  75 */           ac17.setAaa084("1");
/*  76 */           ac17.setAac001(aac001);
/*  77 */           ac17.setAaz308(aaz308_ac17);
/*  78 */           ac17.setAaa029("1");
/*  79 */           ac17.setAac009(jObj.getString("aac009"));
/*  80 */           ac17.setAac005("01");
/*  81 */           String sysdate = DateUtil.sysDateToNum().toString().substring(
/*  82 */               6, 8);
/*  83 */           ac17.setAac007(
/*  84 */               Long.valueOf(String.valueOf(jObj.getString("alerttime")) + sysdate));
/*  85 */           ac17.setEac001(HBUtil.getSequence("SQ_AAC001"));
/*  86 */           ac17.setAac004(String.valueOf(
/*  87 */                 idCardManageBS.getSexFromIdCard(jObj.getString("aae135"))));
/*  88 */           String time = idCardManageBS.getBirthdayFromIdCard(jObj.getString("aae135"));
/*  89 */           String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + 
/*  90 */             time.substring(8, 10);
/*  91 */           ac17.setAac006(Long.valueOf(time2));
/*  92 */           ac17.setAac012(form.getAac012());
/*  93 */           ac17.setAae147("1");
/*  94 */           ac17.setAac028("1");
/*     */           
/*  96 */           if (pbs.getProvisionalPersonnel(ac17.getAac004(), 
/*  97 */               ac17.getAac009(), ac17.getAac006().toString()) == '1') {
/*  98 */             if (ac17.getAac009().equalsIgnoreCase("31") || 
/*  99 */               ac17.getAac009().equalsIgnoreCase("32") || 
/* 100 */               ac17.getAac009().equalsIgnoreCase("40")) {
/* 101 */               ac17.setEac165("1");
/*     */             } else {
/* 103 */               ac17.setEac165("0");
/*     */             } 
/*     */           } else {
/* 106 */             ac17.setEac165("0");
/*     */           } 
/*     */           
/* 109 */           sess.save(ac17);
/*     */           
/* 111 */           ShixiShengLaoRenForm form1 = new ShixiShengLaoRenForm();
/* 112 */           form1.setAic020(form.getAic020());
/* 113 */           form1.setAae035(form.getAae035());
/* 114 */           form1.setAaz002(aaz002);
/* 115 */           form1.setAac012(form.getAac012());
/* 116 */           form1.setAae013(form.getAae013());
/* 117 */           form1.setAaz001(form.getAaz001());
/* 118 */           form1.setList2data(form.getList2data());
/* 119 */           form1.setEac070(form.getEac070());
/* 120 */           form1.setAac050(form.getAac050());
/* 121 */           form1.setAac001(aac001);
/* 122 */           form1.setAae160(jObj.getString("aae160"));
/* 123 */           form1.setEac066(jObj.getString("eac066"));
/* 124 */           form1.setAac013(jObj.getString("aac013"));
/* 125 */           (new ShiXiShengRaoRenGSBS()).save(form1);
/*     */         } else {
/* 127 */           ShixiShengLaoRenForm form1 = new ShixiShengLaoRenForm();
/* 128 */           form1.setAic020(form.getAic020());
/* 129 */           form1.setAae035(form.getAae035());
/* 130 */           form1.setAaz002(aaz002);
/* 131 */           form1.setAac012(form.getAac012());
/* 132 */           form1.setAae013(form.getAae013());
/* 133 */           form1.setAaz001(form.getAaz001());
/* 134 */           form1.setList2data(form.getList2data());
/* 135 */           form1.setEac070(form.getEac070());
/* 136 */           form1.setAac050(form.getAac050());
/* 137 */           form1.setAac001(((Ac01)ac01.get(0)).getAac001());
/* 138 */           form1.setAae160(jObj.getString("aae160"));
/* 139 */           form1.setEac066(jObj.getString("eac066"));
/* 140 */           form1.setAac013(jObj.getString("aac013"));
/* 141 */           (new ShiXiShengRaoRenGSBS()).save(form1);
/*     */         } 
/*     */       } 
/*     */     } 
/* 145 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   public List<BatchInsureAndTerminateDTO> checkpiliang(String ac01Data, String aac012, Long aaz001, String ab02Data) throws AppException {
/* 148 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 149 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 150 */     PersonInsureBS personInsureCheckBS = new PersonInsureBS();
/* 151 */     AloneInjuryBatchBS aloneinjuryBS = new AloneInjuryBatchBS();
/* 152 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 153 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 154 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*     */     
/* 156 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 157 */     SysCal syscal = new SysCal();
/* 158 */     Long aae002 = syscal.getOpym();
/* 159 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 160 */     System.out.print(ac01List.size());
/* 161 */     for (int i = 0; i < ac01List.size(); i++) {
/* 162 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 163 */       boolean checked = jObj.getBoolean("check");
/* 164 */       if (checked) {
/* 165 */         Long aac001 = null;
/* 166 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 167 */         StringBuffer error = new StringBuffer();
/* 168 */         dto.setCheck(Boolean.valueOf(true));
/* 169 */         if (jObj.containsKey("aac003")) {
/* 170 */           dto.setAac003(jObj.getString("aac003"));
/*     */         } else {
/* 172 */           error.append("濮撳悕涓嶈兘涓虹┖ ");
/* 173 */           dto.setCheck(Boolean.valueOf(false));
/* 174 */           dto.setError(error.toString());
/* 175 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 178 */         if (jObj.containsKey("aae135")) {
/* 179 */           dto.setAae135(jObj.getString("aae135").replaceAll(" ", ""));
/*     */         } else {
/* 181 */           error.append("韬唤璇佸彿涓嶈兘涓虹┖ ");
/* 182 */           dto.setCheck(Boolean.valueOf(false));
/* 183 */           dto.setError(error.toString());
/* 184 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 187 */         if (jObj.containsKey("aac009")) {
/* 188 */           dto.setAac009(jObj.getString("aac009"));
/*     */         } else {
/* 190 */           error.append("鎴风睄涓嶈兘涓虹┖ ");
/* 191 */           dto.setCheck(Boolean.valueOf(false));
/* 192 */           dto.setError(error.toString());
/* 193 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 196 */         if (jObj.containsKey("alerttime")) {
/*     */           try {
/* 198 */             if (jObj.getString("alerttime").length() == 6) {
/* 199 */               dto.setAlerttime(Long.valueOf(jObj.getLong("alerttime")));
/*     */             } else {
/* 201 */               error.append("鍙備繚骞存湀鏍煎紡涓嶅 ");
/* 202 */               dto.setCheck(Boolean.valueOf(false));
/* 203 */               dto.setError(error.toString());
/* 204 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 207 */           } catch (Exception e) {
/* 208 */             error.append("鍙備繚骞存湀鏍煎紡涓嶅 ");
/* 209 */             dto.setCheck(Boolean.valueOf(false));
/* 210 */             dto.setError(error.toString());
/* 211 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/*     */         }
/*     */         
/* 217 */         dto.setAac003(jObj.getString("aac003").replaceAll(" ", ""));
/* 218 */         if (jObj.containsKey("aac013")) {
/* 219 */           dto.setAac013(jObj.getString("aac013"));
/*     */         } else {
/* 221 */           error.append("鐢ㄥ伐褰㈠紡涓嶈兘涓虹┖ ");
/* 222 */           dto.setCheck(Boolean.valueOf(false));
/* 223 */           dto.setError(error.toString());
/* 224 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 227 */         if (jObj.containsKey("eac066")) {
/* 228 */           dto.setEac066(jObj.getString("eac066"));
/*     */         } else {
/* 230 */           error.append("鍙備繚韬唤涓嶈兘涓虹┖ ");
/* 231 */           dto.setCheck(Boolean.valueOf(false));
/* 232 */           dto.setError(error.toString());
/* 233 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 236 */         if (jObj.containsKey("aae160")) {
/* 237 */           dto.setAae160(jObj.getString("aae160"));
/*     */         }
/*     */         
/* 240 */         if (!"160".equals(jObj.getString("eac066")) && !"170".equals(jObj.getString("eac066"))) {
/*     */ 
/*     */           
/* 243 */           error.append("鍙備繚韬唤鏈夎锛堝疄涔犵敓涓?60锛岃秴榫勮€佷汉涓?70锛?);
/* 244 */           dto.setCheck(Boolean.valueOf(false));
/* 245 */           dto.setError(error.toString());
/* 246 */           batchList.add(dto);
/*     */ 
/*     */           
/*     */           continue;
/*     */         } 
/*     */ 
/*     */         
/* 253 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 254 */         if (aae135.equalsIgnoreCase("Error")) {
/* 255 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 256 */           dto.setCheck(Boolean.valueOf(false));
/* 257 */           dto.setError(error.toString());
/* 258 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 261 */         dto.setAae135(aae135);
/*     */ 
/*     */ 
/*     */         
/* 265 */         HBSession sess = HBUtil.getHBSession();
/* 266 */         List<Ac01> ac01 = sess.createQuery(" from Ac01 where aae135=?").setString(0, aae135).list();
/* 267 */         if (ac01 != null && !ac01.isEmpty() && ac01.size() > 1) {
/* 268 */           dto.setCheck(Boolean.valueOf(false));
/* 269 */           dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 270 */           batchList.add(dto);
/*     */           
/*     */           continue;
/*     */         } 
/* 274 */         if (ac01.size() > 0) {
/*     */           
/* 276 */           aac001 = ((Ac01)ac01.get(0)).getAac001();
/* 277 */           dto.setAac001(aac001);
/* 278 */           List<Ac20> ac20 = sess.createQuery("from Ac20 where aae140='30' and aac001= ? and aac031='1'").setLong(0, aac001.longValue()).list();
/* 279 */           if (ac20.size() > 0) {
/* 280 */             dto.setCheck(Boolean.valueOf(false));
/* 281 */             dto.setError("姝や汉鍛樻湁鍙傚姞杩囧伐浼?");
/* 282 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/* 286 */           if (dto.getEac066().equals("160")) {
/* 287 */             Long aa = Long.valueOf(DateFactory.DateTranLong6(new Date()).longValue() - ((Ac01)ac01.get(0)).getAac006().longValue() / 100L);
/* 288 */             if (aa.longValue() < 1600L) {
/* 289 */               dto.setCheck(Boolean.valueOf(false));
/* 290 */               dto.setError("璇ヤ汉鍛樻湭婊?6鍛ㄥ瞾!");
/* 291 */               batchList.add(dto);
/*     */               
/*     */               continue;
/*     */             } 
/* 295 */             if (aa.longValue() >= 6000L && ((Ac01)ac01.get(0)).getAac004().equals("1")) {
/* 296 */               dto.setCheck(Boolean.valueOf(false));
/* 297 */               dto.setError("鐢锋€у勾榫勪笉鍏佽澶т簬60鍛ㄥ瞾!");
/* 298 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 301 */             if (aa.longValue() >= 5000L && ((Ac01)ac01.get(0)).getAac004().equals("2")) {
/* 302 */               dto.setCheck(Boolean.valueOf(false));
/* 303 */               dto.setError("濂虫€у勾榫勪笉鍏佽澶т簬50鍛ㄥ瞾!");
/* 304 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 307 */             List<Ac60> ac60 = sess.createQuery("from Ac60 where eae003 in('10','11') and aae116='0' and aac001=?")
/* 308 */               .setLong(0, aac001.longValue()).list();
/* 309 */             if (ac60 == null || ac60.size() == 0) {
/*     */               
/*     */               try {
/* 312 */                 (new QmcbService()).qmcb_6331(null, null, null, ((Ac01)ac01.get(0)).getAae135());
/* 313 */               } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */               
/* 317 */               List<Object> li = sess.createSQLQuery("select * from QMCB_CX_BC22 where aac002=?  and aae116='1' and aae140 in('110','120')")
/* 318 */                 .setString(0, ((Ac01)ac01.get(0)).getAae135()).list();
/* 319 */               if (li.size() > 0) {
/* 320 */                 dto.setCheck(Boolean.valueOf(false));
/* 321 */                 dto.setError("鍏ㄦ皯鍙備繚鏈夊緟閬?");
/* 322 */                 batchList.add(dto);
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */             } else {
/* 327 */               dto.setCheck(Boolean.valueOf(false));
/* 328 */               dto.setError("璇ヤ汉鍛樺凡浜彈寰呴亣!");
/* 329 */               batchList.add(dto);
/*     */               
/*     */               continue;
/*     */             } 
/*     */           } 
/* 334 */           if (dto.getEac066().equals("170")) {
/* 335 */             Long aa = Long.valueOf(DateFactory.DateTranLong6(new Date()).longValue() - ((Ac01)ac01.get(0)).getAac006().longValue() / 100L);
/* 336 */             if (aa.longValue() >= 6500L && ((Ac01)ac01.get(0)).getAac004().equals("1")) {
/* 337 */               dto.setCheck(Boolean.valueOf(false));
/* 338 */               dto.setError("鐢锋€у勾榫勪笉鍏佽瓒呰繃65鍛ㄥ瞾!");
/* 339 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 342 */             if (aa.longValue() >= 6000L && ((Ac01)ac01.get(0)).getAac004().equals("2")) {
/* 343 */               dto.setCheck(Boolean.valueOf(false));
/* 344 */               dto.setError("濂虫€у勾榫勪笉鍏佽瓒呰繃60鍛ㄥ瞾!");
/* 345 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 348 */             if (aa.longValue() <= 6000L && ((Ac01)ac01.get(0)).getAac004().equals("1")) {
/* 349 */               dto.setCheck(Boolean.valueOf(false));
/* 350 */               dto.setError("鐢锋€у勾榫勪笉鍏佽灏忎簬60鍛ㄥ瞾!");
/* 351 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 354 */             if (aa.longValue() <= 5000L && ((Ac01)ac01.get(0)).getAac004().equals("2")) {
/* 355 */               dto.setCheck(Boolean.valueOf(false));
/* 356 */               dto.setError("濂虫€у勾榫勪笉鍏佽灏忎簬50鍛ㄥ瞾!");
/* 357 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 360 */             List<Ac60> ac60 = sess.createQuery("from Ac60 where eae003 in('10','11') and aae116='0' and aac001=?")
/* 361 */               .setLong(0, aac001.longValue()).list();
/* 362 */             if (ac60 == null || ac60.size() == 0) {
/*     */               
/*     */               try {
/* 365 */                 (new QmcbService()).qmcb_6331(null, null, null, ((Ac01)ac01.get(0)).getAae135());
/* 366 */               } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */               
/* 370 */               List<Object> li = sess.createSQLQuery("select * from QMCB_CX_BC22 where aac002=?  and aae116='1' and aae140 in('110','120')")
/* 371 */                 .setString(0, ((Ac01)ac01.get(0)).getAae135()).list();
/* 372 */               if (li.size() > 0) {
/* 373 */                 dto.setCheck(Boolean.valueOf(false));
/* 374 */                 dto.setError("鍏ㄦ皯鍙備繚鏈夊緟閬?");
/* 375 */                 batchList.add(dto);
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */             } else {
/* 380 */               dto.setCheck(Boolean.valueOf(false));
/* 381 */               dto.setError("璇ヤ汉鍛樺凡浜彈寰呴亣!");
/* 382 */               batchList.add(dto);
/*     */ 
/*     */               
/*     */               continue;
/*     */             } 
/*     */           } 
/*     */         } else {
/* 389 */           String sex = String.valueOf(idCardManageBS.getSexFromIdCard(jObj.getString("aae135")));
/* 390 */           String time = idCardManageBS.getBirthdayFromIdCard(jObj.getString("aae135"));
/* 391 */           String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/* 392 */           Long time3 = Long.valueOf(time2);
/* 393 */           if (dto.getEac066().equals("160")) {
/* 394 */             Long aa = Long.valueOf(DateFactory.DateTranLong6(new Date()).longValue() - time3.longValue() / 100L);
/* 395 */             if (aa.longValue() < 1600L) {
/* 396 */               dto.setCheck(Boolean.valueOf(false));
/* 397 */               dto.setError("璇ヤ汉鍛樻湭婊?6鍛ㄥ瞾!");
/* 398 */               batchList.add(dto);
/*     */               
/*     */               continue;
/*     */             } 
/* 402 */             if (aa.longValue() >= 6000L && sex.equals("1")) {
/* 403 */               dto.setCheck(Boolean.valueOf(false));
/* 404 */               dto.setError("鐢锋€у勾榫勪笉鍏佽澶т簬60鍛ㄥ瞾!");
/* 405 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 408 */             if (aa.longValue() >= 5000L && sex.equals("2")) {
/* 409 */               dto.setCheck(Boolean.valueOf(false));
/* 410 */               dto.setError("濂虫€у勾榫勪笉鍏佽澶т簬50鍛ㄥ瞾!");
/* 411 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/*     */           } 
/* 415 */           if (dto.getEac066().equals("170")) {
/* 416 */             Long aa = Long.valueOf(DateFactory.DateTranLong6(new Date()).longValue() - time3.longValue() / 100L);
/* 417 */             if (aa.longValue() >= 6500L && sex.equals("1")) {
/* 418 */               dto.setCheck(Boolean.valueOf(false));
/* 419 */               dto.setError("鐢锋€у勾榫勪笉鍏佽瓒呰繃65鍛ㄥ瞾!");
/* 420 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 423 */             if (aa.longValue() >= 6000L && sex.equals("2")) {
/* 424 */               dto.setCheck(Boolean.valueOf(false));
/* 425 */               dto.setError("濂虫€у勾榫勪笉鍏佽瓒呰繃60鍛ㄥ瞾!");
/* 426 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 429 */             if (aa.longValue() <= 6000L && sex.equals("1")) {
/* 430 */               dto.setCheck(Boolean.valueOf(false));
/* 431 */               dto.setError("鐢锋€у勾榫勪笉鍏佽灏忎簬60鍛ㄥ瞾!");
/* 432 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 435 */             if (aa.longValue() <= 5000L && sex.equals("2")) {
/* 436 */               dto.setCheck(Boolean.valueOf(false));
/* 437 */               dto.setError("濂虫€у勾榫勪笉鍏佽灏忎簬50鍛ㄥ瞾!");
/* 438 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/*     */           } 
/*     */         } 
/* 443 */         dto.setError(error.toString());
/* 444 */         dto.setCheckid(i);
/* 445 */         dto.setSno(sno);
/* 446 */         dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 447 */         batchList.add(dto);
/*     */       }  continue;
/*     */     } 
/* 450 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 461 */     HBSession session = HBUtil.getHBSession();
/* 462 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 463 */     AloneInjuryBatchBS aloneinjurybatchBS = new AloneInjuryBatchBS();
/* 464 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 465 */     query.setLong("aaz002", aaz002.longValue());
/* 466 */     List<Aa50> listAa50 = query.list();
/* 467 */     if (listAa50.size() <= 0) {
/* 468 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 470 */     for (int i = 0; i < listAa50.size(); i++) {
/* 471 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 473 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 474 */         aloneinjurybatchBS.auditAC17(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 477 */     (new ShiXiShengRaoRenGSBS()).audit(aaz002);
/*     */     try {
/* 479 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 480 */     } catch (Exception e) {
/* 481 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\shixishenglaorengpiliang\ShixishengpiliangVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
