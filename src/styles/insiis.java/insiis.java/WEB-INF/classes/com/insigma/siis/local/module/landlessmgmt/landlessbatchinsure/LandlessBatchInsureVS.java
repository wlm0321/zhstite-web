/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessbatchinsure;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegEventBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessbatchinsure.LandlessBatchInsureDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LandlessBatchInsureVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<LandlessBatchInsureDTO> checkPersonInfo(String personinfo) throws AppException {
/*  36 */     List<LandlessBatchInsureDTO> list = new ArrayList<LandlessBatchInsureDTO>();
/*  37 */     JSONArray jList = JSONArray.fromObject(personinfo);
/*  38 */     for (int i = 0; i < jList.size(); i++) {
/*  39 */       JSONObject jObj = jList.getJSONObject(i);
/*  40 */       LandlessBatchInsureDTO dto = new LandlessBatchInsureDTO();
/*  41 */       dto.setAac003(jObj.getString("aac003"));
/*  42 */       String idcard = jObj.getString("aae135");
/*  43 */       Long aaz289 = Long.valueOf(jObj.getString("aaz289"));
/*  44 */       IdCardManageBS IdcardBS = new IdCardManageBS();
/*  45 */       String aae135 = IdcardBS.checkIdCard(idcard);
/*  46 */       if (aae135.equals("Error")) {
/*  47 */         dto.setFlag("0");
/*  48 */         dto.setErrorMessage("韬唤璇侀敊璇?);
/*  49 */         dto.setAae135(idcard);
/*  50 */         dto.setAaz289(aaz289);
/*     */       } else {
/*     */         
/*  53 */         Boolean LandlessReg = (new LandlessInsureRegBS()).checkLandlessReg(aae135);
/*     */         
/*  55 */         if (!LandlessReg.booleanValue()) {
/*  56 */           PersonPublicBS pbs = new PersonPublicBS();
/*  57 */           PersonPublicDTO personDTO = pbs.findPersonInfoByIdCard(aae135);
/*  58 */           if (personDTO != null) {
/*  59 */             Boolean OldReg = (new LandlessInsureRegBS()).checkOldReg(personDTO.getAac001());
/*  60 */             if (OldReg.booleanValue()) {
/*  61 */               dto.setFlag("0");
/*  62 */               dto.setErrorMessage("宸插弬淇濆吇鑰佷繚闄?);
/*  63 */               dto.setAae135(idcard);
/*  64 */               dto.setAaz289(aaz289);
/*     */             } else {
/*     */               
/*  67 */               dto.setFlag("1");
/*  68 */               dto.setAae135(aae135);
/*  69 */               dto.setAaz289(aaz289);
/*     */             } 
/*     */           } else {
/*     */             
/*  73 */             dto.setFlag("0");
/*  74 */             dto.setAae135(aae135);
/*  75 */             dto.setAaz289(aaz289);
/*  76 */             dto.setErrorMessage("娌℃湁璇ヤ汉鍛樺熀鏈俊鎭?);
/*     */           } 
/*     */         } else {
/*     */           
/*  80 */           dto.setFlag("0");
/*  81 */           dto.setErrorMessage("宸茬敵璇峰弬淇濊寰佸湴鍏昏€?);
/*  82 */           dto.setAae135(idcard);
/*  83 */           dto.setAaz289(aaz289);
/*     */         } 
/*     */       } 
/*  86 */       list.add(dto);
/*     */     } 
/*  88 */     return list;
/*     */   }
/*     */   
/*     */   public void save(LandlessBatchInsureDTO insDTO) throws AppException {
/*  92 */     Long sno = BusinessLogBS.initializeBusLog("A20067", "1");
/*  93 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  94 */     eventDto.setAaz002(sno);
/*  95 */     eventDto.setAaz309("ACT1");
/*  96 */     Long aaz001 = insDTO.getAaz001();
/*  97 */     JSONArray jList = JSONArray.fromObject(insDTO.getGridData());
/*  98 */     for (int i = 0; i < jList.size(); i++) {
/*  99 */       JSONObject jObj = jList.getJSONObject(i);
/* 100 */       LandlessInsureRegDTO dto = new LandlessInsureRegDTO();
/* 101 */       dto.setAac003(jObj.getString("aac003"));
/* 102 */       String aae135 = jObj.getString("aae135");
/* 103 */       dto.setAae135(aae135);
/* 104 */       dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/* 105 */       PersonPublicBS pbs = new PersonPublicBS();
/* 106 */       PersonPublicDTO personDTO = pbs.findPersonInfoByIdCard(aae135);
/* 107 */       if (personDTO == null) {
/* 108 */         dto.setAac001(Long.valueOf(0L));
/* 109 */         if (Integer.valueOf(aae135.substring(16, 17)).intValue() % 2 == 0) {
/* 110 */           dto.setAac004("2");
/*     */         } else {
/*     */           
/* 113 */           dto.setAac004("1");
/* 114 */         }  dto.setAac005("1");
/* 115 */         dto.setAac006(Long.valueOf(aae135.substring(6, 14)));
/* 116 */         dto.setAac033(DateUtil.sysDateToNum());
/* 117 */         dto.setAaz001(aaz001);
/*     */       } else {
/*     */         
/* 120 */         dto.setAac001(personDTO.getAac001());
/* 121 */         dto.setAac004(personDTO.getAac004());
/* 122 */         dto.setAac005(personDTO.getAac005());
/* 123 */         dto.setAac006(personDTO.getAac006());
/* 124 */         dto.setAac033(DateUtil.sysDateToNum());
/* 125 */         dto.setAaz001(aaz001);
/*     */       } 
/* 127 */       Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 128 */       dto.setAaz308(aaz308);
/* 129 */       LandlessInsureRegEventBS bs = new LandlessInsureRegEventBS();
/* 130 */       bs.setInsregDTO(dto);
/* 131 */       bs.save();
/*     */     } 
/*     */     
/* 134 */     AuditManager.addAudit(sno);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 141 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 151 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/* 152 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessbatchinsure\LandlessBatchInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
