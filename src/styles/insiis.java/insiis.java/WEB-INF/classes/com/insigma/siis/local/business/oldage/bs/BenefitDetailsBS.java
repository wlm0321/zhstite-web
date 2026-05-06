/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitDetailsDTO;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class BenefitDetailsBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public void checkperson(Long aac001) throws AppException {
/* 25 */     HBSession sess = HBUtil.getHBSession();
/* 26 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003=10  and a.aae116=0 ";
/* 27 */     Query query = sess.createQuery(hql);
/* 28 */     query.setLong("aac001", aac001.longValue());
/* 29 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 30 */     if (ac60 == null) {
/* 31 */       throw new AppException("绂婚€€浼戜汉鍛樺緟閬囨。妗堜腑娌℃湁璇ヤ汉鍛樹俊鎭垨璇ヤ汉涓嶆槸澶勪簬姝ｅ父鍙戞斁鐘舵€侊紒");
/*    */     }
/*    */     
/* 34 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140=10 and ic.aic161 in ('10','11','12','13')";
/* 35 */     query = sess.createQuery(hql);
/* 36 */     query.setLong("aac001", aac001.longValue());
/* 37 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*    */     
/* 39 */     if (ic10 == null) {
/* 40 */       throw new AppException("绂婚€€浼戜汉鍛樺熀纭€妗ｆ涓病鏈夎浜哄憳淇℃伅锛?);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<BenefitDetailsDTO> findInfo(Long aac001, String aac007) throws AppException {
/* 52 */     List<BenefitDetailsDTO> list = new ArrayList<BenefitDetailsDTO>();
/* 53 */     HBSession sess = HBUtil.getHBSession();
/* 54 */     CommonQueryBS query = new CommonQueryBS();
/* 55 */     query.setConnection(sess.connection());
/* 56 */     query.setQuerySQL(" select c.aaa036 ,c.aaa037 ,to_char(sum(b.aae019)) as aae019  from ac82 a,ac83 b,aa17 c  where a.eaz047=b.eaz047 and b.aaa036=c.aaa036 and a.eae003='10'  and a.aae002=" + 
/* 57 */         aac007 + "  and a.aac001= " + aac001 + " group by c.aaa036,c.aaa037");
/* 58 */     Vector<?> vector = query.query();
/* 59 */     Iterator<?> iterator = vector.iterator();
/* 60 */     while (iterator.hasNext()) {
/* 61 */       BenefitDetailsDTO dto = new BenefitDetailsDTO();
/* 62 */       HashMap tmp = (HashMap)iterator.next();
/* 63 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 64 */       list.add(dto);
/*    */     } 
/* 66 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 82 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitDetailsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
