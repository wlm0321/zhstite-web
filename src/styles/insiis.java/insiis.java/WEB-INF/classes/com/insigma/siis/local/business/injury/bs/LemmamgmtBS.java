/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.injury.bs.LemmamgmtDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc32;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class LemmamgmtBS
/*    */   extends BSSupport
/*    */ {
/*    */   private LemmamgmtDTO dto;
/*    */   
/*    */   public LemmamgmtDTO getDto() {
/* 19 */     return this.dto;
/*    */   }
/*    */   
/*    */   public void setDto(LemmamgmtDTO dto) {
/* 23 */     this.dto = dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save() throws AppException {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     Lc32 lc32 = new Lc32();
/* 32 */     BeanUtil.propertyCopy(this.dto, lc32);
/* 33 */     lc32.setAae100("1");
/* 34 */     lc32.setEjc005("1");
/* 35 */     lc32.setAka020(this.dto.getAka020().toUpperCase());
/* 36 */     sess.save(lc32);
/*    */   }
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
/*    */   public String select() throws AppException {
/* 54 */     HBSession sess = HBUtil.getHBSession();
/* 55 */     String hql = "from Lc32 order by eab032 desc";
/* 56 */     Query query = sess.createQuery(hql);
/* 57 */     List<Lc32> list = query.list();
/* 58 */     LemmamgmtDTO dto1 = new LemmamgmtDTO();
/* 59 */     Long aa = null;
/* 60 */     if (list.isEmpty()) {
/* 61 */       aa = new Long(0L);
/*    */     } else {
/* 63 */       Lc32 lc32 = list.get(0);
/* 64 */       BeanUtil.propertyCopy(lc32, dto1);
/* 65 */       aa = Long.valueOf(dto1.getEab032());
/*    */     } 
/* 67 */     Long eab032 = Long.valueOf(aa.longValue() + 1L);
/* 68 */     return eab032.toString();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void eab032Change(String eab032) throws AppException {
/* 76 */     StringBuffer sql = new StringBuffer();
/* 77 */     sql.append("from Lc32 where eab032=" + eab032);
/* 78 */     HBSession sess = HBUtil.getHBSession();
/* 79 */     Query query = sess.createQuery(sql.toString());
/* 80 */     List<?> queryList = query.list();
/* 81 */     if (queryList.size() != 0)
/* 82 */       throw new AppException("璇ョ紪鍙峰凡瀛樺湪锛岃閲嶆柊杈撳叆"); 
/*    */   }
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\LemmamgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
