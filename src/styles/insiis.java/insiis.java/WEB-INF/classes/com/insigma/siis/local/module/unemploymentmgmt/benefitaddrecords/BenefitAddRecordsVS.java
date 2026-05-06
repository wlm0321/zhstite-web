/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitaddrecords;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitAddRecordsDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitAddRecordsEventBS;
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
/*     */ public class BenefitAddRecordsVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String retrivePersonInfo(Long aac001) throws AppException {
/*  33 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  34 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(aac001, "50");
/*     */     
/*  36 */     Long aaz001 = Long.valueOf(0L);
/*  37 */     if (((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001() != null && ((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001().longValue() != 0L) {
/*  38 */       aaz001 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001();
/*     */     }
/*  40 */     return (new BenefitAddRecordsEventBS()).retrivePersonInfo(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(BenefitAddRecordsDTO benefitAddRecordsDTO) throws AppException {
/*  49 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  50 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(benefitAddRecordsDTO.getAac001(), "50");
/*     */     
/*  52 */     Long aaz159 = personelDto.getAaz159();
/*  53 */     if (personelDto.getAaz159() == null) {
/*  54 */       aaz159 = Long.valueOf(0L);
/*     */     }
/*  56 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10019", "2");
/*  57 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JC23");
/*  58 */     String jsonstr = benefitAddRecordsDTO.getGridItemData();
/*  59 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  60 */     List<BenefitAddRecordsDTO> ac43Lst = new ArrayList<BenefitAddRecordsDTO>();
/*  61 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  62 */       BenefitAddRecordsDTO benefitAddRecordsDTO1 = new BenefitAddRecordsDTO();
/*  63 */       BeanUtil.propertyCopy(benefitAddRecordsDTO, benefitAddRecordsDTO1);
/*  64 */       Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/*  65 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  66 */       benefitAddRecordsDTO1.setAaz308(aaz308);
/*  67 */       Long aae003 = Long.valueOf(jObj.getString("aae003"));
/*  68 */       Long aae002 = Long.valueOf(jObj.getString("aae002"));
/*  69 */       Long eac003 = Long.valueOf(jObj.getString("eac003"));
/*  70 */       benefitAddRecordsDTO1.setAaz223(aaz223);
/*  71 */       benefitAddRecordsDTO1.setAaa115("9");
/*  72 */       benefitAddRecordsDTO1.setAab033("0");
/*  73 */       benefitAddRecordsDTO1.setAae140("50");
/*  74 */       benefitAddRecordsDTO1.setEac002("0");
/*  75 */       benefitAddRecordsDTO1.setAae003(aae003);
/*  76 */       benefitAddRecordsDTO1.setAae002(aae002);
/*  77 */       benefitAddRecordsDTO1.setEac003(eac003);
/*  78 */       benefitAddRecordsDTO1.setAae021(Double.valueOf(0.0D));
/*  79 */       benefitAddRecordsDTO1.setAae023(Double.valueOf(0.0D));
/*  80 */       benefitAddRecordsDTO1.setAae024(Double.valueOf(0.0D));
/*  81 */       benefitAddRecordsDTO1.setAae025(Double.valueOf(0.0D));
/*  82 */       benefitAddRecordsDTO1.setAae026(Double.valueOf(0.0D));
/*  83 */       benefitAddRecordsDTO1.setAae027(Double.valueOf(0.0D));
/*  84 */       benefitAddRecordsDTO1.setAae028(Double.valueOf(0.0D));
/*  85 */       benefitAddRecordsDTO1.setAae029(Double.valueOf(0.0D));
/*  86 */       benefitAddRecordsDTO1.setAae058(Double.valueOf(0.0D));
/*  87 */       benefitAddRecordsDTO1.setAaz159(aaz159);
/*  88 */       benefitAddRecordsDTO1.setAaz157(Long.valueOf(0L));
/*  89 */       benefitAddRecordsDTO1.setAaz289(Long.valueOf(0L));
/*     */       
/*  91 */       benefitAddRecordsDTO1.setAae078("1");
/*  92 */       benefitAddRecordsDTO1.setEaz058(Long.valueOf(0L));
/*  93 */       benefitAddRecordsDTO1.setEaz035(Long.valueOf(0L));
/*  94 */       ac43Lst.add(benefitAddRecordsDTO1);
/*     */     } 
/*     */     
/*  97 */     BenefitAddRecordsEventBS benefitAddRecordsEventBS = new BenefitAddRecordsEventBS();
/*  98 */     benefitAddRecordsEventBS.setAc43Lst(ac43Lst);
/*  99 */     benefitAddRecordsEventBS.save();
/* 100 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 107 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 120 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitaddrecords\BenefitAddRecordsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
