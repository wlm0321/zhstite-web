/*    */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa10;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OrganizationRegisterBS
/*    */   extends BSSupport
/*    */ {
/*    */   public boolean checkAab001(String aab001) throws AppException {
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     Query queryAa10 = sess.createQuery("from Aa10  Where aaa100='EAC131' and aaa102=:aab001  ");
/* 23 */     queryAa10.setString("aab001", aab001);
/* 24 */     List<Aa10> aa10List = queryAa10.list();
/* 25 */     if (aa10List.size() > 0) {
/* 26 */       Query queryAb01 = sess.createQuery("from Ab01 where aab001=:aab001");
/* 27 */       queryAb01.setString("aab001", aab001);
/* 28 */       List<Ab01> ab01List = queryAb01.list();
/* 29 */       if (ab01List.size() > 0) {
/* 30 */         throw new AppException("璇ュ崟浣嶅唴鐮佸凡缁忓瓨鍦紝璇烽噸鏂拌緭鍏?);
/*    */       }
/* 32 */       return true;
/*    */     } 
/*    */ 
/*    */     
/* 36 */     throw new AppException("娌℃湁璇ュ崟浣嶅唴鐮侊紝璇峰厛鍒伴晣鏉戠淮鎶ゆā鍧椾腑鍘绘坊鍔犱竴涓潙锛堝崟浣嶏級");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\OrganizationRegisterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
