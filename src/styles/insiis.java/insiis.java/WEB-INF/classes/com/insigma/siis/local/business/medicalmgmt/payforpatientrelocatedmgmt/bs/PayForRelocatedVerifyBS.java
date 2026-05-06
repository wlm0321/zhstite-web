/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.payforpatientrelocatedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedicalAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.payforpatientrelocatedmgmt.entity.Kc94;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class PayForRelocatedVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> getKc94(PayForEspeialServantDTO pfesdto) {
/*  35 */     StringBuffer sql = new StringBuffer();
/*  36 */     sql.append("select a.aaz308, a.aac001, b.aac003, a.eae020,a.aae019,a.aae011,a.aaz002 from Kc94 a,Ac01 b where 1 = 1 and a.aae016 = '0' and a.aac001=b.aac001");
/*  37 */     sql.append(" and a.aac001 = " + pfesdto.getAac001());
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  40 */     List<?> return_List = sQLQuery.list();
/*  41 */     return return_List;
/*     */   }
/*     */   
/*     */   public void doSave(Long aaz308) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  47 */     Kc94 kc94 = (Kc94)sess.load(Kc94.class, aaz308);
/*  48 */     kc94.setAae016("1");
/*  49 */     kc94.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  50 */     kc94.setAae015(HBUtil.getSysdate());
/*  51 */     sess.update(kc94);
/*  52 */     sess.flush();
/*  53 */     SysCal sysCal = new SysCal();
/*  54 */     PersonPublicBS perBs = new PersonPublicBS();
/*  55 */     PersonPublicDTO perDto = perBs.findPersonInfo(kc94.getAac001());
/*  56 */     AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/*  57 */     dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/*  58 */     Double money = Double.valueOf(Arith.add(kc94.getAae019().doubleValue(), kc94.getAae239().doubleValue()));
/*  59 */     mp.setAaa121(ArchivesCommonBS.getBusLogName(kc94.getAaz002()));
/*  60 */     mp.setAac001(kc94.getAac001());
/*  61 */     mp.setAae002(sysCal.getOpym());
/*  62 */     mp.setAae008(kc94.getAae008());
/*  63 */     mp.setAae009(kc94.getAae009());
/*  64 */     mp.setAae010(kc94.getAae010());
/*  65 */     mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  66 */     mp.setAae145("0");
/*  67 */     mp.setAaz001(kc94.getAaz001());
/*  68 */     mp.setAaz002(kc94.getAaz002());
/*  69 */     mp.setEad031(money);
/*     */     
/*  71 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/*  72 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp_lx = new AccountJsonObjectDTO.FinancePara(dto);
/*  73 */     if (kc94.getAae160().startsWith("1")) {
/*  74 */       fp_bj.setAaa157("200500");
/*     */     } else {
/*  76 */       fp_bj.setAaa157("200501");
/*     */     } 
/*     */     
/*  79 */     fp_bj.setEad018(kc94.getAae019());
/*  80 */     List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/*  81 */     fpLst.add(fp_bj);
/*  82 */     if (kc94.getAae239() != null && !kc94.getAae239().equals("0") && kc94.getAae239().doubleValue() > 0.0D) {
/*  83 */       fp_lx.setAaa157("200340");
/*  84 */       fp_lx.setEad018(kc94.getAae239());
/*  85 */       fpLst.add(fp_lx);
/*     */     } 
/*  87 */     dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/*  88 */     bp.setAac003(perDto.getAac003());
/*     */     
/*  90 */     bp.setAae133(kc94.getAae133());
/*  91 */     bp.setAae136(kc94.getAae136());
/*  92 */     bp.setAaz159(kc94.getAaz159());
/*  93 */     bp.setAab019(kc94.getAab019());
/*     */     
/*  95 */     bp.setEac001(perDto.getEac001());
/*  96 */     bp.setEae021(kc94.getEae021());
/*  97 */     bp.setAaa121(mp.getAaa121());
/*  98 */     dto.setBillOfDocumentPara(bp);
/*  99 */     dto.setFinanceParaLst(fpLst);
/* 100 */     dto.setMainInfoPara(mp);
/* 101 */     String backMsg = MedicalAccountInterfaceBS.medicalAccountCollectApply(dto);
/* 102 */     JSONObject jObj1 = JSONObject.fromObject(backMsg);
/* 103 */     if (!String.valueOf(jObj1.getInt("ri_ret")).equalsIgnoreCase("0"))
/*     */     {
/* 105 */       throw new AppException(jObj1.getString("rv_msg"));
/*     */     }
/*     */   }
/*     */   
/*     */   public void unSave(Long aaz308) throws AppException {
/* 110 */     HBSession sess = HBUtil.getHBSession();
/* 111 */     Kc94 kc94 = (Kc94)sess.load(Kc94.class, aaz308);
/*     */ 
/*     */     
/* 114 */     kc94.setAae016("2");
/* 115 */     sess.update(kc94);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\payforpatientrelocatedmgmt\bs\PayForRelocatedVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
