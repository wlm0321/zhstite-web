/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.YearParaDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Aa03;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class YearParaBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<YearParaDTO> getYearPara(String eaa024) throws AppException {
/* 28 */     HBSession session = HBUtil.getHBSession();
/* 29 */     Query query = session.createQuery("from Aa03 where eaa024=:eaa024");
/* 30 */     query.setString("eaa024", eaa024);
/* 31 */     List<Aa03> aa03Lst = query.list();
/* 32 */     List<YearParaDTO> lst = new ArrayList<YearParaDTO>();
/* 33 */     for (int i = 0; i < aa03Lst.size(); i++) {
/* 34 */       YearParaDTO dto = new YearParaDTO();
/* 35 */       Aa03 aa03 = aa03Lst.get(i);
/* 36 */       CopyIgnoreProperty.copy(aa03, dto);
/* 37 */       lst.add(dto);
/*    */     } 
/* 39 */     return lst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public YearParaDTO getYearOne(Long eaz074) throws AppException {
/* 49 */     HBSession session = HBUtil.getHBSession();
/* 50 */     Query query = session.createQuery("from Aa03 where eaz074 =:eaz074");
/* 51 */     query.setLong("eaz074", eaz074.longValue());
/* 52 */     List<Aa03> list = query.list();
/* 53 */     YearParaDTO ypdto = new YearParaDTO();
/* 54 */     if (list.size() == 0) {
/* 55 */       throw new AppException("鏈壘鍒拌骞村害淇℃伅锛?);
/*    */     }
/*    */     
/* 58 */     BeanUtil.propertyCopy(list.get(0), ypdto);
/*    */     
/* 60 */     return ypdto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(YearParaDTO yeardto) throws AppException {
/* 69 */     if (yeardto.getEaz074().longValue() == 0L) {
/* 70 */       Aa03 aa03in = new Aa03();
/* 71 */       BeanUtil.propertyCopy(yeardto, aa03in);
/* 72 */       aa03in.setEaz074(Long.valueOf(HBUtil.getSequence("SQ_EAZ074")));
/* 73 */       HBUtil.getHBSession().save(aa03in);
/*    */     }
/*    */     else {
/*    */       
/* 77 */       Aa03 aa03update = (Aa03)HBUtil.getHBSession().load(Aa03.class, yeardto.getEaz074());
/* 78 */       BeanUtil.propertyCopy(yeardto, aa03update);
/* 79 */       HBUtil.getHBSession().update(aa03update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\YearParaBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
