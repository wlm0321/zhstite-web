/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BlackListParaMaintainDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Aa08;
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
/*    */ public class BlackListParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<BlackListParaMaintainDTO> getBlackListInfo() throws AppException {
/* 25 */     Query query = HBUtil.getHBSession().createQuery("from Aa08 a");
/* 26 */     List<Aa08> aa08list = query.list();
/* 27 */     if (aa08list.size() <= 0) {
/* 28 */       throw new AppException("鏈壘鍒伴粦鍚嶅崟澶勭悊瑙勫垯鍙傛暟淇℃伅");
/*    */     }
/* 30 */     List<BlackListParaMaintainDTO> list = new ArrayList<BlackListParaMaintainDTO>();
/* 31 */     for (Aa08 i : aa08list) {
/* 32 */       BlackListParaMaintainDTO blackDto = new BlackListParaMaintainDTO();
/* 33 */       CopyIgnoreProperty.copy(i, blackDto);
/* 34 */       list.add(blackDto);
/*    */     } 
/* 36 */     return list;
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(BlackListParaMaintainDTO blDto) throws AppException {
/* 41 */     if (blDto.getEaz087().longValue() == 0L) {
/* 42 */       Aa08 aa08add = new Aa08();
/* 43 */       CopyIgnoreProperty.copy(blDto, aa08add);
/* 44 */       aa08add.setEaz087(Long.valueOf(HBUtil.getSequence("SQ_AAZ289")));
/* 45 */       HBUtil.getHBSession().save(aa08add);
/*    */     } else {
/*    */       
/* 48 */       Aa08 aa08update = new Aa08();
/* 49 */       CopyIgnoreProperty.copy(blDto, aa08update);
/* 50 */       HBUtil.getHBSession().update(aa08update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\BlackListParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
