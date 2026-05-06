/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.importnewbasic;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.ImportNewBasicBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.ImportNewBasicDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.importnewbasic.ImportNewBasicFormDTO;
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
/*     */ public class ImportNewBasicVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<ImportNewBasicDTO> findperson(Long aaz001) throws AppException {
/*  32 */     if (!BenefitPublicBS.isUserArea(aaz001)) {
/*  33 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/*     */ 
/*     */     
/*  37 */     ImportNewBasicBS bs = new ImportNewBasicBS();
/*  38 */     return bs.findperson(aaz001);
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
/*     */   public List<ImportNewBasicDTO> checkInfoIsRight(String info, Long aaz001) throws AppException {
/*  51 */     List<ImportNewBasicDTO> items = new ArrayList<ImportNewBasicDTO>();
/*  52 */     JSONArray jList = JSONArray.fromObject(info);
/*     */     
/*  54 */     for (int i = 0; i < jList.size(); i++) {
/*  55 */       JSONObject jObj = jList.getJSONObject(i);
/*  56 */       ImportNewBasicDTO dto = new ImportNewBasicDTO();
/*  57 */       if (jObj.containsKey("aac003")) {
/*  58 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/*  60 */       if (jObj.containsKey("aae135")) {
/*  61 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/*  63 */       if (jObj.containsKey("aae006")) {
/*  64 */         dto.setAae006(jObj.getString("aae006"));
/*     */       }
/*  66 */       if (jObj.containsKey("aae007")) {
/*  67 */         dto.setAae007(jObj.getString("aae007"));
/*     */       }
/*  69 */       if (jObj.containsKey("aae005")) {
/*  70 */         dto.setAae005(jObj.getString("aae005"));
/*     */       }
/*  72 */       if (jObj.containsKey("eab009")) {
/*  73 */         dto.setEab009(jObj.getString("eab009"));
/*     */       }
/*  75 */       items.add(dto);
/*     */     } 
/*  77 */     ImportNewBasicBS bs = new ImportNewBasicBS();
/*  78 */     return bs.checkInfoIsRight(items, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ImportNewBasicFormDTO formdto) throws AppException {
/*  84 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10028", "2");
/*  85 */     Long aae002 = (new SysCal()).getPyym();
/*     */     
/*  87 */     JSONArray jList = JSONArray.fromObject(formdto.getSaveData());
/*  88 */     for (int i = 0; i < jList.size(); i++) {
/*  89 */       JSONObject jObj = jList.getJSONObject(i);
/*  90 */       ImportNewBasicBS bs = new ImportNewBasicBS();
/*  91 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/*  92 */       OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO = new OldAgeArchivesAlterDTO();
/*  93 */       oldAgeArchivesAlterDTO.setAae005(jObj.getString("aae005"));
/*  94 */       oldAgeArchivesAlterDTO.setAae006(jObj.getString("aae006"));
/*  95 */       oldAgeArchivesAlterDTO.setAae007(jObj.getString("aae007"));
/*  96 */       oldAgeArchivesAlterDTO.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  97 */       oldAgeArchivesAlterDTO.setEab009(jObj.getString("eab009"));
/*  98 */       oldAgeArchivesAlterDTO.setAaz308(aaz308);
/*  99 */       bs.setOldAgeArchivesAlterDTO(oldAgeArchivesAlterDTO);
/*     */       
/* 101 */       ArchivesAlterDTO newArchivesAlterDTO = new ArchivesAlterDTO();
/* 102 */       newArchivesAlterDTO.setAaz002(aaz002);
/* 103 */       newArchivesAlterDTO.setAaz308(aaz308);
/* 104 */       newArchivesAlterDTO.setAae002(aae002);
/* 105 */       newArchivesAlterDTO.setEic021("鏂板浜哄憳鍩烘湰淇℃伅瀵煎叆");
/* 106 */       newArchivesAlterDTO.setAac001(oldAgeArchivesAlterDTO.getAac001());
/*     */ 
/*     */       
/* 109 */       OldAgeArchivesAlterEventBS oldAgeArchivesAlterEventBS = new OldAgeArchivesAlterEventBS();
/*     */       
/* 111 */       oldAgeArchivesAlterDTO.setAaz308(aaz308);
/* 112 */       newArchivesAlterDTO.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*     */       
/* 114 */       oldAgeArchivesAlterEventBS.setArchivesAlterDTO(newArchivesAlterDTO);
/* 115 */       List<ArchivesAlterDetailDTO> ac60Items = bs.compare();
/*     */       
/* 117 */       if (ac60Items.isEmpty()) {
/* 118 */         throw new AppException("浜哄憳淇℃伅鏃犱慨鏀癸紒");
/*     */       }
/* 120 */       oldAgeArchivesAlterEventBS.setItems(ac60Items);
/* 121 */       oldAgeArchivesAlterEventBS.save();
/*     */     } 
/*     */     
/* 124 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 129 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 141 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\importnewbasic\ImportNewBasicVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
