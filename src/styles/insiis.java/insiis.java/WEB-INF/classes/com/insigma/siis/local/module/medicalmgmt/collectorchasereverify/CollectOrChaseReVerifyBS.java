/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.collectorchasereverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedicalAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc59;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class CollectOrChaseReVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void auditpass(CollectOrChaseDTO ccdto) throws AppException {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     Query query = sess.createQuery("from Kc59 a where a.aaz328=:aaz328");
/*  44 */     query.setLong("aaz328", ccdto.getAaz328().longValue());
/*  45 */     List<Kc59> kc59Lst = query.list();
/*  46 */     if (kc59Lst.size() > 0) {
/*  47 */       Kc59 kc59 = kc59Lst.get(0);
/*  48 */       if ("1".equals(kc59.getAae016())) {
/*  49 */         throw new AppException("鏁版嵁宸插鏍革紝鏃犻渶鍐嶆瀹℃牳锛?);
/*     */       }
/*     */ 
/*     */       
/*  53 */       Long ead001 = null;
/*  54 */       AccountJsonObjectDTO ajdto = new AccountJsonObjectDTO();
/*  55 */       ajdto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(ajdto);
/*  56 */       mp.setAaa121(kc59.getAaa121());
/*  57 */       mp.setAae002((new SysCal()).getOpym());
/*  58 */       mp.setAac001(ccdto.getAac001());
/*  59 */       mp.setAae145("11");
/*  60 */       mp.setEad031(Double.valueOf(-ccdto.getAke008().doubleValue() - ccdto.getAke009().doubleValue() - ccdto.getAke010().doubleValue()));
/*  61 */       mp.setAaz002(ccdto.getAaz002());
/*  62 */       mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */       
/*  64 */       List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/*  65 */       ajdto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(ajdto);
/*  66 */       ajdto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(ajdto);
/*  67 */       ajdto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj2 = new AccountJsonObjectDTO.FinancePara(ajdto);
/*  68 */       if (ccdto.getAkc264().equals("25")) {
/*  69 */         if (ccdto.getAkc265().equals("1")) {
/*  70 */           Double a = ccdto.getAke008();
/*  71 */           if (a.doubleValue() > 0.0D) {
/*  72 */             fp_bj.setAaa157("251020");
/*  73 */             fp_bj.setEad018(Double.valueOf(-a.doubleValue()));
/*  74 */             fpLst.add(fp_bj);
/*     */           } 
/*     */           
/*  77 */           Double b = Double.valueOf(ccdto.getAke009().doubleValue() + ccdto.getAke010().doubleValue());
/*  78 */           if (b.doubleValue() > 0.0D) {
/*  79 */             fp_bj2.setAaa157("251009");
/*  80 */             fp_bj2.setEad018(Double.valueOf(-b.doubleValue()));
/*  81 */             fpLst.add(fp_bj2);
/*     */           }
/*     */         
/*  84 */         } else if (ccdto.getAkc265().equals("2")) {
/*  85 */           Double a = ccdto.getAke008();
/*  86 */           if (a.doubleValue() > 0.0D) {
/*  87 */             fp_bj.setAaa157("251021");
/*  88 */             fp_bj.setEad018(Double.valueOf(-a.doubleValue()));
/*  89 */             fpLst.add(fp_bj);
/*     */           } 
/*  91 */         } else if (ccdto.getAkc265().equals("3")) {
/*  92 */           Double a = ccdto.getAke008();
/*  93 */           if (a.doubleValue() > 0.0D) {
/*  94 */             fp_bj.setAaa157("251022");
/*  95 */             fp_bj.setEad018(Double.valueOf(-a.doubleValue()));
/*  96 */             fpLst.add(fp_bj);
/*     */           } 
/*     */         } 
/*  99 */       } else if (ccdto.getAkc264().equals("20")) {
/* 100 */         if (ccdto.getAkc265().equals("1")) {
/* 101 */           Double a = ccdto.getAke008();
/* 102 */           if (a.doubleValue() > 0.0D) {
/* 103 */             fp_bj.setAaa157("200150");
/* 104 */             fp_bj.setEad018(Double.valueOf(-a.doubleValue()));
/* 105 */             fpLst.add(fp_bj);
/*     */           } 
/* 107 */           Double b = Double.valueOf(ccdto.getAke009().doubleValue() + ccdto.getAke010().doubleValue());
/* 108 */           if (b.doubleValue() > 0.0D) {
/* 109 */             fp_bj1.setAaa157("200153");
/* 110 */             fp_bj1.setEad018(Double.valueOf(-b.doubleValue()));
/* 111 */             fpLst.add(fp_bj1);
/*     */           } 
/* 113 */         } else if (ccdto.getAkc265().equals("2")) {
/* 114 */           Double a = ccdto.getAke008();
/* 115 */           if (a.doubleValue() > 0.0D) {
/* 116 */             fp_bj.setAaa157("200151");
/* 117 */             fp_bj.setEad018(Double.valueOf(-a.doubleValue()));
/* 118 */             fpLst.add(fp_bj);
/*     */           } 
/* 120 */           Double b = Double.valueOf(ccdto.getAke009().doubleValue() + ccdto.getAke010().doubleValue());
/* 121 */           if (b.doubleValue() > 0.0D) {
/* 122 */             fp_bj1.setAaa157("200154");
/* 123 */             fp_bj1.setEad018(Double.valueOf(-b.doubleValue()));
/* 124 */             fpLst.add(fp_bj1);
/*     */           } 
/* 126 */         } else if (ccdto.getAkc265().equals("3")) {
/* 127 */           Double a = ccdto.getAke008();
/* 128 */           if (a.doubleValue() > 0.0D) {
/* 129 */             fp_bj.setAaa157("200152");
/* 130 */             fp_bj.setEad018(Double.valueOf(-a.doubleValue()));
/* 131 */             fpLst.add(fp_bj);
/*     */           } 
/* 133 */           Double b = Double.valueOf(ccdto.getAke009().doubleValue() + ccdto.getAke010().doubleValue());
/* 134 */           if (b.doubleValue() > 0.0D) {
/* 135 */             fp_bj1.setAaa157("200155");
/* 136 */             fp_bj1.setEad018(Double.valueOf(-b.doubleValue()));
/* 137 */             fpLst.add(fp_bj1);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 142 */       ajdto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(ajdto);
/* 143 */       bp.setEac001(ccdto.getEac001());
/* 144 */       bp.setAac003(ccdto.getAac003());
/* 145 */       ajdto.setMainInfoPara(mp);
/* 146 */       ajdto.setFinanceParaLst(fpLst);
/* 147 */       ajdto.setBillOfDocumentPara(bp);
/* 148 */       String backMsg = 
/* 149 */         MedicalAccountInterfaceBS.medicalAccountCollectApply(ajdto);
/* 150 */       JSONObject jObj = JSONObject.fromObject(backMsg);
/* 151 */       if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0")) {
/* 152 */         ead001 = Long.valueOf(jObj.getLong("ead001"));
/*     */ 
/*     */         
/* 155 */         FinanceTradeInterface trade = new FinanceTradeInterface();
/* 156 */         List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 157 */         FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/* 158 */         dto.setEad001(ead001);
/* 159 */         dto.setFlag("1");
/* 160 */         list.add(dto);
/* 161 */         trade.FinanceCZ615Trade1(ccdto.getAac001(), Long.valueOf(0L), list, "090001");
/*     */         
/* 163 */         kc59.setEad001(ead001);
/* 164 */         kc59.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 165 */         kc59.setAae015(HBUtil.getSysdate());
/* 166 */         kc59.setAae016("1");
/* 167 */         sess.update(kc59);
/*     */       } else {
/* 169 */         throw new AppException(jObj.getString("rv_msg"));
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
/*     */   public void auditnopass(CollectOrChaseDTO ccdto) throws AppException {
/* 181 */     HBSession sess = HBUtil.getHBSession();
/* 182 */     Query query = sess.createQuery("from Kc59 a where a.aaz328=:aaz328");
/* 183 */     query.setLong("aaz328", ccdto.getAaz328().longValue());
/* 184 */     List<Kc59> kc59Lst = query.list();
/* 185 */     if (kc59Lst.size() > 0) {
/* 186 */       Kc59 kc59 = kc59Lst.get(0);
/* 187 */       if ("1".equals(kc59.getAae016())) {
/* 188 */         throw new AppException("鏁版嵁宸插鏍革紝涓嶈兘浣滃簾锛?);
/*     */       }
/*     */       
/* 191 */       kc59.setAae016("2");
/* 192 */       kc59.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 193 */       kc59.setAae015(HBUtil.getSysdate());
/* 194 */       sess.update(kc59);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\collectorchasereverify\CollectOrChaseReVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
