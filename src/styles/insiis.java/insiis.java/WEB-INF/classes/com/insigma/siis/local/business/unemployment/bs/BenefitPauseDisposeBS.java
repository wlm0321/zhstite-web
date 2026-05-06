/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitPauseDisposeDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBS;
/*    */ import java.sql.Timestamp;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPauseDisposeBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   public List<BenefitPauseDisposeDTO> loadBasicMessage(String aae002) throws AppException {
/* 31 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 33 */     String hql = "select ac01.aac001,ac01.eac001,jc10.ejc001,ac01.aac003,ac01.aae135,ac60.eae007,ac60.eae008,acd7.eac061,acd7.aae013,ac60.aaz001,ac60.aaz159,su.operatorname,ae02.aae217 from Ac01 ac01,Ac60 ac60,Jc10 jc10,Acd7 acd7,Ae02 ae02,Sysuser su where ac01.aac001=ac60.id.aac001 and ac01.aac001=jc10.aac001 and ac01.aac001=acd7.aac001 and acd7.aaz002=ae02.aaz002 and ae02.aae011=su.username and ac60.id.eae003='50' and ac60.aae116='1' and acd7.eae003='50' and acd7.eac059='4001' and acd7.aae002=" + 
/*    */ 
/*    */ 
/*    */       
/* 37 */       aae002;
/*    */     
/* 39 */     Query query = session.createQuery(hql);
/*    */     
/* 41 */     List<BenefitPauseDisposeDTO> items = new ArrayList<BenefitPauseDisposeDTO>();
/*    */     
/* 43 */     Iterator<?> iterator = query.iterate();
/* 44 */     while (iterator.hasNext()) {
/* 45 */       Object[] tmp = (Object[])iterator.next();
/* 46 */       BenefitPauseDisposeDTO dto = new BenefitPauseDisposeDTO();
/* 47 */       dto.setAac001((Long)tmp[0]);
/* 48 */       dto.setEac001((String)tmp[1]);
/* 49 */       dto.setEjc001((String)tmp[2]);
/* 50 */       dto.setAac003((String)tmp[3]);
/* 51 */       dto.setAae135((String)tmp[4]);
/* 52 */       dto.setEae007((Long)tmp[5]);
/* 53 */       dto.setEae008((Long)tmp[6]);
/* 54 */       dto.setEac061((Long)tmp[7]);
/* 55 */       dto.setAae013((String)tmp[8]);
/* 56 */       dto.setAaz001((Long)tmp[9]);
/* 57 */       dto.setAaz159((Long)tmp[10]);
/* 58 */       dto.setOperatorname((String)tmp[11]);
/* 59 */       dto.setAae217(((Timestamp)tmp[12]).toString());
/* 60 */       items.add(dto);
/*    */     } 
/* 62 */     return items;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {
/* 72 */     super.audit();
/*    */     
/* 74 */     if (getBenefitChangeDTO().getEac059().equals("4003"))
/* 75 */       UnemploymentBS.regTerminate(getBenefitChangeDTO().getAac001()); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitPauseDisposeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
