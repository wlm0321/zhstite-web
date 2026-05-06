/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Aa18;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbcashimport.jbcashimportDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class jbcashimportBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<jbcashimportDTO> getyear(Long eaa021) throws AppException {
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     StringBuffer sql = new StringBuffer();
/* 23 */     sql.append("select a.aaz136,a.aaz289,a.aac013,a.eaa021,a.eaa022,a.eaa023,a.eaa024,a.eaa025,a.aic020 from Aa18  a where 1=1 ");
/*    */     
/* 25 */     if (eaa021.longValue() != 0L && !eaa021.equals("0")) {
/* 26 */       sql.append(" and   a.eaa021 = " + eaa021);
/*    */     }
/* 28 */     sql.append(" order by a.eaa021 desc,a.aaz289,a.aac013 desc ");
/*    */     
/* 30 */     Query query_aa18 = sess.createQuery(sql.toString());
/*    */ 
/*    */     
/* 33 */     List<jbcashimportDTO> aa18lst = query_aa18.list();
/* 34 */     return aa18lst;
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(jbcashimportDTO dto) throws AppException {
/* 39 */     if (dto.getAaz136().longValue() == 0L) {
/* 40 */       Aa18 aa18in = new Aa18();
/* 41 */       BeanUtil.propertyCopy(dto, aa18in);
/* 42 */       aa18in.setAaz136(Long.valueOf(HBUtil.getSequence("SQ_AAZ136")));
/* 43 */       HBUtil.getHBSession().save(aa18in);
/*    */     }
/*    */     else {
/*    */       
/* 47 */       Aa18 aa18update = (Aa18)HBUtil.getHBSession().load(Aa18.class, dto.getAaz136());
/* 48 */       BeanUtil.propertyCopy(dto, aa18update);
/* 49 */       HBUtil.getHBSession().update(aa18update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\jbcashimportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
