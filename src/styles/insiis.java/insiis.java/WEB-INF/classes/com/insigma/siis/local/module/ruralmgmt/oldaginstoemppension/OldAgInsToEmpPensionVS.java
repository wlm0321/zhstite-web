/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.oldaginstoemppension;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.OldAgInsToEmpPensionBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralAccountDetailDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbagricquery.JBAgricQueryDTO;
/*     */ import com.insigma.siis.local.module.ruralmgmt.oldaginstoemppension.OldAgInsToEmpPensionDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldAgInsToEmpPensionVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Double takeCalParam() throws AppException {
/*  29 */     return (new OldAgInsToEmpPensionBS()).takeCalParam();
/*     */   }
/*     */   
/*     */   public List<JBAgricQueryDTO> acn1info(Long aac001) throws AppException {
/*  33 */     OldAgInsToEmpPensionBS OldAgInsToEmpPensionBS = new OldAgInsToEmpPensionBS();
/*  34 */     OldAgInsToEmpPensionBS.acn1info(aac001);
/*  35 */     List<JBAgricQueryDTO> list = new ArrayList<JBAgricQueryDTO>();
/*  36 */     list = OldAgInsToEmpPensionBS.acn1info(aac001);
/*  37 */     return list;
/*     */   }
/*     */   
/*     */   public OldAgInsToEmpPensionDTO basicVerify(Long aac001, Long aac006, String aac004) throws AppException {
/*  41 */     OldAgInsToEmpPensionDTO dto = new OldAgInsToEmpPensionDTO();
/*  42 */     OldAgInsToEmpPensionBS OldAgInsToEmpPensionBS = new OldAgInsToEmpPensionBS();
/*  43 */     dto = OldAgInsToEmpPensionBS.loadBasicMessage(aac001);
/*     */     
/*  45 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<OldAgInsToEmpPensionDTO> calculateData(Long aac001, Double eac046, Double eaa022, Boolean flag_zdbj) throws AppException {
/*  50 */     List<OldAgInsToEmpPensionDTO> listdto = new ArrayList<OldAgInsToEmpPensionDTO>();
/*  51 */     OldAgInsToEmpPensionBS calBS = new OldAgInsToEmpPensionBS();
/*  52 */     listdto = calBS.calculateDataEvent(aac001, eac046, eaa022, flag_zdbj);
/*     */     
/*  54 */     return listdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RuralAccountDetailDTO> calculateBenefit(Long aac001, Long eac061) throws AppException {
/*  63 */     OldAgInsToEmpPensionBS OldAgInsToEmpPensionBS = new OldAgInsToEmpPensionBS();
/*  64 */     List<RuralAccountDetailDTO> list = new ArrayList<RuralAccountDetailDTO>();
/*  65 */     list = OldAgInsToEmpPensionBS.calculateBenefit(aac001, eac061, "70");
/*     */     
/*  67 */     return list;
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
/*     */   public Long save(OldAgInsToEmpPensionDTO benefitOncePayFormDTO) throws AppException {
/* 114 */     OldAgInsToEmpPensionBS OldAgInsToEmpPensionBS = new OldAgInsToEmpPensionBS();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30018", "1");
/*     */     
/* 121 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC74");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 128 */     benefitOncePayFormDTO.setAaz308(aaz308);
/* 129 */     benefitOncePayFormDTO.setAaz002(aaz002);
/* 130 */     benefitOncePayFormDTO.setAae002((new SysCal()).getPyym());
/*     */ 
/*     */     
/* 133 */     benefitOncePayFormDTO.setEac059("9003");
/* 134 */     benefitOncePayFormDTO.setEae003("14");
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
/* 147 */     OldAgInsToEmpPensionBS.save(benefitOncePayFormDTO);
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
/* 179 */     PrintManager.addBillPrint("JX01019040", "", "aaz002 " + aaz002, true, 1);
/* 180 */     AuditManager.addAudit(aaz002);
/* 181 */     return aaz002;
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
/* 193 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 206 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getReciAcc(String aae136) throws AppException {
/* 214 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkYLDY(Long aac001) {
/* 221 */     HBSession sess = HBUtil.getHBSession();
/* 222 */     List<Ic09> li = sess.createQuery("from Ic09 where aac001=" + aac001).list();
/* 223 */     if (li.size() > 0) {
/* 224 */       return "璇ヤ汉鍛樺凡鍋氬吇鑰佸緟閬囨牳瀹?;
/*     */     }
/* 226 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\oldaginstoemppension\OldAgInsToEmpPensionVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
