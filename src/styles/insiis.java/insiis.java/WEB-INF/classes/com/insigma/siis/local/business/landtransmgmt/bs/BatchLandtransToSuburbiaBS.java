/*    */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.BatchLandtransToSuburbiaDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class BatchLandtransToSuburbiaBS extends BSSupport {
/*    */   public List<BatchLandtransToSuburbiaDTO> loadInsureInfo(Long aaz001) throws AppException {
/* 15 */     HBSession sess = HBUtil.getHBSession();
/*    */ 
/*    */ 
/*    */     
/* 19 */     String hql = "Select a.aac001,a.eac001,a.aac003,a.aae135,b.eac070,b.aae041,c.aaz159,c.aaz289 From Ac01 a, Ac02 b, Ac20 c Where a.aac001=b.aac001 And b.aaz159=c.aaz159 And b.aac008='1' And c.aaz001=:aaz001 And c.aae140='15'";
/*    */     
/* 21 */     Query query = sess.createQuery(hql);
/* 22 */     query.setLong("aaz001", aaz001.longValue());
/* 23 */     List<BatchLandtransToSuburbiaDTO> list = new ArrayList<BatchLandtransToSuburbiaDTO>();
/* 24 */     Iterator<?> iterator = query.iterate();
/* 25 */     if (iterator.hasNext()) {
/* 26 */       while (iterator.hasNext()) {
/* 27 */         Object[] obj = (Object[])iterator.next();
/* 28 */         BatchLandtransToSuburbiaDTO dto = new BatchLandtransToSuburbiaDTO();
/* 29 */         dto.setAac001((Long)obj[0]);
/* 30 */         dto.setEac001((String)obj[1]);
/* 31 */         dto.setAac003((String)obj[2]);
/* 32 */         dto.setAae135((String)obj[3]);
/* 33 */         dto.setEac070((String)obj[4]);
/* 34 */         dto.setAae041((Long)obj[5]);
/* 35 */         dto.setAaz159((Long)obj[6]);
/* 36 */         dto.setAaz289((Long)obj[7]);
/* 37 */         list.add(dto);
/*    */       } 
/*    */     } else {
/* 40 */       throw new AppException("鏈壘鍒颁汉鍛樹俊鎭紒");
/*    */     } 
/* 42 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\BatchLandtransToSuburbiaBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
