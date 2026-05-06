/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterpriseimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseImportBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseImportDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterpriseimport.EnterpriseImportFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class EnterpriseImportVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<EnterpriseImportDTO> findperson(Long aaz001) throws AppException {
/*  33 */     if (!BenefitPublicBS.isUserArea(aaz001)) {
/*  34 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/*     */ 
/*     */     
/*  38 */     EnterpriseImportBS bs = new EnterpriseImportBS();
/*  39 */     return bs.findperson(aaz001);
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
/*     */   public List<EnterpriseImportDTO> checkInfoIsRight(String info, Long aaz001) throws AppException {
/*  52 */     List<EnterpriseImportDTO> items = new ArrayList<EnterpriseImportDTO>();
/*  53 */     JSONArray jList = JSONArray.fromObject(info);
/*     */     
/*  55 */     for (int i = 0; i < jList.size(); i++) {
/*  56 */       JSONObject jObj = jList.getJSONObject(i);
/*  57 */       EnterpriseImportDTO dto = new EnterpriseImportDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  62 */       if (jObj.containsKey("aac003")) {
/*  63 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/*  65 */       if (jObj.containsKey("aae135")) {
/*  66 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/*  68 */       if (jObj.containsKey("aae008")) {
/*  69 */         dto.setAae008(jObj.getString("aae008"));
/*     */       }
/*  71 */       if (jObj.containsKey("aae010")) {
/*  72 */         dto.setAae010(jObj.getString("aae010"));
/*     */       }
/*  74 */       if (jObj.containsKey("aae006")) {
/*  75 */         dto.setAae006(jObj.getString("aae006"));
/*     */       }
/*  77 */       if (jObj.containsKey("aae007")) {
/*  78 */         dto.setAae007(jObj.getString("aae007"));
/*     */       }
/*  80 */       if (jObj.containsKey("aae005")) {
/*  81 */         dto.setAae005(jObj.getString("aae005"));
/*     */       }
/*  83 */       if (jObj.containsKey("eab009")) {
/*  84 */         dto.setEab009(jObj.getString("eab009"));
/*     */       }
/*  86 */       items.add(dto);
/*     */     } 
/*  88 */     EnterpriseImportBS bs = new EnterpriseImportBS();
/*  89 */     return bs.checkInfoIsRight(items, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(EnterpriseImportFormDTO formdto) throws AppException {
/*  95 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10028", "2");
/*  96 */     Long aae002 = (new SysCal()).getPyym();
/*     */     
/*  98 */     JSONArray jList = JSONArray.fromObject(formdto.getSaveData());
/*  99 */     for (int i = 0; i < jList.size(); i++) {
/* 100 */       JSONObject jObj = jList.getJSONObject(i);
/* 101 */       EnterpriseImportBS bs = new EnterpriseImportBS();
/* 102 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/* 103 */       OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO = new OldAgeArchivesAlterDTO();
/* 104 */       oldAgeArchivesAlterDTO.setAae005(jObj.getString("aae005"));
/* 105 */       oldAgeArchivesAlterDTO.setAae006(jObj.getString("aae006"));
/* 106 */       oldAgeArchivesAlterDTO.setAae007(jObj.getString("aae007"));
/* 107 */       oldAgeArchivesAlterDTO.setAae008(jObj.getString("aae008"));
/* 108 */       oldAgeArchivesAlterDTO.setAae010(jObj.getString("aae010"));
/* 109 */       oldAgeArchivesAlterDTO.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 110 */       oldAgeArchivesAlterDTO.setEab009(jObj.getString("eab009"));
/* 111 */       oldAgeArchivesAlterDTO.setAaz308(aaz308);
/* 112 */       bs.setOldAgeArchivesAlterDTO(oldAgeArchivesAlterDTO);
/*     */       
/* 114 */       ArchivesAlterDTO newArchivesAlterDTO = new ArchivesAlterDTO();
/* 115 */       newArchivesAlterDTO.setAaz002(aaz002);
/* 116 */       newArchivesAlterDTO.setAaz308(aaz308);
/* 117 */       newArchivesAlterDTO.setAae002(aae002);
/* 118 */       newArchivesAlterDTO.setEic021("閾惰璐﹀彿鎸夊崟浣嶅鍏?);
/* 119 */       newArchivesAlterDTO.setAac001(oldAgeArchivesAlterDTO.getAac001());
/*     */ 
/*     */       
/* 122 */       OldAgeArchivesAlterEventBS oldAgeArchivesAlterEventBS = new OldAgeArchivesAlterEventBS();
/*     */       
/* 124 */       oldAgeArchivesAlterDTO.setAaz308(aaz308);
/* 125 */       newArchivesAlterDTO.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*     */       
/* 127 */       oldAgeArchivesAlterEventBS.setArchivesAlterDTO(newArchivesAlterDTO);
/* 128 */       List<ArchivesAlterDetailDTO> ac60Items = bs.compare();
/*     */       
/* 130 */       if (ac60Items.isEmpty()) {
/* 131 */         throw new AppException("浜哄憳淇℃伅鏃犱慨鏀癸紒");
/*     */       }
/* 133 */       oldAgeArchivesAlterEventBS.setItems(ac60Items);
/* 134 */       oldAgeArchivesAlterEventBS.save();
/*     */     } 
/*     */     
/* 137 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 142 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 154 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterpriseimport\EnterpriseImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
