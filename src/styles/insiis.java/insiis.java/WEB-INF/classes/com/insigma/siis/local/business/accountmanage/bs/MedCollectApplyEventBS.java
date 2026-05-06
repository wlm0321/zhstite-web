/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedCollectApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedicalAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ac94;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.AccountInfoBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.InsuranceInfoDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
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
/*     */ public class MedCollectApplyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private MedCollectApplyDTO medCollectApplyDTO;
/*     */   private Ac94 ac94;
/*     */   
/*     */   public void audit() throws AppException {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     if (this.ac94.getEae020() != null && !this.ac94.getEae020().equalsIgnoreCase("")) {
/*  48 */       AccountInfoBS bs = new AccountInfoBS();
/*  49 */       Double principal_d = Double.valueOf(0.0D);
/*  50 */       Double principal_l = Double.valueOf(0.0D);
/*  51 */       InsuranceInfoDTO Infodto = bs.findInsuranceInfo(this.ac94.getAaz159(), this.ac94.getAaz001(), this.ac94.getAac001());
/*  52 */       Double aae241 = Double.valueOf(Arith.sub(0.0D, this.ac94.getAae241().doubleValue()));
/*  53 */       if (aae241.doubleValue() != 0.0D)
/*  54 */         MedicalAccountBS.medAccountTransfer(this.ac94.getAac001(), this.ac94.getAaz159(), "20", this.ac94.getEae020(), "106", aae241, this.ac94.getAaz308(), Long.valueOf(0L)); 
/*  55 */       HashMap tmp = MedicalAccountBS.computeMedAccount(this.ac94.getAac001(), this.ac94.getEae020());
/*  56 */       if (tmp.containsKey("principal_d")) {
/*  57 */         principal_d = Double.valueOf(tmp.get("principal_d").toString());
/*     */       }
/*  59 */       if (tmp.containsKey("principal_l")) {
/*  60 */         principal_l = Double.valueOf(tmp.get("principal_l").toString());
/*     */       }
/*     */       
/*  63 */       DecimalFormat df = new DecimalFormat(".##");
/*  64 */       Double aae019_new = Double.valueOf(df.format(principal_d.doubleValue() + principal_l.doubleValue()));
/*  65 */       MedicalAccountBS.medAccountDraw(this.ac94.getAac001(), this.ac94.getEae020(), this.ac94.getAaa097(), aae019_new, this.ac94.getAae239(), this.ac94.getAaz308());
/*  66 */       SysCal sysCal = new SysCal();
/*  67 */       AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/*  68 */       dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/*  69 */       Double money = Double.valueOf(Arith.add(aae019_new.doubleValue(), this.ac94.getAae239().doubleValue()));
/*  70 */       if (money.doubleValue() == 0.0D) {
/*     */         return;
/*     */       }
/*  73 */       String aaa121 = getBusLogName(this.ac94.getAaz002());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  78 */       mp.setAaa121(aaa121);
/*  79 */       mp.setAac001(this.ac94.getAac001());
/*  80 */       mp.setAae002(sysCal.getOpym());
/*  81 */       mp.setAae008(this.ac94.getAae008());
/*  82 */       mp.setAae009(this.ac94.getAae009());
/*  83 */       mp.setAae010(this.ac94.getAae010());
/*  84 */       mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  85 */       mp.setAae145("21");
/*  86 */       mp.setAaz001(this.ac94.getAaz001());
/*  87 */       mp.setAaz002(this.ac94.getAaz002());
/*  88 */       mp.setEad031(money);
/*  89 */       List<AccountJsonObjectDTO.FinancePara> fpLst = bs.getAccount(principal_l, Double.valueOf(0.0D), principal_d, Double.valueOf(0.0D), Infodto.getEac070(), Infodto.getAab019(), Infodto.getAab020(), Infodto.getEzd001());
/*  90 */       dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/*  91 */       bp.setAac003(Infodto.getAac003());
/*  92 */       bp.setAab004(Infodto.getAab004());
/*  93 */       bp.setAae133(this.ac94.getAae133());
/*  94 */       bp.setAae136(this.ac94.getAae136());
/*  95 */       bp.setAaz159(this.ac94.getAaz159());
/*  96 */       bp.setAab001(Infodto.getAab001());
/*  97 */       bp.setEac001(Infodto.getEac001());
/*  98 */       bp.setEae021(this.ac94.getEae021());
/*  99 */       bp.setAab019(Infodto.getAab019());
/* 100 */       bp.setAab020(Infodto.getAab020());
/* 101 */       bp.setAaa121(aaa121);
/* 102 */       dto.setBillOfDocumentPara(bp);
/* 103 */       dto.setFinanceParaLst(fpLst);
/* 104 */       dto.setMainInfoPara(mp);
/* 105 */       String backMsg = MedicalAccountInterfaceBS.medicalAccountCollectApply(dto);
/* 106 */       JSONObject jObj = JSONObject.fromObject(backMsg);
/* 107 */       if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0")) {
/* 108 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/* 109 */         this.ac94.setEad001(ead001);
/* 110 */         sess.update(this.ac94);
/*     */       } else {
/* 112 */         throw new AppException(jObj.getString("rv_msg"));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 124 */     HBSession sess = HBUtil.getHBSession();
/* 125 */     this.ac94 = (Ac94)sess.load(Ac94.class, aaz308);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/* 136 */     HBSession sess = HBUtil.getHBSession();
/* 137 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 138 */     eventDto.setAaz002(this.medCollectApplyDTO.getAaz002());
/* 139 */     eventDto.setAaz309("AC94");
/*     */ 
/*     */     
/*     */     try {
/* 143 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 144 */     } catch (Exception e) {
/* 145 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 147 */     Ac94 ac94 = new Ac94();
/* 148 */     CopyIgnoreProperty.copy(this.medCollectApplyDTO, ac94);
/* 149 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 150 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(this.medCollectApplyDTO.getAac001(), "4", "3", this.medCollectApplyDTO.getEae020());
/* 151 */     if (pLst.size() > 0) {
/* 152 */       ArchiveregDTO.ArchiveInsurePara p = pLst.get(0);
/* 153 */       ac94.setAaz001(p.getAaz001());
/*     */     } 
/*     */ 
/*     */     
/* 157 */     ac94.setAaz159(this.medCollectApplyDTO.getAaz159());
/* 158 */     ac94.setAaz308(aaz308);
/* 159 */     ac94.setEae020(this.medCollectApplyDTO.getEae020());
/* 160 */     ac94.setEad001(Long.valueOf(0L));
/* 161 */     sess.save(ac94);
/* 162 */     return null;
/*     */   }
/*     */   
/*     */   public MedCollectApplyDTO getMedCollectApplyDTO() {
/* 166 */     return this.medCollectApplyDTO;
/*     */   }
/*     */   
/*     */   public void setMedCollectApplyDTO(MedCollectApplyDTO medCollectApplyDTO) {
/* 170 */     this.medCollectApplyDTO = medCollectApplyDTO;
/*     */   }
/*     */   
/*     */   public Ac94 getAc94() {
/* 174 */     return this.ac94;
/*     */   }
/*     */   
/*     */   public void setAc94(Ac94 ac94) {
/* 178 */     this.ac94 = ac94;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBusLogName(Long aaz002) throws AppException {
/* 188 */     HBSession sess = HBUtil.getHBSession();
/* 189 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*     */ 
/*     */ 
/*     */     
/* 193 */     return ae02.getAaa121();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\MedCollectApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
