/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.adis;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.injury.bs.AdisBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.injurymgmt.adis.adisVS;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 148 */     if (aaz309.equalsIgnoreCase("LC35")) {
/* 149 */       AdisBS bs = new AdisBS();
/* 150 */       bs.load(aaz308);
/* 151 */       bs.audit();
/*     */       
/* 153 */       HBSession sess = HBUtil.getHBSession();
/* 154 */       YgBS bs1 = new YgBS();
/* 155 */       YgDTO ygdto = new YgDTO();
/* 156 */       ygdto.setAaa121("L10027");
/* 157 */       ygdto.setAac001(bs.getAdissdto().getAac001().toString());
/* 158 */       ygdto.setEae024("0");
/* 159 */       ygdto.setFunctionid("2726e27dc86000547c008cfc819c3965");
/* 160 */       ygdto.setFromdata("0");
/* 161 */       ygdto.setSyncStatus("I");
/* 162 */       ygdto.setSystemid("003");
/* 163 */       ygdto.setTotle(bs.getAdissdto().getElc007());
/* 164 */       List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + bs.getAdissdto().getAac001()).list();
/* 165 */       ygdto.setZfaae135(((Ac01)li_ac01.get(0)).getAae135());
/* 166 */       ygdto.setZfperson(((Ac01)li_ac01.get(0)).getAac003());
/*     */       try {
/* 168 */         bs1.jfjlbanjie(ygdto);
/* 169 */         Thread.sleep(2000L);
/* 170 */         ygdto.setFunctionid("F2502");
/* 171 */         ygdto.setAaa121("F2502");
/* 172 */         bs1.jfjlzhixing(ygdto);
/* 173 */       } catch (Exception e) {
/* 174 */         throw new AppException(e.getMessage());
/*     */       }
/*     */     
/* 177 */     } else if (aaz309.equalsIgnoreCase("ACD1")) {
/*     */       
/* 179 */       OnceBenefitEventBS onceBenefitEventBS = 
/* 180 */         new OnceBenefitEventBS();
/* 181 */       onceBenefitEventBS.load(aaz308);
/* 182 */       onceBenefitEventBS.audit();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\adis\adisVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
