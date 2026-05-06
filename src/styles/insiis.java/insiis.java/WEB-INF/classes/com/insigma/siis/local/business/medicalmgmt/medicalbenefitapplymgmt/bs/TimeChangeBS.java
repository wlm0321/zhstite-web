/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51ls;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.TreatmentOfStaffenjoyTheTimeChangeDTO;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import java.util.List;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TimeChangeBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void doSave(TreatmentOfStaffenjoyTheTimeChangeDTO timeDTO) throws AppException {
/* 24 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 25 */     eventDto.setAaz002(timeDTO.getAaz002());
/* 26 */     eventDto.setAaz309("kc51");
/* 27 */     Long aaz308 = null;
/*    */     try {
/* 29 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 30 */     } catch (Exception e) {
/* 31 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*    */     } 
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     Kc51 kc51 = new Kc51();
/* 35 */     List<Kc51> Kc51List = sess.createQuery("from Kc51 where ekz004=:ekz004 ").setLong("ekz004", timeDTO.getekz004().longValue()).list();
/* 36 */     kc51 = Kc51List.get(0);
/* 37 */     Long aae031 = timeDTO.getaae031();
/* 38 */     if (timeDTO.getaae031() == null || timeDTO.getaae031().equals("")) {
/* 39 */       timeDTO.setaae031(new Long(9999999L));
/*    */     }
/* 41 */     String dd = "select count(1) from Kc51 a where a.aac001=" + kc51.getAac001() + "and a.aae100='1' " + 
/* 42 */       " and(  " + 
/*    */       
/* 44 */       "  ( aae030<=" + timeDTO.getaae030() + 
/* 45 */       " and nvl(aae031,99999999)>=" + timeDTO.getaae030() + " ) or( " + 
/* 46 */       "   aae030<=" + timeDTO.getaae031() + 
/* 47 */       " and nvl(aae031,99999999)>=" + timeDTO.getaae031() + " ) or( " + 
/* 48 */       "   aae030>=" + timeDTO.getaae030() + 
/* 49 */       " and nvl(aae031,99999999)<=" + timeDTO.getaae031() + 
/*    */ 
/*    */ 
/*    */       
/* 53 */       " )" + 
/*    */ 
/*    */       
/* 56 */       " )" + 
/* 57 */       " and ekz004<>" + timeDTO.getekz004();
/* 58 */     timeDTO.setaae031(aae031);
/* 59 */     SQLQuery sQLQuery = sess.createSQLQuery(dd);
/* 60 */     if (!sQLQuery.list().get(0).toString().equals("0")) {
/* 61 */       throw new AppException("鏀规椂闂存璇ョ洰褰曞凡瀛樺湪鏈夋晥璁板綍锛?);
/*    */     }
/* 63 */     Kc51ls kc51ls = new Kc51ls();
/* 64 */     CopyEventBeanExtends.copy(kc51, kc51ls);
/* 65 */     kc51ls.setAaz308(aaz308);
/* 66 */     kc51ls.setAae030(timeDTO.getaae030());
/* 67 */     kc51ls.setAae031(timeDTO.getaae031());
/* 68 */     String j = kc51ls.getAae013();
/* 69 */     if (j == null || j == "") j = ""; 
/* 70 */     kc51ls.setAae013(String.valueOf(j) + "_10");
/*    */ 
/*    */     
/* 73 */     sess.save(kc51ls);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\TimeChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
