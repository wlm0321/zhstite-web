/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbagricquery;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbagricquery.JBAgricQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class JBAgricQueryVS extends VSSupport {
/*    */   public Ac01 seleAcn1(String enc110) {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     List<Acn1> li_acn1 = sess.createQuery("from Acn1 where enc110='" + enc110 + "'").list();
/* 21 */     if (li_acn1.size() > 0) {
/* 22 */       List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + ((Acn1)li_acn1.get(0)).getAac001()).list();
/* 23 */       if (li_ac01.size() > 0)
/* 24 */         return li_ac01.get(0); 
/* 25 */       return null;
/* 26 */     }  return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<JBAgricQueryDTO> acn1info(Long aac001) throws AppException {
/* 31 */     StringBuffer sql = new StringBuffer();
/* 32 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 34 */     sql.append("select  a.*,b.aab004  from Acn1 a ,ae10 b where  a.aac001= " + aac001 + " and a.aaz001=b.aaz001 order by a.eae046 desc ");
/*    */     
/* 36 */     CommonQueryBS query = new CommonQueryBS();
/* 37 */     query.setConnection(sess.connection());
/* 38 */     query.setQuerySQL(sql.toString());
/* 39 */     Vector<?> vector = query.query();
/* 40 */     Iterator<?> iterator = vector.iterator();
/* 41 */     List<JBAgricQueryDTO> list = new ArrayList<JBAgricQueryDTO>();
/* 42 */     if (iterator.hasNext()) {
/* 43 */       while (iterator.hasNext()) {
/* 44 */         HashMap tmp = (HashMap)iterator.next();
/* 45 */         JBAgricQueryDTO dto = new JBAgricQueryDTO();
/* 46 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 47 */         list.add(dto);
/*    */       } 
/*    */     } else {
/* 50 */       throw new AppException("璇ヤ汉鍛樻病鏈夊啘鏉戝吇鑰佺即璐硅褰曪紒");
/*    */     } 
/* 52 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbagricquery\JBAgricQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
