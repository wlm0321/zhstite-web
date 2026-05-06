/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedicalAccountInterfaceBS;
/*     */ import com.insigma.siis.local.module.medicalmgmt.feeprovide.FeeProvideDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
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
/*     */ public class FeeProvideBS
/*     */   extends BSSupport
/*     */ {
/*     */   public FeeProvideDTO getPayInfo(Long aac001) {
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*  28 */     FeeProvideDTO feedto = null;
/*  29 */     if (aac001 != null && !"".equals(aac001)) {
/*  30 */       String sql = "from Ad11 a,Kc33 b,Sysuser c where a.aac001=b.aac001  and a.ead031=b.eke032 and a.aaa121='K10074'  and c.username=trim(a.aae011) and a.aac001= " + 
/*     */         
/*  32 */         aac001;
/*  33 */       List<?> ad11list = sess.createQuery(sql).list();
/*  34 */       if (ad11list.size() > 0) {
/*  35 */         feedto = new FeeProvideDTO();
/*  36 */         feedto.setAd11list(ad11list);
/*     */       } 
/*     */     } 
/*  39 */     return feedto;
/*     */   }
/*     */ 
/*     */   
/*     */   public FeeProvideDTO getEke032(Long aac001, Long aae001, String lx) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     FeeProvideDTO feedto = null;
/*  46 */     if (aac001 != null && !"".equals(aac001) && aae001 != null && 
/*  47 */       !"".equals(aae001) && lx != null && (
/*  48 */       "1".equals(lx) || "2".equals(lx))) {
/*  49 */       String sql = "from Kc33 as b where aac001= " + aac001 + 
/*  50 */         " and aae001 = " + aae001 + " and lx = '" + lx + "'";
/*  51 */       List<?> kc33 = sess.createQuery(sql).list();
/*  52 */       feedto = new FeeProvideDTO();
/*  53 */       feedto.setKc33(kc33);
/*     */     } 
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
/*  97 */     return feedto;
/*     */   }
/*     */ 
/*     */   
/*     */   public FeeProvideDTO getCardInfo(Long aac001, String eaz050) throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     FeeProvideDTO feedto = null;
/* 104 */     if (aac001 != null && !"".equals(aac001) && eaz050 != null && 
/* 105 */       !"".equals(eaz050)) {
/* 106 */       String sql = "from Kc54 where aae100='1' and aac001= " + aac001 + 
/* 107 */         " and eaz050 = '" + eaz050 + "'";
/* 108 */       List<?> kc54 = sess.createQuery(sql).list();
/* 109 */       feedto = new FeeProvideDTO();
/* 110 */       feedto.setKc54(kc54);
/*     */     } 
/* 112 */     return feedto;
/*     */   }
/*     */   
/*     */   public void save(FeeProvideDTO dto) throws AppException {
/* 116 */     AccountJsonObjectDTO ajdto = new AccountJsonObjectDTO();
/* 117 */     ajdto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(ajdto);
/* 118 */     if (dto.getLx().equals("1") || dto.getLx().equals("2")) {
/* 119 */       mp.setAaa121("K10074");
/*     */     }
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
/* 132 */     mp.setAae002((new SysCal()).getOpym());
/* 133 */     mp.setAac001(dto.getAac001());
/* 134 */     mp.setAaz001(dto.getAaz001());
/* 135 */     mp.setAae145("11");
/* 136 */     mp.setEad031(dto.getEke032());
/* 137 */     if (!dto.getAae008().trim().equals("") && dto.getAae008() != null) {
/* 138 */       mp.setAae008(dto.getAae008());
/*     */     } else {
/* 140 */       mp.setAae008(dto.getEaz049());
/*     */     } 
/* 142 */     mp.setAae009(dto.getAae009());
/* 143 */     mp.setAae010(dto.getAae010());
/* 144 */     mp.setAaz002(Long.valueOf(0L));
/* 145 */     mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/* 147 */     List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/* 148 */     ajdto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(ajdto);
/* 149 */     if (dto.getLx().equals("1") || dto.getLx().equals("2")) {
/* 150 */       fp_bj.setAaa157("100106");
/*     */     }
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
/* 163 */     fp_bj.setEad018(dto.getEke032());
/* 164 */     fpLst.add(fp_bj);
/*     */     
/* 166 */     ajdto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(ajdto);
/* 167 */     bp.setEac001(dto.getEac001());
/* 168 */     bp.setAac003(dto.getAac003());
/* 169 */     ajdto.setMainInfoPara(mp);
/* 170 */     ajdto.setFinanceParaLst(fpLst);
/* 171 */     ajdto.setBillOfDocumentPara(bp);
/* 172 */     String backMsg = 
/* 173 */       MedicalAccountInterfaceBS.medicalAccountCollectApply(ajdto);
/* 174 */     JSONObject jObj = JSONObject.fromObject(backMsg);
/* 175 */     if (!String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0"))
/*     */     {
/*     */       
/* 178 */       throw new AppException(jObj.getString("rv_msg"));
/*     */     }
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\FeeProvideBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
