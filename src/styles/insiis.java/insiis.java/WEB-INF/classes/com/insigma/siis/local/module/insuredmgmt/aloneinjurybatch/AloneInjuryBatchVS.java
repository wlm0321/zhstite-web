/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.aloneinjurybatch;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AloneInjuryBatchBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonBatchInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AloneInjuryBatchVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Ab01 sycheckaaz001(Long aaz001) throws AppException {
/*  60 */     AloneInjuryBatchBS bs = new AloneInjuryBatchBS();
/*  61 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> findOrgInsInfo(Long aaz001) throws AppException {
/*  72 */     AloneInjuryBatchBS bs = new AloneInjuryBatchBS();
/*  73 */     return bs.findOrgInsInfo(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsureInfo(String ac01Data, String aac012, Long aaz001, String ab02Data) throws AppException {
/*  83 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  84 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  85 */     PersonInsureBS personInsureCheckBS = new PersonInsureBS();
/*  86 */     AloneInjuryBatchBS aloneinjuryBS = new AloneInjuryBatchBS();
/*  87 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*  88 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/*  89 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*     */     
/*  91 */     UnitsPublicBS payBs = new UnitsPublicBS();
/*  92 */     SysCal syscal = new SysCal();
/*  93 */     Long aae002 = syscal.getOpym();
/*  94 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/*  95 */     for (int i = 0; i < ac01List.size(); i++) {
/*  96 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  97 */       boolean checked = jObj.getBoolean("check");
/*  98 */       if (checked) {
/*  99 */         Long aac001 = null;
/* 100 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 101 */         StringBuffer error = new StringBuffer();
/* 102 */         if (jObj.containsKey("aac003")) {
/* 103 */           dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/* 107 */           dto.setAae135(jObj.getString("aae135"));
/* 108 */           if (jObj.containsKey("aac013")) {
/* 109 */             dto.setAac013(jObj.getString("aac013"));
/*     */           } else {
/* 111 */             error.append("鐢ㄥ伐褰㈠紡涓嶈兘涓虹┖ ");
/* 112 */             dto.setCheck(Boolean.valueOf(false));
/* 113 */             dto.setError(error.toString());
/* 114 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 117 */           if (jObj.containsKey("alerttime")) {
/* 118 */             dto.setAlerttime(Long.valueOf(jObj.getLong("alerttime")));
/*     */           }
/* 120 */           if (jObj.containsKey("aac009")) {
/* 121 */             dto.setAac009(jObj.getString("aac009"));
/*     */           } else {
/* 123 */             error.append("鎴风睄涓嶈兘涓虹┖ ");
/* 124 */             dto.setCheck(Boolean.valueOf(false));
/* 125 */             dto.setError(error.toString());
/* 126 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 129 */           if (jObj.containsKey("aic020")) {
/* 130 */             dto.setAic020(Double.valueOf(jObj.getString("aic020")));
/*     */           } else {
/* 132 */             dto.setAic020(Double.valueOf(0.0D));
/*     */           } 
/* 134 */           dto.setCheck(Boolean.valueOf(true));
/*     */           
/* 136 */           if (dto.getAlerttime().longValue() > aae002.longValue() || dto.getAlerttime().longValue() < aae002.longValue()) {
/* 137 */             error.append("鍙備繚骞存湀涓嶇瓑浜庝笟鍔℃湡!");
/* 138 */             dto.setCheck(Boolean.valueOf(false));
/* 139 */             dto.setError(error.toString());
/* 140 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/* 144 */           String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 145 */           if (aae135.equalsIgnoreCase("Error")) {
/* 146 */             error.append("韬唤璇佹牸寮忎笉瀵?");
/* 147 */             dto.setCheck(Boolean.valueOf(false));
/* 148 */             dto.setError(error.toString());
/* 149 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 152 */           dto.setAae135(aae135);
/*     */ 
/*     */ 
/*     */           
/* 156 */           List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 157 */           if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1) {
/* 158 */             dto.setCheck(Boolean.valueOf(false));
/* 159 */             dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 160 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/* 164 */           if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() == 1) {
/* 165 */             dto.setEac001(((Ac01)ac01Lst.get(0)).getEac001());
/* 166 */             Boolean flag = aloneinjuryBS.checkInsure(((Ac01)ac01Lst.get(0)).getAac001(), aaz001);
/* 167 */             if (!flag.booleanValue()) {
/* 168 */               dto.setCheck(Boolean.valueOf(false));
/* 169 */               dto.setError("浜哄憳鍦ㄥ師鍗曚綅鍙傚姞杩囧吇鑰佹垨鍖荤枟!");
/* 170 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 173 */             flag = aloneinjuryBS.checkInjureInsure(((Ac01)ac01Lst.get(0)).getAac001(), aaz001);
/* 174 */             if (!flag.booleanValue()) {
/* 175 */               dto.setCheck(Boolean.valueOf(false));
/* 176 */               dto.setError("浜哄憳鍦ㄨ鍗曚綅鏈夋甯稿弬淇濈殑宸ヤ激闄╃!");
/* 177 */               batchList.add(dto);
/*     */               
/*     */               continue;
/*     */             } 
/*     */           } 
/* 182 */           String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 183 */           String birthday = idCardManageBS.getBirthdayFromIdCard(dto.getAae135());
/* 184 */           PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 185 */           if (personPubDto == null) {
/* 186 */             Long sysdate = DateUtil.sysDateToNum();
/* 187 */             Long age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/* 188 */             if (age.longValue() < 160000L || (age.longValue() > 600000L && sex.equals("1"))) {
/* 189 */               error.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 190 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/* 192 */             if ((age.longValue() < 160000L || age.longValue() > 500000L) && sex.equals("2")) {
/* 193 */               error.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 194 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */           } else {
/*     */             
/* 198 */             aac001 = personPubDto.getAac001();
/* 199 */             dto.setEac001(personPubDto.getEac001());
/* 200 */             if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("1")) {
/* 201 */               error.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 202 */               dto.setCheck(Boolean.valueOf(false));
/*     */             }
/* 204 */             else if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("2")) {
/* 205 */               error.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 206 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */           } 
/* 209 */           dto.setError(error.toString());
/* 210 */           dto.setCheckid(i);
/* 211 */           dto.setSno(sno);
/* 212 */           dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 213 */           batchList.add(dto); continue;
/*     */         }  break;
/*     */       }  continue;
/* 216 */     }  return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(PersonBatchInsureDTO dto) throws AppException {
/*     */     Long aaz002;
/*     */     try {
/* 227 */       aaz002 = BusinessLogBS.initializeBusLog("A20105", "1");
/* 228 */     } catch (Exception e) {
/* 229 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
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
/* 241 */     dto.setAaz002(aaz002);
/* 242 */     AloneInjuryBatchBS bs = new AloneInjuryBatchBS();
/* 243 */     dto.setEac070("0");
/* 244 */     dto.setAac012("99");
/* 245 */     bs.save(dto);
/* 246 */     AuditManager.addAudit(aaz002);
/* 247 */     return aaz002;
/*     */   }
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 263 */     HBSession session = HBUtil.getHBSession();
/* 264 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 265 */     AloneInjuryBatchBS aloneinjurybatchBS = new AloneInjuryBatchBS();
/* 266 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 267 */     query.setLong("aaz002", aaz002.longValue());
/* 268 */     List<Aa50> listAa50 = query.list();
/* 269 */     if (listAa50.size() <= 0) {
/* 270 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 272 */     for (int i = 0; i < listAa50.size(); i++) {
/* 273 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 275 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 276 */         aloneinjurybatchBS.auditAC17(aa50.getAaz308());
/* 277 */       } else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 278 */         aloneinjurybatchBS.auditAC21(aa50.getAaz308());
/* 279 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/* 281 */         aloneinjurybatchBS.auditAC22new(aa50.getAaz308(), aaz002);
/* 282 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 283 */         sxbs.load(aa50.getAaz308());
/* 284 */         sxbs.audit11();
/*     */       } 
/*     */     } 
/* 287 */     Operationaudit audit = (Operationaudit)session.createQuery("from Operationaudit o where o.seno=:seno").setLong("seno", aaz002.longValue()).uniqueResult();
/* 288 */     audit.setAuopseno(Long.valueOf(OpLogManager.getOpseno()));
/* 289 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\aloneinjurybatch\AloneInjuryBatchVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
