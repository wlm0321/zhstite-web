/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.Adf1DTO;
/*    */ import com.insigma.siis.local.common.finance.Adf1;
/*    */ import java.util.LinkedList;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinanQueryBS
/*    */ {
/*    */   public List<Adf1DTO> getAdf1Info(String start, String end, String eaz109) throws AppException {
/* 30 */     HBSession session = HBUtil.getHBSession();
/* 31 */     String sql = "from Adf1 a where a.eaz109='" + eaz109 + "' and a.eae024='0' and a.aae036>=to_date('" + start + "','yyyy-mm-dd') and a.aae036<to_date('" + end + "','yyyy-mm-dd')+1";
/* 32 */     Query query = session.createQuery(sql);
/* 33 */     List<Adf1> adf1List = query.list();
/* 34 */     List<Adf1DTO> list = new LinkedList<Adf1DTO>();
/* 35 */     if (adf1List.size() <= 0) {
/* 36 */       throw new AppException("鏈壘鍒拌鍒犻櫎鐨勮储鏀跨即璐逛俊鎭?);
/*    */     }
/* 38 */     for (int i = 0; i < adf1List.size(); i++) {
/*    */       
/* 40 */       Adf1DTO dto = new Adf1DTO();
/* 41 */       dto.setEad001(((Adf1)adf1List.get(i)).getEad001());
/* 42 */       dto.setEaz101(((Adf1)adf1List.get(i)).getEaz101());
/* 43 */       dto.setAae011(((Adf1)adf1List.get(i)).getAae011());
/* 44 */       dto.setAae036(((Adf1)adf1List.get(i)).getAae036());
/* 45 */       dto.setAae079(((Adf1)adf1List.get(i)).getAae079());
/* 46 */       dto.setEaz105(((Adf1)adf1List.get(i)).getEaz105());
/* 47 */       dto.setEaz106(((Adf1)adf1List.get(i)).getEaz106());
/* 48 */       dto.setEaz108(((Adf1)adf1List.get(i)).getEaz108());
/* 49 */       dto.setEaz109(((Adf1)adf1List.get(i)).getEaz109());
/* 50 */       dto.setEaz110(((Adf1)adf1List.get(i)).getEaz110());
/* 51 */       list.add(dto);
/*    */     } 
/*    */     
/* 54 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
