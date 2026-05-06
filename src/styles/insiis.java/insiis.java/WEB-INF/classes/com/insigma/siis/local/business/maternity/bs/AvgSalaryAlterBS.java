/*    */ package WEB.com.insigma.siis.local.business.maternity.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.maternity.bs.AvgSalaryAlterSaveDTO;
/*    */ import com.insigma.siis.local.business.maternity.entity.Ma02;
/*    */ import com.insigma.siis.local.business.maternity.entity.Ma03;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class AvgSalaryAlterBS
/*    */   implements IEvent
/*    */ {
/*    */   private AvgSalaryAlterSaveDTO avgSalaryAlterSaveDTO;
/*    */   
/*    */   public AvgSalaryAlterSaveDTO getAvgSalaryAlterSaveDTO() {
/* 24 */     return this.avgSalaryAlterSaveDTO;
/*    */   }
/*    */   
/*    */   public void setAvgSalaryAlterSaveDTO(AvgSalaryAlterSaveDTO avgSalaryAlterSaveDTO) {
/* 28 */     this.avgSalaryAlterSaveDTO = avgSalaryAlterSaveDTO;
/*    */   }
/*    */ 
/*    */   
/*    */   public Double loadAvgSalary(Long aaz001, String eaa021) throws AppException {
/* 33 */     HBSession session = HBUtil.getHBSession();
/* 34 */     CommonQueryBS query = new CommonQueryBS();
/* 35 */     query.setConnection(session.connection());
/*    */     
/* 37 */     String sql = "select a.eaa023 from Ma02 a where a.aaz001=" + aaz001 + " and a.eaa021=" + eaa021;
/* 38 */     query.setQuerySQL(sql);
/* 39 */     Vector<?> vector = query.query();
/* 40 */     Iterator<?> iterator = vector.iterator();
/* 41 */     if (iterator.hasNext()) {
/* 42 */       HashMap tmp = (HashMap)iterator.next();
/* 43 */       return Double.valueOf(tmp.get("eaa023").toString());
/*    */     } 
/* 45 */     return Double.valueOf(0.0D);
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {
/* 50 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 52 */     String sql = " From Ma02 where aaz001=" + this.avgSalaryAlterSaveDTO.getAaz001() + " and eaa021=" + this.avgSalaryAlterSaveDTO.getEaa021();
/* 53 */     Query query = sess.createQuery(sql);
/* 54 */     Ma02 ma02 = (Ma02)query.uniqueResult();
/* 55 */     if (ma02 != null) {
/* 56 */       ma02.setEaa023(this.avgSalaryAlterSaveDTO.getEaa023());
/* 57 */       sess.update(ma02);
/*    */     } else {
/* 59 */       ma02 = new Ma02();
/* 60 */       BeanUtil.propertyCopy(this.avgSalaryAlterSaveDTO, ma02);
/* 61 */       ma02.setEaz079(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ079"))));
/* 62 */       sess.save(ma02);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 67 */     HBSession sess = HBUtil.getHBSession();
/* 68 */     Ma03 ma03 = (Ma03)sess.load(Ma03.class, aaz308);
/* 69 */     this.avgSalaryAlterSaveDTO = new AvgSalaryAlterSaveDTO();
/* 70 */     BeanUtil.propertyCopy(ma03, this.avgSalaryAlterSaveDTO);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 75 */     HBSession sess = HBUtil.getHBSession();
/* 76 */     Ma03 ma03 = new Ma03();
/* 77 */     BeanUtil.propertyCopy(this.avgSalaryAlterSaveDTO, ma03);
/* 78 */     sess.save(ma03);
/* 79 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\maternity\bs\AvgSalaryAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
