/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitverifily;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.maternity.bs.BenefitverifilyDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.BenefitverifyDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.BenfitverifyBS;
/*     */ import com.insigma.siis.local.module.maternitymgmt.benefitverifily.benefitverifilyFormDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitverifilyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<BenefitverifyDTO> select() throws AppException {
/*  24 */     return (new BenfitverifyBS()).select();
/*     */   }
/*     */   
/*     */   public List<BenefitverifyDTO> BenfitverifyQuery(BenefitverifilyDTO bfDTO) throws AppException {
/*  28 */     return (new BenfitverifyBS()).BenfitverifyQuery(bfDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitverifyDTO> count1(String grid1Data) throws AppException {
/*  37 */     List<BenefitverifyDTO> list = new ArrayList<BenefitverifyDTO>();
/*  38 */     BenfitverifyBS benfitverifyBS = new BenfitverifyBS();
/*     */     
/*  40 */     JSONArray jList = JSONArray.fromObject(grid1Data);
/*  41 */     for (int i = 0; i < jList.size(); i++) {
/*  42 */       JSONObject jObj = jList.getJSONObject(i);
/*  43 */       if (jObj.getBoolean("check")) {
/*  44 */         BenefitverifyDTO dto = new BenefitverifyDTO();
/*  45 */         dto.setCheck(Boolean.valueOf(jObj.getBoolean("check")));
/*  46 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  47 */         dto.setAac003(jObj.getString("aac003"));
/*  48 */         dto.setAae135(jObj.getString("aae135"));
/*  49 */         dto.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/*  50 */         dto.setAaz218(Long.valueOf(jObj.getLong("aaz218")));
/*  51 */         dto.setAka130(jObj.getString("aka130"));
/*  52 */         dto.setAkc021(jObj.getString("akc021"));
/*  53 */         dto.setAkc196(jObj.getString("akc196"));
/*  54 */         dto.setAmc020(jObj.getString("amc020"));
/*  55 */         dto.setAmc028(Long.valueOf(jObj.getLong("amc028")));
/*  56 */         dto.setAmc026(jObj.getString("amc026"));
/*  57 */         dto.setAmc027(jObj.getString("amc027"));
/*  58 */         dto.setEac001(jObj.getString("eac001"));
/*  59 */         dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*  60 */         dto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*  61 */         dto.setElc007(Double.valueOf(jObj.getDouble("elc007")));
/*  62 */         list.add(dto);
/*     */       } 
/*     */     } 
/*  65 */     benfitverifyBS.setItem(list);
/*  66 */     benfitverifyBS.count1();
/*  67 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(benefitverifilyFormDTO bfDTO) throws AppException {
/*  72 */     BenfitverifyBS benfitverifyBS = new BenfitverifyBS();
/*  73 */     BenefitverifilyDTO benefitverifilyDTO = new BenefitverifilyDTO();
/*  74 */     BeanUtil.propertyCopy(bfDTO, benefitverifilyDTO);
/*  75 */     benfitverifyBS.setBenefitverifilyDTO(benefitverifilyDTO);
/*  76 */     Long aaz002 = (Long)benfitverifyBS.save();
/*  77 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  81 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 104 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitverifily\BenefitverifilyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
