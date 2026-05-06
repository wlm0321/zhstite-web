/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeSearchDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class RetireactivefeeSearchBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<RetireactivefeeSearchDTO> findInfo(String aaz001, String aae001) throws AppException {
/* 20 */     List<RetireactivefeeSearchDTO> list = new ArrayList<RetireactivefeeSearchDTO>();
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     CommonQueryBS query = new CommonQueryBS();
/* 23 */     query.setConnection(sess.connection());
/* 24 */     query.setQuerySQL("select  a.aac003,a.aac004,a.aae135,b.aic161 ,to_char(b.aic162,'yyyy-MM-dd') aic162 ,d.aae019   from  ac01 a ,ic10 b ,lca6 c, lca7 d where  c.aaz308=d.aaz308  and a .aac001=b.aac001 and d.aac001=a.aac001 and  c.aae001= " + aae001 + "  and c.aaz001= " + aaz001);
/* 25 */     Vector<?> vector = query.query();
/* 26 */     Iterator<?> iterator = vector.iterator();
/* 27 */     while (iterator.hasNext()) {
/* 28 */       RetireactivefeeSearchDTO dto = new RetireactivefeeSearchDTO();
/* 29 */       HashMap tmp = (HashMap)iterator.next();
/* 30 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 31 */       list.add(dto);
/*    */     } 
/* 33 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\RetireactivefeeSearchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
