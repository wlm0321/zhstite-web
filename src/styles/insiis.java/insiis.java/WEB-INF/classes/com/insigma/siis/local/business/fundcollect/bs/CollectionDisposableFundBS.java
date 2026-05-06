/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.util.Arith;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.CollectionDisposableBS;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CollectionDisposableFundBS
/*    */   extends CollectionDisposableBS
/*    */ {
/*    */   public List<Ac45> PersonCollectPattern(Ac45 ac45) throws AppException {
/* 22 */     List<Ac45> list = new ArrayList<Ac45>();
/* 23 */     double aae020 = Arith.div(ac45.getAae020().doubleValue(), ac45.getEac003().longValue(), 2);
/* 24 */     double aae021 = Arith.div(ac45.getAae021().doubleValue(), ac45.getEac003().longValue(), 2);
/* 25 */     double aae022 = Arith.div(ac45.getAae022().doubleValue(), ac45.getEac003().longValue(), 2);
/* 26 */     double aae023 = Arith.div(ac45.getAae023().doubleValue(), ac45.getEac003().longValue(), 2);
/* 27 */     double aae024 = Arith.div(ac45.getAae024().doubleValue(), ac45.getEac003().longValue(), 2);
/* 28 */     double aae025 = Arith.div(ac45.getAae025().doubleValue(), ac45.getEac003().longValue(), 2);
/* 29 */     double aae026 = Arith.div(ac45.getAae026().doubleValue(), ac45.getEac003().longValue(), 2);
/* 30 */     double aae027 = Arith.div(ac45.getAae027().doubleValue(), ac45.getEac003().longValue(), 2);
/* 31 */     double aae028 = Arith.div(ac45.getAae028().doubleValue(), ac45.getEac003().longValue(), 2);
/* 32 */     double aae029 = Arith.div(ac45.getAae029().doubleValue(), ac45.getEac003().longValue(), 2);
/* 33 */     double aic020 = Arith.div(ac45.getAic020().doubleValue(), ac45.getEac003().longValue(), 2);
/* 34 */     double eaa048 = Arith.div(ac45.getEaa048().doubleValue(), ac45.getEac003().longValue(), 2);
/* 35 */     ac45.getEaz036(); for (; ac45.getEaz036().longValue() <= ac45.getEaz037().intValue(); ac45.setEaz036(Long.valueOf(DateUtil.addMonths(ac45.getEaz036().intValue(), 1)))) {
/* 36 */       Ac45 ac45temp = new Ac45();
/* 37 */       CopyEventBeanExtends.copy(ac45, ac45temp);
/* 38 */       ac45temp.setEac003(Long.valueOf(1L));
/* 39 */       ac45temp.setAae020(Double.valueOf(aae020));
/* 40 */       ac45temp.setAae021(Double.valueOf(aae021));
/* 41 */       ac45temp.setAae022(Double.valueOf(aae022));
/* 42 */       ac45temp.setAae023(Double.valueOf(aae023));
/* 43 */       ac45temp.setAae024(Double.valueOf(aae024));
/* 44 */       ac45temp.setAae025(Double.valueOf(aae025));
/* 45 */       ac45temp.setAae026(Double.valueOf(aae026));
/* 46 */       ac45temp.setAae027(Double.valueOf(aae027));
/* 47 */       ac45temp.setAae028(Double.valueOf(aae028));
/* 48 */       ac45temp.setAae029(Double.valueOf(aae029));
/* 49 */       ac45temp.setAic020(Double.valueOf(aic020));
/* 50 */       ac45temp.setEaa048(Double.valueOf(eaa048));
/* 51 */       ac45temp.setEaz036(ac45.getEaz036());
/* 52 */       ac45temp.setEaz037(ac45.getEaz036());
/* 53 */       list.add(ac45temp);
/*    */     } 
/* 55 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\CollectionDisposableFundBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
