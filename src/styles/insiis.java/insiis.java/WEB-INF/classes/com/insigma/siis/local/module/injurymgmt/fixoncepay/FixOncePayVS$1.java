/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.fixoncepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.injury.bs.FixOncePayBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.injurymgmt.fixoncepay.FixOncePayVS;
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
/*     */ 
/*     */ 
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 150 */     if (aaz309.equalsIgnoreCase("LCB2")) {
/* 151 */       FixOncePayBS fixOncePayBS = new FixOncePayBS();
/* 152 */       fixOncePayBS.load(aaz308);
/* 153 */       fixOncePayBS.audit();
/*     */       
/* 155 */       HBSession sess = HBUtil.getHBSession();
/* 156 */       YgBS bs1 = new YgBS();
/* 157 */       YgDTO ygdto = new YgDTO();
/* 158 */       ygdto.setAaa121("L10029");
/* 159 */       ygdto.setAac001(fixOncePayBS.getFixOncePaySaveDTO().getAac001().toString());
/* 160 */       ygdto.setEae024("0");
/* 161 */       ygdto.setFunctionid("2a712abed45d60ff5c6a11b2125d3312");
/* 162 */       ygdto.setFromdata("0");
/* 163 */       ygdto.setSyncStatus("I");
/* 164 */       ygdto.setSystemid("003");
/* 165 */       ygdto.setTotle(fixOncePayBS.getFixOncePaySaveDTO().getElc014());
/* 166 */       List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + fixOncePayBS.getFixOncePaySaveDTO().getAac001()).list();
/* 167 */       ygdto.setZfaae135(((Ac01)li_ac01.get(0)).getAae135());
/* 168 */       ygdto.setZfperson(((Ac01)li_ac01.get(0)).getAac003());
/*     */       try {
/* 170 */         bs1.jfjlbanjie(ygdto);
/* 171 */         Thread.sleep(2000L);
/* 172 */         ygdto.setFunctionid("F2602");
/* 173 */         ygdto.setAaa121("F2602");
/* 174 */         bs1.jfjlzhixing(ygdto);
/* 175 */       } catch (Exception e) {
/* 176 */         throw new AppException(e.getMessage());
/*     */       }
/*     */     
/* 179 */     } else if (aaz309.equalsIgnoreCase("ACD1")) {
/* 180 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 181 */       onceBenefitEventBS.load(aaz308);
/* 182 */       onceBenefitEventBS.audit();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\fixoncepay\FixOncePayVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
