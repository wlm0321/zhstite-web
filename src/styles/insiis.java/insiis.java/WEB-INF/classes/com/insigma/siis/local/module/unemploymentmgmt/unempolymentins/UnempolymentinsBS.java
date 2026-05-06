/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.unempolymentins;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.unempolymentins.UnemploymentInsDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UnempolymentinsBS
/*    */ {
/*    */   public void save(UnemploymentInsDTO unemploymentInsDTO) throws AppException {
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     String aae160 = unemploymentInsDTO.getAae160();
/* 19 */     String ajc093 = unemploymentInsDTO.getAjc093();
/* 20 */     Long aaz308 = unemploymentInsDTO.getAaz308();
/* 21 */     Ac31 ac31 = new Ac31();
/* 22 */     Long aaz205 = Long.valueOf(HBUtil.getSequence("SQ_AAZ205"));
/* 23 */     ac31.setAaz205(aaz205);
/* 24 */     ac31.setAaz308(aaz308);
/* 25 */     ac31.setAae123(ajc093);
/* 26 */     ac31.setAae124(aae160);
/* 27 */     sess.save(ac31);
/*    */ 
/*    */     
/* 30 */     String sql = "from Ac05 where  aaz308 = " + aaz308;
/* 31 */     List ac05list = sess.createQuery(sql).list();
/* 32 */     if (ac05list.size() > 0) {
/* 33 */       Ac05 ac05 = (Ac05)sess.createQuery("from Ac05 where  aaz308 = " + aaz308).uniqueResult();
/* 34 */       ac05.setAae160(unemploymentInsDTO.getAae160());
/* 35 */       sess.update(ac05);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgm\\unempolymentins\UnempolymentinsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
