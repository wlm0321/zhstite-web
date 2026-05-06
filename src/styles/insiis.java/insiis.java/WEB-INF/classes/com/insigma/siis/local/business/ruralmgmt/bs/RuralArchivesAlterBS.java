/*    */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.ArchivesAlteredDTO;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RuralArchivesAlterBS
/*    */   extends ArchivesAlterEventBS
/*    */ {
/*    */   public ArchivesAlteredDTO loadBasicMessage(Long aac001) throws AppException {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 35 */     Query query = sess.createQuery(hql);
/* 36 */     query.setLong("aac001", aac001.longValue());
/* 37 */     query.setString("eae003", "14");
/* 38 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*    */     
/* 40 */     if (ac60 == null) {
/* 41 */       throw new AppException("璇ヤ汉鍛樹笉鏄啘淇濋€€浼戜汉鍛橈紒");
/*    */     }
/*    */     
/* 44 */     hql = "from Icn4 ic where ic.id.aac001=:aac001 and ic.id.aae140='14'";
/* 45 */     query = sess.createQuery(hql);
/* 46 */     query.setLong("aac001", aac001.longValue());
/* 47 */     Icn4 icn4 = (Icn4)query.uniqueResult();
/*    */     
/* 49 */     ArchivesAlteredDTO archivesAlterDTO = new ArchivesAlteredDTO();
/* 50 */     BeanUtil.propertyCopy(ac60, archivesAlterDTO);
/* 51 */     archivesAlterDTO.setAic162(DateUtil.formatDate(icn4.getAic162()));
/* 52 */     archivesAlterDTO.setEic009(icn4.getEic009());
/* 53 */     archivesAlterDTO.setAae013(icn4.getAae013());
/*    */ 
/*    */ 
/*    */     
/* 57 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 58 */     String enc110 = ac01.getEnc110();
/* 59 */     if (enc110 == null || enc110.equals("")) {
/* 60 */       enc110 = (new BenefitConfirmBS()).findEnc110(aac001);
/*    */     }
/* 62 */     archivesAlterDTO.setEnc110(enc110);
/* 63 */     return archivesAlterDTO;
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
/*    */   public Object loadEntity(Long aac001, String name) {
/* 77 */     HBSession sess = HBUtil.getHBSession();
/* 78 */     String hql = null;
/* 79 */     if (name.equals("Ac60")) {
/* 80 */       hql = "from " + name + " a where a.id.aac001=:aac001 and a.id.eae003='14'";
/*    */     } else {
/* 82 */       hql = "from " + name + " a where a.id.aac001=:aac001 and a.id.aae140='14'";
/*    */     } 
/* 84 */     Query query = sess.createQuery(hql);
/* 85 */     query.setLong("aac001", aac001.longValue());
/* 86 */     return query.uniqueResult();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {
/* 96 */     HBSession sess = HBUtil.getHBSession();
/* 97 */     Ac60 ac60 = (Ac60)loadEntity(getArchivesAlterDTO().getAac001(), "Ac60");
/* 98 */     setNewValue(ac60, "AC60");
/* 99 */     sess.update(ac60);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\RuralArchivesAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
