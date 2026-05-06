/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jbjfalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JbjfAlterBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jbjfalter.JbjfAlterDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JbjfAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public JbjfAlterDTO getPersonhk(Long aac001) throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     JbjfAlterDTO dto = new JbjfAlterDTO();
/* 25 */     Long s = null;
/* 26 */     Long ss = null;
/*    */     try {
/* 28 */       Query query = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='12'");
/* 29 */       query.setLong("aac001", aac001.longValue());
/* 30 */       List<Ac20> ac20List = query.list();
/* 31 */       s = ((Ac20)ac20List.get(0)).getAaz289();
/* 32 */       dto.setAaz289(s);
/*    */ 
/*    */       
/* 35 */       Query querys = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='17'");
/* 36 */       querys.setLong("aac001", aac001.longValue());
/* 37 */       List<Ac20> ac20Lists = querys.list();
/* 38 */       ss = ((Ac20)ac20Lists.get(0)).getAaz289();
/* 39 */       dto.setAaz289(ss);
/*    */ 
/*    */     
/*    */     }
/* 43 */     catch (Exception exception) {}
/*    */ 
/*    */     
/* 46 */     return dto;
/*    */   }
/*    */   
/*    */   public void save(JbjfAlterDTO dto) throws NumberFormatException, AppException {
/* 50 */     JbjfAlterBS bs = new JbjfAlterBS();
/* 51 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jbjfalter\JbjfAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
