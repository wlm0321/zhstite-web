/*    */ package WEB.com.insigma.siis.local.module.fundcollection.fundback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.Arith;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*    */ import com.insigma.siis.local.module.fundcollection.fundback.balancereDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class BalancereturnBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(balancereDTO dto) throws AppException {
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 23 */     eventDto.setAaz002(dto.getAaz002());
/* 24 */     eventDto.setAaz309("AC45");
/* 25 */     Long aaz308 = Long.valueOf(0L);
/*    */     try {
/* 27 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 28 */     } catch (Exception e) {
/* 29 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*    */     } 
/* 31 */     Query query_ac38 = sess.createQuery("from Ac38 where  aac001=:aac001 and aaa121='A21009'");
/* 32 */     query_ac38.setLong("aac001", dto.getAac001().longValue());
/* 33 */     List<Ac38> ac38Lst = query_ac38.list();
/*    */     
/* 35 */     if (ac38Lst != null && !ac38Lst.isEmpty())
/* 36 */       for (int i = 0; i < ac38Lst.size(); i++) {
/* 37 */         Ac38 ac38 = ac38Lst.get(i);
/* 38 */         ac38.setAae022(Double.valueOf(Arith.mul(((Ac38)ac38Lst.get(i)).getAae020().doubleValue() + ((Ac38)ac38Lst.get(i)).getAae022().doubleValue(), 0.44D)));
/* 39 */         ac38.setAae020(Double.valueOf(0.0D));
/* 40 */         sess.update(ac38);
/*    */         
/* 42 */         Query query_ac43 = sess.createQuery("from Ac43 where  eaz035=:eaz035 ");
/* 43 */         query_ac43.setLong("eaz035", ac38.getEaz035().longValue());
/* 44 */         List<Ac43> ac43Lst = query_ac43.list();
/* 45 */         if (ac43Lst != null && !ac43Lst.isEmpty())
/* 46 */           for (int j = 0; j < ac43Lst.size(); j++) {
/* 47 */             Ac43 ac43 = ac43Lst.get(j);
/* 48 */             ac43.setAaz308(aaz308);
/* 49 */             ac43.setAae022(Double.valueOf(Arith.mul(((Ac43)ac43Lst.get(j)).getAae020().doubleValue() + ((Ac43)ac43Lst.get(j)).getAae022().doubleValue(), 0.44D)));
/* 50 */             ac43.setAae020(Double.valueOf(0.0D));
/* 51 */             sess.update(ac43);
/*    */           }  
/*    */       }  
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\fundback\BalancereturnBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
