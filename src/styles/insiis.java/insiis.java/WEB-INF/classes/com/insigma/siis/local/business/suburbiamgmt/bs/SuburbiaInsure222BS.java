/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.SuburbiaInsure222DTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn9;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn9Id;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class SuburbiaInsure222BS
/*    */   extends BSSupport
/*    */ {
/*    */   private List<SuburbiaInsure222DTO> list;
/*    */   private Long aac001;
/*    */   
/*    */   public Long getAac001() {
/* 25 */     return this.aac001;
/*    */   }
/*    */   
/*    */   public void setAac001(Long aac001) {
/* 29 */     this.aac001 = aac001;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<SuburbiaInsure222DTO> getins222Info(Long aac001) throws AppException {
/* 38 */     HBSession sess = HBUtil.getHBSession();
/* 39 */     Query query = sess.createQuery("from Icn9 a where a.id.aac001=:aac001").setLong("aac001", aac001.longValue());
/* 40 */     List<Icn9> list_Icn9 = query.list();
/* 41 */     List<SuburbiaInsure222DTO> list = new ArrayList<SuburbiaInsure222DTO>();
/* 42 */     for (Icn9 icn9 : list_Icn9) {
/* 43 */       SuburbiaInsure222DTO dto = new SuburbiaInsure222DTO();
/* 44 */       BeanUtil.propertyCopy(icn9.getId(), dto);
/* 45 */       list.add(dto);
/*    */     } 
/* 47 */     return list;
/*    */   }
/*    */   
/*    */   public void save() throws AppException {
/* 51 */     HBSession sess = HBUtil.getHBSession();
/* 52 */     Query query = sess.createQuery("from Icn9 a where a.id.aac001=:aac001").setLong("aac001", this.aac001.longValue());
/* 53 */     List<Icn9> list_Icn9 = query.list();
/* 54 */     for (Icn9 icn9 : list_Icn9) {
/* 55 */       sess.delete(icn9);
/*    */     }
/* 57 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 58 */     Date aae036 = new Date();
/* 59 */     for (SuburbiaInsure222DTO dto : this.list) {
/* 60 */       Icn9 icn9 = new Icn9();
/* 61 */       Icn9Id icn9id = new Icn9Id();
/* 62 */       BeanUtil.propertyCopy(dto, icn9id);
/* 63 */       icn9id.setAae036(aae036);
/* 64 */       icn9id.setAae011(aae011);
/* 65 */       icn9.setId(icn9id);
/* 66 */       sess.save(icn9);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public List<SuburbiaInsure222DTO> getList() {
/* 72 */     return this.list;
/*    */   }
/*    */   
/*    */   public void setList(List<SuburbiaInsure222DTO> list) {
/* 76 */     this.list = list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\SuburbiaInsure222BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
