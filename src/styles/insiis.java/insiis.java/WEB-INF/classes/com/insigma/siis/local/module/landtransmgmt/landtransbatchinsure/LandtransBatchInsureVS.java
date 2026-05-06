/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.landtransbatchinsure;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransInsureRegDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransInsureRegEventBS;
/*     */ import com.insigma.siis.local.module.landtransmgmt.landtransbatchinsure.LandtransBatchInsureDTO;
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
/*     */ public class LandtransBatchInsureVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<LandtransBatchInsureDTO> checkPersonInfo(String personinfo) throws AppException {
/*  34 */     List<LandtransBatchInsureDTO> list = new ArrayList<LandtransBatchInsureDTO>();
/*  35 */     JSONArray jList = JSONArray.fromObject(personinfo);
/*  36 */     for (int i = 0; i < jList.size(); i++) {
/*  37 */       JSONObject jObj = jList.getJSONObject(i);
/*  38 */       LandtransBatchInsureDTO dto = new LandtransBatchInsureDTO();
/*  39 */       dto.setAac003(jObj.getString("aac003"));
/*  40 */       String idcard = jObj.getString("aae135");
/*  41 */       Long aaz289 = Long.valueOf(jObj.getString("aaz289"));
/*  42 */       IdCardManageBS IdcardBS = new IdCardManageBS();
/*  43 */       String aae135 = IdcardBS.checkIdCard(idcard);
/*  44 */       if (aae135.equals("Error")) {
/*  45 */         dto.setFlag("0");
/*  46 */         dto.setErrorMessage("韬唤璇侀敊璇?);
/*  47 */         dto.setAae135(idcard);
/*  48 */         dto.setAaz289(aaz289);
/*     */       } else {
/*     */         
/*  51 */         Boolean LandtransReg = (new LandtransInsureRegEventBS()).checkLandtransReg(aae135);
/*     */         
/*  53 */         if (!LandtransReg.booleanValue()) {
/*  54 */           PersonPublicBS pbs = new PersonPublicBS();
/*  55 */           PersonPublicDTO personDTO = pbs.findPersonInfoByIdCard(aae135);
/*  56 */           if (personDTO != null) {
/*  57 */             Boolean OldReg = (new LandlessInsureRegBS()).checkOldReg(personDTO.getAac001());
/*  58 */             if (OldReg.booleanValue()) {
/*  59 */               dto.setFlag("0");
/*  60 */               dto.setErrorMessage("宸插弬淇濆吇鑰佷繚闄?);
/*  61 */               dto.setAae135(idcard);
/*  62 */               dto.setAaz289(aaz289);
/*     */             } else {
/*     */               
/*  65 */               dto.setFlag("1");
/*  66 */               dto.setAae135(aae135);
/*  67 */               dto.setAaz289(aaz289);
/*     */             } 
/*     */           } else {
/*     */             
/*  71 */             dto.setFlag("0");
/*  72 */             dto.setAae135(aae135);
/*  73 */             dto.setAaz289(aaz289);
/*  74 */             dto.setErrorMessage("娌℃湁璇ヤ汉鍛樺熀鏈俊鎭?);
/*     */           } 
/*     */         } else {
/*     */           
/*  78 */           dto.setFlag("0");
/*  79 */           dto.setErrorMessage("宸茬敵璇峰弬淇濆湡鍦版祦杞吇鑰?);
/*  80 */           dto.setAae135(idcard);
/*  81 */           dto.setAaz289(aaz289);
/*     */         } 
/*     */       } 
/*  84 */       list.add(dto);
/*     */     } 
/*  86 */     return list;
/*     */   }
/*     */   
/*     */   public void save(LandtransBatchInsureDTO insDTO) throws AppException {
/*  90 */     Long sno = BusinessLogBS.initializeBusLog("A20081", "1");
/*  91 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  92 */     eventDto.setAaz002(sno);
/*  93 */     eventDto.setAaz309("ACT1");
/*  94 */     Long aaz001 = insDTO.getAaz001();
/*  95 */     JSONArray jList = JSONArray.fromObject(insDTO.getGridData());
/*  96 */     for (int i = 0; i < jList.size(); i++) {
/*  97 */       JSONObject jObj = jList.getJSONObject(i);
/*  98 */       LandtransInsureRegDTO dto = new LandtransInsureRegDTO();
/*  99 */       dto.setAac003(jObj.getString("aac003"));
/* 100 */       String aae135 = jObj.getString("aae135");
/* 101 */       dto.setAae135(aae135);
/* 102 */       dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/* 103 */       PersonPublicBS pbs = new PersonPublicBS();
/* 104 */       PersonPublicDTO personDTO = pbs.findPersonInfoByIdCard(aae135);
/* 105 */       if (personDTO == null) {
/* 106 */         dto.setAac001(Long.valueOf(0L));
/* 107 */         if (Integer.valueOf(aae135.substring(16, 17)).intValue() % 2 == 0) {
/* 108 */           dto.setAac004("2");
/*     */         } else {
/*     */           
/* 111 */           dto.setAac004("1");
/* 112 */         }  dto.setAac005("1");
/* 113 */         dto.setAac006(Long.valueOf(aae135.substring(6, 14)));
/* 114 */         dto.setAac033(DateUtil.sysDateToNum());
/* 115 */         dto.setAaz001(aaz001);
/*     */       } else {
/*     */         
/* 118 */         dto.setAac001(personDTO.getAac001());
/* 119 */         dto.setAac004(personDTO.getAac004());
/* 120 */         dto.setAac005(personDTO.getAac005());
/* 121 */         dto.setAac006(personDTO.getAac006());
/* 122 */         dto.setAac033(DateUtil.sysDateToNum());
/* 123 */         dto.setAaz001(aaz001);
/*     */       } 
/* 125 */       Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 126 */       dto.setAaz308(aaz308);
/* 127 */       LandtransInsureRegEventBS bs = new LandtransInsureRegEventBS();
/* 128 */       bs.setInsregDTO(dto);
/* 129 */       bs.save();
/*     */     } 
/*     */     
/* 132 */     AuditManager.addAudit(sno);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 139 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\landtransbatchinsure\LandtransBatchInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
