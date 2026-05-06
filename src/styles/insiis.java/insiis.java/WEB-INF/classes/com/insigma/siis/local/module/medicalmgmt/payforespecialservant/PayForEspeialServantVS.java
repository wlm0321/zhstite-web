/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforespecialservant;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kci9;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.Date;
/*     */ import java.util.HashMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PayForEspeialServantVS
/*     */   extends VSSupport
/*     */ {
/*  28 */   Long aaz002 = null;
/*  29 */   Long aaz308 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kci9 save(PayForEspeialServantDTO reDTO) throws AppException {
/*  37 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  38 */     Kci9 kci9 = new Kci9();
/*     */     
/*  40 */     logDto.setAaa121("K10004");
/*  41 */     String aae016 = "0";
/*     */     try {
/*  43 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10004", "2");
/*  44 */       this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KCI9");
/*  45 */     } catch (Exception e) {
/*  46 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  48 */     PayForEspeialServantBS pfesBS = new PayForEspeialServantBS();
/*  49 */     reDTO.setAaz002(this.aaz002);
/*  50 */     reDTO.setAaz308(this.aaz308);
/*  51 */     reDTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  52 */     reDTO.setAae036(HBUtil.getSysdate());
/*  53 */     reDTO.setAae016(aae016);
/*  54 */     reDTO.setEka019(new String("31"));
/*  55 */     PersonnelInsuranceDTO piDTO = new PersonnelInsuranceDTO();
/*  56 */     PersonnelInsuranceBS piBS = new PersonnelInsuranceBS();
/*  57 */     piDTO = piBS.getPersonnelInsuranceOne(reDTO.getAac001().longValue(), "20");
/*  58 */     reDTO.setAaz159(piDTO.getAaz159());
/*  59 */     reDTO.setAaz001(piDTO.getAaz001());
/*  60 */     Long aac001 = reDTO.getAac001();
/*  61 */     Date sqlDate = DateUtil.getSqlDate(HBUtil.getSysdate());
/*  62 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/*  64 */       tmp = MedicalCommonBS.getQualification(aac001, sqlDate);
/*  65 */       reDTO.setAkc021((String)tmp.get(Integer.valueOf(2)));
/*  66 */       kci9 = pfesBS.save(reDTO);
/*  67 */     } catch (Exception e) {
/*  68 */       throw new AppException("鏈幏鍙栦汉鍛樺尰淇濆緟閬囩被鍒?, e);
/*     */     } 
/*  70 */     PrintManager.addBillPrint("YW03010007", "", "ID " + kci9.getEkz009(), true, 0);
/*  71 */     return kci9;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isAppGra(PayForEspeialServantDTO reDTO) {
/*  78 */     PayForEspeialServantBS pfesBS = new PayForEspeialServantBS();
/*  79 */     return pfesBS.isAppGra(reDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double subCardNum(PayForEspeialServantDTO reDTO) throws AppException {
/*  89 */     PayForEspeialServantBS pfesBS = new PayForEspeialServantBS();
/*  90 */     return pfesBS.subCardNum(reDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double subPro(PayForEspeialServantDTO reDTO) throws AppException {
/*  99 */     PayForEspeialServantBS pfesBS = new PayForEspeialServantBS();
/* 100 */     return pfesBS.subPro(reDTO);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforespecialservant\PayForEspeialServantVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
