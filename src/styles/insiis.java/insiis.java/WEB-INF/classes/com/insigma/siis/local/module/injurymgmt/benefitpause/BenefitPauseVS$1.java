/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.benefitpause;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPauseBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.injurymgmt.benefitpause.BenefitPauseVS;
/*     */ import java.util.List;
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
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 113 */     if (aaz309.equalsIgnoreCase("ACD7")) {
/* 114 */       BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/* 115 */       benefitPauseBS.load(aaz308);
/* 116 */       benefitPauseBS.audit();
/*     */       
/* 118 */       HBSession sess = HBUtil.getHBSession();
/* 119 */       YgBS bs1 = new YgBS();
/* 120 */       YgDTO ygdto = new YgDTO();
/* 121 */       ygdto.setAaa121("L10005");
/* 122 */       ygdto.setAac001(benefitPauseBS.getBenefitChangeDTO().getAac001().toString());
/* 123 */       ygdto.setEae024("0");
/* 124 */       ygdto.setFunctionid("61ae116db55dc229744dcdd7e11c90ab");
/* 125 */       ygdto.setFromdata("0");
/* 126 */       ygdto.setSyncStatus("I");
/* 127 */       ygdto.setSystemid("003");
/* 128 */       Double a = Double.valueOf(0.0D);
/* 129 */       List<Ac61> li_ac61 = sess.createQuery("from Ac61 where aac001=" + benefitPauseBS.getBenefitChangeDTO().getAac001()).list();
/* 130 */       for (Ac61 ac61 : li_ac61) {
/* 131 */         a = Double.valueOf(ac61.getAae019().doubleValue() + a.doubleValue());
/*     */       }
/* 133 */       ygdto.setTotle(a);
/* 134 */       List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + benefitPauseBS.getBenefitChangeDTO().getAac001()).list();
/* 135 */       ygdto.setZfaae135(((Ac01)li_ac01.get(0)).getAae135());
/* 136 */       ygdto.setZfperson(((Ac01)li_ac01.get(0)).getAac003());
/*     */       try {
/* 138 */         bs1.jfjlbanjie(ygdto);
/* 139 */         Thread.sleep(2000L);
/* 140 */         ygdto.setFunctionid("F2702");
/* 141 */         ygdto.setAaa121("F2702");
/* 142 */         bs1.jfjlzhixing(ygdto);
/* 143 */       } catch (Exception e) {
/* 144 */         throw new AppException(e.getMessage());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\benefitpause\BenefitPauseVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
