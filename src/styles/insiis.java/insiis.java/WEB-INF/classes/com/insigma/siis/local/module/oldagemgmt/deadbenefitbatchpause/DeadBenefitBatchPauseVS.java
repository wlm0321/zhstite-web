/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.deadbenefitbatchpause;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.DeadBenefitBatchPauseBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.MessageInfoDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.deadbenefitbatchpause.DeadBenefitBatchPauseFormDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DeadBenefitBatchPauseVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<MessageInfoDTO> checkAccountInfoIsRight(String info, String param1) throws AppException {
/*  35 */     List<MessageInfoDTO> items = new ArrayList<MessageInfoDTO>();
/*  36 */     JSONArray jList = JSONArray.fromObject(info);
/*     */     
/*  38 */     for (int i = 0; i < jList.size(); i++) {
/*  39 */       JSONObject jObj = jList.getJSONObject(i);
/*  40 */       MessageInfoDTO dto = new MessageInfoDTO();
/*  41 */       if (jObj.containsKey("aac003")) {
/*  42 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/*  44 */       if (jObj.containsKey("aac004")) {
/*  45 */         dto.setAac004(jObj.getString("aac004"));
/*     */       }
/*  47 */       if (jObj.containsKey("aic335")) {
/*  48 */         dto.setAic335(jObj.getString("aic335"));
/*     */       }
/*  50 */       if (jObj.containsKey("aae135")) {
/*  51 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/*  53 */       if (jObj.containsKey("aac031")) {
/*  54 */         dto.setAac031(jObj.getString("aac031"));
/*     */       }
/*  56 */       if (jObj.containsKey("eac014")) {
/*  57 */         dto.setEac014(jObj.getString("eac014"));
/*     */       }
/*  59 */       if (jObj.containsKey("aac032")) {
/*  60 */         dto.setAac032(jObj.getString("aac032"));
/*     */       }
/*  62 */       if (jObj.containsKey("aae006")) {
/*  63 */         dto.setAae006(jObj.getString("aae006"));
/*     */       }
/*  65 */       if (jObj.containsKey("aae005")) {
/*  66 */         dto.setAae005(jObj.getString("aae005"));
/*     */       }
/*  68 */       if (jObj.containsKey("aic340")) {
/*  69 */         dto.setAic340(jObj.getString("aic340"));
/*     */       }
/*  71 */       if (jObj.containsKey("aac030")) {
/*  72 */         dto.setAac030(jObj.getString("aac030"));
/*     */       }
/*     */       
/*  75 */       items.add(dto);
/*     */     } 
/*  77 */     DeadBenefitBatchPauseBS deadBenefitBatchPauseBS = new DeadBenefitBatchPauseBS();
/*  78 */     return deadBenefitBatchPauseBS.checkAccountInfoIsRight(items, param1);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(DeadBenefitBatchPauseFormDTO benefitBatchPauseFormDTO) throws AppException {
/* 145 */     Long aaz002 = BusinessLogBS.initializeBusLog("I19996", "2");
/*     */ 
/*     */     
/* 148 */     SysCal syscal = new SysCal();
/* 149 */     int date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/* 150 */     DeadBenefitBatchPauseBS deadBenefitBatchPauseBS = new DeadBenefitBatchPauseBS();
/*     */     
/* 152 */     JSONArray jList = JSONArray.fromObject(benefitBatchPauseFormDTO.getSaveData());
/* 153 */     for (int i = 0; i < jList.size(); i++) {
/* 154 */       JSONObject jObj = jList.getJSONObject(i);
/* 155 */       MessageInfoDTO dto = new MessageInfoDTO();
/* 156 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 157 */       dto.setAaz308(aaz308);
/* 158 */       dto.setAaz002(aaz002);
/* 159 */       dto.setAae002(syscal.getPjym());
/* 160 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 161 */       dto.setEae003(jObj.getString("eae003"));
/* 162 */       dto.setEae007(Long.valueOf(jObj.getLong("eae007")));
/* 163 */       dto.setAac003(jObj.getString("aac003"));
/* 164 */       dto.setAae135(jObj.getString("aae135"));
/* 165 */       dto.setEac040(jObj.getString("eac040"));
/* 166 */       dto.setAic340(jObj.getString("aic340"));
/* 167 */       dto.setEic024(jObj.getString("eic024"));
/* 168 */       dto.setAac004(jObj.getString("aac004"));
/* 169 */       dto.setAac030(jObj.getString("aac030"));
/* 170 */       dto.setAac031(jObj.getString("aac031"));
/* 171 */       dto.setAac032(jObj.getString("aac032"));
/* 172 */       dto.setAae006(jObj.getString("aae006"));
/* 173 */       dto.setEac014(jObj.getString("eac014"));
/* 174 */       dto.setAae005(jObj.getString("aae005"));
/* 175 */       dto.setAic335(jObj.getString("aic335"));
/* 176 */       dto.setAic336(jObj.getString("aic336"));
/* 177 */       dto.setAab004(jObj.getString("aab004"));
/* 178 */       dto.setAic337(HBUtil.getSysdate());
/* 179 */       deadBenefitBatchPauseBS.setDto(dto);
/* 180 */       deadBenefitBatchPauseBS.save();
/*     */     } 
/* 182 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 194 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 202 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\deadbenefitbatchpause\DeadBenefitBatchPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
