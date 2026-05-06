/*    */ package WEB.com.insigma.siis.local.business.common.search;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.common.search.VAa10DTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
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
/*    */ public class GetVaa10BS
/*    */ {
/*    */   public List<VAa10DTO> getVaa10(String aaa100, String aaa102, String aaa103) throws AppException {
/* 26 */     HBSession session = HBUtil.getHBSession();
/* 27 */     CommonQueryBS query = new CommonQueryBS();
/* 28 */     query.setConnection(session.connection());
/* 29 */     StringBuffer buff = new StringBuffer();
/* 30 */     buff.append("select distinct a.aaa100,a.aaa102,a.aaa103,a.aaa105 from v_aa10  a where 1=1 ");
/* 31 */     if (aaa100 != null && !aaa100.equals("")) {
/* 32 */       aaa100 = aaa100.replaceAll("'", "'");
/* 33 */       buff.append(" and a.aaa100 = '");
/* 34 */       buff.append(aaa100);
/* 35 */       buff.append("'");
/*    */     } 
/* 37 */     if (aaa102 != null && !aaa102.equals("")) {
/* 38 */       aaa102 = aaa102.replaceAll("'", "'");
/* 39 */       buff.append(" and a.aaa102 like '%");
/* 40 */       buff.append(aaa102);
/* 41 */       buff.append("%'");
/*    */     } 
/* 43 */     if (aaa103 != null && !aaa103.equals("")) {
/* 44 */       aaa103 = aaa103.replaceAll("'", "'");
/* 45 */       buff.append(" and a.aaa103 like '%");
/* 46 */       buff.append(aaa103);
/* 47 */       buff.append("%'");
/*    */     } 
/* 49 */     buff.append(" order by a.aaa102 ");
/* 50 */     query.setQuerySQL(buff.toString());
/* 51 */     Vector<?> vector = query.query();
/* 52 */     List<VAa10DTO> list = null;
/* 53 */     Iterator<?> iterator = vector.iterator();
/* 54 */     if (iterator.hasNext()) {
/* 55 */       list = new ArrayList<VAa10DTO>();
/* 56 */       while (iterator.hasNext()) {
/* 57 */         VAa10DTO aa10 = new VAa10DTO();
/* 58 */         HashMap tmp = (HashMap)iterator.next();
/* 59 */         if (tmp.get("aaa100") != null)
/* 60 */           aa10.setAaa100(tmp.get("aaa100").toString()); 
/* 61 */         if (tmp.get("aaa102") != null)
/* 62 */           aa10.setAaa102(tmp.get("aaa102").toString()); 
/* 63 */         if (tmp.get("aaa103") != null)
/* 64 */           aa10.setAaa103(tmp.get("aaa103").toString()); 
/* 65 */         if (tmp.get("aaa105") != null)
/* 66 */           aa10.setAaa105(tmp.get("aaa105").toString()); 
/* 67 */         list.add(aa10);
/*    */       } 
/*    */     } 
/* 70 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\search\GetVaa10BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
